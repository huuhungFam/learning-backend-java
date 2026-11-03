package com.learning.product;

import lombok.Data;
import java.math.BigDecimal;
import java.time.LocalDateTime;

@Data
public class ProductResponse {
    private Long id;
    private String name;
    private String description;
    private BigDecimal price;
    private Integer stockQuantity;
    private Long categoryId;
    private String categoryName; // Lấy luôn tên danh mục ra cho Frontend đỡ phải gọi API 2 lần
    private boolean active;
    private LocalDateTime createdAt;
    private LocalDateTime updatedAt;
}
