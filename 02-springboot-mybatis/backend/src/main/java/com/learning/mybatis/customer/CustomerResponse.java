// Package gom các class cùng nghiệp vụ; đường dẫn thư mục phản chiếu tên package.
package com.learning.mybatis.customer;



/** Mapping được service gọi bằng constructor, không cần MapStruct. */
public class CustomerResponse { // DTO chỉ xuất dữ liệu cho API, không mang SQL hay nghiệp vụ.
    private final Long id; // ID hồ sơ.
    private final Long userId; // ID tài khoản liên kết, có thể null.
    private final String fullName; // Tên khách.
    private final String email; // Email liên hệ.
    private final String phone; // Điện thoại tùy chọn.
    private final String address; // Địa chỉ mặc định.
    // Constructor nhận đầy đủ dữ liệu; final ngăn thay field sau khi tạo response.
    public CustomerResponse(Long id, Long userId, String fullName, String email, String phone, String address) { // Nhận dữ liệu để tạo DTO trả client; đây không phải constructor inject bean.
        this.id = id; // Chốt giá trị id vào response.
        this.userId = userId; // Chốt giá trị userId vào response.
        this.fullName = fullName; // Chốt giá trị fullName vào response.
        this.email = email; // Chốt giá trị email vào response.
        this.phone = phone; // Chốt giá trị phone vào response.
        this.address = address; // Chốt giá trị address vào response.
    } // Kết thúc constructor.
    public Long getId() { return id; } // ID hồ sơ.
    public Long getUserId() { return userId; } // ID tài khoản liên kết, có thể null.
    public String getFullName() { return fullName; } // Tên khách.
    public String getEmail() { return email; } // Email liên hệ.
    public String getPhone() { return phone; } // Điện thoại tùy chọn.
    public String getAddress() { return address; } // Địa chỉ mặc định.
} // Kết thúc CustomerResponse.

