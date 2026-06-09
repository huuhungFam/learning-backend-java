package com.learning.auth;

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
