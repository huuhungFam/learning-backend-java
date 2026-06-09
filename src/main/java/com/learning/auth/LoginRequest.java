package com.learning.auth;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import lombok.Data;

/**
 * DTO hứng dữ liệu từ màn hình Đăng nhập (Frontend gửi lên).
 * Gắn @NotBlank để đảm bảo user không gửi lên rỗng.
 */
@Data
public class LoginRequest {
    @NotBlank(message = "Email không được để trống")
    @Email(message = "Email không đúng định dạng")
    private String email;

    @NotBlank(message = "Mật khẩu không được để trống")
    private String password;
}
