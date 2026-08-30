package com.learning.order;

import com.learning.common.dto.PageResponse;
import com.learning.customer.Customer;
import com.learning.customer.CustomerRepository;
import com.learning.exception.AppException;
import com.learning.exception.ErrorCode;
import com.learning.product.Product;
import com.learning.product.ProductRepository;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;
import org.springframework.stereotype.Service;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.transaction.annotation.Transactional;
import com.learning.security.CustomUserDetails;

import java.math.BigDecimal;
import java.util.Collection;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.function.Function;
import java.util.stream.Collectors;

/**
 * Service phức tạp nhất hệ thống.
 * Chịu trách nhiệm quản lý toàn bộ quy trình vòng đời của Đơn hàng (Từ lúc đặt, thanh toán, đến lúc giao).
 * Đây là nơi thể hiện rõ nhất cách các Module giao tiếp với nhau (Order phải nói chuyện với Product và Customer).
 */
@Service
@RequiredArgsConstructor
@Slf4j // Sinh ra đối tượng 'log' để in các thông báo ra console (phục vụ cho việc debug sau này)
public class OrderService {

    private static final Set<String> ALLOWED_SORT_FIELDS =
            Set.of("id", "totalAmount", "status", "createdAt");

    // Inject các Repository cần thiết. Lưu ý: Mặc dù ta có ProductService và CustomerService, 
    // Trong use case tạo đơn, OrderService là nơi điều phối một transaction qua
    // nhiều aggregate. Nó dùng repository trực tiếp để giữ toàn bộ nghiệp vụ
    // kiểm tra, lock, trừ kho và lưu order trong một ranh giới transaction rõ.
    private final OrderRepository orderRepository;
    private final CustomerRepository customerRepository;
    private final ProductRepository productRepository;
    private final OrderMapper orderMapper;

    /**
     * Lấy danh sách đơn hàng có phân trang.
     * Phân trang (Pagination) là BẮT BUỘC trong hệ thống lớn để tránh treo Server/Database khi có hàng triệu đơn hàng.
     */
    @Transactional(readOnly = true)
    public PageResponse<OrderResponse> getAll(int page, int size, String sortDir, String sortField) {
        if (!ALLOWED_SORT_FIELDS.contains(sortField)) {
            throw new AppException(ErrorCode.INVALID_REQUEST, "Trường sắp xếp không hợp lệ: " + sortField);
        }
        // 1. Tạo đối tượng Sort (Sắp xếp tăng hay giảm theo trường nào đó)
        Sort.Direction direction = parseSortDirection(sortDir);
        Sort sort = Sort.by(direction, sortField);
        
        // 2. Tạo đối tượng Pageable (Chú ý: Spring Data JPA tính page bắt đầu từ 0, trong khi Frontend thường truyền 1)
        Pageable pageable = PageRequest.of(page - 1, size, sort);
        
        // 3. Truy vấn Database lấy ra 1 'Trang' dữ liệu
        Page<Order> orderPage = orderRepository.findAll(pageable);
        
        // 4. Map Entity sang DTO và bọc lại bằng PageResponse để trả về đủ thông tin phân trang cho FE
        return PageResponse.of(orderPage.map(orderMapper::toResponse));
    }

    @Transactional(readOnly = true)
    public OrderResponse getById(Long id) {
        Order order = orderRepository.findWithDetailsById(id)
                .orElseThrow(() -> new AppException(ErrorCode.ORDER_NOT_FOUND));
        ensureCanAccess(order.getCustomer());
        return orderMapper.toResponse(order);
    }

    @Transactional(readOnly = true)
    public PageResponse<OrderResponse> getByCustomer(Long customerId, int page, int size) {
        Pageable pageable = PageRequest.of(page - 1, size, Sort.by("createdAt").descending());
        Page<Order> orderPage = orderRepository.findByCustomerId(customerId, pageable);
        return PageResponse.of(orderPage.map(orderMapper::toResponse));
    }

    @Transactional(readOnly = true)
    public PageResponse<OrderResponse> getMyOrders(int page, int size) {
        Long userId = getCurrentUser().getId();
        Customer customer = customerRepository.findByUserId(userId)
                .orElseThrow(() -> new AppException(
                        ErrorCode.CUSTOMER_NOT_FOUND,
                        "Tài khoản hiện tại chưa được liên kết với hồ sơ khách hàng"
                ));
        if (!customer.isActive()) {
            throw new AppException(ErrorCode.CUSTOMER_INACTIVE);
        }
        Pageable pageable = PageRequest.of(page - 1, size, Sort.by("createdAt").descending());
        return PageResponse.of(orderRepository.findByCustomerId(customer.getId(), pageable).map(orderMapper::toResponse));
    }

