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

    @Column(nullable = false, precision = 15, scale = 2)
    private BigDecimal price;

    // Số lượng tồn kho. Rất quan trọng, phải lớn hơn 0 mới cho đặt hàng.
    @Column(name = "stock_quantity", nullable = false)
    private Integer stockQuantity;

    /**
     * @ManyToOne: Nhiều Sản phẩm có thể thuộc 1 Danh mục (N-1).
     * 
     * Lỗi người mới thường gặp: để mặc định EAGER mà chưa cân nhắc truy vấn thực tế.
     * - Nếu không có chữ LAZY, mặc định của @ManyToOne là EAGER.
     * - EAGER yêu cầu Hibernate tải Category cùng Product, kể cả luồng chưa cần Category.
     * - LAZY trì hoãn việc tải đến lúc code truy cập product.getCategory(). Tuy nhiên LAZY không tự chữa N+1:
     *   nếu map 100 Product rồi lần lượt đọc category.name, Hibernate vẫn có thể phát sinh nhiều query.
     * - Project dùng EntityGraph/batch fetching ở truy vấn danh sách để kiểm soát việc này.
     * 
     * @JoinColumn: Xác định cột 'category_id' trong bảng products sẽ làm Khóa ngoại (Foreign Key) nối với bảng categories.
     */
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "category_id", nullable = false)
    private Category category;

    @Column(nullable = false)
    private boolean active = true;
}
