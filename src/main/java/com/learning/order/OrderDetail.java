package com.learning.order;

import com.learning.product.Product;
import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.math.BigDecimal;

/**
 * [TẦNG ENTITY - CHI TIẾT ĐƠN HÀNG]
 * Lưu trữ thông tin chi tiết: Đơn hàng này mua mặt hàng gì, số lượng mấy cái, giá gốc lúc mua là bao nhiêu.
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

    // Chi tiết này thuộc về 1 Đơn hàng tổng
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "order_id", nullable = false)
    private Order order;

    // Món hàng được mua
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "product_id", nullable = false)
    private Product product;

    @Column(nullable = false)
    private Integer quantity;

    // LƯU Ý SỐNG CÒN: Phải lưu trữ lại "Giá tại thời điểm mua". 
    // Tuyệt đối không query sang giá hiện tại của Product, vì giá Product có thể thay đổi trong tương lai.
    @Column(name = "unit_price", nullable = false)
    private BigDecimal unitPrice;
}