    /**
     * HÀM TẠO ĐƠN HÀNG - TRÁI TIM CỦA HỆ THỐNG E-COMMERCE
     * 
     * Tại sao lại có @Transactional?
     * Hãy tưởng tượng: Khách mua 1 cái Laptop. Code chạy đến đoạn "Trừ tồn kho cái Laptop" (thành công).
     * Tuy nhiên ngay sau đó, lúc đang lưu "Đơn hàng" vào bảng Orders thì bị rớt mạng hoặc mất điện (Lỗi DB).
     * Hậu quả: Khách không có đơn hàng, nhưng kho vẫn bị trừ đi 1 cái Laptop (Mất hàng oan).
     * => Giải pháp: @Transactional. Nó tạo ra một "Giao dịch đồng nhất". Nếu 1 bước fail, toàn bộ các bước trước đó sẽ 
     * bị Rollback (Hoàn tác) như chưa từng có cuộc chia ly.
     */
    @Transactional
    public OrderResponse create(OrderRequest request) {
        log.info("Bắt đầu quy trình tạo đơn hàng");

        // BƯỚC 1: Xác thực khách hàng.
        // USER không cần biết customerId của chính mình; backend suy ra từ token.
        // ADMIN/STAFF tạo đơn hộ thì phải chỉ rõ customerId.
        Customer customer = resolveCustomerForCreate(request.getCustomerId());
        log.debug("Customer đã xác định cho đơn hàng: {}", customer.getId());
        if (!customer.isActive()) {
            throw new AppException(ErrorCode.CUSTOMER_INACTIVE);
        }

        // BƯỚC 2: Khởi tạo Đơn hàng mới
        Order order = new Order();
        order.setCustomer(customer);
        order.setShippingAddress(request.getShippingAddress());
        order.setNote(request.getNote());
        order.setStatus(OrderStatus.PENDING); // Đơn hàng mới luôn ở trạng thái PENDING (Chờ xử lý)

        // Biến lưu trữ tổng tiền đơn hàng (Sẽ được cộng dồn sau khi tính toán từng món hàng)
        BigDecimal totalAmount = BigDecimal.ZERO;

        Set<Long> productIds = new HashSet<>();
        for (OrderDetailRequest item : request.getItems()) {
            if (!productIds.add(item.getProductId())) {
                throw new AppException(ErrorCode.DUPLICATE_ORDER_ITEM);
            }
        }

        // Khóa tất cả sản phẩm theo ID tăng dần trước khi xử lý. Việc mọi
        // transaction giữ cùng một thứ tự lock giúp giảm nguy cơ deadlock.
        Map<Long, Product> lockedProducts = lockProducts(productIds);

        // BƯỚC 3: Duyệt qua từng món hàng (Item) mà khách hàng đã chọn trong Giỏ hàng
        for (OrderDetailRequest itemReq : request.getItems()) {
            // 3.1: Lấy thông tin Sản phẩm thực tế từ Database để kiểm tra
            Product product = lockedProducts.get(itemReq.getProductId());

            // 3.2: Kiểm tra trạng thái kinh doanh. (Lỡ khách bỏ vào giỏ hàng từ hôm qua, hôm nay shop ngừng bán thì sao?)
            if (!product.isActive()) {
                throw new AppException(ErrorCode.PRODUCT_INACTIVE, "Sản phẩm " + product.getName() + " đã ngừng kinh doanh");
            }
            if (!product.getCategory().isActive()) {
                throw new AppException(ErrorCode.CATEGORY_INACTIVE);
            }

            // 3.3: Kiểm tra Số lượng tồn kho. (Lỡ món hàng đó vừa bị người khác mua hết cách đây 5 giây thì sao?)
            if (product.getStockQuantity() < itemReq.getQuantity()) {
                throw new AppException(ErrorCode.OUT_OF_STOCK, "Sản phẩm " + product.getName() + " chỉ còn " + product.getStockQuantity()
                        + " chiếc trong kho. Vui lòng giảm số lượng!");
            }

            // 3.4: Trừ kho trực tiếp và Lưu ngay xuống DB
            // Nhờ có @Transactional bao bọc ở ngoài hàm, ta có thể tự tin save() mà không sợ bị "lỗi nửa vời".
            product.setStockQuantity(product.getStockQuantity() - itemReq.getQuantity());
            productRepository.save(product);

            // 3.5: Tạo Chi tiết đơn hàng (Lịch sử chứng minh khách mua món gì, giá bao nhiêu)
            OrderDetail detail = new OrderDetail();
            detail.setProduct(product);
            detail.setQuantity(itemReq.getQuantity());
            
            // LƯU Ý SỐNG CÒN: Giá bán phải lấy trực tiếp từ `product.getPrice()` TẠI THỜI ĐIỂM NÀY và chốt cứng lại.
            // Tuyệt đối không để giá tham chiếu đến bảng Product. Vì tháng sau Laptop tăng giá, 
            // đơn hàng cũ của khách vẫn phải giữ giá cũ lúc họ mua.
            detail.setUnitPrice(product.getPrice()); 
            
            // Tính thành tiền của mặt hàng này = Giá bán * Số lượng
            BigDecimal itemTotal = product.getPrice().multiply(BigDecimal.valueOf(itemReq.getQuantity()));
            totalAmount = totalAmount.add(itemTotal); // Cộng dồn vào Tổng tiền đơn hàng

            // 3.6: Thêm Chi tiết này vào Đơn hàng. 
            // (Hàm addOrderDetail đã được cài đặt đặc biệt trong Entity Order để nó tự động thiết lập quan hệ 2 chiều)
            order.addOrderDetail(detail); 
        }

        // BƯỚC 4: Chốt hạ Tổng tiền và Lưu Đơn hàng
        order.setTotalAmount(totalAmount);
        
        // Điều kỳ diệu của Hibernate: Nhờ khai báo `cascade = CascadeType.ALL` ở Entity Order, 
        // khi ta save(order), Hibernate sẽ thông minh tự động save() luôn toàn bộ List<OrderDetail> nằm bên trong nó.
        order = orderRepository.save(order);
        
        log.info("Tạo đơn hàng thành công. Mã đơn: {}", order.getId());
        return orderMapper.toResponse(order);
    }

