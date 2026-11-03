// Package gom các class cùng nghiệp vụ; đường dẫn thư mục phản chiếu tên package.
package com.learning.mybatis.common;

// HttpServletRequest: dùng tên ngắn cho kiểu được sử dụng bên dưới.
import jakarta.servlet.http.HttpServletRequest;
// ConstraintViolationException: dùng tên ngắn cho kiểu được sử dụng bên dưới.
import jakarta.validation.ConstraintViolationException;
// Logger: dùng tên ngắn cho kiểu được sử dụng bên dưới.
import org.slf4j.Logger;
// LoggerFactory: dùng tên ngắn cho kiểu được sử dụng bên dưới.
import org.slf4j.LoggerFactory;
// DataIntegrityViolationException: dùng tên ngắn cho kiểu được sử dụng bên dưới.
import org.springframework.dao.DataIntegrityViolationException;
// HttpStatus: Các mã HTTP như 400, 401, 404.
import org.springframework.http.HttpStatus;
// ProblemDetail: Định dạng JSON lỗi.
import org.springframework.http.ProblemDetail;
// HttpMessageNotReadableException: dùng tên ngắn cho kiểu được sử dụng bên dưới.
import org.springframework.http.converter.HttpMessageNotReadableException;
// AccessDeniedException: dùng tên ngắn cho kiểu được sử dụng bên dưới.
import org.springframework.security.access.AccessDeniedException;
// HttpMediaTypeNotSupportedException: dùng tên ngắn cho kiểu được sử dụng bên dưới.
import org.springframework.web.HttpMediaTypeNotSupportedException;
// HttpRequestMethodNotSupportedException: dùng tên ngắn cho kiểu được sử dụng bên dưới.
import org.springframework.web.HttpRequestMethodNotSupportedException;
// MissingServletRequestParameterException: dùng tên ngắn cho kiểu được sử dụng bên dưới.
import org.springframework.web.bind.MissingServletRequestParameterException;
// MethodArgumentNotValidException: dùng tên ngắn cho kiểu được sử dụng bên dưới.
import org.springframework.web.bind.MethodArgumentNotValidException;
// ExceptionHandler: dùng tên ngắn cho kiểu được sử dụng bên dưới.
import org.springframework.web.bind.annotation.ExceptionHandler;
// RestControllerAdvice: dùng tên ngắn cho kiểu được sử dụng bên dưới.
import org.springframework.web.bind.annotation.RestControllerAdvice;
// MethodArgumentTypeMismatchException: dùng tên ngắn cho kiểu được sử dụng bên dưới.
import org.springframework.web.method.annotation.MethodArgumentTypeMismatchException;
// ResponseStatusException: Lỗi nghiệp vụ mang HTTP status.
import org.springframework.web.server.ResponseStatusException;
// NoResourceFoundException: dùng tên ngắn cho kiểu được sử dụng bên dưới.
import org.springframework.web.servlet.resource.NoResourceFoundException;

