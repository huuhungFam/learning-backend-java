import os

base_dir = r"c:\CODING\Hojc\learning_spring_code+doc\src\main\java\com\learning"

files = {
    "auth/AuthService.java": """package com.learning.auth;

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
    
    // PasswordEncoder dùng để băm (Hash) mật khẩu bằng thuật toán BCrypt. Tuyệt đối không lưu mật khẩu dạng Text-thô.
    private final PasswordEncoder passwordEncoder;
    private final JwtTokenProvider tokenProvider;
    private final RefreshTokenRepository refreshTokenRepository;

    // Lấy thời gian sống của Refresh Token từ file cấu hình application.yml
    @Value("${jwt.refreshExpiration}")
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
        // BCrypt sẽ tự động sinh ra một chuỗi "Muối" (Salt) ngẫu nhiên trộn vào mật khẩu.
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
        // BƯỚC 1: Spring Security tự động kiểm tra xem Email có tồn tại không, và Mật khẩu có khớp với chuỗi BCrypt trong DB không.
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
""",
    "exception/GlobalExceptionHandler.java": """package com.learning.exception;

import com.learning.common.dto.ApiResponse;
import jakarta.servlet.http.HttpServletRequest;
import lombok.extern.slf4j.Slf4j;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.AccessDeniedException;
import org.springframework.security.authentication.BadCredentialsException;
import org.springframework.web.bind.MethodArgumentNotValidException;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

import java.util.HashMap;
import java.util.Map;

/**
 * GLOBAL EXCEPTION HANDLER - NƠI HỘI TỤ MỌI LỖI CỦA HỆ THỐNG
 * 
 * Thay vì mỗi chỗ code đều phải dùng try-catch rối rắm để bắt lỗi, Spring Boot cho phép
 * tạo ra một "Tòa án tối cao" (@RestControllerAdvice). 
 * Bất cứ khi nào ở TẤT CẢ các file Service/Controller có ai dùng lệnh `throw new ...`,
 * Lỗi sẽ bị tóm dính tại đây, đóng gói lại thành 1 file JSON đẹp đẽ (ApiResponse) và trả về cho Frontend.
 * Điều này đảm bảo Frontend luôn nhận được chung 1 format dù là lỗi DB, lỗi logic hay lỗi đăng nhập.
 */
@RestControllerAdvice
@Slf4j
public class GlobalExceptionHandler {

    /**
     * BẮT LỖI NGHIỆP VỤ (APP EXCEPTION)
     * Đây là lỗi do CHÍNH CHÚNG TA chủ động ném ra. (Ví dụ: throw new AppException(ErrorCode.USER_NOT_FOUND)).
     * Chúng ta biết rõ lỗi gì đang xảy ra, nên ta sẽ moi các thông tin từ ErrorCode ra để in vào JSON.
     */
    @ExceptionHandler(AppException.class)
    public ResponseEntity<ApiResponse<Object>> handleAppException(AppException ex, HttpServletRequest request) {
        log.warn("Business Logic Error - Code: {}, Message: {}", ex.getErrorCode().getCode(), ex.getMessage());
        ErrorCode errorCode = ex.getErrorCode();
        
        // Trả về JSON bọc trong ApiResponse với đầy đủ thông số (Status HTTP, Mã Nội Bộ, Nội dung tiếng Việt)
        return ResponseEntity.status(errorCode.getStatusCode()).body(
                ApiResponse.error(errorCode.getStatusCode(), errorCode.getCode(), ex.getMessage(), request.getRequestURI())
        );
    }

    /**
     * BẮT LỖI KIỂM TRA DỮ LIỆU ĐẦU VÀO (VALIDATION)
     * Khi người dùng nhập form đăng ký, gửi thiếu Email, hoặc tên quá ngắn. 
     * Spring Validation (@Valid) sẽ tự động ném ra MethodArgumentNotValidException.
     * Hàm này sẽ gắp TẤT CẢ các trường bị sai và gom lại thành một Map (Tên trường bị sai -> Lời nhắn lỗi).
     */
    @ExceptionHandler(MethodArgumentNotValidException.class)
    public ResponseEntity<ApiResponse<Map<String, String>>> handleValidationException(MethodArgumentNotValidException ex, HttpServletRequest request) {
        log.warn("Validation Error: {}", ex.getMessage());
        
        // Chứa danh sách các lỗi. Ví dụ: { "email": "Không được để trống", "password": "Phải dài hơn 6 ký tự" }
        Map<String, String> errors = new HashMap<>();
        ex.getBindingResult().getFieldErrors().forEach(error ->
                errors.put(error.getField(), error.getDefaultMessage())
        );

        // Bọc vào ApiResponse, đặt mã HTTP 400 (Bad Request).
        return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(
                ApiResponse.error(
                        HttpStatus.BAD_REQUEST.value(),
                        "VALIDATION_ERROR",
                        "Dữ liệu đầu vào không hợp lệ",
                        errors,
                        request.getRequestURI()
                )
        );
    }

    /**
     * BẮT LỖI SAI MẬT KHẨU / TÀI KHOẢN KHI ĐĂNG NHẬP
     * Spring Security sẽ ném ra BadCredentialsException nếu User gõ sai Email hoặc Pass.
     */
    @ExceptionHandler(BadCredentialsException.class)
    public ResponseEntity<ApiResponse<Object>> handleBadCredentialsException(BadCredentialsException ex, HttpServletRequest request) {
        log.warn("Authentication Error: Đăng nhập thất bại - Sai thông tin");
        return ResponseEntity.status(HttpStatus.UNAUTHORIZED).body(
                ApiResponse.error(
                        HttpStatus.UNAUTHORIZED.value(),
                        ErrorCode.UNAUTHORIZED.getCode(),
                        "Email hoặc mật khẩu không chính xác",
                        request.getRequestURI()
                )
        );
    }

    /**
     * BẮT LỖI KHÔNG CÓ QUYỀN TRUY CẬP (FORBIDDEN)
     * Xảy ra khi một người chỉ có quyền USER cố tình gọi vào API dành riêng cho ADMIN (như API Xóa Sản Phẩm).
     */
    @ExceptionHandler(AccessDeniedException.class)
    public ResponseEntity<ApiResponse<Object>> handleAccessDeniedException(AccessDeniedException ex, HttpServletRequest request) {
        log.warn("Authorization Error: Truy cập trái phép vào {}", request.getRequestURI());
        return ResponseEntity.status(HttpStatus.FORBIDDEN).body(
                ApiResponse.error(
                        HttpStatus.FORBIDDEN.value(),
                        ErrorCode.FORBIDDEN.getCode(),
                        "Bạn không có quyền truy cập vào tài nguyên này",
                        request.getRequestURI()
                )
        );
    }

    /**
     * TẤM LƯỚI BẢO VỆ CUỐI CÙNG (CATCH-ALL EXCEPTION)
     * Dùng để hứng những lỗi MÀ CHÚNG TA KHÔNG LƯỜNG TRƯỚC ĐƯỢC (Ví dụ: Lỗi đứt kết nối Database, NullPointerException...).
     * Tránh việc Server chết ngang hoặc văng ra 1 cái trang trắng đầy code lỗi của Spring Boot lên màn hình người dùng.
     */
    @ExceptionHandler(Exception.class)
    public ResponseEntity<ApiResponse<Object>> handleGlobalException(Exception ex, HttpServletRequest request) {
        // Lỗi này rất nghiêm trọng, nên ta in ra toàn bộ StackTrace bằng log.error để Dev có thể dò lỗi
        log.error("HỆ THỐNG GẶP LỖI KHÔNG XÁC ĐỊNH:", ex);
        return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body(
                ApiResponse.error(
                        HttpStatus.INTERNAL_SERVER_ERROR.value(),
                        ErrorCode.UNCATEGORIZED_EXCEPTION.getCode(),
                        "Hệ thống đang bảo trì hoặc gặp sự cố, vui lòng thử lại sau!",
                        request.getRequestURI()
                )
        );
    }
}
""",
    "security/JwtAuthenticationFilter.java": """package com.learning.security;

import jakarta.servlet.FilterChain;
import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.lang.NonNull;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.web.authentication.WebAuthenticationDetailsSource;
import org.springframework.stereotype.Component;
import org.springframework.util.StringUtils;
import org.springframework.web.filter.OncePerRequestFilter;

import java.io.IOException;

/**
 * BẢO VỆ CỬA KHẨU (JWT FILTER)
 * 
 * Lớp này giống như "Bác bảo vệ" đứng ở cổng của hệ thống API.
 * MỖI MỘT LẦN (OncePerRequestFilter) có ai đó gọi bất kỳ API nào, request đó đều phải đi qua cái phễu này trước tiên.
 * Nhiệm vụ của nó: Chặn xe lại, soi xem ông khách này có mang theo Tấm Thẻ Bài (JWT) không, 
 * thẻ đó có phải hàng thật không, và nếu thật thì ông này là ai.
 */
@Component
@RequiredArgsConstructor
@Slf4j
public class JwtAuthenticationFilter extends OncePerRequestFilter {

    private final JwtTokenProvider tokenProvider;
    private final UserDetailsService userDetailsService;

    /**
     * Hàm lõi xử lý mọi request đi qua.
     */
    @Override
    protected void doFilterInternal(
            @NonNull HttpServletRequest request,
            @NonNull HttpServletResponse response,
            @NonNull FilterChain filterChain
    ) throws ServletException, IOException {
        try {
            // BƯỚC 1: Lấy thẻ bài từ trong túi của khách (Lấy JWT từ HTTP Header)
            String jwt = getJwtFromRequest(request);

            // BƯỚC 2: Mày có thẻ thật không? Có bị làm giả không? Có hết hạn chưa?
            if (StringUtils.hasText(jwt) && tokenProvider.validateToken(jwt)) {
                
                // BƯỚC 3: Thẻ thật! Đọc thông tin Email giấu bên trong thẻ.
                String username = tokenProvider.getUsernameFromJWT(jwt);

                // BƯỚC 4: Vào Database kiểm tra xem người này có thật sự tồn tại không (Lỡ bị khóa tài khoản hôm qua rồi thì sao?)
                UserDetails userDetails = userDetailsService.loadUserByUsername(username);

                // BƯỚC 5: Đóng dấu giáp lai - Xác nhận người này hợp lệ và gán Quyền (Authorities) cho họ.
                UsernamePasswordAuthenticationToken authentication = new UsernamePasswordAuthenticationToken(
                        userDetails, null, userDetails.getAuthorities()
                );
                
                // Lưu thêm thông tin IP, Browser của người dùng vào vé
                authentication.setDetails(new WebAuthenticationDetailsSource().buildDetails(request));

                // BƯỚC 6: Trao thẻ vào tay Hệ Thống (Cất vào SecurityContextHolder)
                // Từ giây phút này trở đi, ở bất kỳ đâu trong dự án, ta cũng có thể gọi:
                // SecurityContextHolder.getContext().getAuthentication() để biết được "Đứa nào đang gọi hàm này vậy?".
                SecurityContextHolder.getContext().setAuthentication(authentication);
            }
        } catch (Exception ex) {
            // Nếu có ai cố tình hack, sửa chữ ký token, hoặc token hết hạn... thì tóm lại và in ra log.
            log.error("Lỗi xác thực người dùng trong Filter: {}", ex.getMessage());
            // LƯU Ý: Ở đây ta không throw lỗi văng ra ngoài, vì việc chặn cửa (Trả về 401/403) 
            // sẽ do cấu hình SecurityConfig đảm nhiệm ở bước tiếp theo.
        }

        // Dù thế nào đi nữa, vẫn phải mở barie cho Request đi tiếp vòng kiểm duyệt tiếp theo.
        filterChain.doFilter(request, response);
    }

    /**
     * HÀM NỘI BỘ: Cắt tỉa cái vé (JWT) cho sạch sẽ.
     * Quy chuẩn quốc tế (OAuth2) yêu cầu thẻ JWT khi gửi lên phải có chữ "Bearer " đứng đằng trước.
     * Ví dụ Header: "Authorization: Bearer eyJhbGciOiJIUzUxMiJ9..."
     * Hàm này sẽ kiểm tra xem Header có đúng chuẩn không, nếu đúng thì chặt bỏ chữ "Bearer " 
     * để lấy ra đúng chuỗi mã hóa "eyJhb..."
     */
    private String getJwtFromRequest(HttpServletRequest request) {
        String bearerToken = request.getHeader("Authorization");
        // Kiểm tra Token có tồn tại và có bắt đầu bằng "Bearer " không
        if (StringUtils.hasText(bearerToken) && bearerToken.startsWith("Bearer ")) {
            return bearerToken.substring(7); // Cắt 7 ký tự đầu đi
        }
        return null;
    }
}
"""
}

for rel_path, content in files.items():
    abs_path = os.path.join(base_dir, rel_path.replace("/", os.sep))
    os.makedirs(os.path.dirname(abs_path), exist_ok=True)
    with open(abs_path, "w", encoding="utf-8") as f:
        f.write(content)

print("Updated AuthService, GlobalExceptionHandler, JwtAuthenticationFilter with extensive context comments.")
