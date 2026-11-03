package com.learning.auth;

import com.learning.common.dto.ApiResponse;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import com.learning.security.CustomUserDetails;

/**
 * [TẦNG CONTROLLER - XÁC THỰC NGƯỜI DÙNG]
 * Register, login và refresh được SecurityConfig cho phép gọi khi chưa đăng nhập.
 * Logout thuộc cùng Controller nhưng vẫn cần access token hợp lệ.
 */
@RestController
@RequestMapping("/api/v1/auth")
@RequiredArgsConstructor
public class AuthController {

    private final AuthService authService;

    /**
     * API Đăng ký tài khoản (Dành cho User).
     * POST /api/v1/auth/register
     */
    @PostMapping("/register")
    public ResponseEntity<ApiResponse<Void>> register(@Valid @RequestBody RegisterRequest request) {
        authService.register(request);
        return ResponseEntity.status(HttpStatus.CREATED).body(ApiResponse.<Void>builder()
                .status(HttpStatus.CREATED.value())
                .message("Đăng ký tài khoản thành công")
                .build());
    }

    /**
     * API Đăng nhập. Trả về cặp Token (Access Token & Refresh Token).
     * POST /api/v1/auth/login
     */
    @PostMapping("/login")
    public ResponseEntity<ApiResponse<TokenResponse>> login(@Valid @RequestBody LoginRequest request) {
        return ResponseEntity.ok(ApiResponse.<TokenResponse>builder()
                .status(HttpStatus.OK.value())
                .message("Đăng nhập thành công")
                .data(authService.login(request))
                .build());
    }

    /**
     * API Cấp lại Token mới (Refresh Token).
     * POST /api/v1/auth/refresh
     * Khi Access Token 15 phút hết hạn, client gửi Refresh Token 7 ngày để đổi lấy một cặp token mới.
     * Refresh token cũ bị thu hồi ngay sau khi đổi thành công (token rotation).
     */
    @PostMapping("/refresh")
    public ResponseEntity<ApiResponse<TokenResponse>> refreshToken(@Valid @RequestBody TokenRefreshRequest request) {
        return ResponseEntity.ok(ApiResponse.<TokenResponse>builder()
                .status(HttpStatus.OK.value())
                .message("Cấp lại token thành công")
                .data(authService.refreshToken(request))
                .build());
    }

    /**
     * Đăng xuất thu hồi refresh token ở Backend. Access token đã phát hành chỉ
     * hết tác dụng khi hết hạn, vì server không lưu access token trong session.
     */
    @PostMapping("/logout")
    public ResponseEntity<ApiResponse<Void>> logout(@AuthenticationPrincipal CustomUserDetails currentUser) {
        authService.logout(currentUser.getId());
        return ResponseEntity.ok(ApiResponse.<Void>builder()
                .status(HttpStatus.OK.value())
                .message("Đăng xuất thành công")
                .build());
    }
}
