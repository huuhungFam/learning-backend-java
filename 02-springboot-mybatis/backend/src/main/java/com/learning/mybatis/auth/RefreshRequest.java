// Package gom các class cùng nghiệp vụ; đường dẫn thư mục phản chiếu tên package.
package com.learning.mybatis.auth;



/** DTO đầu vào. Validation kiểm dữ liệu; controller/service tiếp tục kiểm quyền và quy tắc nghiệp vụ. */
// public cho phép module khác dùng model; mỗi object biểu diễn một bản ghi hoặc một request.
public class RefreshRequest { // Khai báo class RefreshRequest; các field giữ dữ liệu/dependency, các method định nghĩa hành vi.
    // Token dài hạn thô do API login/refresh trước trả về.
    @jakarta.validation.constraints.NotBlank // Không null và có ký tự không phải khoảng trắng.
    @jakarta.validation.constraints.Size(max = 100) // Giới hạn độ dài chuỗi/số phần tử; không tự từ chối null.
    private String refreshToken; // private bảo vệ field; bên ngoài truy cập qua getter/setter.
    // Constructor rỗng để Jackson/MyBatis tạo object trước rồi gán từng property.
    public RefreshRequest() { } // Constructor rỗng: tạo object trước, sau đó gán từng field bằng setter.
    // Đọc refreshToken: Token dài hạn thô do API login/refresh trước trả về.
    public String getRefreshToken() { return refreshToken; } // Trả field refreshToken; không nhận tham số và không query DB.
    // Gán refreshToken vào object Java; riêng thao tác này chưa ghi gì xuống database.
    public void setRefreshToken(String refreshToken) { this.refreshToken = refreshToken; } // Gán field refreshToken; setter không tự validate hay ghi DB.
} // Kết thúc model RefreshRequest.

