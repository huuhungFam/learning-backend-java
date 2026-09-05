package com.learning.auth;

import com.learning.exception.AppException;
import com.learning.exception.ErrorCode;
import com.learning.customer.Customer;
import com.learning.customer.CustomerRepository;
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

import java.nio.charset.StandardCharsets;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;
import java.security.SecureRandom;
import java.time.LocalDateTime;
import java.util.Base64;
import java.util.HexFormat;
import java.util.Locale;

/**
 * AuthService: Trái tim của toàn bộ hệ thống Xác thực và Phân quyền.
 * Mọi yêu cầu liên quan đến việc Đăng ký (Register), Đăng nhập (Login), 
 * Xin cấp lại Token (Refresh Token) và Đăng xuất (Logout) đều hội tụ về đây.
 *
 * Nếu bạn hiểu rõ file này, bạn sẽ nắm được 80% cách hoạt động của Spring Security + JWT.
 */
@Service
@RequiredArgsConstructor
public class AuthService {

    private static final SecureRandom SECURE_RANDOM = new SecureRandom();

    // AuthenticationManager là lớp cốt lõi của Spring Security để kiểm tra mật khẩu
    private final AuthenticationManager authenticationManager;
    private final UserRepository userRepository;
    private final RoleRepository roleRepository;
    private final CustomerRepository customerRepository;
    
    // PasswordEncoder dùng để băm (Hash) mật khẩu bằng thuật toán Argon2. Tuyệt đối không lưu mật khẩu dạng text thô.
    private final PasswordEncoder passwordEncoder;
    private final JwtTokenProvider tokenProvider;
    private final RefreshTokenRepository refreshTokenRepository;

    // Lấy thời gian sống của Refresh Token từ file cấu hình application.yml
    @Value("${jwt.refresh-expiration}")
    private long refreshTokenDurationMs;

    /**
     * QUY TRÌNH ĐĂNG KÝ TÀI KHOẢN MỚI
     * @Transactional: Đảm bảo tính toàn vẹn (ACID) cho database. 
     * Nếu việc gán Role bị lỗi, thông tin User đã lưu trước đó cũng sẽ tự động bị xóa đi (Rollback).
     */
    @Transactional 
    public void register(RegisterRequest request) {
        String normalizedEmail = normalizeEmail(request.getEmail());

        // BƯỚC 1: Kiểm tra tính duy nhất. Email là định danh (Identifier) duy nhất của mỗi người.
        if (userRepository.existsByEmail(normalizedEmail)) {
            throw new AppException(ErrorCode.EMAIL_ALREADY_EXISTS); // Quăng lỗi nếu email đã tồn tại
        }
        if (customerRepository.existsByEmail(normalizedEmail)) {
            throw new AppException(
                    ErrorCode.DATA_CONFLICT,
                    "Email đã thuộc một hồ sơ khách hàng. Vui lòng nhờ quản trị viên liên kết tài khoản."
            );
        }

        // BƯỚC 2: Khởi tạo thực thể User
        User user = new User();
        user.setEmail(normalizedEmail);
        
        // BƯỚC 3: MÃ HÓA MẬT KHẨU (Bắt buộc). 
        // Argon2 sẽ tự động sinh ra một chuỗi "Muối" (Salt) ngẫu nhiên trộn vào mật khẩu.
        // Dù 2 user có cùng mật khẩu "123456", chuỗi hash trong DB vẫn hoàn toàn khác nhau.
        user.setPassword(passwordEncoder.encode(request.getPassword()));
        user.setFullName(request.getFullName().trim());

        // BƯỚC 4: Gán Quyền (Role). Bất cứ ai đăng ký mới đều nhận quyền thấp nhất là "USER".
        // Project chưa có API quản trị role. Dữ liệu mẫu gán ADMIN bằng migration;
        // production nên có quy trình quản trị được phân quyền và audit rõ ràng.
        Role userRole = roleRepository.findByName("USER")
                .orElseThrow(() -> new AppException(ErrorCode.ROLE_NOT_FOUND));
        user.getRoles().add(userRole);

        // BƯỚC 5: Lưu User và tạo hồ sơ Customer tối thiểu trong cùng transaction.
        // Nhờ vậy người vừa đăng ký có thể tự tạo đơn mà không cần Admin liên kết thủ công.
        user = userRepository.save(user);

        Customer customer = new Customer();
        customer.setUser(user);
        customer.setFullName(user.getFullName());
        customer.setEmail(user.getEmail());
        customer.setActive(true);
        // Phone có thể bổ sung sau. Order vẫn chốt địa chỉ giao hàng trong từng đơn.
        customerRepository.save(customer);
    }

