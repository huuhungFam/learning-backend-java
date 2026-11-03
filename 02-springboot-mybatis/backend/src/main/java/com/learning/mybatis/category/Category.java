// Package gom các class cùng nghiệp vụ; đường dẫn thư mục phản chiếu tên package.
package com.learning.mybatis.category;



/** Object nhận dữ liệu từ SQL. Không có JPA entity hay dirty checking: đổi field trong Java chỉ được lưu khi gọi INSERT/UPDATE tương ứng. */
// public cho phép module khác dùng model; mỗi object biểu diễn một bản ghi hoặc một request.
public class Category { // Khai báo class Category; các field giữ dữ liệu/dependency, các method định nghĩa hành vi.
    // ID do database sinh.
    private Long id; // private bảo vệ field; bên ngoài truy cập qua getter/setter.
    // Tên danh mục duy nhất.
    private String name; // private bảo vệ field; bên ngoài truy cập qua getter/setter.
    // Mô tả có thể null.
    private String description; // private bảo vệ field; bên ngoài truy cập qua getter/setter.
    // false là soft delete, dữ liệu vẫn tồn tại.
    private boolean active; // private bảo vệ field; bên ngoài truy cập qua getter/setter.
    // Constructor rỗng để Jackson/MyBatis tạo object trước rồi gán từng property.
    public Category() { } // Constructor rỗng: tạo object trước, sau đó gán từng field bằng setter.
    // Đọc id: ID do database sinh.
    public Long getId() { return id; } // Trả field id; không nhận tham số và không query DB.
    // Gán id vào object Java; riêng thao tác này chưa ghi gì xuống database.
    public void setId(Long id) { this.id = id; } // Gán field id; setter không tự validate hay ghi DB.
    // Đọc name: Tên danh mục duy nhất.
    public String getName() { return name; } // Trả field name; không nhận tham số và không query DB.
    // Gán name vào object Java; riêng thao tác này chưa ghi gì xuống database.
    public void setName(String name) { this.name = name; } // Gán field name; setter không tự validate hay ghi DB.
    // Đọc description: Mô tả có thể null.
    public String getDescription() { return description; } // Trả field description; không nhận tham số và không query DB.
    // Gán description vào object Java; riêng thao tác này chưa ghi gì xuống database.
    public void setDescription(String description) { this.description = description; } // Gán field description; setter không tự validate hay ghi DB.
    // Đọc active: false là soft delete, dữ liệu vẫn tồn tại.
    public boolean isActive() { return active; } // Trả field active; không nhận tham số và không query DB.
    // Gán active vào object Java; riêng thao tác này chưa ghi gì xuống database.
    public void setActive(boolean active) { this.active = active; } // Gán field active; setter không tự validate hay ghi DB.
} // Kết thúc model Category.

