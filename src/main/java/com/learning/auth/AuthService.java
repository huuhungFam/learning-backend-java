package com.learning.auth;

import com.learning.exception.AppException;
import com.learning.exception.ErrorCode;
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
 * AuthService: Trái tim của toàn bộ hệ thống Xác thực và Phân quyền.
 * Mọi yêu cầu liên quan đến việc Đăng ký (Register), Đăng nhập (Login), 
 * Xin cấp lại Token (Refresh Token) và Đăng xuất (Logout) đều hội tụ về đây.
 *
 * Nếu bạn hiểu rõ file này, bạn sẽ nắm được 80% cách hoạt động của Spring Security + JWT.
 */
@Service
@RequiredArgsConstructor
public class AuthService {

    // AuthenticationManager là lớp cốt lõi của Spring Security để kiểm tra mật khẩu
    private final AuthenticationManager authenticationManager;
    private final UserRepository userRepository;
    private final RoleRepository roleRepository;
    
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
        // BƯỚC 1: Kiểm tra tính duy nhất. Email là định danh (Identifier) duy nhất của mỗi người.
        if (userRepository.existsByEmail(request.getEmail())) {
            throw new AppException(ErrorCode.EMAIL_ALREADY_EXISTS); // Quăng lỗi nếu email đã tồn tại
        }

        // BƯỚC 2: Khởi tạo thực thể User
        User user = new User();
        user.setEmail(request.getEmail());
        
        // BƯỚC 3: MÃ HÓA MẬT KHẨU (Bắt buộc). 
        // Argon2 sẽ tự động sinh ra một chuỗi "Muối" (Salt) ngẫu nhiên trộn vào mật khẩu.
        // Dù 2 user có cùng mật khẩu "123456", chuỗi hash trong DB vẫn hoàn toàn khác nhau.
        user.setPassword(passwordEncoder.encode(request.getPassword()));
        user.setFullName(request.getFullName());

        // BƯỚC 4: Gán Quyền (Role). Bất cứ ai đăng ký mới đều nhận quyền thấp nhất là "USER".
        // Để lên quyền "ADMIN", phải có người can thiệp trực tiếp vào Database.
        Role userRole = roleRepository.findByName("USER")
                .orElseThrow(() -> new AppException(ErrorCode.ROLE_NOT_FOUND));
        user.getRoles().add(userRole);

        // BƯỚC 5: Lưu xuống CSDL
        userRepository.save(user); 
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
                new UsernamePasswordAuthenticationToken(request.getEmail(), request.getPassword())
        );

        // BƯỚC 2: Nếu mật khẩu ĐÚNG, ta lấy thông tin người dùng ra.
        CustomUserDetails userDetails = (CustomUserDetails) authentication.getPrincipal();
        User user = userRepository.findById(userDetails.getId())
                .orElseThrow(() -> new AppException(ErrorCode.USER_NOT_FOUND));

        // BƯỚC 3: XÓA CÁC PHIÊN ĐĂNG NHẬP CŨ.
        // Tại sao phải làm vậy? Tránh việc 1 user đăng nhập ở 100 máy khác nhau tạo ra 100 cái RefreshToken làm rác Database.
        // Thu hồi toàn bộ để đảm bảo an toàn. (Logic này có thể thay đổi nếu bạn cho phép đăng nhập đa thiết bị).
        refreshTokenRepository.revokeAllUserTokens(user);
        
        // BƯỚC 4: TẠO THẺ BÀI
        // 4.1 Tạo thẻ ngắn hạn (Access Token) - Thường sống 1 tiếng. Dùng để mở cửa (gọi API).
        String jwt = tokenProvider.generateToken(authentication);
        
        // 4.2 Tạo thẻ dài hạn (Refresh Token) - Thường sống 30 ngày. Lưu thẳng vào Database.
        RefreshToken refreshToken = createRefreshToken(user);

        // BƯỚC 5: Gói gọn cả 2 thẻ này trả về cho Frontend (React/Vue).
        // Frontend sẽ cất Access Token vào Memory, và cất Refresh Token vào HttpOnly Cookie hoặc LocalStorage.
        return TokenResponse.builder()
                .accessToken(jwt)
                .refreshToken(refreshToken.getToken())
                .tokenType("Bearer")
                .build();
    }

    /**
     * HÀM NỘI BỘ: Tạo và lưu Refresh Token vào Database.
     * Dùng UUID để sinh ra 1 chuỗi dài cực kỳ ngẫu nhiên và không thể đoán được.
     */
    private RefreshToken createRefreshToken(User user) {
        RefreshToken refreshToken = new RefreshToken();
        refreshToken.setUser(user);
        refreshToken.setExpiryDate(LocalDateTime.now().plusNanos(refreshTokenDurationMs * 1000000));
        refreshToken.setToken(UUID.randomUUID().toString()); 
        return refreshTokenRepository.save(refreshToken);
    }

    /**
     * QUY TRÌNH GIA HÀN TOKEN (XIN CẤP LẠI ACCESS TOKEN MỚI)
     * Xảy ra khi Access Token (1 tiếng) bị hết hạn. Thay vì bắt khách hàng gõ lại Email/Pass,
     * Frontend sẽ âm thầm gọi hàm này, gửi Refresh Token lên để xin Access Token mới.
     */
    @Transactional
    public TokenResponse refreshToken(TokenRefreshRequest request) {
        String requestRefreshToken = request.getRefreshToken();

        // 1. Kiểm tra xem thẻ gia hạn này có thật sự tồn tại trong DB của chúng ta không?
        RefreshToken token = refreshTokenRepository.findByToken(requestRefreshToken)
                .orElseThrow(() -> new AppException(ErrorCode.REFRESH_TOKEN_NOT_FOUND));

        // 2. Kiểm tra thẻ này đã bị "Thu hồi" (Revoke) chưa?
        // Một thẻ bị thu hồi khi user chủ động nhấn Đăng xuất, hoặc khi tài khoản bị Admin khóa.
        if (token.isRevoked()) {
            throw new AppException(ErrorCode.REFRESH_TOKEN_REVOKED);
        }

        // 3. Kiểm tra Thời gian sống của thẻ (Hạn sử dụng).
        // Nếu cái thẻ 30 ngày này mà cũng hết hạn nốt, thì xin lỗi, bắt buộc phải Đăng nhập lại bằng Mật khẩu.
        if (token.getExpiryDate().compareTo(LocalDateTime.now()) < 0) {
            refreshTokenRepository.delete(token); // Tiện tay dọn dẹp rác luôn
            throw new AppException(ErrorCode.REFRESH_TOKEN_EXPIRED);
        }

        // 4. Nếu thẻ hợp lệ, tiến hành tạo một Access Token mới tinh.
        User user = token.getUser();
        String accessToken = tokenProvider.generateToken(
                new UsernamePasswordAuthenticationToken(CustomUserDetails.create(user), null, CustomUserDetails.create(user).getAuthorities())
        );

        // Trả về cho Frontend Access Token mới, và GIỮ NGUYÊN Refresh Token cũ (để Frontend dùng cho lần sau)
        return TokenResponse.builder()
                .accessToken(accessToken)
                .refreshToken(token.getToken()) 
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
        User user = userRepository.findById(userId)
                .orElseThrow(() -> new AppException(ErrorCode.USER_NOT_FOUND));
        refreshTokenRepository.revokeAllUserTokens(user);
    }
}
