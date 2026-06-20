package com.learning.auth;

import com.learning.common.dto.ApiResponse;
import com.learning.token.RefreshTokenRequest;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

/**
 * [TẦNG CONTROLLER - XÁC THỰC NGƯỜI DÙNG]
 * Bất kỳ ai cũng gọi được các hàm này vì nó không bị chặn bởi @PreAuthorize (Đương nhiên, vì chưa đăng nhập lấy gì có thẻ).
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
    public ResponseEntity<ApiResponse<AuthResponse>> register(@Valid @RequestBody RegisterRequest request) {
        return ResponseEntity.status(HttpStatus.CREATED).body(ApiResponse.<AuthResponse>builder()
                .status(HttpStatus.CREATED.value())
                .message("Đăng ký tài khoản thành công")
                .data(authService.register(request))
                .build());
    }

    /**
     * API Đăng nhập. Trả về cặp Token (Access Token & Refresh Token).
     * POST /api/v1/auth/login
     */
    @PostMapping("/login")
    public ResponseEntity<ApiResponse<AuthResponse>> login(@Valid @RequestBody LoginRequest request) {
        return ResponseEntity.ok(ApiResponse.<AuthResponse>builder()
                .status(HttpStatus.OK.value())
                .message("Đăng nhập thành công")
                .data(authService.login(request))
                .build());
    }

    /**
     * API Cấp lại Token mới (Refresh Token).
     * POST /api/v1/auth/refresh
     * Khi Access Token (thời hạn 15p) bị hết hạn, người dùng ném cái Refresh Token (thời hạn 7 ngày) vào đây 
     * để đổi lấy cái Access Token mới mà không bắt họ phải gõ lại mật khẩu. Cực kỳ an toàn!
     */
    @PostMapping("/refresh")
    public ResponseEntity<ApiResponse<AuthResponse>> refreshToken(@Valid @RequestBody RefreshTokenRequest request) {
        return ResponseEntity.ok(ApiResponse.<AuthResponse>builder()
                .status(HttpStatus.OK.value())
                .message("Cấp lại token thành công")
                .data(authService.refreshToken(request))
                .build());
    }
}
