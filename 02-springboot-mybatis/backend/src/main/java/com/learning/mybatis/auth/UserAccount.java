// Package gom các class cùng nghiệp vụ; đường dẫn thư mục phản chiếu tên package.
package com.learning.mybatis.auth;



/** Model thuần Java cho UserAccount. MyBatis đọc/ghi bằng SQL tường minh, không có JPA dirty checking. */
// public cho phép module khác dùng model; mỗi object biểu diễn một bản ghi hoặc một request.
public class UserAccount { // Khai báo class UserAccount; các field giữ dữ liệu/dependency, các method định nghĩa hành vi.
    // ID tài khoản, cũng là subject trong JWT.
    private Long id; // private bảo vệ field; bên ngoài truy cập qua getter/setter.
    // Email duy nhất dùng đăng nhập.
    private String email; // private bảo vệ field; bên ngoài truy cập qua getter/setter.
    // Hash BCrypt; tuyệt đối không trả model này trực tiếp qua API.
    private String passwordHash; // private bảo vệ field; bên ngoài truy cập qua getter/setter.
    // Tên hiển thị.
    private String fullName; // private bảo vệ field; bên ngoài truy cập qua getter/setter.
    // Tài khoản bị khóa khi false, kể cả JWT chưa hết hạn.
    private boolean active; // private bảo vệ field; bên ngoài truy cập qua getter/setter.
    // Constructor rỗng để Jackson/MyBatis tạo object trước rồi gán từng property.
    public UserAccount() { } // Constructor rỗng: tạo object trước, sau đó gán từng field bằng setter.
    // Đọc id: ID tài khoản, cũng là subject trong JWT.
    public Long getId() { return id; } // Trả field id; không nhận tham số và không query DB.
    // Gán id vào object Java; riêng thao tác này chưa ghi gì xuống database.
    public void setId(Long id) { this.id = id; } // Gán field id; setter không tự validate hay ghi DB.
    // Đọc email: Email duy nhất dùng đăng nhập.
    public String getEmail() { return email; } // Trả field email; không nhận tham số và không query DB.
    // Gán email vào object Java; riêng thao tác này chưa ghi gì xuống database.
    public void setEmail(String email) { this.email = email; } // Gán field email; setter không tự validate hay ghi DB.
    // Đọc passwordHash: Hash BCrypt; tuyệt đối không trả model này trực tiếp qua API.
    public String getPasswordHash() { return passwordHash; } // Trả field passwordHash; không nhận tham số và không query DB.
    // Gán passwordHash vào object Java; riêng thao tác này chưa ghi gì xuống database.
    public void setPasswordHash(String passwordHash) { this.passwordHash = passwordHash; } // Gán field passwordHash; setter không tự validate hay ghi DB.
    // Đọc fullName: Tên hiển thị.
    public String getFullName() { return fullName; } // Trả field fullName; không nhận tham số và không query DB.
    // Gán fullName vào object Java; riêng thao tác này chưa ghi gì xuống database.
    public void setFullName(String fullName) { this.fullName = fullName; } // Gán field fullName; setter không tự validate hay ghi DB.
    // Đọc active: Tài khoản bị khóa khi false, kể cả JWT chưa hết hạn.
    public boolean isActive() { return active; } // Trả field active; không nhận tham số và không query DB.
    // Gán active vào object Java; riêng thao tác này chưa ghi gì xuống database.
    public void setActive(boolean active) { this.active = active; } // Gán field active; setter không tự validate hay ghi DB.
} // Kết thúc model UserAccount.

