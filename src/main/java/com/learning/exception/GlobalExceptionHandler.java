package com.learning.exception;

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
