package com.learning.order;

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
