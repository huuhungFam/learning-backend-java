package com.learning.order;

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
