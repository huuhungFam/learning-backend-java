// Package gom các class cùng nghiệp vụ; đường dẫn thư mục phản chiếu tên package.
package com.learning.mybatis.order;

// BigDecimal: Tính tiền chính xác bằng số thập phân.
import java.math.BigDecimal;

/** Model thuần Java cho OrderDetail. MyBatis đọc/ghi bằng SQL tường minh, không có JPA dirty checking. */
// public cho phép module khác dùng model; mỗi object biểu diễn một bản ghi hoặc một request.
public class OrderDetail { // Khai báo class OrderDetail; các field giữ dữ liệu/dependency, các method định nghĩa hành vi.
    // ID dòng chi tiết.
    private Long id; // private bảo vệ field; bên ngoài truy cập qua getter/setter.
    // Đơn hàng cha; một đơn có nhiều dòng detail.
    private Long orderId; // private bảo vệ field; bên ngoài truy cập qua getter/setter.
    // Sản phẩm đã mua.
    private Long productId; // private bảo vệ field; bên ngoài truy cập qua getter/setter.
    // Tên sản phẩm chốt lúc mua để lịch sử không đổi khi đổi tên catalog.
    private String productName; // private bảo vệ field; bên ngoài truy cập qua getter/setter.
    // Số lượng của một mặt hàng trong đơn.
    private Integer quantity; // private bảo vệ field; bên ngoài truy cập qua getter/setter.
    // Giá chốt lúc mua; không lấy lại giá hiện tại khi đọc đơn cũ.
    private BigDecimal unitPrice; // private bảo vệ field; bên ngoài truy cập qua getter/setter.
    // Constructor rỗng để Jackson/MyBatis tạo object trước rồi gán từng property.
    public OrderDetail() { } // Constructor rỗng: tạo object trước, sau đó gán từng field bằng setter.
    // Đọc id: ID dòng chi tiết.
    public Long getId() { return id; } // Trả field id; không nhận tham số và không query DB.
    // Gán id vào object Java; riêng thao tác này chưa ghi gì xuống database.
    public void setId(Long id) { this.id = id; } // Gán field id; setter không tự validate hay ghi DB.
    // Đọc orderId: Đơn hàng cha; một đơn có nhiều dòng detail.
    public Long getOrderId() { return orderId; } // Trả field orderId; không nhận tham số và không query DB.
    // Gán orderId vào object Java; riêng thao tác này chưa ghi gì xuống database.
    public void setOrderId(Long orderId) { this.orderId = orderId; } // Gán field orderId; setter không tự validate hay ghi DB.
    // Đọc productId: Sản phẩm đã mua.
    public Long getProductId() { return productId; } // Trả field productId; không nhận tham số và không query DB.
    // Gán productId vào object Java; riêng thao tác này chưa ghi gì xuống database.
    public void setProductId(Long productId) { this.productId = productId; } // Gán field productId; setter không tự validate hay ghi DB.
    // Đọc productName: Tên sản phẩm chốt lúc mua để lịch sử không đổi khi đổi tên catalog.
    public String getProductName() { return productName; } // Trả field productName; không nhận tham số và không query DB.
    // Gán productName vào object Java; riêng thao tác này chưa ghi gì xuống database.
    public void setProductName(String productName) { this.productName = productName; } // Gán field productName; setter không tự validate hay ghi DB.
    // Đọc quantity: Số lượng của một mặt hàng trong đơn.
    public Integer getQuantity() { return quantity; } // Trả field quantity; không nhận tham số và không query DB.
    // Gán quantity vào object Java; riêng thao tác này chưa ghi gì xuống database.
    public void setQuantity(Integer quantity) { this.quantity = quantity; } // Gán field quantity; setter không tự validate hay ghi DB.
    // Đọc unitPrice: Giá chốt lúc mua; không lấy lại giá hiện tại khi đọc đơn cũ.
    public BigDecimal getUnitPrice() { return unitPrice; } // Trả field unitPrice; không nhận tham số và không query DB.
    // Gán unitPrice vào object Java; riêng thao tác này chưa ghi gì xuống database.
    public void setUnitPrice(BigDecimal unitPrice) { this.unitPrice = unitPrice; } // Gán field unitPrice; setter không tự validate hay ghi DB.
} // Kết thúc model OrderDetail.

