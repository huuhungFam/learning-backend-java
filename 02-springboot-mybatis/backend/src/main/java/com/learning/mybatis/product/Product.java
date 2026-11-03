// Package gom các class cùng nghiệp vụ; đường dẫn thư mục phản chiếu tên package.
package com.learning.mybatis.product;

// BigDecimal: Tính tiền chính xác bằng số thập phân.
import java.math.BigDecimal;

/** Model thuần Java cho Product. MyBatis đọc/ghi bằng SQL tường minh, không có JPA dirty checking. */
// public cho phép module khác dùng model; mỗi object biểu diễn một bản ghi hoặc một request.
public class Product { // Khai báo class Product; các field giữ dữ liệu/dependency, các method định nghĩa hành vi.
    // ID do database sinh; không nhận ID từ body tạo mới.
    private Long id; // private bảo vệ field; bên ngoài truy cập qua getter/setter.
    // ID danh mục dùng làm khóa ngoại tới categories.
    private Long categoryId; // private bảo vệ field; bên ngoài truy cập qua getter/setter.
    // Tên danh mục do câu JOIN đọc ra, không phải một cột của products.
    private String categoryName; // private bảo vệ field; bên ngoài truy cập qua getter/setter.
    // Tên sản phẩm hiển thị trong catalog.
    private String name; // private bảo vệ field; bên ngoài truy cập qua getter/setter.
    // Mô tả sản phẩm, có thể null.
    private String description; // private bảo vệ field; bên ngoài truy cập qua getter/setter.
    // Giá hiện tại; BigDecimal tránh sai số tiền của double.
    private BigDecimal price; // private bảo vệ field; bên ngoài truy cập qua getter/setter.
    // Số lượng có thể bán, không được âm.
    private Integer stockQuantity; // private bảo vệ field; bên ngoài truy cập qua getter/setter.
    // true là đang kinh doanh; false là soft delete.
    private boolean active; // private bảo vệ field; bên ngoài truy cập qua getter/setter.
    // Constructor rỗng để Jackson/MyBatis tạo object trước rồi gán từng property.
    public Product() { } // Constructor rỗng: tạo object trước, sau đó gán từng field bằng setter.
    // Đọc id: ID do database sinh; không nhận ID từ body tạo mới.
    public Long getId() { return id; } // Trả field id; không nhận tham số và không query DB.
    // Gán id vào object Java; riêng thao tác này chưa ghi gì xuống database.
    public void setId(Long id) { this.id = id; } // Gán field id; setter không tự validate hay ghi DB.
    // Đọc categoryId: ID danh mục dùng làm khóa ngoại tới categories.
    public Long getCategoryId() { return categoryId; } // Trả field categoryId; không nhận tham số và không query DB.
    // Gán categoryId vào object Java; riêng thao tác này chưa ghi gì xuống database.
    public void setCategoryId(Long categoryId) { this.categoryId = categoryId; } // Gán field categoryId; setter không tự validate hay ghi DB.
    // Đọc categoryName: Tên danh mục do câu JOIN đọc ra, không phải một cột của products.
    public String getCategoryName() { return categoryName; } // Trả field categoryName; không nhận tham số và không query DB.
    // Gán categoryName vào object Java; riêng thao tác này chưa ghi gì xuống database.
    public void setCategoryName(String categoryName) { this.categoryName = categoryName; } // Gán field categoryName; setter không tự validate hay ghi DB.
    // Đọc name: Tên sản phẩm hiển thị trong catalog.
    public String getName() { return name; } // Trả field name; không nhận tham số và không query DB.
    // Gán name vào object Java; riêng thao tác này chưa ghi gì xuống database.
    public void setName(String name) { this.name = name; } // Gán field name; setter không tự validate hay ghi DB.
    // Đọc description: Mô tả sản phẩm, có thể null.
    public String getDescription() { return description; } // Trả field description; không nhận tham số và không query DB.
    // Gán description vào object Java; riêng thao tác này chưa ghi gì xuống database.
    public void setDescription(String description) { this.description = description; } // Gán field description; setter không tự validate hay ghi DB.
    // Đọc price: Giá hiện tại; BigDecimal tránh sai số tiền của double.
    public BigDecimal getPrice() { return price; } // Trả field price; không nhận tham số và không query DB.
    // Gán price vào object Java; riêng thao tác này chưa ghi gì xuống database.
    public void setPrice(BigDecimal price) { this.price = price; } // Gán field price; setter không tự validate hay ghi DB.
    // Đọc stockQuantity: Số lượng có thể bán, không được âm.
    public Integer getStockQuantity() { return stockQuantity; } // Trả field stockQuantity; không nhận tham số và không query DB.
    // Gán stockQuantity vào object Java; riêng thao tác này chưa ghi gì xuống database.
    public void setStockQuantity(Integer stockQuantity) { this.stockQuantity = stockQuantity; } // Gán field stockQuantity; setter không tự validate hay ghi DB.
    // Đọc active: true là đang kinh doanh; false là soft delete.
    public boolean isActive() { return active; } // Trả field active; không nhận tham số và không query DB.
    // Gán active vào object Java; riêng thao tác này chưa ghi gì xuống database.
    public void setActive(boolean active) { this.active = active; } // Gán field active; setter không tự validate hay ghi DB.
} // Kết thúc model Product.

