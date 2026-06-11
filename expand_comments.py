import os

base_dir = r"c:\CODING\Hojc\learning_spring_code+doc\src\main\java\com\learning\order"

files = {
    "OrderService.java": """package com.learning.order;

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
import org.springframework.transaction.annotation.Transactional;

import java.math.BigDecimal;

/**
 * Service phức tạp nhất hệ thống.
 * Chịu trách nhiệm quản lý toàn bộ quy trình vòng đời của Đơn hàng (Từ lúc đặt, thanh toán, đến lúc giao).
 * Đây là nơi thể hiện rõ nhất cách các Module giao tiếp với nhau (Order phải nói chuyện với Product và Customer).
 */
@Service
@RequiredArgsConstructor
@Slf4j // Sinh ra đối tượng 'log' để in các thông báo ra console (phục vụ cho việc debug sau này)
public class OrderService {

    // Inject các Repository cần thiết. Lưu ý: Mặc dù ta có ProductService và CustomerService, 
    // nhưng trong các hàm Transactional (như tạo đơn hàng), ta thường gọi thẳng Repository của chúng 
    // để tránh các vòng lặp phụ thuộc (Circular Dependency) hoặc lỗi mở rộng Transaction.
    private final OrderRepository orderRepository;
    private final CustomerRepository customerRepository;
    private final ProductRepository productRepository;
    private final OrderMapper orderMapper;

    /**
     * Lấy danh sách đơn hàng có phân trang.
     * Phân trang (Pagination) là BẮT BUỘC trong hệ thống lớn để tránh treo Server/Database khi có hàng triệu đơn hàng.
     */
    public PageResponse<OrderResponse> getAll(int page, int size, String sortDir, String sortField) {
        // 1. Tạo đối tượng Sort (Sắp xếp tăng hay giảm theo trường nào đó)
        Sort sort = sortDir.equalsIgnoreCase(Sort.Direction.ASC.name()) ? Sort.by(sortField).ascending()
                : Sort.by(sortField).descending();
        
        // 2. Tạo đối tượng Pageable (Chú ý: Spring Data JPA tính page bắt đầu từ 0, trong khi Frontend thường truyền 1)
        Pageable pageable = PageRequest.of(page - 1, size, sort);
        
        // 3. Truy vấn Database lấy ra 1 'Trang' dữ liệu
        Page<Order> orderPage = orderRepository.findAll(pageable);
        
        // 4. Map Entity sang DTO và bọc lại bằng PageResponse để trả về đủ thông tin phân trang cho FE
        return PageResponse.of(orderPage.map(orderMapper::toResponse));
    }

    public OrderResponse getById(Long id) {
        Order order = orderRepository.findById(id)
                .orElseThrow(() -> new AppException(ErrorCode.ORDER_NOT_FOUND));
        return orderMapper.toResponse(order);
    }

    public PageResponse<OrderResponse> getByCustomer(Long customerId, int page, int size) {
        Pageable pageable = PageRequest.of(page - 1, size, Sort.by("createdAt").descending());
        Page<Order> orderPage = orderRepository.findByCustomerId(customerId, pageable);
        return PageResponse.of(orderPage.map(orderMapper::toResponse));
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
        log.info("Bắt đầu quy trình tạo đơn hàng cho khách hàng có ID: {}", request.getCustomerId());

        // BƯỚC 1: Xác thực khách hàng
        // Nếu không tìm thấy, hệ thống sẽ ném lỗi và kết thúc ngay lập tức.
        Customer customer = customerRepository.findById(request.getCustomerId())
                .orElseThrow(() -> new AppException(ErrorCode.CUSTOMER_NOT_FOUND, "Không tìm thấy khách hàng với id: " + request.getCustomerId()));

        // BƯỚC 2: Khởi tạo Đơn hàng mới
        Order order = new Order();
        order.setCustomer(customer);
        order.setShippingAddress(request.getShippingAddress());
        order.setNote(request.getNote());
        order.setStatus(OrderStatus.PENDING); // Đơn hàng mới luôn ở trạng thái PENDING (Chờ xử lý)

        // Biến lưu trữ tổng tiền đơn hàng (Sẽ được cộng dồn sau khi tính toán từng món hàng)
        BigDecimal totalAmount = BigDecimal.ZERO;

        // BƯỚC 3: Duyệt qua từng món hàng (Item) mà khách hàng đã chọn trong Giỏ hàng
        for (OrderDetailRequest itemReq : request.getItems()) {
            // 3.1: Lấy thông tin Sản phẩm thực tế từ Database để kiểm tra
            Product product = productRepository.findById(itemReq.getProductId())
                    .orElseThrow(() -> new AppException(ErrorCode.PRODUCT_NOT_FOUND, "Không tìm thấy sản phẩm với id: " + itemReq.getProductId()));

            // 3.2: Kiểm tra trạng thái kinh doanh. (Lỡ khách bỏ vào giỏ hàng từ hôm qua, hôm nay shop ngừng bán thì sao?)
            if (!product.isActive()) {
                throw new AppException(ErrorCode.PRODUCT_INACTIVE, "Sản phẩm " + product.getName() + " đã ngừng kinh doanh");
            }

            // 3.3: Kiểm tra Số lượng tồn kho. (Lỡ món hàng đó vừa bị người khác mua hết cách đây 5 giây thì sao?)
            if (product.getStockQuantity() < itemReq.getQuantity()) {
                throw new AppException(ErrorCode.OUT_OF_STOCK, "Sản phẩm " + product.getName() + " chỉ còn " + product.getStockQuantity() + " chiếc trong kho. Vui lòng giảm số lượng!");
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
        
        log.info("Quy trình tạo đơn hàng thành công rực rỡ! Mã đơn: {}", order.getId());
        return orderMapper.toResponse(order);
    }

    /**
     * HÀM CẬP NHẬT TRẠNG THÁI ĐƠN HÀNG (Dành cho Admin/Nhân viên giao hàng)
     * Kèm theo logic hoàn trả hàng hóa.
     */
    @Transactional
    public OrderResponse updateStatus(Long id, OrderStatus newStatus) {
        Order order = orderRepository.findById(id)
                .orElseThrow(() -> new AppException(ErrorCode.ORDER_NOT_FOUND));

        // Logic 1: HỦY ĐƠN HÀNG (Khách đổi ý hoặc shop hủy)
        // Khi hủy đơn, ta BẮT BUỘC phải "Hoàn trả" lại số lượng hàng đã bị trừ trước đó vào Kho.
        if (newStatus == OrderStatus.CANCELLED && order.getStatus() != OrderStatus.CANCELLED) {
            log.info("Phát hiện yêu cầu HỦY Đơn hàng id {}. Đang tiến hành quy trình hoàn trả hàng vào kho...", id);
            for (OrderDetail detail : order.getOrderDetails()) {
                Product product = detail.getProduct();
                // Lấy số lượng trong kho hiện tại + số lượng khách đã mua để cộng dồn lại
                product.setStockQuantity(product.getStockQuantity() + detail.getQuantity());
                productRepository.save(product);
            }
        }
        
        // Logic 2: KHÔI PHỤC ĐƠN HÀNG (Chuyển từ Cancelled -> Pending)
        // Nếu một đơn đã bị hủy, nhưng Admin muốn khôi phục lại, ta phải kiểm tra xem kho còn đủ hàng không.
        else if (order.getStatus() == OrderStatus.CANCELLED && newStatus != OrderStatus.CANCELLED) {
            log.info("Yêu cầu KHÔI PHỤC Đơn hàng id {}. Đang kiểm tra lại khả năng đáp ứng của kho...", id);
            for (OrderDetail detail : order.getOrderDetails()) {
                Product product = detail.getProduct();
                // Nếu trong lúc đơn bị hủy, hàng đã được bán hết cho người khác thì không thể khôi phục
                if (product.getStockQuantity() < detail.getQuantity()) {
                    throw new AppException(ErrorCode.CANNOT_RESTORE_ORDER, "Không thể khôi phục đơn hàng vì sản phẩm [" + product.getName() + "] không còn đủ số lượng trong kho.");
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
}
"""
}

# The files logic above keeps only OrderService, but to not overwrite everything else, I'll update only OrderService.
for rel_path, content in files.items():
    abs_path = os.path.join(base_dir, rel_path.replace("/", os.sep))
    os.makedirs(os.path.dirname(abs_path), exist_ok=True)
    with open(abs_path, "w", encoding="utf-8") as f:
        f.write(content)

print("Updated OrderService.java with extremely long contextual comments.")
