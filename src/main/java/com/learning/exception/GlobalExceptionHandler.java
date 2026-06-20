package com.learning.exception;

import com.learning.common.dto.ApiResponse;
import jakarta.servlet.http.HttpServletRequest;
import lombok.extern.slf4j.Slf4j;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.AccessDeniedException;
import org.springframework.validation.FieldError;
import org.springframework.web.bind.MethodArgumentNotValidException;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

import java.util.HashMap;
import java.util.Map;

/**
 * [TẦNG EXCEPTION - BỆNH VIỆN TRUNG ƯƠNG]
 * Bắt và xử lý TẤT CẢ các lỗi văng ra từ mọi nơi trong hệ thống, chuyển đổi chúng thành cục JSON (ApiResponse) gọn gàng.
 * 
 * Câu hỏi: Được sử dụng ở đâu và khi nào?
 * Trả lời: 
 * - ĐƯỢC SỬ DỤNG TRONG: Spring Boot sẽ TỰ ĐỘNG ngầm gọi đến class này. Bạn KHÔNG BAO GIỜ phải tự tay viết code gọi nó.
 * - KHI NÀO: Mỗi khi bất kỳ một Controller hay Service nào đó quăng ra một lỗi (Exception), luồng chạy sẽ bị ngắt 
 *   và rơi thẳng vào "Cái phễu" (RestControllerAdvice) này. Tùy xem lỗi văng ra là loại gì mà Spring sẽ điều hướng 
 *   đến cái hàm @ExceptionHandler tương ứng bên dưới để sơ cứu.
 */
@RestControllerAdvice
@Slf4j
public class GlobalExceptionHandler {

    /**
     * BẮT LỖI NGHIỆP VỤ CÓ CHỦ ĐÍCH (AppException)
     * Trường hợp: Service gọi lệnh 	hrow new AppException(ErrorCode...)
     */
    @ExceptionHandler(AppException.class)
    public ResponseEntity<ApiResponse<Void>> handleAppException(AppException e, HttpServletRequest request) {
        // Lấy bộ từ điển lỗi (ErrorCode) được nhét bên trong AppException
        ErrorCode errorCode = e.getErrorCode();
        
        // In ra màn hình console đen thui để Dev/Admin biết đường fix
        log.warn("AppException xảy ra tại [{}]: {}", request.getRequestURI(), e.getMessage());

        // Ưu tiên lấy thông báo custom (nếu có truyền vào), không thì lấy thông báo mặc định của Enum
        String message = e.getCustomMessage() != null ? e.getCustomMessage() : errorCode.getMessage();

        // Gói lại thành cục JSON thống nhất (ApiResponse) rồi trả về cho Frontend
        ApiResponse<Void> response = ApiResponse.<Void>builder()
                .status(errorCode.getStatusCode())
                .message(message)
                // Ép kiểu String cho code để Frontend lấy đúng định dạng (VD: "AUTH_1001")
                .data(null) 
                .build();

        return ResponseEntity.status(errorCode.getStatusCode()).body(response);
    }

    /**
     * BẮT LỖI VALIDATION DO NGƯỜI DÙNG NHẬP SAI (MethodArgumentNotValidException)
     * Trường hợp: Khi request gửi lên bị vướng các @NotBlank, @Size, @Email trong các file DTO (Request).
     */
    @ExceptionHandler(MethodArgumentNotValidException.class)
    public ResponseEntity<ApiResponse<Map<String, String>>> handleValidationException(MethodArgumentNotValidException e, HttpServletRequest request) {
        log.warn("Validation Error tại [{}]: {}", request.getRequestURI(), e.getMessage());

        // Gom tất cả các lỗi Validation (VD: name bị trống, giá bị âm) vào một cái Map (Từ điển)
        Map<String, String> errors = new HashMap<>();
        for (FieldError fieldError : e.getBindingResult().getFieldErrors()) {
            errors.put(fieldError.getField(), fieldError.getDefaultMessage());
        }

        // Trả về kèm danh sách lỗi đó trong lõi data
        ApiResponse<Map<String, String>> response = ApiResponse.<Map<String, String>>builder()
                .status(HttpStatus.BAD_REQUEST.value()) // HTTP 400: Lỗi do phía Client gửi bậy
                .message(ErrorCode.INVALID_INPUT.getMessage())
                .data(errors) // Data lúc này chứa danh sách các lỗi: {"name": "Không để trống", "price": "Phải lớn hơn 0"}
                .build();

        return ResponseEntity.badRequest().body(response);
    }

    /**
     * BẮT LỖI THIẾU QUYỀN (AccessDeniedException)
     * Trường hợp: Cố tình gọi API của ADMIN trong khi thẻ JWT chỉ có quyền USER
     */
    @ExceptionHandler(AccessDeniedException.class)
    public ResponseEntity<ApiResponse<Void>> handleAccessDeniedException(AccessDeniedException e, HttpServletRequest request) {
        log.warn("Access Denied tại [{}]: {}", request.getRequestURI(), e.getMessage());
        
        // Cú bắt lỗi kinh điển của Security
        ApiResponse<Void> response = ApiResponse.<Void>builder()
                .status(ErrorCode.FORBIDDEN.getStatusCode()) // HTTP 403: Không có chìa khóa vào phòng này
                .message(ErrorCode.FORBIDDEN.getMessage())
                .build();

        return ResponseEntity.status(HttpStatus.FORBIDDEN).body(response);
    }

    /**
     * BẮT TẤT CẢ CÁC LỖI CÒN LẠI (Exception)
     * Trường hợp: Đứt cáp mạng, Tràn RAM, NullPointerException do Dev code ẩu...
     * Lưu ý: Hàm này luôn để ở cuối cùng, đóng vai trò như lưới vớt rác chót.
     */
    @ExceptionHandler(Exception.class)
    public ResponseEntity<ApiResponse<Void>> handleGlobalException(Exception e, HttpServletRequest request) {
        // Dùng log.error thay vì log.warn vì đây là những lỗi RẤT NGHIÊM TRỌNG, nằm ngoài tầm kiểm soát
        log.error("LỖI HỆ THỐNG CHƯA BẮT ĐƯỢC tại [{}]: ", request.getRequestURI(), e);

        ApiResponse<Void> response = ApiResponse.<Void>builder()
                .status(ErrorCode.UNCATEGORIZED_EXCEPTION.getStatusCode()) // HTTP 500: Lỗi Server
                .message(ErrorCode.UNCATEGORIZED_EXCEPTION.getMessage())
                .build();

        return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body(response);
    }
}
