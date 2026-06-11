import os

base_dir = r"c:\CODING\Hojc\learning_spring_code+doc\src\main\java\com\learning"

files = {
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
    private final CustomUserDetailsService customUserDetailsService;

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
                
                // BƯỚC 3: Thẻ thật! Đọc thông tin ID giấu bên trong thẻ.
                Long userId = tokenProvider.getUserIdFromJWT(jwt);

                // BƯỚC 4: Vào Database kiểm tra xem người này có thật sự tồn tại không (Lỡ bị khóa tài khoản hôm qua rồi thì sao?)
                UserDetails userDetails = customUserDetailsService.loadUserById(userId);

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
""",
    "exception/GlobalExceptionHandler.java": """package com.learning.exception;

import com.learning.common.dto.ApiResponse;
import jakarta.servlet.http.HttpServletRequest;
import lombok.extern.slf4j.Slf4j;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.AccessDeniedException;
import org.springframework.security.core.AuthenticationException;
import org.springframework.validation.FieldError;
import org.springframework.web.bind.MethodArgumentNotValidException;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

import java.time.LocalDateTime;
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
    public ResponseEntity<ApiResponse<Void>> handleAppException(AppException ex, HttpServletRequest request) {
        log.warn("Business Logic Error - Code: {}, Message: {}", ex.getErrorCode().getCode(), ex.getMessage());
        ErrorCode errorCode = ex.getErrorCode();
        
        // Trả về JSON bọc trong ApiResponse với đầy đủ thông số (Status HTTP, Mã Nội Bộ, Nội dung tiếng Việt)
        ApiResponse<Void> response = ApiResponse.<Void>builder()
                .timestamp(LocalDateTime.now())
                .status(errorCode.getStatusCode())
                .code(errorCode.getCode())
                .error(HttpStatus.valueOf(errorCode.getStatusCode()).getReasonPhrase())
                .message(ex.getDynamicMessage() != null ? ex.getDynamicMessage() : errorCode.getMessage())
                .path(request.getRequestURI())
                .build();
                
        return ResponseEntity.status(errorCode.getStatusCode()).body(response);
    }

    /**
     * BẮT LỖI XÁC THỰC (AUTHENTICATION EXCEPTION)
     * Spring Security sẽ ném lỗi này khi User gửi Token giả, sai mật khẩu, hoặc gọi API yêu cầu Token nhưng lại không có.
     */
    @ExceptionHandler(AuthenticationException.class)
    public ResponseEntity<ApiResponse<Void>> handleAuthenticationException(AuthenticationException ex, HttpServletRequest request) {
        log.warn("Authentication Error: Đăng nhập thất bại - Sai thông tin hoặc Token không hợp lệ");
        ErrorCode errorCode = ErrorCode.UNAUTHORIZED;
        
        ApiResponse<Void> response = ApiResponse.<Void>builder()
                .timestamp(LocalDateTime.now())
                .status(errorCode.getStatusCode())
                .code(errorCode.getCode())
                .error(HttpStatus.UNAUTHORIZED.getReasonPhrase())
                .message("Xác thực thất bại: " + ex.getMessage())
                .path(request.getRequestURI())
                .build();
                
        return ResponseEntity.status(HttpStatus.UNAUTHORIZED).body(response);
    }

    /**
     * BẮT LỖI KHÔNG CÓ QUYỀN TRUY CẬP (FORBIDDEN)
     * Xảy ra khi một người chỉ có quyền USER cố tình gọi vào API dành riêng cho ADMIN (như API Xóa Sản Phẩm).
     */
    @ExceptionHandler(AccessDeniedException.class)
    public ResponseEntity<ApiResponse<Void>> handleAccessDeniedException(AccessDeniedException ex, HttpServletRequest request) {
        log.warn("Authorization Error: Truy cập trái phép vào {}", request.getRequestURI());
        ErrorCode errorCode = ErrorCode.FORBIDDEN;
        
        ApiResponse<Void> response = ApiResponse.<Void>builder()
                .timestamp(LocalDateTime.now())
                .status(errorCode.getStatusCode())
                .code(errorCode.getCode())
                .error(HttpStatus.FORBIDDEN.getReasonPhrase())
                .message("Bạn không có quyền truy cập vào tài nguyên này")
                .path(request.getRequestURI())
                .build();
                
        return ResponseEntity.status(HttpStatus.FORBIDDEN).body(response);
    }

    /**
     * BẮT LỖI KIỂM TRA DỮ LIỆU ĐẦU VÀO (VALIDATION)
     * Khi người dùng nhập form đăng ký, gửi thiếu Email, hoặc tên quá ngắn. 
     * Spring Validation (@Valid) sẽ tự động ném ra MethodArgumentNotValidException.
     * Hàm này sẽ gắp TẤT CẢ các trường bị sai và gom lại thành một Map (Tên trường bị sai -> Lời nhắn lỗi).
     */
    @ExceptionHandler(MethodArgumentNotValidException.class)
    public ResponseEntity<ApiResponse<Void>> handleValidationExceptions(MethodArgumentNotValidException ex, HttpServletRequest request) {
        Map<String, String> errors = new HashMap<>();
        ex.getBindingResult().getAllErrors().forEach((error) -> {
            String fieldName = ((FieldError) error).getField();
            String errorMessage = error.getDefaultMessage();
            errors.put(fieldName, errorMessage);
        });

        ErrorCode errorCode = ErrorCode.INVALID_INPUT;

        ApiResponse<Void> response = ApiResponse.<Void>builder()
                .timestamp(LocalDateTime.now())
                .status(errorCode.getStatusCode())
                .code(errorCode.getCode())
                .error("Validation Failed")
                .message(errorCode.getMessage())
                .path(request.getRequestURI())
                .fieldErrors(errors) // Chứa danh sách các lỗi. VD: { "email": "Không được để trống" }
                .build();

        return ResponseEntity.status(errorCode.getStatusCode()).body(response);
    }

    /**
     * TẤM LƯỚI BẢO VỆ CUỐI CÙNG (CATCH-ALL EXCEPTION)
     * Dùng để hứng những lỗi MÀ CHÚNG TA KHÔNG LƯỜNG TRƯỚC ĐƯỢC (Ví dụ: Lỗi đứt kết nối Database, NullPointerException...).
     * Tránh việc Server chết ngang hoặc văng ra 1 cái trang trắng đầy code lỗi của Spring Boot lên màn hình người dùng.
     */
    @ExceptionHandler(Exception.class)
    public ResponseEntity<ApiResponse<Void>> handleGlobalException(Exception ex, HttpServletRequest request) {
        // Lỗi này rất nghiêm trọng, nên ta in ra toàn bộ StackTrace bằng log.error để Dev có thể dò lỗi
        log.error("HỆ THỐNG GẶP LỖI KHÔNG XÁC ĐỊNH TẠI {}:", request.getRequestURI(), ex);
        
        ErrorCode errorCode = ErrorCode.UNCATEGORIZED_EXCEPTION;

        ApiResponse<Void> response = ApiResponse.<Void>builder()
                .timestamp(LocalDateTime.now())
                .status(errorCode.getStatusCode())
                .code(errorCode.getCode())
                .error(HttpStatus.INTERNAL_SERVER_ERROR.getReasonPhrase())
                .message(errorCode.getMessage())
                .path(request.getRequestURI())
                .build();
                
        return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body(response);
    }
}
"""
}

for rel_path, content in files.items():
    abs_path = os.path.join(base_dir, rel_path.replace("/", os.sep))
    os.makedirs(os.path.dirname(abs_path), exist_ok=True)
    with open(abs_path, "w", encoding="utf-8") as f:
        f.write(content)

print("Updated Filter and ExceptionHandler with proper compilation fixes.")
