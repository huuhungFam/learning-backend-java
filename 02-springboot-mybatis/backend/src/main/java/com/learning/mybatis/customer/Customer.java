// Package gom các class cùng nghiệp vụ; đường dẫn thư mục phản chiếu tên package.
package com.learning.mybatis.customer;



/** Model thuần Java cho Customer. MyBatis đọc/ghi bằng SQL tường minh, không có JPA dirty checking. */
// public cho phép module khác dùng model; mỗi object biểu diễn một bản ghi hoặc một request.
public class Customer { // Khai báo class Customer; các field giữ dữ liệu/dependency, các method định nghĩa hành vi.
    // ID hồ sơ khách hàng.
    private Long id; // private bảo vệ field; bên ngoài truy cập qua getter/setter.
    // Tài khoản liên kết; null nếu là khách vãng lai do nhân viên tạo.
    private Long userId; // private bảo vệ field; bên ngoài truy cập qua getter/setter.
    // Tên người nhận hoặc khách hàng.
    private String fullName; // private bảo vệ field; bên ngoài truy cập qua getter/setter.
    // Email liên hệ đã chuẩn hóa về chữ thường.
    private String email; // private bảo vệ field; bên ngoài truy cập qua getter/setter.
    // Điện thoại liên hệ, có thể chưa bổ sung sau đăng ký.
    private String phone; // private bảo vệ field; bên ngoài truy cập qua getter/setter.
    // Địa chỉ mặc định; đơn hàng vẫn lưu địa chỉ giao riêng.
    private String address; // private bảo vệ field; bên ngoài truy cập qua getter/setter.
    // Trạng thái hồ sơ khách; khác với trạng thái đăng nhập của user.
    private boolean active; // private bảo vệ field; bên ngoài truy cập qua getter/setter.
    // Constructor rỗng để Jackson/MyBatis tạo object trước rồi gán từng property.
    public Customer() { } // Constructor rỗng: tạo object trước, sau đó gán từng field bằng setter.
    // Đọc id: ID hồ sơ khách hàng.
    public Long getId() { return id; } // Trả field id; không nhận tham số và không query DB.
    // Gán id vào object Java; riêng thao tác này chưa ghi gì xuống database.
    public void setId(Long id) { this.id = id; } // Gán field id; setter không tự validate hay ghi DB.
    // Đọc userId: Tài khoản liên kết; null nếu là khách vãng lai do nhân viên tạo.
    public Long getUserId() { return userId; } // Trả field userId; không nhận tham số và không query DB.
    // Gán userId vào object Java; riêng thao tác này chưa ghi gì xuống database.
    public void setUserId(Long userId) { this.userId = userId; } // Gán field userId; setter không tự validate hay ghi DB.
    // Đọc fullName: Tên người nhận hoặc khách hàng.
    public String getFullName() { return fullName; } // Trả field fullName; không nhận tham số và không query DB.
    // Gán fullName vào object Java; riêng thao tác này chưa ghi gì xuống database.
    public void setFullName(String fullName) { this.fullName = fullName; } // Gán field fullName; setter không tự validate hay ghi DB.
    // Đọc email: Email liên hệ đã chuẩn hóa về chữ thường.
    public String getEmail() { return email; } // Trả field email; không nhận tham số và không query DB.
    // Gán email vào object Java; riêng thao tác này chưa ghi gì xuống database.
    public void setEmail(String email) { this.email = email; } // Gán field email; setter không tự validate hay ghi DB.
    // Đọc phone: Điện thoại liên hệ, có thể chưa bổ sung sau đăng ký.
    public String getPhone() { return phone; } // Trả field phone; không nhận tham số và không query DB.
    // Gán phone vào object Java; riêng thao tác này chưa ghi gì xuống database.
    public void setPhone(String phone) { this.phone = phone; } // Gán field phone; setter không tự validate hay ghi DB.
    // Đọc address: Địa chỉ mặc định; đơn hàng vẫn lưu địa chỉ giao riêng.
    public String getAddress() { return address; } // Trả field address; không nhận tham số và không query DB.
    // Gán address vào object Java; riêng thao tác này chưa ghi gì xuống database.
    public void setAddress(String address) { this.address = address; } // Gán field address; setter không tự validate hay ghi DB.
    // Đọc active: Trạng thái hồ sơ khách; khác với trạng thái đăng nhập của user.
    public boolean isActive() { return active; } // Trả field active; không nhận tham số và không query DB.
    // Gán active vào object Java; riêng thao tác này chưa ghi gì xuống database.
    public void setActive(boolean active) { this.active = active; } // Gán field active; setter không tự validate hay ghi DB.
} // Kết thúc model Customer.

