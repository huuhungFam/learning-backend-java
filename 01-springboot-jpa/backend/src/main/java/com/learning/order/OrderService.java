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

/** Điều phối Customer, Product và Order trong cùng transaction nghiệp vụ. */
@Service
@RequiredArgsConstructor
@Slf4j // Sinh ra đối tượng 'log' để in các thông báo ra console (phục vụ cho việc debug sau này)
public class OrderService {

    // orders.total_amount là DECIMAL(15,2), không chứa được tổng tiền lớn hơn giới hạn này.
    private static final BigDecimal MAX_ORDER_TOTAL = new BigDecimal("9999999999999.99");

    private static final Set<String> ALLOWED_SORT_FIELDS =
            Set.of("id", "totalAmount", "status", "createdAt");

    private final OrderRepository orderRepository;
    private final CustomerRepository customerRepository;
    private final ProductRepository productRepository;
    private final OrderMapper orderMapper;

    @Transactional(readOnly = true)
    public PageResponse<OrderResponse> getAll(int page, int size, String sortDir, String sortField) {
        if (!ALLOWED_SORT_FIELDS.contains(sortField)) {
            throw new AppException(ErrorCode.INVALID_REQUEST, "Trường sắp xếp không hợp lệ: " + sortField);
        }
        Sort.Direction direction = parseSortDirection(sortDir);
        Sort sort = Sort.by(direction, sortField);
        
        Pageable pageable = PageRequest.of(page - 1, size, sort);
        
        Page<Order> orderPage = orderRepository.findAll(pageable);
        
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

    @Transactional
    public OrderResponse create(OrderRequest request) {
        log.info("Bắt đầu quy trình tạo đơn hàng");

        Customer customer = resolveCustomerForCreate(request.getCustomerId());
        log.debug("Customer đã xác định cho đơn hàng: {}", customer.getId());
        if (!customer.isActive()) {
            throw new AppException(ErrorCode.CUSTOMER_INACTIVE);
        }

        Order order = new Order();
        order.setCustomer(customer);
        order.setShippingAddress(request.getShippingAddress());
        order.setNote(request.getNote());
        order.setStatus(OrderStatus.PENDING); // Đơn hàng mới luôn ở trạng thái PENDING (Chờ xử lý)

        BigDecimal totalAmount = BigDecimal.ZERO;

        Set<Long> productIds = new HashSet<>();
        for (OrderDetailRequest item : request.getItems()) {
            if (!productIds.add(item.getProductId())) {
                throw new AppException(ErrorCode.DUPLICATE_ORDER_ITEM);
            }
        }

        // Query khóa theo ID tăng dần để các đơn lấy khóa cùng thứ tự, giảm deadlock.
        Map<Long, Product> lockedProducts = lockProducts(productIds);

        for (OrderDetailRequest itemReq : request.getItems()) {
            Product product = lockedProducts.get(itemReq.getProductId());

            if (!product.isActive()) {
                throw new AppException(ErrorCode.PRODUCT_INACTIVE, "Sản phẩm " + product.getName() + " đã ngừng kinh doanh");
            }
            if (!product.getCategory().isActive()) {
                throw new AppException(ErrorCode.CATEGORY_INACTIVE);
            }

            if (product.getStockQuantity() < itemReq.getQuantity()) {
                throw new AppException(ErrorCode.OUT_OF_STOCK, "Sản phẩm " + product.getName() + " chỉ còn " + product.getStockQuantity()
                        + " chiếc trong kho. Vui lòng giảm số lượng!");
            }

            OrderDetail detail = new OrderDetail();
            detail.setProduct(product);
            detail.setQuantity(itemReq.getQuantity());
            
            // Snapshot giá lúc mua, không phụ thuộc Product.price trong tương lai.
            detail.setUnitPrice(product.getPrice());
            
            BigDecimal itemTotal = product.getPrice().multiply(BigDecimal.valueOf(itemReq.getQuantity()));
            totalAmount = totalAmount.add(itemTotal); // Cộng dồn vào Tổng tiền đơn hàng
            if (totalAmount.compareTo(MAX_ORDER_TOTAL) > 0) {
                throw new AppException(ErrorCode.ORDER_TOTAL_EXCEEDED);
            }

            order.addOrderDetail(detail); 
        }

        // Chỉ trừ kho sau khi mọi dòng và tổng tiền đều hợp lệ. Transaction vẫn bảo vệ
        // rollback nếu một lệnh ghi DB phía sau thất bại; mock test không chứng minh rollback.
        for (OrderDetail detail : order.getOrderDetails()) {
            Product product = detail.getProduct();
            product.setStockQuantity(product.getStockQuantity() - detail.getQuantity());
            productRepository.save(product);
        }
        order.setTotalAmount(totalAmount);
        
        order = orderRepository.save(order);
        
        log.info("Tạo đơn hàng thành công. Mã đơn: {}", order.getId());
        return orderMapper.toResponse(order);
    }

    @Transactional
    public OrderResponse updateStatus(Long id, OrderStatus newStatus) {
        // Khóa Order trước khi đổi trạng thái để hai request không hoàn kho hai lần.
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

        if (newStatus == OrderStatus.CANCELLED) {
            log.info("Phát hiện yêu cầu HỦY Đơn hàng id {}. Đang tiến hành quy trình hoàn trả hàng vào kho...", id);
            Map<Long, Product> lockedProducts = lockProducts(order.getOrderDetails().stream()
                    .map(detail -> detail.getProduct().getId())
                    .toList());
            // Ép sang long trước phép cộng để phát hiện tràn Integer trước khi sửa kho.
            for (OrderDetail detail : order.getOrderDetails()) {
                Product product = lockedProducts.get(detail.getProduct().getId());
                if ((long) product.getStockQuantity() + detail.getQuantity() > Integer.MAX_VALUE) {
                    throw new AppException(ErrorCode.STOCK_CAPACITY_EXCEEDED);
                }
            }
            for (OrderDetail detail : order.getOrderDetails()) {
                Product product = lockedProducts.get(detail.getProduct().getId());
                product.setStockQuantity(product.getStockQuantity() + detail.getQuantity());
                productRepository.save(product);
            }
        }
        
        else if (oldStatus == OrderStatus.CANCELLED && newStatus == OrderStatus.PENDING) {
            log.info("Yêu cầu KHÔI PHỤC Đơn hàng id {}. Đang kiểm tra lại khả năng đáp ứng của kho...", id);
            Map<Long, Product> lockedProducts = lockProducts(order.getOrderDetails().stream()
                    .map(detail -> detail.getProduct().getId())
                    .toList());
            for (OrderDetail detail : order.getOrderDetails()) {
                Product product = lockedProducts.get(detail.getProduct().getId());
                if (product.getStockQuantity() < detail.getQuantity()) {
                    throw new AppException(ErrorCode.CANNOT_RESTORE_ORDER, "Không thể khôi phục đơn hàng vì sản phẩm ["
                            + product.getName() + "] không còn đủ số lượng trong kho.");
                }
                product.setStockQuantity(product.getStockQuantity() - detail.getQuantity());
                productRepository.save(product);
            }
        }

        order.setStatus(newStatus);
        order = orderRepository.save(order);
        
        log.info("Đã cập nhật trạng thái đơn hàng {} thành công. Trạng thái hiện tại: {}", id, newStatus);
        return orderMapper.toResponse(order);
    }

    // ORDER_VIEW_ALL bỏ kiểm tra ownership của Order; quyền gọi endpoint vẫn do Controller kiểm tra.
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
