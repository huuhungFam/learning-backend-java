package com.learning.exception;

import com.learning.common.dto.ApiResponse;
import jakarta.servlet.http.HttpServletRequest;
import lombok.extern.slf4j.Slf4j;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.AuthenticationException;
import org.springframework.validation.FieldError;
import org.springframework.web.bind.MethodArgumentNotValidException;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

import java.time.LocalDateTime;
import java.util.HashMap;
import java.util.Map;

/**
 * Phễu hứng toàn bộ Exception trong toàn hệ thống.
 * Sau khi Refactor sang Enum, file này trở nên cực kỳ ngắn gọn vì chỉ cần bắt duy nhất 1 class AppException!
 */
@Slf4j
@RestControllerAdvice
public class GlobalExceptionHandler {

    /**
     * Bắt TẤT CẢ các lỗi Logic Nghiệp vụ (được Developer chủ động ném ra thông qua AppException)
     */
    @ExceptionHandler(AppException.class)
    public ResponseEntity<ApiResponse<Void>> handleAppException(AppException ex, HttpServletRequest request) {
        ErrorCode errorCode = ex.getErrorCode();
        
        ApiResponse<Void> response = ApiResponse.<Void>builder()
                .timestamp(LocalDateTime.now())
                .status(errorCode.getStatusCode())
                .code(errorCode.getCode()) // Chứa Mã Lỗi Nội Bộ (VD: AUTH_1002) - Cực kỳ quan trọng
                .error(HttpStatus.valueOf(errorCode.getStatusCode()).getReasonPhrase())
                // Ưu tiên dùng dynamicMessage (nếu có truyền vào lúc throw), nếu không thì lấy message mặc định của Enum
                .message(ex.getDynamicMessage() != null ? ex.getDynamicMessage() : errorCode.getMessage())
                .path(request.getRequestURI())
                .build();
        return ResponseEntity.status(errorCode.getStatusCode()).body(response);
    }

    /**
     * Bắt lỗi 401 do Spring Security ném ra khi không có Token hoặc Token sai cấu trúc
     */
    @ExceptionHandler(AuthenticationException.class)
    public ResponseEntity<ApiResponse<Void>> handleAuthenticationException(Exception ex, HttpServletRequest request) {
        ErrorCode errorCode = ErrorCode.INVALID_TOKEN;
        
        ApiResponse<Void> response = ApiResponse.<Void>builder()
                .timestamp(LocalDateTime.now())
                .status(errorCode.getStatusCode())
                .code(errorCode.getCode())
                .error(HttpStatus.UNAUTHORIZED.getReasonPhrase())
                .message(errorCode.getMessage())
                .path(request.getRequestURI())
                .build();
        return ResponseEntity.status(HttpStatus.UNAUTHORIZED).body(response);
    }

    /**
     * Bắt lỗi Validation (Khi DTO gắn @Valid nhưng dữ liệu truyền lên không thỏa mãn).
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
                .fieldErrors(errors)
                .build();

        return ResponseEntity.status(errorCode.getStatusCode()).body(response);
    }

    /**
     * LƯỚI CUỐI CÙNG: Bắt toàn bộ các lỗi Exception chưa được dự trù (VD: NullPointerException).
     */
    @ExceptionHandler(Exception.class)
    public ResponseEntity<ApiResponse<Void>> handleGlobalException(Exception ex, HttpServletRequest request) {
        log.error("Lỗi hệ thống không lường trước tại URL {}: ", request.getRequestURI(), ex);
        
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