    /**
     * HÀM CẬP NHẬT TRẠNG THÁI ĐƠN HÀNG (Dành cho Admin/Nhân viên giao hàng)
     * Kèm theo logic hoàn trả hàng hóa.
     */
    @Transactional
    public OrderResponse updateStatus(Long id, OrderStatus newStatus) {
        Order order = orderRepository.findByIdForUpdate(id)
                .orElseThrow(() -> new AppException(ErrorCode.ORDER_NOT_FOUND));

        OrderStatus oldStatus = order.getStatus();
        if (!oldStatus.canTransitionTo(newStatus)) {
            throw new AppException(
                    ErrorCode.INVALID_ORDER_STATUS_TRANSITION,
                    "Không thể chuyển đơn hàng từ " + oldStatus + " sang " + newStatus
            );
        }
        if (oldStatus == newStatus) {
            return orderMapper.toResponse(order);
        }

        // Logic 1: HỦY ĐƠN HÀNG (Khách đổi ý hoặc shop hủy)
        // Khi hủy đơn, ta BẮT BUỘC phải "Hoàn trả" lại số lượng hàng đã bị trừ trước đó vào Kho.
        if (newStatus == OrderStatus.CANCELLED) {
            log.info("Phát hiện yêu cầu HỦY Đơn hàng id {}. Đang tiến hành quy trình hoàn trả hàng vào kho...", id);
            Map<Long, Product> lockedProducts = lockProducts(order.getOrderDetails().stream()
                    .map(detail -> detail.getProduct().getId())
                    .toList());
            for (OrderDetail detail : order.getOrderDetails()) {
                Product product = lockedProducts.get(detail.getProduct().getId());
                // Lấy số lượng trong kho hiện tại + số lượng khách đã mua để cộng dồn lại
                product.setStockQuantity(product.getStockQuantity() + detail.getQuantity());
                productRepository.save(product);
            }
        }
        
        // Logic 2: KHÔI PHỤC ĐƠN HÀNG (Chuyển từ Cancelled -> Pending)
        // Nếu một đơn đã bị hủy, nhưng Admin muốn khôi phục lại, ta phải kiểm tra xem kho còn đủ hàng không.
        else if (oldStatus == OrderStatus.CANCELLED && newStatus == OrderStatus.PENDING) {
            log.info("Yêu cầu KHÔI PHỤC Đơn hàng id {}. Đang kiểm tra lại khả năng đáp ứng của kho...", id);
            Map<Long, Product> lockedProducts = lockProducts(order.getOrderDetails().stream()
                    .map(detail -> detail.getProduct().getId())
                    .toList());
            for (OrderDetail detail : order.getOrderDetails()) {
                Product product = lockedProducts.get(detail.getProduct().getId());
                // Nếu trong lúc đơn bị hủy, hàng đã được bán hết cho người khác thì không thể khôi phục
                if (product.getStockQuantity() < detail.getQuantity()) {
                    throw new AppException(ErrorCode.CANNOT_RESTORE_ORDER, "Không thể khôi phục đơn hàng vì sản phẩm ["
                            + product.getName() + "] không còn đủ số lượng trong kho.");
                }
                // Trừ lại kho
                product.setStockQuantity(product.getStockQuantity() - detail.getQuantity());
                productRepository.save(product);
            }
        }

        // Cập nhật trạng thái mới
        order.setStatus(newStatus);
        order = orderRepository.save(order);
        
        log.info("Đã cập nhật trạng thái đơn hàng {} thành công. Trạng thái hiện tại: {}", id, newStatus);
        return orderMapper.toResponse(order);
    }

