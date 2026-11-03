// Package gom các class cùng nghiệp vụ; đường dẫn thư mục phản chiếu tên package.
package com.learning.mybatis.category;



/** DTO input được Jackson tạo từ JSON và @Valid kiểm tra trước khi tới service. */
// public cho phép module khác dùng model; mỗi object biểu diễn một bản ghi hoặc một request.
public class CategoryRequest { // Khai báo class CategoryRequest; các field giữ dữ liệu/dependency, các method định nghĩa hành vi.
    // Tên bắt buộc, tối đa 100 ký tự.
    @jakarta.validation.constraints.NotBlank(message = "Tên danh mục không được trống") // Không null và có ký tự không phải khoảng trắng.
    @jakarta.validation.constraints.Size(max = 100) // Giới hạn độ dài chuỗi/số phần tử; không tự từ chối null.
    private String name; // private bảo vệ field; bên ngoài truy cập qua getter/setter.
    // Mô tả tùy chọn tối đa 500 ký tự.
    @jakarta.validation.constraints.Size(max = 500) // Giới hạn độ dài chuỗi/số phần tử; không tự từ chối null.
    private String description; // private bảo vệ field; bên ngoài truy cập qua getter/setter.
    // Constructor rỗng để Jackson/MyBatis tạo object trước rồi gán từng property.
    public CategoryRequest() { } // Constructor rỗng: tạo object trước, sau đó gán từng field bằng setter.
    // Đọc name: Tên bắt buộc, tối đa 100 ký tự.
    public String getName() { return name; } // Trả field name; không nhận tham số và không query DB.
    // Gán name vào object Java; riêng thao tác này chưa ghi gì xuống database.
    public void setName(String name) { this.name = name; } // Gán field name; setter không tự validate hay ghi DB.
    // Đọc description: Mô tả tùy chọn tối đa 500 ký tự.
    public String getDescription() { return description; } // Trả field description; không nhận tham số và không query DB.
    // Gán description vào object Java; riêng thao tác này chưa ghi gì xuống database.
    public void setDescription(String description) { this.description = description; } // Gán field description; setter không tự validate hay ghi DB.
} // Kết thúc model CategoryRequest.

