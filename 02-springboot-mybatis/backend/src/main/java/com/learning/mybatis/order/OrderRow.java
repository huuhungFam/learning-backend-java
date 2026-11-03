// Package gom các class cùng nghiệp vụ; đường dẫn thư mục phản chiếu tên package.
package com.learning.mybatis.order;

// BigDecimal: Tính tiền chính xác bằng số thập phân.
import java.math.BigDecimal;
// LocalDateTime: Ngày/giờ không mang múi giờ; project quy ước UTC.
import java.time.LocalDateTime;

/** Model thuần Java cho OrderRow. MyBatis đọc/ghi bằng SQL tường minh, không có JPA dirty checking. */
// public cho phép module khác dùng model; mỗi object biểu diễn một bản ghi hoặc một request.
public class OrderRow { // Khai báo class OrderRow; các field giữ dữ liệu/dependency, các method định nghĩa hành vi.
    // ID đơn hàng do database sinh.
    private Long id; // private bảo vệ field; bên ngoài truy cập qua getter/setter.
    // Khách sở hữu đơn.
    private Long customerId; // private bảo vệ field; bên ngoài truy cập qua getter/setter.
    // Tên từ JOIN để đọc danh sách đơn, không phải cột của orders.
    private String customerName; // private bảo vệ field; bên ngoài truy cập qua getter/setter.
    // Địa chỉ chốt tại lúc đặt, không phụ thuộc địa chỉ mặc định về sau.
    private String shippingAddress; // private bảo vệ field; bên ngoài truy cập qua getter/setter.
    // Ghi chú giao hàng tùy chọn.
    private String note; // private bảo vệ field; bên ngoài truy cập qua getter/setter.
    // Tên trạng thái: PENDING, PROCESSING, SHIPPED, DELIVERED, CANCELLED.
    private String status; // private bảo vệ field; bên ngoài truy cập qua getter/setter.
    // Tổng các quantity nhân unitPrice trong details.
    private BigDecimal totalAmount; // private bảo vệ field; bên ngoài truy cập qua getter/setter.
    // Thời điểm tạo đơn UTC, phục vụ sắp xếp/lọc/thống kê.
    private LocalDateTime createdAt; // private bảo vệ field; bên ngoài truy cập qua getter/setter.
    // Constructor rỗng để Jackson/MyBatis tạo object trước rồi gán từng property.
    public OrderRow() { } // Constructor rỗng: tạo object trước, sau đó gán từng field bằng setter.
    // Đọc id: ID đơn hàng do database sinh.
    public Long getId() { return id; } // Trả field id; không nhận tham số và không query DB.
    // Gán id vào object Java; riêng thao tác này chưa ghi gì xuống database.
    public void setId(Long id) { this.id = id; } // Gán field id; setter không tự validate hay ghi DB.
    // Đọc customerId: Khách sở hữu đơn.
    public Long getCustomerId() { return customerId; } // Trả field customerId; không nhận tham số và không query DB.
    // Gán customerId vào object Java; riêng thao tác này chưa ghi gì xuống database.
    public void setCustomerId(Long customerId) { this.customerId = customerId; } // Gán field customerId; setter không tự validate hay ghi DB.
    // Đọc customerName: Tên từ JOIN để đọc danh sách đơn, không phải cột của orders.
    public String getCustomerName() { return customerName; } // Trả field customerName; không nhận tham số và không query DB.
    // Gán customerName vào object Java; riêng thao tác này chưa ghi gì xuống database.
    public void setCustomerName(String customerName) { this.customerName = customerName; } // Gán field customerName; setter không tự validate hay ghi DB.
    // Đọc shippingAddress: Địa chỉ chốt tại lúc đặt, không phụ thuộc địa chỉ mặc định về sau.
    public String getShippingAddress() { return shippingAddress; } // Trả field shippingAddress; không nhận tham số và không query DB.
    // Gán shippingAddress vào object Java; riêng thao tác này chưa ghi gì xuống database.
    public void setShippingAddress(String shippingAddress) { this.shippingAddress = shippingAddress; } // Gán field shippingAddress; setter không tự validate hay ghi DB.
    // Đọc note: Ghi chú giao hàng tùy chọn.
    public String getNote() { return note; } // Trả field note; không nhận tham số và không query DB.
    // Gán note vào object Java; riêng thao tác này chưa ghi gì xuống database.
    public void setNote(String note) { this.note = note; } // Gán field note; setter không tự validate hay ghi DB.
    // Đọc status: Tên trạng thái: PENDING, PROCESSING, SHIPPED, DELIVERED, CANCELLED.
    public String getStatus() { return status; } // Trả field status; không nhận tham số và không query DB.
    // Gán status vào object Java; riêng thao tác này chưa ghi gì xuống database.
    public void setStatus(String status) { this.status = status; } // Gán field status; setter không tự validate hay ghi DB.
    // Đọc totalAmount: Tổng các quantity nhân unitPrice trong details.
    public BigDecimal getTotalAmount() { return totalAmount; } // Trả field totalAmount; không nhận tham số và không query DB.
    // Gán totalAmount vào object Java; riêng thao tác này chưa ghi gì xuống database.
    public void setTotalAmount(BigDecimal totalAmount) { this.totalAmount = totalAmount; } // Gán field totalAmount; setter không tự validate hay ghi DB.
    // Đọc createdAt: Thời điểm tạo đơn UTC, phục vụ sắp xếp/lọc/thống kê.
    public LocalDateTime getCreatedAt() { return createdAt; } // Trả field createdAt; không nhận tham số và không query DB.
    // Gán createdAt vào object Java; riêng thao tác này chưa ghi gì xuống database.
    public void setCreatedAt(LocalDateTime createdAt) { this.createdAt = createdAt; } // Gán field createdAt; setter không tự validate hay ghi DB.
} // Kết thúc model OrderRow.