@RestControllerAdvice // Spring MVC đưa exception từ controller/service về đây để thống nhất JSON lỗi.
public class ApiExceptionHandler { // Khai báo class ApiExceptionHandler; các field giữ dữ liệu/dependency, các method định nghĩa hành vi.
    private static final Logger log = LoggerFactory.getLogger(ApiExceptionHandler.class); // SLF4J viết tay thay @Slf4j.
    @ExceptionHandler(ResponseStatusException.class) // Lỗi nghiệp vụ service chủ động ném.
    public ProblemDetail status(ResponseStatusException exception) { // Giữ HTTP status và thông báo nghiệp vụ do service chọn.
        return ProblemDetail.forStatusAndDetail(exception.getStatusCode(), exception.getReason()); // Giữ status và thông báo đã chọn.
    } // Kết thúc handler nghiệp vụ.
    @ExceptionHandler(DataIntegrityViolationException.class) // UNIQUE/FK/CHECK hoặc giới hạn cột tại DB bị vi phạm.
    public ProblemDetail conflict(DataIntegrityViolationException exception) { // Trả 409 cho vi phạm ràng buộc DB, không lộ SQL.
        return ProblemDetail.forStatusAndDetail(HttpStatus.CONFLICT, "Dữ liệu xung đột: kiểm tra giá trị trùng hoặc ràng buộc liên quan"); // Không đưa SQL hay tên bảng nội bộ vào API.
    } // Kết thúc handler xung đột.
    @ExceptionHandler(MethodArgumentNotValidException.class) // @Valid trên JSON body thất bại.
    public ProblemDetail body(MethodArgumentNotValidException exception) { // Trả 400 với field và lỗi validation đầu tiên.
        String detail = exception.getBindingResult().getFieldErrors().stream().map(error -> error.getField() + ": " + error.getDefaultMessage()).findFirst().orElse("Dữ liệu không hợp lệ"); // Hiển thị field và lỗi đầu tiên; không lộ rejectedValue.
        return ProblemDetail.forStatusAndDetail(HttpStatus.BAD_REQUEST, detail); // Trả 400 cùng lời giải thích để người gọi sửa input.
    } // Kết thúc handler body validation.
    @ExceptionHandler({ConstraintViolationException.class, MethodArgumentTypeMismatchException.class, HttpMessageNotReadableException.class, MissingServletRequestParameterException.class}) // Query/path/body sai kiểu hoặc thiếu tham số.
    public ProblemDetail invalid(Exception exception) { // Trả 400 cho body/query/path sai kiểu hoặc thiếu tham số.
        return ProblemDetail.forStatusAndDetail(HttpStatus.BAD_REQUEST, "Dữ liệu hoặc tham số không hợp lệ"); // Không biến lỗi nhập liệu thành 500.
    } // Kết thúc invalid.
    @ExceptionHandler(AccessDeniedException.class) // @PreAuthorize có thể ném lỗi từ tầng method trong MVC.
    public ProblemDetail forbidden(AccessDeniedException exception) { // Trả 403 khi người gọi thiếu quyền.
        return ProblemDetail.forStatusAndDetail(HttpStatus.FORBIDDEN, "Bạn không có quyền thực hiện thao tác"); // Phân biệt 403 với 401 thiếu danh tính.
    } // Kết thúc handler thiếu quyền.
    @ExceptionHandler(NoResourceFoundException.class) // Không có controller/static resource khớp URL.
    public ProblemDetail missing(NoResourceFoundException exception) { // Trả 404 khi không có endpoint.
        return ProblemDetail.forStatusAndDetail(HttpStatus.NOT_FOUND, "Không tìm thấy endpoint"); // Chuẩn hóa 404.
    } // Kết thúc handler endpoint thiếu.
    @ExceptionHandler(HttpRequestMethodNotSupportedException.class) // Đúng URL nhưng sai method HTTP.
    public ProblemDetail method(HttpRequestMethodNotSupportedException exception) { // Trả 405 khi URL không hỗ trợ HTTP method.
        return ProblemDetail.forStatusAndDetail(HttpStatus.METHOD_NOT_ALLOWED, "HTTP method không được hỗ trợ"); // Trả 405.
    } // Kết thúc handler method.
    @ExceptionHandler(HttpMediaTypeNotSupportedException.class) // Body gửi media type không được controller đọc.
    public ProblemDetail media(HttpMediaTypeNotSupportedException exception) { // Trả 415 khi Content-Type không được hỗ trợ.
        return ProblemDetail.forStatusAndDetail(HttpStatus.UNSUPPORTED_MEDIA_TYPE, "Content-Type không được hỗ trợ"); // Trả 415.
    } // Kết thúc handler media type.
    @ExceptionHandler(ArithmeticException.class) // Ví dụ cộng hoàn kho vượt giới hạn int.
    public ProblemDetail arithmetic(ArithmeticException exception) { // Trả 409 cho phép tính vượt giới hạn số.
        return ProblemDetail.forStatusAndDetail(HttpStatus.CONFLICT, "Giá trị tính toán vượt giới hạn cho phép"); // Transaction đã rollback trước khi handler trả response.
    } // Kết thúc handler tràn số.
    @ExceptionHandler(Exception.class) // Lưới cuối cho lỗi chưa dự kiến, không bao JVM Error.
    public ProblemDetail unexpected(Exception exception, HttpServletRequest request) { // Log lỗi gốc phía server và trả message 500 an toàn.
        log.error("Lỗi ngoài dự kiến tại {}", request.getRequestURI(), exception); // Server giữ stack trace để debug cùng requestId.
        return ProblemDetail.forStatusAndDetail(HttpStatus.INTERNAL_SERVER_ERROR, "Có lỗi hệ thống, hãy đối chiếu X-Request-Id với log"); // Không lộ stack trace ra client.
    } // Kết thúc fallback.
} // Kết thúc ApiExceptionHandler.

