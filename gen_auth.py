import os

base_dir = r"c:\CODING\Hojc\learning_spring_code+doc\src\main\java\com\learning\auth"

files = {
    "LoginRequest.java": """package com.learning.auth;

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
""",
    "RegisterRequest.java": """package com.learning.auth;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;
import lombok.Data;

/**
 * DTO hứng dữ liệu từ màn hình Đăng ký.
 */
@Data
public class RegisterRequest {
    @NotBlank(message = "Email không được để trống")
    @Email(message = "Email không đúng định dạng")
    private String email;

    @NotBlank(message = "Mật khẩu không được để trống")
    @Size(min = 6, message = "Mật khẩu phải có ít nhất 6 ký tự")
    private String password;

    @NotBlank(message = "Họ tên không được để trống")
    private String fullName;
}
""",
    "TokenRefreshRequest.java": """package com.learning.auth;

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
""",
    "TokenResponse.java": """package com.learning.auth;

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
    private String tokenType = "Bearer"; // Loại token chuẩn
}
""",
    "AuthService.java": """package com.learning.auth;

import com.learning.exception.BadRequestException;
import com.learning.exception.ResourceNotFoundException;
import com.learning.exception.UnauthorizedException;
import com.learning.security.CustomUserDetails;
import com.learning.security.JwtTokenProvider;
import com.learning.token.RefreshToken;
import com.learning.token.RefreshTokenRepository;
import com.learning.user.Role;
import com.learning.user.RoleRepository;
import com.learning.user.User;
import com.learning.user.UserRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.Authentication;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDateTime;
import java.util.UUID;

/**
 * Service chứa toàn bộ bộ não xử lý việc Đăng ký, Đăng nhập, và Gia hạn Token.
 */
@Service
@RequiredArgsConstructor
public class AuthService {

    private final AuthenticationManager authenticationManager;
    private final UserRepository userRepository;
    private final RoleRepository roleRepository;
    private final PasswordEncoder passwordEncoder;
    private final JwtTokenProvider tokenProvider;
    private final RefreshTokenRepository refreshTokenRepository;

    @Value("${jwt.refreshExpiration}")
    private long refreshTokenDurationMs;

    // Hàm Xử lý Đăng ký
    @Transactional // @Transactional đảm bảo nếu chèn user bị lỗi thì quá trình gán Role cũng sẽ bị hủy để DB không bị rác
    public void register(RegisterRequest request) {
        // Kiểm tra xem email đã có ai dùng chưa
        if (userRepository.existsByEmail(request.getEmail())) {
            throw new BadRequestException("Email đã được sử dụng!");
        }

        User user = new User();
        user.setEmail(request.getEmail());
        // Mật khẩu KHÔNG BAO GIỜ lưu chữ thô. Phải băm (hash) bằng BCrypt trước khi cất vào DB.
        user.setPassword(passwordEncoder.encode(request.getPassword()));
        user.setFullName(request.getFullName());

        // Lấy quyền mặc định là USER gán cho tài khoản mới
        Role userRole = roleRepository.findByName("USER")
                .orElseThrow(() -> new ResourceNotFoundException("Role USER không tồn tại trong DB"));
        user.getRoles().add(userRole);

        userRepository.save(user); // Lưu xuống DB
    }

    // Hàm Xử lý Đăng nhập
    @Transactional // Bắt buộc phải có để Spring quản lý transaction khi gọi refreshTokenRepository.revokeAllUserTokens (xóa token cũ)
    public TokenResponse login(LoginRequest request) {
        // Gọi AuthenticationManager của Spring Security để so sánh mật khẩu
        Authentication authentication = authenticationManager.authenticate(
                new UsernamePasswordAuthenticationToken(request.getEmail(), request.getPassword())
        );

        // Sinh ra thẻ bài Access Token
        String jwt = tokenProvider.generateToken(authentication);

        CustomUserDetails userDetails = (CustomUserDetails) authentication.getPrincipal();
        User user = userRepository.findById(userDetails.getId())
                .orElseThrow(() -> new ResourceNotFoundException("User không tồn tại"));

        // Trước khi tạo Refresh Token mới, xóa hết các phiên bản cũ của user này để tránh rác DB
        refreshTokenRepository.revokeAllUserTokens(user);
        
        // Tạo thẻ gia hạn (Refresh Token) và lưu vào DB
        RefreshToken refreshToken = createRefreshToken(user);

        // Trả về cả cụm (Access + Refresh) cho Frontend cất vào LocalStorage
        return TokenResponse.builder()
                .accessToken(jwt)
                .refreshToken(refreshToken.getToken())
                .tokenType("Bearer")
                .build();
    }

    // Hàm tiện ích tạo Refresh Token (Mã ngẫu nhiên UUID)
    private RefreshToken createRefreshToken(User user) {
        RefreshToken refreshToken = new RefreshToken();
        refreshToken.setUser(user);
        refreshToken.setExpiryDate(LocalDateTime.now().plusNanos(refreshTokenDurationMs * 1000000));
        refreshToken.setToken(UUID.randomUUID().toString()); // Tạo chuỗi ngẫu nhiên cực khó đoán
        return refreshTokenRepository.save(refreshToken);
    }

    // Hàm xin thẻ bài mới (Refresh Token)
    @Transactional
    public TokenResponse refreshToken(TokenRefreshRequest request) {
        String requestRefreshToken = request.getRefreshToken();

        // Kiểm tra mã refresh token gửi lên có tồn tại trong DB không
        RefreshToken token = refreshTokenRepository.findByToken(requestRefreshToken)
                .orElseThrow(() -> new UnauthorizedException("Refresh token không tồn tại trong hệ thống!"));

        // Kiểm tra xem thẻ gia hạn này đã bị cấm chưa (Bị cấm khi user đăng xuất)
        if (token.isRevoked()) {
            throw new UnauthorizedException("Refresh token đã bị thu hồi. Vui lòng đăng nhập lại.");
        }

        // Kiểm tra xem thẻ gia hạn đã hết hạn chưa
        if (token.getExpiryDate().compareTo(LocalDateTime.now()) < 0) {
            refreshTokenRepository.delete(token); // Xóa ngay thẻ rác này đi
            throw new UnauthorizedException("Refresh token đã hết hạn. Vui lòng đăng nhập lại");
        }

        // Vượt qua hết chướng ngại vật -> Tạo Access Token mới tinh
        User user = token.getUser();
        String accessToken = tokenProvider.generateToken(
                new UsernamePasswordAuthenticationToken(CustomUserDetails.create(user), null, CustomUserDetails.create(user).getAuthorities())
        );

        return TokenResponse.builder()
                .accessToken(accessToken)
                .refreshToken(token.getToken()) // Vẫn giữ lại thẻ gia hạn cũ cho Frontend xài tiếp
                .tokenType("Bearer")
                .build();
    }

    // Hàm Đăng xuất
    @Transactional
    public void logout(Long userId) {
        User user = userRepository.findById(userId)
                .orElseThrow(() -> new ResourceNotFoundException("User không tồn tại"));
        // Rút phích: Vô hiệu hóa (revoke) mọi Refresh Token của người này. 
        // Lần tới họ gửi Refresh token lên hệ thống sẽ báo lỗi.
        refreshTokenRepository.revokeAllUserTokens(user);
    }
}
""",
    "AuthController.java": """package com.learning.auth;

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
"""
}

for rel_path, content in files.items():
    abs_path = os.path.join(base_dir, rel_path.replace("/", os.sep))
    os.makedirs(os.path.dirname(abs_path), exist_ok=True)
    with open(abs_path, "w", encoding="utf-8") as f:
        f.write(content)

print("Updated auth classes with comments.")
