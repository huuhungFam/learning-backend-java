package com.learning.exception;

import com.learning.common.dto.ApiResponse;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.validation.ConstraintViolationException;
import lombok.extern.slf4j.Slf4j;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.AccessDeniedException;
import org.springframework.security.core.AuthenticationException;
import org.springframework.security.authentication.DisabledException;
import org.springframework.dao.DataIntegrityViolationException;
import org.springframework.http.converter.HttpMessageNotReadableException;
import org.springframework.web.HttpMediaTypeNotSupportedException;
import org.springframework.web.HttpRequestMethodNotSupportedException;
import org.springframework.web.bind.MissingServletRequestParameterException;
import org.springframework.validation.FieldError;
import org.springframework.web.method.annotation.MethodArgumentTypeMismatchException;
import org.springframework.web.bind.MethodArgumentNotValidException;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;
import org.springframework.web.servlet.resource.NoResourceFoundException;

import java.util.HashMap;
import java.util.Map;

/**
 * [TẦNG EXCEPTION - BỆNH VIỆN TRUNG ƯƠNG]
 * Chuẩn hóa exception trong luồng Spring MVC thành JSON ApiResponse.
 * Lỗi trong Filter phải được chuyển qua HandlerExceptionResolver; lỗi job/background không tự đi vào đây.
 *
 * Câu hỏi: Được sử dụng ở đâu và khi nào?
 * Trả lời:
 * - ĐƯỢC SỬ DỤNG TRONG: Spring Boot sẽ TỰ ĐỘNG ngầm gọi đến class này. Bạn KHÔNG BAO GIỜ phải tự tay viết code gọi nó.
 * - KHI NÀO: Mỗi khi bất kỳ một Controller hay Service nào đó quăng ra một lỗi (Exception), luồng chạy sẽ bị ngắt
 *   và rơi thẳng vào "Cái phễu" (RestControllerAdvice) này. Tùy xem lỗi văng ra là loại gì mà Spring sẽ điều hướng
 *   đến cái hàm @ExceptionHandler tương ứng bên dưới để sơ cứu.
 */


/*
 * HÌNH DUNG HttpServletRequest NHƯ MỘT BƯU KIỆN HTTP
 *
 * Một request không chỉ có JSON body. "Bưu kiện" còn chứa:
 * - Đường dẫn, ví dụ /api/v1/orders.
 * - HTTP method như GET hoặc POST.
 * - Header như Authorization, Content-Type và User-Agent.
 * - Cookie, query parameter, địa chỉ IP và body.
 *
 * Trong Controller, Spring thường bóc sẵn từng phần:
 * - @RequestBody lấy JSON body.
 * - @PathVariable lấy giá trị trong đường dẫn /users/{id}.
 * - @RequestParam lấy ?page=2&size=10.
 * - @RequestHeader và @CookieValue lấy header/cookie.
 * Vì vậy Controller thông thường không cần cầm cả HttpServletRequest.
 *
 * Khi nào cần dùng trực tiếp?
 * 1. Filter/Interceptor chạy trước Controller, ví dụ JWT filter đọc:
 *      request.getHeader("Authorization");
 * 2. Exception handler cần biết endpoint gây lỗi:
 *      request.getRequestURI();
 * 3. Hạ tầng cần metadata như IP:
 *      request.getRemoteAddr();
 *    Khi có reverse proxy, IP thật thường nằm trong forwarded header và phải cấu
 *    hình proxy tin cậy; không nên tự lấy IP rồi block spam bằng một câu if đơn giản.
 *
 * Tóm lại, annotation lấy từng món đã bóc sẵn; HttpServletRequest là toàn bộ
 * "bưu kiện" khi ta thật sự cần xem metadata ở tầng thấp hơn.
 */
@RestControllerAdvice
@Slf4j
public class GlobalExceptionHandler {

