package com.learning.auth;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

/**
 * DTO trả về cho Frontend sau khi họ đăng nhập thành công.
 * Gồm Token dùng để gọi API và Refresh Token để gia hạn.
 */
@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class TokenResponse {
    private String accessToken;   // Thẻ bài đi qua cổng
    private String refreshToken;  // Thẻ gia hạn khi thẻ bài hết hạn
    @Builder.Default
    private String tokenType = "Bearer"; // Loại token chuẩn
}
