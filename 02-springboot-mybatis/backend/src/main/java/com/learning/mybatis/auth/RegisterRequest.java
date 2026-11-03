// Package gom các class cùng nghiệp vụ; đường dẫn thư mục phản chiếu tên package.
package com.learning.mybatis.auth;



/** DTO đầu vào. Validation kiểm dữ liệu; controller/service tiếp tục kiểm quyền và quy tắc nghiệp vụ. */
// public cho phép module khác dùng model; mỗi object biểu diễn một bản ghi hoặc một request.
public class RegisterRequest { // Khai báo class RegisterRequest; các field giữ dữ liệu/dependency, các method định nghĩa hành vi.
    // Email làm định danh đăng nhập.
    @jakarta.validation.constraints.NotBlank // Không null và có ký tự không phải khoảng trắng.
    @jakarta.validation.constraints.Email // Kiểm dạng email, không xác minh hộp thư tồn tại.
    @jakarta.validation.constraints.Size(max = 254) // Giới hạn độ dài chuỗi/số phần tử; không tự từ chối null.
    private String email; // private bảo vệ field; bên ngoài truy cập qua getter/setter.
    // Mật khẩu thô chỉ đi qua request; không ghi log hay lưu DB dạng này.
    @jakarta.validation.constraints.NotBlank // Không null và có ký tự không phải khoảng trắng.
    @jakarta.validation.constraints.Size(min = 10, max = 64) // Giới hạn độ dài chuỗi/số phần tử; không tự từ chối null.
    private String password; // private bảo vệ field; bên ngoài truy cập qua getter/setter.
    // Tên người học/khách hàng.
    @jakarta.validation.constraints.NotBlank // Không null và có ký tự không phải khoảng trắng.
    @jakarta.validation.constraints.Size(max = 100) // Giới hạn độ dài chuỗi/số phần tử; không tự từ chối null.
    private String fullName; // private bảo vệ field; bên ngoài truy cập qua getter/setter.
    // Constructor rỗng để Jackson/MyBatis tạo object trước rồi gán từng property.
    public RegisterRequest() { } // Constructor rỗng: tạo object trước, sau đó gán từng field bằng setter.
    // Đọc email: Email làm định danh đăng nhập.
    public String getEmail() { return email; } // Trả field email; không nhận tham số và không query DB.
    // Gán email vào object Java; riêng thao tác này chưa ghi gì xuống database.
    public void setEmail(String email) { this.email = email; } // Gán field email; setter không tự validate hay ghi DB.
    // Đọc password: Mật khẩu thô chỉ đi qua request; không ghi log hay lưu DB dạng này.
    public String getPassword() { return password; } // Trả field password; không nhận tham số và không query DB.
    // Gán password vào object Java; riêng thao tác này chưa ghi gì xuống database.
    public void setPassword(String password) { this.password = password; } // Gán field password; setter không tự validate hay ghi DB.
    // Đọc fullName: Tên người học/khách hàng.
    public String getFullName() { return fullName; } // Trả field fullName; không nhận tham số và không query DB.
    // Gán fullName vào object Java; riêng thao tác này chưa ghi gì xuống database.
    public void setFullName(String fullName) { this.fullName = fullName; } // Gán field fullName; setter không tự validate hay ghi DB.
} // Kết thúc model RegisterRequest.

