// Package gom các class cùng nghiệp vụ; đường dẫn thư mục phản chiếu tên package.
package com.learning.mybatis.category;



/** DTO output được tạo bằng constructor, không dùng MapStruct. */
public class CategoryResponse { // DTO chỉ xuất dữ liệu cho API, không mang SQL hay nghiệp vụ.
    private final Long id; // ID danh mục công khai.
    private final String name; // Tên hiển thị.
    private final String description; // Mô tả tùy chọn.
    // Constructor nhận đầy đủ dữ liệu; final ngăn thay field sau khi tạo response.
    public CategoryResponse(Long id, String name, String description) { // Nhận dữ liệu để tạo DTO trả client; đây không phải constructor inject bean.
        this.id = id; // Chốt giá trị id vào response.
        this.name = name; // Chốt giá trị name vào response.
        this.description = description; // Chốt giá trị description vào response.
    } // Kết thúc constructor.
    public Long getId() { return id; } // ID danh mục công khai.
    public String getName() { return name; } // Tên hiển thị.
    public String getDescription() { return description; } // Mô tả tùy chọn.
} // Kết thúc CategoryResponse.

