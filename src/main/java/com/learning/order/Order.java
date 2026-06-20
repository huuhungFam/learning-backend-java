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
@Table(name = "orders") // Chữ "orders" phải thêm "s" vì "order" là từ khóa cấm của SQL.
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class Order extends BaseAuditEntity {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    // Đơn hàng này thuộc về 1 Khách hàng. Nhớ luôn dùng LAZY để tránh N+1 Query.
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "customer_id", nullable = false)
    private Customer customer;

    @Column(nullable = false)
    private BigDecimal totalAmount;

    @Enumerated(EnumType.STRING)
    @Column(nullable = false, length = 20)
    private OrderStatus status;

    @Column(name = "shipping_address", nullable = false, length = 500)
    private String shippingAddress;

    @Column(length = 500)
    private String note;

    /**
     * @OneToMany: Mối quan hệ 1 Đơn hàng có Nhiều Chi tiết mặt hàng (1-N).
     * mappedBy = "order": Báo cho Hibernate biết "Thằng làm chủ mối quan hệ này là thuộc tính 'order' nằm bên class OrderDetail".
     * 
     * cascade = CascadeType.ALL: ĐÂY LÀ PHÉP THUẬT QUAN TRỌNG!
     * Ý nghĩa: Nếu tôi gọi lệnh save(order), hãy tự động save() luôn tất cả những OrderDetail nằm trong cái List này.
     * Nhờ nó mà ở OrderService ta không cần gọi orderDetailRepository.save() từng cái một.
     * 
     * orphanRemoval = true: Nếu ta vứt 1 cái OrderDetail ra khỏi List này, Hibernate sẽ tự hiểu và DELETE dòng đó dưới Database.
     */
    @OneToMany(mappedBy = "order", cascade = CascadeType.ALL, orphanRemoval = true)
    private List<OrderDetail> orderDetails = new ArrayList<>();

    /**
     * Hàm tiện ích (Utility method) BẮT BUỘC PHẢI CÓ đối với quan hệ 1-N 2 chiều.
     * Khi muốn thêm 1 món hàng vào Đơn hàng, tuyệt đối KHÔNG dùng list.add(detail) chay.
     * Mà phải dùng hàm này để đồng thời làm 2 việc:
     * 1. Thêm món hàng vào Đơn
     * 2. Báo cho món hàng biết: "Ê, cha của mày là Đơn hàng này nè!" (detail.setOrder(this))
     */
    public void addOrderDetail(OrderDetail detail) {
        orderDetails.add(detail);
        detail.setOrder(this);
    }

    public void removeOrderDetail(OrderDetail detail) {
        orderDetails.remove(detail);
        detail.setOrder(null);
    }
}
