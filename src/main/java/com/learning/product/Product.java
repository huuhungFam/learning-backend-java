package com.learning.product;

import com.learning.category.Category;
import com.learning.common.entity.BaseAuditEntity;
import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.math.BigDecimal;

/**
 * [TẦNG ENTITY - SẢN PHẨM]
 */
@Entity
@Table(name = "products")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class Product extends BaseAuditEntity {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false, length = 200)
    private String name;

    @Column(length = 1000)
    private String description;

    @Column(nullable = false)
    private BigDecimal price;

    // Số lượng tồn kho. Rất quan trọng, phải lớn hơn 0 mới cho đặt hàng.
    @Column(name = "stock_quantity", nullable = false)
    private Integer stockQuantity;

    /**
     * @ManyToOne: Nhiều Sản phẩm có thể thuộc 1 Danh mục (N-1).
     * 
     * LỖI KINH ĐIỂN CỦA NEWBIE: Quên thêm etch = FetchType.LAZY
     * - Nếu không có chữ LAZY, mặc định của @ManyToOne là EAGER.
     * - EAGER nghĩa là: Mỗi khi bạn chọc vào DB để lấy 1 Sản phẩm, Hibernate sẽ "tài lanh" đi lấy 
     *   luôn cả cục Danh mục của nó lên (dù bạn không hề xài tới). Gây chậm hệ thống trầm trọng (Lỗi N+1 query).
     * - LAZY nghĩa là: "Bao giờ tao gọi product.getCategory().getName() thì mày mới được phép chọc xuống DB lấy Category lên".
     * 
     * @JoinColumn: Xác định cột 'category_id' trong bảng products sẽ làm Khóa ngoại (Foreign Key) nối với bảng categories.
     */
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "category_id", nullable = false)
    private Category category;

    @Column(nullable = false)
    private boolean active = true;
}