    /**
     * BẮT LỖI NGHIỆP VỤ CÓ CHỦ ĐÍCH (AppException)
     * Trường hợp: Service gọi lệnh throw new AppException(ErrorCode...)
     */
    @ExceptionHandler(AppException.class)
    public ResponseEntity<ApiResponse<Void>> handleAppException(AppException e, HttpServletRequest request) {
        /*
         * Java chỉ throw đối tượng thuộc Throwable, không throw trực tiếp enum.
         * Có thể hình dung ErrorCode là "kiện hàng" chứa HTTP status, internal
         * code và message; AppException là "xe vận chuyển" kiện hàng đi xuyên
         * qua các tầng. Handler nhận AppException rồi mở ra bằng getErrorCode().
         */
        ErrorCode errorCode = e.getErrorCode();

        // In ra màn hình console đen thui để Dev/Admin biết đường fix
        log.warn("AppException xảy ra tại [{}]: {}", request.getRequestURI(), e.getMessage());

        // Ưu tiên lấy thông báo custom (nếu có truyền vào), không thì lấy thông báo mặc định của Enum
        String message = e.getCustomMessage() != null ? e.getCustomMessage() : errorCode.getMessage();

        /*
         * Tách response thành biến để có thể đặt breakpoint và xem JSON sắp trả
         * về. Điều này chủ yếu phục vụ khả năng đọc/debug, không phải tối ưu bộ
         * nhớ. Viết thẳng trong return vẫn đúng nếu biểu thức còn ngắn và rõ.
         */
        ApiResponse<Void> response = ApiResponse.<Void>builder()
                .status(errorCode.getStatusCode())
                .message(message)
                // Ép kiểu String cho code để Frontend lấy đúng định dạng (VD: "AUTH_1001")
                .code(errorCode.getCode())
                .path(request.getRequestURI())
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
        // Không log e.getMessage(): binding error có thể chứa rejectedValue như password/raw token.
        log.warn("Validation Error tại [{}]: {} field error(s)",
                request.getRequestURI(), e.getBindingResult().getFieldErrorCount());

        // Gom tất cả các lỗi Validation (VD: name bị trống, giá bị âm) vào một cái Map (Từ điển)
        Map<String, String> errors = new HashMap<>();
        for (FieldError fieldError : e.getBindingResult().getFieldErrors()) {
            errors.put(fieldError.getField(), fieldError.getDefaultMessage());
        }

        // Trả danh sách lỗi trong fieldErrors để frontend gắn lỗi vào đúng input.
        ApiResponse<Map<String, String>> response = ApiResponse.<Map<String, String>>builder()
                .status(HttpStatus.BAD_REQUEST.value()) // HTTP 400: Lỗi do phía Client gửi bậy
                .code(ErrorCode.INVALID_INPUT.getCode())
                .message(ErrorCode.INVALID_INPUT.getMessage())
                .path(request.getRequestURI())
                .fieldErrors(errors)
                .build();

        return ResponseEntity.badRequest().body(response);
    }

    @ExceptionHandler(DisabledException.class)
    public ResponseEntity<ApiResponse<Void>> handleDisabledAccount(
            DisabledException e,
            HttpServletRequest request
    ) {
        ApiResponse<Void> response = ApiResponse.<Void>builder()
                .status(ErrorCode.ACCOUNT_DISABLED.getStatusCode())
                .code(ErrorCode.ACCOUNT_DISABLED.getCode())
                .message(ErrorCode.ACCOUNT_DISABLED.getMessage())
                .path(request.getRequestURI())
                .build();
        return ResponseEntity.status(HttpStatus.FORBIDDEN).body(response);
    }

    @ExceptionHandler(AuthenticationException.class)
    public ResponseEntity<ApiResponse<Void>> handleAuthenticationException(
            AuthenticationException e,
            HttpServletRequest request
    ) {
        log.warn("Authentication failed at [{}]: {}", request.getRequestURI(), e.getMessage());
        ApiResponse<Void> response = ApiResponse.<Void>builder()
                .status(ErrorCode.INVALID_CREDENTIALS.getStatusCode())
                .code(ErrorCode.INVALID_CREDENTIALS.getCode())
                .message(ErrorCode.INVALID_CREDENTIALS.getMessage())
                .path(request.getRequestURI())
                .build();
        return ResponseEntity.status(HttpStatus.UNAUTHORIZED).body(response);
    }

    @ExceptionHandler({
            MethodArgumentTypeMismatchException.class,
            HttpMessageNotReadableException.class,
            MissingServletRequestParameterException.class
    })
    public ResponseEntity<ApiResponse<Void>> handleInvalidRequest(Exception e, HttpServletRequest request) {
        log.warn("Invalid request at [{}]: {}", request.getRequestURI(), e.getClass().getSimpleName());
        ApiResponse<Void> response = ApiResponse.<Void>builder()
                .status(ErrorCode.INVALID_REQUEST.getStatusCode())
                .code(ErrorCode.INVALID_REQUEST.getCode())
                .message(ErrorCode.INVALID_REQUEST.getMessage())
                .path(request.getRequestURI())
                .build();
        return ResponseEntity.badRequest().body(response);
    }

    @ExceptionHandler(NoResourceFoundException.class)
    public ResponseEntity<ApiResponse<Void>> handleResourceNotFound(
            NoResourceFoundException e,
            HttpServletRequest request
    ) {
        return buildErrorResponse(ErrorCode.RESOURCE_NOT_FOUND, request);
    }