    /**
     * QUY TRÌNH ĐĂNG NHẬP VÀ PHÁT HÀNH TOKEN
     * Đây là nơi Spring Security tham gia sâu nhất.
     */
    @Transactional // Bắt buộc phải có vì bên dưới ta có thao tác XÓA (Revoke) các Refresh Token cũ trong DB.
    public TokenResponse login(LoginRequest request) {
        // BƯỚC 1: Spring Security tự động kiểm tra xem Email có tồn tại không, và Mật khẩu có khớp với chuỗi Argon2 trong DB không.
        // Nếu sai, nó sẽ tự động văng lỗi BadCredentialsException (Đã được bắt ở GlobalExceptionHandler).
        Authentication authentication = authenticationManager.authenticate(
                new UsernamePasswordAuthenticationToken(normalizeEmail(request.getEmail()), request.getPassword())
        );

        // BƯỚC 2: Nếu mật khẩu ĐÚNG, ta lấy thông tin người dùng ra.
        CustomUserDetails userDetails = (CustomUserDetails) authentication.getPrincipal();
        User user = userRepository.findByIdForUpdate(userDetails.getId())
                .orElseThrow(() -> new AppException(ErrorCode.USER_NOT_FOUND));
        if (!user.isActive()) {
            throw new AppException(ErrorCode.ACCOUNT_DISABLED);
        }

        // BƯỚC 3: XÓA CÁC PHIÊN ĐĂNG NHẬP CŨ.
        // Tại sao phải làm vậy? Tránh việc 1 user đăng nhập ở 100 máy khác nhau tạo ra 100 cái RefreshToken làm rác Database.
        // Thu hồi toàn bộ để đảm bảo an toàn. (Logic này có thể thay đổi nếu bạn cho phép đăng nhập đa thiết bị).
        refreshTokenRepository.revokeAllUserTokens(user);
        
        // BƯỚC 4: TẠO THẺ BÀI
        // 4.1 Access Token sống 15 phút theo application.yml. Dùng để gọi API.
        String jwt = tokenProvider.generateToken(authentication);
        
        // 4.2 Refresh Token sống 7 ngày. Database chỉ lưu hash của token.
        CreatedRefreshToken refreshToken = createRefreshToken(user);

        // BƯỚC 5: Gói gọn cả 2 thẻ này trả về cho Frontend (React/Vue).
        // API học tập hiện trả refresh token trong body. Ứng dụng web production thường ưu tiên
        // Secure + HttpOnly + SameSite cookie và phải thiết kế CSRF phù hợp; không nên lưu refresh token trong LocalStorage.
        return TokenResponse.builder()
                .accessToken(jwt)
                .refreshToken(refreshToken.rawToken())
                .tokenType("Bearer")
                .build();
    }

    /**
     * HÀM NỘI BỘ: Tạo và lưu Refresh Token vào Database.
     * Dùng SecureRandom để sinh 256 bit ngẫu nhiên, sau đó mã hóa Base64 URL-safe.
     */
    private CreatedRefreshToken createRefreshToken(User user) {
        String rawToken = generateSecureToken();
        RefreshToken refreshToken = new RefreshToken();
        refreshToken.setUser(user);
        refreshToken.setExpiryDate(LocalDateTime.now().plusNanos(Math.multiplyExact(refreshTokenDurationMs, 1_000_000)));
        // Chỉ lưu hash. Nếu DB bị lộ, attacker không thể dùng trực tiếp giá trị trong cột token.
        refreshToken.setToken(hashToken(rawToken));
        refreshTokenRepository.save(refreshToken);
        return new CreatedRefreshToken(rawToken);
    }

