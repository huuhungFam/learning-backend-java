import os

base_dir = r"c:\CODING\Hojc\learning_spring_code+doc\src\main\java\com\learning"

files = {
    "common/dto/PageResponse.java": """package com.learning.common.dto;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;
import org.springframework.data.domain.Page;

import java.util.List;

/**
 * Class bọc dữ liệu trả về cho các API có phân trang.
 * Thay vì trả về đối tượng Page của Spring Data JPA (có quá nhiều trường thừa),
 * ta dùng class này để lược bỏ bớt, chỉ giữ lại các thông tin cần thiết nhất cho Frontend.
 */
@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class PageResponse<T> {
    private List<T> content;        // Danh sách dữ liệu của trang hiện tại
    private int page;               // Trang hiện tại (đã được +1 để dễ nhìn với user)
    private int size;               // Số phần tử trên 1 trang
    private long totalElements;     // Tổng số lượng phần tử trên toàn DB
    private int totalPages;         // Tổng số trang
    private boolean last;           // Cờ đánh dấu đây có phải trang cuối cùng không

    // Hàm tiện ích để chuyển đổi từ đối tượng Page của Spring sang PageResponse của mình
    public static <T> PageResponse<T> of(Page<T> page) {
        return PageResponse.<T>builder()
                .content(page.getContent())
                .page(page.getNumber() + 1) // Để client dễ hiểu, 1-based thay vì 0-based
                .size(page.getSize())
                .totalElements(page.getTotalElements())
                .totalPages(page.getTotalPages())
                .last(page.isLast())
                .build();
    }
}
""",
    "exception/BusinessException.java": """package com.learning.exception;

/**
 * Exception dùng cho các lỗi nghiệp vụ chung.
 * Ví dụ: Sản phẩm ngừng kinh doanh, Kho không đủ hàng.
 */
public class BusinessException extends RuntimeException {
    public BusinessException(String message) {
        super(message);
    }
}
""",
    "exception/ResourceNotFoundException.java": """package com.learning.exception;

/**
 * Exception ném ra khi cố gắng tìm một bản ghi không tồn tại trong DB.
 * Ví dụ: Tìm User ID 9999 nhưng không có. Sẽ bị GlobalExceptionHandler bắt và trả về mã lỗi 404 (Not Found).
 */
public class ResourceNotFoundException extends RuntimeException {
    public ResourceNotFoundException(String message) {
        super(message);
    }
}
""",
    "exception/BadRequestException.java": """package com.learning.exception;

/**
 * Exception ném ra khi dữ liệu đầu vào không hợp lệ hoặc sai logic cơ bản.
 * Sẽ trả về mã lỗi 400 (Bad Request).
 */
public class BadRequestException extends RuntimeException {
    public BadRequestException(String message) {
        super(message);
    }
}
""",
    "exception/UnauthorizedException.java": """package com.learning.exception;

/**
 * Exception ném ra khi người dùng chưa đăng nhập hoặc token đã hết hạn / không hợp lệ.
 * Trả về lỗi 401 (Unauthorized).
 */
public class UnauthorizedException extends RuntimeException {
    public UnauthorizedException(String message) {
        super(message);
    }
}
""",
    "exception/ForbiddenException.java": """package com.learning.exception;

/**
 * Exception ném ra khi người dùng ĐÃ ĐĂNG NHẬP nhưng không đủ quyền (Role) để xem tài nguyên.
 * Ví dụ: Role USER cố gắng xóa sản phẩm (chỉ ADMIN mới được làm). Sẽ trả về 403 (Forbidden).
 */
public class ForbiddenException extends RuntimeException {
    public ForbiddenException(String message) {
        super(message);
    }
}
""",
    "exception/GlobalExceptionHandler.java": """package com.learning.exception;

import com.learning.common.dto.ApiResponse;
import jakarta.servlet.http.HttpServletRequest;
import lombok.extern.slf4j.Slf4j;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.validation.FieldError;
import org.springframework.web.bind.MethodArgumentNotValidException;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

import java.time.LocalDateTime;
import java.util.HashMap;
import java.util.Map;

/**
 * @RestControllerAdvice biến class này thành một "Chiếc phễu" hứng toàn bộ Exception trong toàn hệ thống.
 * Bất cứ Controller nào bị lỗi, thay vì văng trang trắng, lỗi sẽ chui vào đây để được định dạng lại thành JSON chuẩn.
 */
@Slf4j // Khai báo Logger để ghi log lỗi
@RestControllerAdvice
public class GlobalExceptionHandler {

    // Bắt lỗi 404 Not Found
    @ExceptionHandler(ResourceNotFoundException.class)
    public ResponseEntity<ApiResponse<Void>> handleResourceNotFoundException(ResourceNotFoundException ex, HttpServletRequest request) {
        ApiResponse<Void> response = ApiResponse.<Void>builder()
                .timestamp(LocalDateTime.now())
                .status(HttpStatus.NOT_FOUND.value())
                .error(HttpStatus.NOT_FOUND.getReasonPhrase())
                .message(ex.getMessage()) // Trả về câu thông báo lỗi
                .path(request.getRequestURI())
                .build();
        return ResponseEntity.status(HttpStatus.NOT_FOUND).body(response);
    }

    // Bắt lỗi 400 Bad Request
    @ExceptionHandler(BadRequestException.class)
    public ResponseEntity<ApiResponse<Void>> handleBadRequestException(BadRequestException ex, HttpServletRequest request) {
        ApiResponse<Void> response = ApiResponse.<Void>builder()
                .timestamp(LocalDateTime.now())
                .status(HttpStatus.BAD_REQUEST.value())
                .error(HttpStatus.BAD_REQUEST.getReasonPhrase())
                .message(ex.getMessage())
                .path(request.getRequestURI())
                .build();
        return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(response);
    }

    // Bắt lỗi 409 Conflict (Lỗi nghiệp vụ, VD: Hết hàng)
    @ExceptionHandler(BusinessException.class)
    public ResponseEntity<ApiResponse<Void>> handleBusinessException(BusinessException ex, HttpServletRequest request) {
        ApiResponse<Void> response = ApiResponse.<Void>builder()
                .timestamp(LocalDateTime.now())
                .status(HttpStatus.CONFLICT.value()) 
                .error(HttpStatus.CONFLICT.getReasonPhrase())
                .message(ex.getMessage())
                .path(request.getRequestURI())
                .build();
        return ResponseEntity.status(HttpStatus.CONFLICT).body(response);
    }

    // Bắt lỗi 401 Unauthorized
    @ExceptionHandler(UnauthorizedException.class)
    public ResponseEntity<ApiResponse<Void>> handleUnauthorizedException(UnauthorizedException ex, HttpServletRequest request) {
        ApiResponse<Void> response = ApiResponse.<Void>builder()
                .timestamp(LocalDateTime.now())
                .status(HttpStatus.UNAUTHORIZED.value())
                .error(HttpStatus.UNAUTHORIZED.getReasonPhrase())
                .message(ex.getMessage())
                .path(request.getRequestURI())
                .build();
        return ResponseEntity.status(HttpStatus.UNAUTHORIZED).body(response);
    }

    // Bắt lỗi 403 Forbidden
    @ExceptionHandler(ForbiddenException.class)
    public ResponseEntity<ApiResponse<Void>> handleForbiddenException(ForbiddenException ex, HttpServletRequest request) {
        ApiResponse<Void> response = ApiResponse.<Void>builder()
                .timestamp(LocalDateTime.now())
                .status(HttpStatus.FORBIDDEN.value())
                .error(HttpStatus.FORBIDDEN.getReasonPhrase())
                .message(ex.getMessage())
                .path(request.getRequestURI())
                .build();
        return ResponseEntity.status(HttpStatus.FORBIDDEN).body(response);
    }

    // Bắt lỗi 401 do Spring Security ném ra khi không có Token hoặc Token sai
    @ExceptionHandler(org.springframework.security.core.AuthenticationException.class)
    public ResponseEntity<ApiResponse<Void>> handleAuthenticationException(Exception ex, HttpServletRequest request) {
        ApiResponse<Void> response = ApiResponse.<Void>builder()
                .timestamp(LocalDateTime.now())
                .status(HttpStatus.UNAUTHORIZED.value())
                .error(HttpStatus.UNAUTHORIZED.getReasonPhrase())
                .message("Xác thực thất bại. Vui lòng kiểm tra lại token.")
                .path(request.getRequestURI())
                .build();
        return ResponseEntity.status(HttpStatus.UNAUTHORIZED).body(response);
    }

    /**
     * Bắt lỗi Validation (Khi DTO gắn @Valid nhưng dữ liệu truyền lên không thỏa mãn).
     * Sẽ gom tất cả các lỗi của từng trường (field) và trả về trong một Map (fieldErrors).
     */
    @ExceptionHandler(MethodArgumentNotValidException.class)
    public ResponseEntity<ApiResponse<Void>> handleValidationExceptions(MethodArgumentNotValidException ex, HttpServletRequest request) {
        Map<String, String> errors = new HashMap<>();
        // Lặp qua danh sách các lỗi và đưa vào Map
        ex.getBindingResult().getAllErrors().forEach((error) -> {
            String fieldName = ((FieldError) error).getField();
            String errorMessage = error.getDefaultMessage();
            errors.put(fieldName, errorMessage);
        });

        ApiResponse<Void> response = ApiResponse.<Void>builder()
                .timestamp(LocalDateTime.now())
                .status(HttpStatus.BAD_REQUEST.value())
                .error("Validation Failed")
                .message("Dữ liệu đầu vào không hợp lệ")
                .path(request.getRequestURI())
                .fieldErrors(errors) // Đưa danh sách lỗi chi tiết vào response
                .build();

        return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(response);
    }

    /**
     * LƯỚI CUỐI CÙNG: Bắt toàn bộ các lỗi Exception chưa được dự trù (VD: NullPointerException, Rớt mạng DB).
     * Cực kỳ quan trọng để ngăn không cho rò rỉ mã nguồn (Stack Trace) ra ngoài trình duyệt.
     */
    @ExceptionHandler(Exception.class)
    public ResponseEntity<ApiResponse<Void>> handleGlobalException(Exception ex, HttpServletRequest request) {
        // Ghi Log lỗi để Dev mở server lên đọc và sửa
        log.error("Lỗi hệ thống không lường trước tại URL {}: ", request.getRequestURI(), ex);
        
        ApiResponse<Void> response = ApiResponse.<Void>builder()
                .timestamp(LocalDateTime.now())
                .status(HttpStatus.INTERNAL_SERVER_ERROR.value())
                .error(HttpStatus.INTERNAL_SERVER_ERROR.getReasonPhrase())
                // Chỉ báo cho User một câu chung chung để họ không hoang mang
                .message("Lỗi máy chủ nội bộ. Vui lòng thử lại sau.")
                .path(request.getRequestURI())
                .build();
        return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body(response);
    }
}
""",
    "config/AuditConfig.java": """package com.learning.config;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.data.domain.AuditorAware;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContextHolder;

import java.util.Optional;

/**
 * Cấu hình hệ thống Kiểm toán (Auditing) của JPA.
 * Tính năng này giúp tự động điền các cột created_by, updated_by mỗi khi lưu Entity.
 */
@Configuration
public class AuditConfig {

    @Bean
    public AuditorAware<String> auditorProvider() {
        return () -> {
            // Lấy thông tin user đang đăng nhập từ Spring Security Context
            Authentication authentication = SecurityContextHolder.getContext().getAuthentication();

            // Nếu user chưa đăng nhập hoặc là khách (anonymous), mặc định ghi là SYSTEM
            if (authentication == null || !authentication.isAuthenticated() || authentication.getPrincipal().equals("anonymousUser")) {
                return Optional.of("SYSTEM"); 
            }

            // Trả về tên (email) của User đang đăng nhập. JPA sẽ tự lấy tên này lưu vào cột created_by / updated_by
            return Optional.of(authentication.getName()); 
        };
    }
}
""",
    "config/OpenApiConfig.java": """package com.learning.config;

import io.swagger.v3.oas.annotations.OpenAPIDefinition;
import io.swagger.v3.oas.annotations.enums.SecuritySchemeIn;
import io.swagger.v3.oas.annotations.enums.SecuritySchemeType;
import io.swagger.v3.oas.annotations.info.Contact;
import io.swagger.v3.oas.annotations.info.Info;
import io.swagger.v3.oas.annotations.security.SecurityRequirement;
import io.swagger.v3.oas.annotations.security.SecurityScheme;
import org.springframework.context.annotation.Configuration;

/**
 * Cấu hình Swagger/OpenAPI để tạo giao diện test API trực quan.
 * Hỗ trợ hiển thị nút "Authorize" nhập JWT token.
 */
@Configuration
@OpenAPIDefinition(
        info = @Info(
                title = "Mini Order Management API",
                version = "1.0",
                description = "REST API cho hệ thống Mini Order Management",
                contact = @Contact(name = "Backend Learner")
        ),
        security = {
                // Đòi hỏi truyền Bearer Token cho mọi API
                @SecurityRequirement(name = "bearerAuth")
        }
)
@SecurityScheme(
        name = "bearerAuth",
        description = "JWT authentication",
        scheme = "bearer",
        type = SecuritySchemeType.HTTP,
        bearerFormat = "JWT",
        in = SecuritySchemeIn.HEADER // Đọc token từ HTTP Header
)
public class OpenApiConfig {
}
""",
    "common/entity/BaseAuditEntity.java": """package com.learning.common.entity;

import jakarta.persistence.Column;
import jakarta.persistence.EntityListeners;
import jakarta.persistence.MappedSuperclass;
import lombok.Getter;
import lombok.Setter;
import org.springframework.data.annotation.CreatedBy;
import org.springframework.data.annotation.CreatedDate;
import org.springframework.data.annotation.LastModifiedBy;
import org.springframework.data.annotation.LastModifiedDate;
import org.springframework.data.jpa.domain.support.AuditingEntityListener;

import java.time.LocalDateTime;

/**
 * Class nền tảng (Base class). Bất kỳ Entity nào (Product, Category...) kế thừa class này
 * đều sẽ tự động có 4 cột theo dõi mà không cần tự tay viết lại ở từng file.
 * 
 * @MappedSuperclass báo cho JPA biết đây không phải 1 bảng độc lập, mà là class cha để kế thừa thuộc tính.
 * @EntityListeners(AuditingEntityListener.class) kích hoạt cơ chế tự động theo dõi (Audit) của JPA.
 */
@Getter
@Setter
@MappedSuperclass
@EntityListeners(AuditingEntityListener.class)
public abstract class BaseAuditEntity {

    @CreatedDate // JPA sẽ tự gán thời điểm tạo khi insert
    @Column(name = "created_at", updatable = false)
    private LocalDateTime createdAt;

    @LastModifiedDate // JPA sẽ tự cập nhật thời điểm khi update
    @Column(name = "updated_at")
    private LocalDateTime updatedAt;

    @CreatedBy // JPA sẽ gọi hàm auditorProvider() trong AuditConfig để lấy ra tên người tạo
    @Column(name = "created_by", updatable = false)
    private String createdBy;

    @LastModifiedBy
    @Column(name = "updated_by")
    private String updatedBy;
}
"""
}

for rel_path, content in files.items():
    abs_path = os.path.join(base_dir, rel_path.replace("/", os.sep))
    os.makedirs(os.path.dirname(abs_path), exist_ok=True)
    with open(abs_path, "w", encoding="utf-8") as f:
        f.write(content)

print("Updated common and exception classes with comments.")
