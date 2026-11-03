// Package gom các class cùng nghiệp vụ; đường dẫn thư mục phản chiếu tên package.
package com.learning.mybatis.customer;



/** DTO đầu vào. Validation kiểm dữ liệu; controller/service tiếp tục kiểm quyền và quy tắc nghiệp vụ. */
// public cho phép module khác dùng model; mỗi object biểu diễn một bản ghi hoặc một request.
public class CustomerRequest { // Khai báo class CustomerRequest; các field giữ dữ liệu/dependency, các method định nghĩa hành vi.
    // Tên khách hàng/nhận hàng.
    @jakarta.validation.constraints.NotBlank // Không null và có ký tự không phải khoảng trắng.
    @jakarta.validation.constraints.Size(max = 100) // Giới hạn độ dài chuỗi/số phần tử; không tự từ chối null.
    private String fullName; // private bảo vệ field; bên ngoài truy cập qua getter/setter.
    // Email liên hệ; được trim/lowercase trong service.
    @jakarta.validation.constraints.NotBlank // Không null và có ký tự không phải khoảng trắng.
    @jakarta.validation.constraints.Email // Kiểm dạng email, không xác minh hộp thư tồn tại.
    @jakarta.validation.constraints.Size(max = 254) // Giới hạn độ dài chuỗi/số phần tử; không tự từ chối null.
    private String email; // private bảo vệ field; bên ngoài truy cập qua getter/setter.
    // Số điện thoại tùy chọn, chỉ cho chữ số và ký hiệu thường gặp.
    @jakarta.validation.constraints.Pattern(regexp = "[0-9+() .-]{0,30}") // Kiểm chuỗi theo regexp, không xác minh số điện thoại thật.
    private String phone; // private bảo vệ field; bên ngoài truy cập qua getter/setter.
    // Địa chỉ mặc định tùy chọn.
    @jakarta.validation.constraints.Size(max = 500) // Giới hạn độ dài chuỗi/số phần tử; không tự từ chối null.
    private String address; // private bảo vệ field; bên ngoài truy cập qua getter/setter.
    // Constructor rỗng để Jackson/MyBatis tạo object trước rồi gán từng property.
    public CustomerRequest() { } // Constructor rỗng: tạo object trước, sau đó gán từng field bằng setter.
    // Đọc fullName: Tên khách hàng/nhận hàng.
    public String getFullName() { return fullName; } // Trả field fullName; không nhận tham số và không query DB.
    // Gán fullName vào object Java; riêng thao tác này chưa ghi gì xuống database.
    public void setFullName(String fullName) { this.fullName = fullName; } // Gán field fullName; setter không tự validate hay ghi DB.
    // Đọc email: Email liên hệ; được trim/lowercase trong service.
    public String getEmail() { return email; } // Trả field email; không nhận tham số và không query DB.
    // Gán email vào object Java; riêng thao tác này chưa ghi gì xuống database.
    public void setEmail(String email) { this.email = email; } // Gán field email; setter không tự validate hay ghi DB.
    // Đọc phone: Số điện thoại tùy chọn, chỉ cho chữ số và ký hiệu thường gặp.
    public String getPhone() { return phone; } // Trả field phone; không nhận tham số và không query DB.
    // Gán phone vào object Java; riêng thao tác này chưa ghi gì xuống database.
    public void setPhone(String phone) { this.phone = phone; } // Gán field phone; setter không tự validate hay ghi DB.
    // Đọc address: Địa chỉ mặc định tùy chọn.
    public String getAddress() { return address; } // Trả field address; không nhận tham số và không query DB.
    // Gán address vào object Java; riêng thao tác này chưa ghi gì xuống database.
    public void setAddress(String address) { this.address = address; } // Gán field address; setter không tự validate hay ghi DB.
} // Kết thúc model CustomerRequest.

