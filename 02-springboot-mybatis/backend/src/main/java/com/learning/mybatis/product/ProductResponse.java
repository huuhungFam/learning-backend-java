// Package gom các class cùng nghiệp vụ; đường dẫn thư mục phản chiếu tên package.
package com.learning.mybatis.product;

// BigDecimal: Tính tiền chính xác bằng số thập phân.
import java.math.BigDecimal;

/** Mapping được service gọi bằng constructor, không cần MapStruct. */
public class ProductResponse { // DTO chỉ xuất dữ liệu cho API, không mang SQL hay nghiệp vụ.
    private final Long id; // ID sản phẩm.
    private final Long categoryId; // ID danh mục.
    private final String categoryName; // Tên danh mục đọc bằng JOIN.
    private final String name; // Tên sản phẩm.
    private final String description; // Mô tả tùy chọn.
    private final BigDecimal price; // Giá hiện tại.
    private final Integer stockQuantity; // Tồn kho có thể bán.
    // Constructor nhận đầy đủ dữ liệu; final ngăn thay field sau khi tạo response.
    public ProductResponse(Long id, Long categoryId, String categoryName, String name, String description, BigDecimal price, Integer stockQuantity) { // Nhận dữ liệu để tạo DTO trả client; đây không phải constructor inject bean.
        this.id = id; // Chốt giá trị id vào response.
        this.categoryId = categoryId; // Chốt giá trị categoryId vào response.
        this.categoryName = categoryName; // Chốt giá trị categoryName vào response.
        this.name = name; // Chốt giá trị name vào response.
        this.description = description; // Chốt giá trị description vào response.
        this.price = price; // Chốt giá trị price vào response.
        this.stockQuantity = stockQuantity; // Chốt giá trị stockQuantity vào response.
    } // Kết thúc constructor.
    public Long getId() { return id; } // ID sản phẩm.
    public Long getCategoryId() { return categoryId; } // ID danh mục.
    public String getCategoryName() { return categoryName; } // Tên danh mục đọc bằng JOIN.
    public String getName() { return name; } // Tên sản phẩm.
    public String getDescription() { return description; } // Mô tả tùy chọn.
    public BigDecimal getPrice() { return price; } // Giá hiện tại.
    public Integer getStockQuantity() { return stockQuantity; } // Tồn kho có thể bán.
} // Kết thúc ProductResponse.

