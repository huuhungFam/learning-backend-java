package com.learning.auth;

import jakarta.validation.constraints.NotBlank;
import lombok.Data;

/**
 * DTO hứng yêu cầu cấp lại Token mới (khi Access Token hết hạn).
 */
@Data
public class TokenRefreshRequest {
    @NotBlank(message = "Refresh token không được để trống")
    private String refreshToken;
}
