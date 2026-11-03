// Package gom các class cùng nghiệp vụ; đường dẫn thư mục phản chiếu tên package.
package com.learning.mybatis.auth;

// List: Danh sách có thứ tự.
import java.util.List;

/** Mapping được service gọi bằng constructor, không cần MapStruct. */
public class AccountResponse { // DTO chỉ xuất dữ liệu cho API, không mang SQL hay nghiệp vụ.
    private final Long id; // ID tài khoản.
    private final String email; // Email đăng nhập.
    private final String fullName; // Tên hiển thị.
    private final List<String> roles; // Danh sách vai trò; một user có thể có nhiều role.
    private final List<String> permissions; // Quyền cụ thể được hợp từ các role.
    // Constructor nhận đầy đủ dữ liệu; final ngăn thay field sau khi tạo response.
    public AccountResponse(Long id, String email, String fullName, List<String> roles, List<String> permissions) { // Nhận dữ liệu để tạo DTO trả client; đây không phải constructor inject bean.
        this.id = id; // Chốt giá trị id vào response.
        this.email = email; // Chốt giá trị email vào response.
        this.fullName = fullName; // Chốt giá trị fullName vào response.
        this.roles = roles; // Chốt giá trị roles vào response.
        this.permissions = permissions; // Chốt giá trị permissions vào response.
    } // Kết thúc constructor.
    public Long getId() { return id; } // ID tài khoản.
    public String getEmail() { return email; } // Email đăng nhập.
    public String getFullName() { return fullName; } // Tên hiển thị.
    public List<String> getRoles() { return roles; } // Danh sách vai trò; một user có thể có nhiều role.
    public List<String> getPermissions() { return permissions; } // Quyền cụ thể được hợp từ các role.
} // Kết thúc AccountResponse.