    @ExceptionHandler(HttpRequestMethodNotSupportedException.class)
    public ResponseEntity<ApiResponse<Void>> handleMethodNotAllowed(
            HttpRequestMethodNotSupportedException e,
            HttpServletRequest request
    ) {
        return buildErrorResponse(ErrorCode.METHOD_NOT_ALLOWED, request);
    }

    @ExceptionHandler(HttpMediaTypeNotSupportedException.class)
    public ResponseEntity<ApiResponse<Void>> handleUnsupportedMediaType(
            HttpMediaTypeNotSupportedException e,
            HttpServletRequest request
    ) {
        return buildErrorResponse(ErrorCode.UNSUPPORTED_MEDIA_TYPE, request);
    }

    @ExceptionHandler(ConstraintViolationException.class)
    public ResponseEntity<ApiResponse<Void>> handleConstraintViolation(
            ConstraintViolationException e,
            HttpServletRequest request
    ) {
        log.warn("Constraint violation at [{}]: {}", request.getRequestURI(), e.getMessage());
        ApiResponse<Void> response = ApiResponse.<Void>builder()
                .status(ErrorCode.INVALID_INPUT.getStatusCode())
                .code(ErrorCode.INVALID_INPUT.getCode())
                .message(e.getConstraintViolations().stream()
                        .findFirst()
                        .map(violation -> violation.getMessage())
                        .orElse(ErrorCode.INVALID_INPUT.getMessage()))
                .path(request.getRequestURI())
                .build();
        return ResponseEntity.badRequest().body(response);
    }

    @ExceptionHandler(DataIntegrityViolationException.class)
    public ResponseEntity<ApiResponse<Void>> handleDataIntegrityViolation(
            DataIntegrityViolationException e,
            HttpServletRequest request
    ) {
        log.warn("Data conflict at [{}]: {}", request.getRequestURI(), e.getMostSpecificCause().getMessage());
        ApiResponse<Void> response = ApiResponse.<Void>builder()
                .status(ErrorCode.DATA_CONFLICT.getStatusCode())
                .code(ErrorCode.DATA_CONFLICT.getCode())
                .message(ErrorCode.DATA_CONFLICT.getMessage())
                .path(request.getRequestURI())
                .build();
        return ResponseEntity.status(HttpStatus.CONFLICT).body(response);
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
                .code(ErrorCode.FORBIDDEN.getCode())
                .message(ErrorCode.FORBIDDEN.getMessage())
                .path(request.getRequestURI())
                .build();

        return ResponseEntity.status(HttpStatus.FORBIDDEN).body(response);
    }

    /**
     * BẮT TẤT CẢ CÁC LỖI CÒN LẠI (Exception)
     * Trường hợp: lỗi kết nối, NullPointerException hoặc Exception chưa có handler riêng.
     * Các JVM Error nghiêm trọng như OutOfMemoryError không thuộc Exception và
     * không nên được coi là lỗi HTTP thông thường có thể tiếp tục xử lý an toàn.
     * Đặt cuối để dễ đọc; Spring chọn handler theo loại exception, không theo thứ tự method trong file.
     */
    @ExceptionHandler(Exception.class)
    public ResponseEntity<ApiResponse<Void>> handleGlobalException(Exception e, HttpServletRequest request) {
        // Dùng log.error thay vì log.warn vì đây là những lỗi RẤT NGHIÊM TRỌNG, nằm ngoài tầm kiểm soát
        log.error("LỖI HỆ THỐNG CHƯA BẮT ĐƯỢC tại [{}]: ", request.getRequestURI(), e);

        ApiResponse<Void> response = ApiResponse.<Void>builder()
                .status(ErrorCode.UNCATEGORIZED_EXCEPTION.getStatusCode()) // HTTP 500: Lỗi Server
                .code(ErrorCode.UNCATEGORIZED_EXCEPTION.getCode())
                .message(ErrorCode.UNCATEGORIZED_EXCEPTION.getMessage())
                .path(request.getRequestURI())
                .build();

        return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body(response);
    }

    private ResponseEntity<ApiResponse<Void>> buildErrorResponse(
            ErrorCode errorCode,
            HttpServletRequest request
    ) {
        ApiResponse<Void> response = ApiResponse.<Void>builder()
                .status(errorCode.getStatusCode())
                .code(errorCode.getCode())
                .message(errorCode.getMessage())
                .path(request.getRequestURI())
                .build();
        return ResponseEntity.status(errorCode.getStatusCode()).body(response);
    }
}
