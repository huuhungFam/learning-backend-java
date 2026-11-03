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
 * [TẦNG ENTITY - ĐƠN HÀNG]
 * Bảng quan trọng nhất, lưu thông tin hóa đơn tổng.
 */
@Entity
@Table(name = "orders") // Tên số nhiều tránh phải quote từ khóa SQL ORDER.
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class Order extends BaseAuditEntity {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    // LAZY trì hoãn tải Customer. Truy vấn cần tên khách phải dùng fetch plan phù hợp,
    // ví dụ EntityGraph; LAZY một mình không giải quyết N+1.
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "customer_id", nullable = false)
    private Customer customer;

    @Column(nullable = false, precision = 15, scale = 2)
    private BigDecimal totalAmount;

    // Project chọn STRING để lưu tên trạng thái, tránh phụ thuộc thứ tự enum như ORDINAL.
    // Đây là lựa chọn thiết kế; đổi tên hằng số vẫn cần migration dữ liệu tương ứng.
    @Enumerated(EnumType.STRING)
    @Column(nullable = false, length = 20)
    private OrderStatus status;

    @Column(name = "shipping_address", nullable = false, length = 500)
    private String shippingAddress;

    @Column(length = 500)
    private String note;

    // OrderDetail.order là owning side chứa foreign key; mappedBy chỉ tên field Java đó.
    // ALL truyền các thao tác persistence sang chi tiết; orphanRemoval xóa chi tiết
    // khi bị bỏ khỏi collection của Order đang managed. Không phải cơ chế soft delete.
    @OneToMany(mappedBy = "order", cascade = CascadeType.ALL, orphanRemoval = true)
    private List<OrderDetail> orderDetails = new ArrayList<>();

    // Helper giữ hai phía quan hệ nhất quán: list ở cha và foreign key từ con.
    public void addOrderDetail(OrderDetail detail) {
        orderDetails.add(detail);
        detail.setOrder(this);
    }

    public void removeOrderDetail(OrderDetail detail) {
        orderDetails.remove(detail);
        detail.setOrder(null);
    }
}
