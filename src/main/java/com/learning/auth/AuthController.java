package com.learning.auth;

import com.learning.common.dto.ApiResponse;
import com.learning.security.CustomUserDetails;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.web.bind.annotation.*;

/**
 * Controller phụ trách mặt trận Xác thực: Đăng ký, Đăng nhập, Xin Token Mới.
 * Cổng này thả rông (permitAll), ai cũng vào được.
 */
@RestController
@RequestMapping("/api/v1/auth")
@RequiredArgsConstructor
public class AuthController {

    private final AuthService authService;

    // API Đăng ký tài khoản
    @PostMapping("/register")
    public ResponseEntity<ApiResponse<Void>> register(@Valid @RequestBody RegisterRequest request) {
        authService.register(request); // Gọi não bộ xử lý

        return ResponseEntity.status(HttpStatus.CREATED).body(
                ApiResponse.<Void>builder()
                        .status(HttpStatus.CREATED.value())
                        .message("Đăng ký tài khoản thành công")
                        .build()
        );
    }

    // API Đăng nhập
    @PostMapping("/login")
    public ResponseEntity<ApiResponse<TokenResponse>> login(@Valid @RequestBody LoginRequest request) {
        TokenResponse tokenResponse = authService.login(request);

        return ResponseEntity.ok(
                ApiResponse.<TokenResponse>builder()
                        .status(HttpStatus.OK.value())
                        .message("Đăng nhập thành công")
                        .data(tokenResponse)
                        .build()
        );
    }

    // API Xin thẻ bài mới
    @PostMapping("/refresh-token")
    public ResponseEntity<ApiResponse<TokenResponse>> refreshToken(@Valid @RequestBody TokenRefreshRequest request) {
        TokenResponse tokenResponse = authService.refreshToken(request);

        return ResponseEntity.ok(
                ApiResponse.<TokenResponse>builder()
                        .status(HttpStatus.OK.value())
                        .message("Refresh token thành công")
                        .data(tokenResponse)
                        .build()
        );
    }

    // API Đăng xuất (Yêu cầu phải gửi kèm Token cũ lên để biết là ai đang muốn thoát)
    @PostMapping("/logout")
    public ResponseEntity<ApiResponse<Void>> logout(@AuthenticationPrincipal CustomUserDetails userDetails) {
        // @AuthenticationPrincipal giúp ta lấy trực tiếp ID của User đang đăng nhập từ SecurityContext
        authService.logout(userDetails.getId());

        return ResponseEntity.ok(
                ApiResponse.<Void>builder()
                        .status(HttpStatus.OK.value())
                        .message("Đăng xuất thành công")
                        .build()
        );
    }
}
