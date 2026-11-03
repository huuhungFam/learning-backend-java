// Package gom các class cùng nghiệp vụ; đường dẫn thư mục phản chiếu tên package.
package com.learning.mybatis.product;

// BigDecimal: Tính tiền chính xác bằng số thập phân.
import java.math.BigDecimal;

/** DTO đầu vào. Validation kiểm dữ liệu; controller/service tiếp tục kiểm quyền và quy tắc nghiệp vụ. */
// public cho phép module khác dùng model; mỗi object biểu diễn một bản ghi hoặc một request.
public class ProductRequest { // Khai báo class ProductRequest; các field giữ dữ liệu/dependency, các method định nghĩa hành vi.
    // ID danh mục: annotation kiểm giá trị; ProductService mới kiểm bản ghi có tồn tại và active.
    @jakarta.validation.constraints.NotNull // Không được null; số 0/chuỗi rỗng cần ràng buộc riêng.
    @jakarta.validation.constraints.Positive // Số phải > 0; null vẫn qua nếu thiếu NotNull.
    private Long categoryId; // private bảo vệ field; bên ngoài truy cập qua getter/setter.
    // Tên sản phẩm phải có ký tự không phải khoảng trắng và tối đa 150 ký tự.
    @jakarta.validation.constraints.NotBlank // Không null và có ký tự không phải khoảng trắng.
    @jakarta.validation.constraints.Size(max = 150) // Giới hạn độ dài chuỗi/số phần tử; không tự từ chối null.
    private String name; // private bảo vệ field; bên ngoài truy cập qua getter/setter.
    // Mô tả dài tối đa 1000 ký tự.
    @jakarta.validation.constraints.Size(max = 1000) // Giới hạn độ dài chuỗi/số phần tử; không tự từ chối null.
    private String description; // private bảo vệ field; bên ngoài truy cập qua getter/setter.
    // Giá dương, tối đa 12 chữ số phần nguyên và 2 số thập phân.
    @jakarta.validation.constraints.NotNull // Không được null; số 0/chuỗi rỗng cần ràng buộc riêng.
    @jakarta.validation.constraints.DecimalMin("0.01") // Giá trị decimal ít nhất bằng cận khai báo.
    @jakarta.validation.constraints.Digits(integer = 12, fraction = 2) // Giới hạn số chữ số nguyên/lẻ, không tự làm tròn.
    private BigDecimal price; // private bảo vệ field; bên ngoài truy cập qua getter/setter.
    // Tồn kho khả dụng từ 0 tới một tỷ.
    @jakarta.validation.constraints.NotNull // Không được null; số 0/chuỗi rỗng cần ràng buộc riêng.
    @jakarta.validation.constraints.Min(0) // Số ít nhất bằng cận khai báo.
    @jakarta.validation.constraints.Max(1000000000) // Số tối đa bằng cận khai báo.
    private Integer stockQuantity; // private bảo vệ field; bên ngoài truy cập qua getter/setter.
    // Constructor rỗng để Jackson/MyBatis tạo object trước rồi gán từng property.
    public ProductRequest() { } // Constructor rỗng: tạo object trước, sau đó gán từng field bằng setter.
    // Đọc categoryId đã nhận; getter không tự query hay kiểm danh mục trong DB.
    public Long getCategoryId() { return categoryId; } // Trả field categoryId; không nhận tham số và không query DB.
    // Gán categoryId vào object Java; riêng thao tác này chưa ghi gì xuống database.
    public void setCategoryId(Long categoryId) { this.categoryId = categoryId; } // Gán field categoryId; setter không tự validate hay ghi DB.
    // Đọc name: Tên sản phẩm phải có ký tự không phải khoảng trắng và tối đa 150 ký tự.
    public String getName() { return name; } // Trả field name; không nhận tham số và không query DB.
    // Gán name vào object Java; riêng thao tác này chưa ghi gì xuống database.
    public void setName(String name) { this.name = name; } // Gán field name; setter không tự validate hay ghi DB.
    // Đọc description: Mô tả dài tối đa 1000 ký tự.
    public String getDescription() { return description; } // Trả field description; không nhận tham số và không query DB.
    // Gán description vào object Java; riêng thao tác này chưa ghi gì xuống database.
    public void setDescription(String description) { this.description = description; } // Gán field description; setter không tự validate hay ghi DB.
    // Đọc price: Giá dương, tối đa 12 chữ số phần nguyên và 2 số thập phân.
    public BigDecimal getPrice() { return price; } // Trả field price; không nhận tham số và không query DB.
    // Gán price vào object Java; riêng thao tác này chưa ghi gì xuống database.
    public void setPrice(BigDecimal price) { this.price = price; } // Gán field price; setter không tự validate hay ghi DB.
    // Đọc stockQuantity: Tồn kho khả dụng từ 0 tới một tỷ.
    public Integer getStockQuantity() { return stockQuantity; } // Trả field stockQuantity; không nhận tham số và không query DB.
    // Gán stockQuantity vào object Java; riêng thao tác này chưa ghi gì xuống database.
    public void setStockQuantity(Integer stockQuantity) { this.stockQuantity = stockQuantity; } // Gán field stockQuantity; setter không tự validate hay ghi DB.
} // Kết thúc model ProductRequest.