    /**
     * ADMIN/STAFF có ORDER_VIEW_ALL nên được thao tác mọi customer.
     * USER chỉ được thao tác customer đang liên kết với chính tài khoản của mình.
     */
    private void ensureCanAccess(Customer customer) {
        CustomUserDetails currentUser = getCurrentUser();
        if (hasAuthority(currentUser, "ORDER_VIEW_ALL")) {
            return;
        }

        if (customer.getUser() == null || !customer.getUser().getId().equals(currentUser.getId())) {
            throw new AppException(ErrorCode.ORDER_ACCESS_DENIED);
        }
    }

    private Customer resolveCustomerForCreate(Long requestedCustomerId) {
        CustomUserDetails currentUser = getCurrentUser();
        if (hasAuthority(currentUser, "ORDER_VIEW_ALL")) {
            if (requestedCustomerId == null) {
                throw new AppException(
                        ErrorCode.INVALID_REQUEST,
                        "ADMIN/STAFF phải truyền customerId khi tạo đơn hộ khách hàng"
                );
            }
            return findCustomer(requestedCustomerId);
        }

        Customer ownCustomer = customerRepository.findByUserId(currentUser.getId())
                .orElseThrow(() -> new AppException(
                        ErrorCode.CUSTOMER_NOT_FOUND,
                        "Tài khoản hiện tại chưa có hồ sơ khách hàng"
                ));
        if (requestedCustomerId != null && !requestedCustomerId.equals(ownCustomer.getId())) {
            throw new AppException(ErrorCode.ORDER_ACCESS_DENIED);
        }
        return ownCustomer;
    }

    private Customer findCustomer(Long customerId) {
        return customerRepository.findById(customerId)
                .orElseThrow(() -> new AppException(
                        ErrorCode.CUSTOMER_NOT_FOUND,
                        "Không tìm thấy khách hàng với id: " + customerId
                ));
    }

    private Map<Long, Product> lockProducts(Collection<Long> productIds) {
        List<Product> products = productRepository.findAllByIdForUpdate(productIds);
        Map<Long, Product> productsById = products.stream()
                .collect(Collectors.toMap(Product::getId, Function.identity()));

        for (Long productId : productIds) {
            if (!productsById.containsKey(productId)) {
                throw new AppException(
                        ErrorCode.PRODUCT_NOT_FOUND,
                        "Không tìm thấy sản phẩm với id: " + productId
                );
            }
        }
        return productsById;
    }

    private boolean hasAuthority(CustomUserDetails user, String authorityName) {
        return user.getAuthorities().stream()
                .anyMatch(authority -> authority.getAuthority().equals(authorityName));
    }

    private Sort.Direction parseSortDirection(String sortDir) {
        if (sortDir.equalsIgnoreCase("asc")) {
            return Sort.Direction.ASC;
        }
        if (sortDir.equalsIgnoreCase("desc")) {
            return Sort.Direction.DESC;
        }
        throw new AppException(ErrorCode.INVALID_REQUEST, "sortDir chỉ nhận asc hoặc desc");
    }

    private CustomUserDetails getCurrentUser() {
        Authentication authentication = SecurityContextHolder.getContext().getAuthentication();
        if (authentication == null || !(authentication.getPrincipal() instanceof CustomUserDetails userDetails)) {
            throw new AppException(ErrorCode.UNAUTHORIZED);
        }
        return userDetails;
    }
}
