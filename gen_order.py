import os

base_dir = r"c:\CODING\Hojc\learning_spring_code+doc\src\main\java\com\learning\order"

files = {
    # ======= ORDER =======
    "OrderStatus.java": """package com.learning.order;

/**
 * Trạng thái của một Đơn hàng.
 */
public enum OrderStatus {
    PENDING,    // Chờ xử lý (Vừa đặt xong, chưa thanh toán hoặc chưa xác nhận)
    PROCESSING, // Đang xử lý (Đã xác nhận, đang đóng gói)
    SHIPPED,    // Đã giao cho đơn vị vận chuyển
    DELIVERED,  // Giao hàng thành công
    CANCELLED   // Đã hủy (Do khách đổi ý hoặc kho hết hàng)
}
""",
    "Order.java": """package com.learning.order;

import com.learning.common.entity.BaseAuditEntity;
import com.learning.customer.Customer;
import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.List;

/**
 * Entity Đơn hàng (Thông tin tổng quát của 1 đơn hàng).
 */
@Entity
@Table(name = "orders")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class Order extends BaseAuditEntity {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    // Trạng thái đơn hàng, lưu dưới DB là chuỗi (String) thay vì số (0,1,2) để dễ đọc khi mở DB
    @Enumerated(EnumType.STRING)
    @Column(nullable = false, length = 50)
    private OrderStatus status = OrderStatus.PENDING;

    // Tổng tiền của toàn bộ đơn hàng
    @Column(name = "total_amount", nullable = false)
    private BigDecimal totalAmount = BigDecimal.ZERO;

    @Column(name = "shipping_address", nullable = false, length = 255)
    private String shippingAddress;

    // Ghi chú thêm (VD: Giao vào giờ hành chính)
    @Column(length = 500)
    private String note;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "customer_id", nullable = false)
    private Customer customer;

    /**
     * Mối quan hệ 1-N: Một Đơn hàng (Order) chứa nhiều Chi tiết Đơn hàng (OrderDetail).
     * cascade = CascadeType.ALL: Khi Lưu/Xóa Order, Spring sẽ tự động Lưu/Xóa các OrderDetail bên trong.
     * orphanRemoval = true: Nếu xóa 1 OrderDetail ra khỏi danh sách này, nó cũng bị xóa luôn dưới DB.
     */
    @OneToMany(mappedBy = "order", cascade = CascadeType.ALL, orphanRemoval = true)
    private List<OrderDetail> orderDetails = new ArrayList<>();

    // Hàm tiện ích để add thêm Detail vào Order một cách an toàn
    public void addOrderDetail(OrderDetail detail) {
        orderDetails.add(detail);
        detail.setOrder(this);
    }
}
""",
    "OrderDetail.java": """package com.learning.order;

import com.learning.product.Product;
import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.math.BigDecimal;

/**
 * Entity Chi tiết Đơn hàng.
 * Nằm trong bảng orders_details. Lưu thông tin "Trong đơn hàng đó có mua sản phẩm gì, số lượng bao nhiêu".
 */
@Entity
@Table(name = "order_details")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class OrderDetail {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    // Số lượng mua
    @Column(nullable = false)
    private Integer quantity;

    // Giá của sản phẩm TẠI THỜI ĐIỂM MUA. 
    // (Bắt buộc phải lưu lại giá này, vì sau này Product tăng giá thì Đơn hàng cũ vẫn phải giữ giá cũ).
    @Column(name = "unit_price", nullable = false)
    private BigDecimal unitPrice;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "order_id", nullable = false)
    private Order order;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "product_id", nullable = false)
    private Product product;
}
""",
    "OrderRequest.java": """package com.learning.order;

import jakarta.validation.Valid;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotEmpty;
import jakarta.validation.constraints.NotNull;
import lombok.Data;

import java.util.List;

@Data
public class OrderRequest {
    @NotNull(message = "ID khách hàng không được để trống")
    private Long customerId;

    @NotBlank(message = "Địa chỉ giao hàng không được để trống")
    private String shippingAddress;

    private String note;

    // Mảng chứa các mặt hàng cần mua
    @NotEmpty(message = "Danh sách sản phẩm không được rỗng")
    @Valid // Yêu cầu Validate luôn cả các item bên trong list
    private List<OrderDetailRequest> items;
}
""",
    "OrderDetailRequest.java": """package com.learning.order;

import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotNull;
import lombok.Data;

@Data
public class OrderDetailRequest {
    @NotNull(message = "ID sản phẩm không được để trống")
    private Long productId;

    @NotNull(message = "Số lượng không được để trống")
    @Min(value = 1, message = "Số lượng phải lớn hơn 0")
    private Integer quantity;
}
""",
    "OrderResponse.java": """package com.learning.order;

import lombok.Data;
import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.List;

@Data
public class OrderResponse {
    private Long id;
    private OrderStatus status;
    private BigDecimal totalAmount;
    private String shippingAddress;
    private String note;
    private Long customerId;
    private String customerName;
    private List<OrderDetailResponse> items;
    private LocalDateTime createdAt;
    private LocalDateTime updatedAt;
}
""",
    "OrderDetailResponse.java": """package com.learning.order;

import lombok.Data;
import java.math.BigDecimal;

@Data
public class OrderDetailResponse {
    private Long id;
    private Long productId;
    private String productName;
    private Integer quantity;
    private BigDecimal unitPrice;
    
    // Tính tổng tiền của dòng này = Giá x Số lượng
    public BigDecimal getSubTotal() {
        if (unitPrice != null && quantity != null) {
            return unitPrice.multiply(BigDecimal.valueOf(quantity));
        }
        return BigDecimal.ZERO;
    }
}
""",
    "OrderMapper.java": """package com.learning.order;

import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import org.mapstruct.ReportingPolicy;

@Mapper(componentModel = "spring", unmappedTargetPolicy = ReportingPolicy.IGNORE)
public interface OrderMapper {

    @Mapping(target = "customerId", source = "customer.id")
    @Mapping(target = "customerName", source = "customer.fullName")
    @Mapping(target = "items", source = "orderDetails")
    OrderResponse toResponse(Order entity);

    @Mapping(target = "productId", source = "product.id")
    @Mapping(target = "productName", source = "product.name")
    OrderDetailResponse toDetailResponse(OrderDetail entity);
}
""",
    "OrderRepository.java": """package com.learning.order;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;

public interface OrderRepository extends JpaRepository<Order, Long> {
    Page<Order> findByCustomerId(Long customerId, Pageable pageable);
}
""",
    "OrderService.java": """package com.learning.order;

import com.learning.common.dto.PageResponse;
import com.learning.customer.Customer;
import com.learning.customer.CustomerRepository;
import com.learning.exception.BusinessException;
import com.learning.exception.ResourceNotFoundException;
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
 * Quản lý toàn bộ logic Đặt hàng và Trừ tồn kho.
 */
@Service
@RequiredArgsConstructor
@Slf4j
public class OrderService {

    private final OrderRepository orderRepository;
    private final CustomerRepository customerRepository;
    private final ProductRepository productRepository;
    private final OrderMapper orderMapper;

    public PageResponse<OrderResponse> getAll(int page, int size, String sortDir, String sortField) {
        Sort sort = sortDir.equalsIgnoreCase(Sort.Direction.ASC.name()) ? Sort.by(sortField).ascending()
                : Sort.by(sortField).descending();
        Pageable pageable = PageRequest.of(page - 1, size, sort);
        Page<Order> orderPage = orderRepository.findAll(pageable);
        return PageResponse.of(orderPage.map(orderMapper::toResponse));
    }

    public OrderResponse getById(Long id) {
        Order order = orderRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Không tìm thấy đơn hàng với id: " + id));
        return orderMapper.toResponse(order);
    }

    public PageResponse<OrderResponse> getByCustomer(Long customerId, int page, int size) {
        Pageable pageable = PageRequest.of(page - 1, size, Sort.by("createdAt").descending());
        Page<Order> orderPage = orderRepository.findByCustomerId(customerId, pageable);
        return PageResponse.of(orderPage.map(orderMapper::toResponse));
    }

    /**
     * TẠO ĐƠN HÀNG (Cực kỳ quan trọng)
     * Bắt buộc phải có @Transactional. 
     * Vì trong hàm này, ta vừa Cập nhật số lượng sản phẩm (Trừ kho), vừa Lưu Order, vừa Lưu OrderDetail.
     * Nếu 1 bước bị lỗi (ví dụ Lỗi mạng DB), Spring sẽ quay ngược (Rollback) lại toàn bộ để kho không bị trừ oan.
     */
    @Transactional
    public OrderResponse create(OrderRequest request) {
        log.info("Bắt đầu tạo đơn hàng cho khách hàng id: {}", request.getCustomerId());

        Customer customer = customerRepository.findById(request.getCustomerId())
                .orElseThrow(() -> new ResourceNotFoundException("Không tìm thấy khách hàng với id: " + request.getCustomerId()));

        Order order = new Order();
        order.setCustomer(customer);
        order.setShippingAddress(request.getShippingAddress());
        order.setNote(request.getNote());
        order.setStatus(OrderStatus.PENDING);

        BigDecimal totalAmount = BigDecimal.ZERO;

        // Lặp qua từng món hàng khách muốn mua
        for (OrderDetailRequest itemReq : request.getItems()) {
            Product product = productRepository.findById(itemReq.getProductId())
                    .orElseThrow(() -> new ResourceNotFoundException("Không tìm thấy sản phẩm với id: " + itemReq.getProductId()));

            // 1. Kiểm tra sản phẩm còn bán không?
            if (!product.isActive()) {
                throw new BusinessException("Sản phẩm " + product.getName() + " đã ngừng kinh doanh");
            }

            // 2. Kiểm tra kho còn đủ hàng không?
            if (product.getStockQuantity() < itemReq.getQuantity()) {
                throw new BusinessException("Sản phẩm " + product.getName() + " chỉ còn " + product.getStockQuantity() + " sản phẩm trong kho");
            }

            // 3. Trừ tồn kho và lưu lại
            product.setStockQuantity(product.getStockQuantity() - itemReq.getQuantity());
            productRepository.save(product);

            // 4. Tạo chi tiết đơn hàng
            OrderDetail detail = new OrderDetail();
            detail.setProduct(product);
            detail.setQuantity(itemReq.getQuantity());
            // CHÚ Ý: Phải chốt giá ngay tại thời điểm mua
            detail.setUnitPrice(product.getPrice()); 
            
            // Tính tiền cho món này
            BigDecimal itemTotal = product.getPrice().multiply(BigDecimal.valueOf(itemReq.getQuantity()));
            totalAmount = totalAmount.add(itemTotal); // Cộng dồn vào tổng tiền đơn hàng

            order.addOrderDetail(detail); // addOrderDetail đã được viết trong class Order để tự động map 2 chiều
        }

        order.setTotalAmount(totalAmount);
        
        // Nhờ cascade = CascadeType.ALL, khi save(order) nó sẽ save luôn toàn bộ list orderDetails bên trong
        order = orderRepository.save(order);
        
        log.info("Tạo đơn hàng thành công với id: {}", order.getId());
        return orderMapper.toResponse(order);
    }

    /**
     * CẬP NHẬT TRẠNG THÁI ĐƠN HÀNG
     */
    @Transactional
    public OrderResponse updateStatus(Long id, OrderStatus newStatus) {
        Order order = orderRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Không tìm thấy đơn hàng với id: " + id));

        // Nếu Hủy đơn hàng -> Phải hoàn trả lại số lượng vào kho (Rollback Kho)
        if (newStatus == OrderStatus.CANCELLED && order.getStatus() != OrderStatus.CANCELLED) {
            log.info("Khách hủy đơn hàng id {}. Đang tiến hành hoàn trả hàng vào kho...", id);
            for (OrderDetail detail : order.getOrderDetails()) {
                Product product = detail.getProduct();
                // Cộng lại số lượng hàng đã đặt vào kho
                product.setStockQuantity(product.getStockQuantity() + detail.getQuantity());
                productRepository.save(product);
            }
        }
        // Nếu Đơn hàng từng bị hủy, nay lại muốn KHÔI PHỤC (Đổi từ Cancel -> Pending)
        else if (order.getStatus() == OrderStatus.CANCELLED && newStatus != OrderStatus.CANCELLED) {
            log.info("Khôi phục đơn hàng id {}. Đang kiểm tra lại kho...", id);
            for (OrderDetail detail : order.getOrderDetails()) {
                Product product = detail.getProduct();
                if (product.getStockQuantity() < detail.getQuantity()) {
                    throw new BusinessException("Không thể khôi phục đơn hàng vì sản phẩm " + product.getName() + " không đủ số lượng trong kho");
                }
                // Trừ lại kho
                product.setStockQuantity(product.getStockQuantity() - detail.getQuantity());
                productRepository.save(product);
            }
        }

        order.setStatus(newStatus);
        order = orderRepository.save(order);
        
        log.info("Cập nhật trạng thái đơn hàng {} thành {}", id, newStatus);
        return orderMapper.toResponse(order);
    }
}
""",
    "OrderController.java": """package com.learning.order;

import com.learning.common.dto.ApiResponse;
import com.learning.common.dto.PageResponse;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/v1/orders")
@RequiredArgsConstructor
public class OrderController {

    private final OrderService orderService;

    // Yêu cầu quyền STAFF hoặc ADMIN để lấy toàn bộ đơn hàng của cửa hàng
    @PreAuthorize("hasAnyRole('ADMIN', 'STAFF')")
    @GetMapping
    public ResponseEntity<ApiResponse<PageResponse<OrderResponse>>> getAll(
            @RequestParam(defaultValue = "1") int page,
            @RequestParam(defaultValue = "10") int size,
            @RequestParam(defaultValue = "createdAt") String sortField,
            @RequestParam(defaultValue = "desc") String sortDir
    ) {
        return ResponseEntity.ok(ApiResponse.<PageResponse<OrderResponse>>builder()
                .status(HttpStatus.OK.value())
                .message("Lấy danh sách đơn hàng thành công")
                .data(orderService.getAll(page, size, sortDir, sortField))
                .build());
    }

    @PreAuthorize("hasAnyRole('ADMIN', 'STAFF')")
    @GetMapping("/{id}")
    public ResponseEntity<ApiResponse<OrderResponse>> getById(@PathVariable Long id) {
        return ResponseEntity.ok(ApiResponse.<OrderResponse>builder()
                .status(HttpStatus.OK.value())
                .message("Lấy đơn hàng thành công")
                .data(orderService.getById(id))
                .build());
    }

    @PreAuthorize("hasAnyRole('ADMIN', 'STAFF')")
    @GetMapping("/customer/{customerId}")
    public ResponseEntity<ApiResponse<PageResponse<OrderResponse>>> getByCustomer(
            @PathVariable Long customerId,
            @RequestParam(defaultValue = "1") int page,
            @RequestParam(defaultValue = "10") int size
    ) {
        return ResponseEntity.ok(ApiResponse.<PageResponse<OrderResponse>>builder()
                .status(HttpStatus.OK.value())
                .message("Lấy danh sách đơn hàng của khách hàng thành công")
                .data(orderService.getByCustomer(customerId, page, size))
                .build());
    }

    // User bình thường cũng có thể tạo đơn hàng (nếu đang đăng nhập)
    @PostMapping
    public ResponseEntity<ApiResponse<OrderResponse>> create(@Valid @RequestBody OrderRequest request) {
        return ResponseEntity.status(HttpStatus.CREATED).body(ApiResponse.<OrderResponse>builder()
                .status(HttpStatus.CREATED.value())
                .message("Tạo đơn hàng thành công")
                .data(orderService.create(request))
                .build());
    }

    // API Cập nhật trạng thái (Dành cho nhân viên kho / vận chuyển)
    @PreAuthorize("hasAnyRole('ADMIN', 'STAFF')")
    @PatchMapping("/{id}/status")
    public ResponseEntity<ApiResponse<OrderResponse>> updateStatus(
            @PathVariable Long id,
            @RequestParam OrderStatus status
    ) {
        return ResponseEntity.ok(ApiResponse.<OrderResponse>builder()
                .status(HttpStatus.OK.value())
                .message("Cập nhật trạng thái đơn hàng thành công")
                .data(orderService.updateStatus(id, status))
                .build());
    }
}
"""
}

for rel_path, content in files.items():
    abs_path = os.path.join(base_dir, rel_path.replace("/", os.sep))
    os.makedirs(os.path.dirname(abs_path), exist_ok=True)
    with open(abs_path, "w", encoding="utf-8") as f:
        f.write(content)

print("Updated order classes with comments.")