    /**
     * QUY TRÌNH GIA HÀN TOKEN (XIN CẤP LẠI ACCESS TOKEN MỚI)
     * Xảy ra khi Access Token (15 phút) bị hết hạn. Thay vì bắt khách hàng gõ lại Email/Pass,
     * Frontend sẽ âm thầm gọi hàm này, gửi Refresh Token lên để xin Access Token mới.
     */
    @Transactional
    public TokenResponse refreshToken(TokenRefreshRequest request) {
        String requestRefreshToken = request.getRefreshToken();

        String tokenHash = hashToken(requestRefreshToken);
        Long userId = refreshTokenRepository.findUserIdByToken(tokenHash)
                .orElseThrow(() -> new AppException(ErrorCode.REFRESH_TOKEN_NOT_FOUND));

        // Login, logout và refresh cùng khóa User trước rồi mới khóa/sửa token.
        // Nếu chỉ khóa token, refresh có thể sinh token mới sau khi logout đã revoke xong.
        User user = userRepository.findByIdForUpdate(userId)
                .orElseThrow(() -> new AppException(ErrorCode.USER_NOT_FOUND));
        RefreshToken token = refreshTokenRepository.findByTokenForUpdate(tokenHash)
                .orElseThrow(() -> new AppException(ErrorCode.REFRESH_TOKEN_NOT_FOUND));

        // 2. Kiểm tra thẻ này đã bị "Thu hồi" (Revoke) chưa?
        // Một thẻ bị thu hồi khi user chủ động nhấn Đăng xuất, hoặc khi tài khoản bị Admin khóa.
        if (token.isRevoked()) {
            throw new AppException(ErrorCode.REFRESH_TOKEN_REVOKED);
        }

        // 3. Kiểm tra Thời gian sống của thẻ (Hạn sử dụng).
        // Nếu refresh token 7 ngày cũng hết hạn, người dùng phải đăng nhập lại bằng mật khẩu.
        if (!token.getExpiryDate().isAfter(LocalDateTime.now())) {
            // Không delete rồi throw: AppException làm transaction rollback nên delete cũng bị hoàn tác.
            // Dọn token expired/revoked là trách nhiệm của job riêng (chưa triển khai).
            throw new AppException(ErrorCode.REFRESH_TOKEN_EXPIRED);
        }

        // 4. Nếu thẻ hợp lệ, tiến hành tạo một Access Token mới tinh.
        if (!user.isActive()) {
            throw new AppException(ErrorCode.ACCOUNT_DISABLED);
        }
        CustomUserDetails userDetails = CustomUserDetails.create(user);
        String accessToken = tokenProvider.generateToken(
                new UsernamePasswordAuthenticationToken(userDetails, null, userDetails.getAuthorities())
        );

        // Rotation: token cũ bị thu hồi ngay và client nhận một refresh token mới.
        token.setRevoked(true);
        CreatedRefreshToken rotatedToken = createRefreshToken(user);

        // Trả access token mới kèm refresh token mới; token cũ không còn dùng lại được.
        return TokenResponse.builder()
                .accessToken(accessToken)
                .refreshToken(rotatedToken.rawToken())
                .tokenType("Bearer")
                .build();
    }

    /**
     * QUY TRÌNH ĐĂNG XUẤT (LOGOUT)
     * Backend không thể thò tay vào máy tính của khách hàng để xóa Access Token của họ.
     * Cách duy nhất Backend có thể làm là "Phế võ công" (Revoke) cái Refresh Token trong Database.
     * Nhờ vậy, khi Access Token của khách hàng hết hạn, họ sẽ không thể dùng Refresh Token để xin thẻ mới nữa => Ép văng ra ngoài.
     */
    @Transactional
    public void logout(Long userId) {
        User user = userRepository.findByIdForUpdate(userId)
                .orElseThrow(() -> new AppException(ErrorCode.USER_NOT_FOUND));
        refreshTokenRepository.revokeAllUserTokens(user);
    }

    private String generateSecureToken() {
        byte[] randomBytes = new byte[32];
        SECURE_RANDOM.nextBytes(randomBytes);
        return Base64.getUrlEncoder().withoutPadding().encodeToString(randomBytes);
    }

    private String hashToken(String rawToken) {
        try {
            byte[] digest = MessageDigest.getInstance("SHA-256")
                    .digest(rawToken.getBytes(StandardCharsets.UTF_8));
            return HexFormat.of().formatHex(digest);
        } catch (NoSuchAlgorithmException e) {
            throw new IllegalStateException("JVM không hỗ trợ SHA-256", e);
        }
    }

    private String normalizeEmail(String email) {
        return email.trim().toLowerCase(Locale.ROOT);
    }

    private record CreatedRefreshToken(String rawToken) {
    }
}
