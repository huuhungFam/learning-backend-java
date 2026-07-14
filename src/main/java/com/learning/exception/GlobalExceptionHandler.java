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


/*
Trong Java (và đặc biệt là Spring Boot), HttpServletRequest là một khái niệm vô cùng quan trọng. Bạn có thể hiểu như sau:

1. Phép ẩn dụ: "Bưu kiện gửi đến nhà bạn"
Khi Frontend (hoặc Postman) bấm nút Gửi (Send) một API lên Server, nó không chỉ gửi mỗi cục dữ liệu JSON mà gửi nguyên 1
Bưu kiện (HTTP Request).
Bưu kiện này chứa rất nhiều thứ:
    -Tên người nhận (Đường dẫn): Ví dụ /api/v1/orders
    -Phương thức gửi (HTTP Method): Gửi thường (GET) hay gửi hỏa tốc bọc kín (POST).
    -Tem mác, giấy tờ hải quan (Headers): Chứa Token JWT, chứa loại ngôn ngữ trình duyệt đang dùng, loại máy tính
        đang dùng (User-Agent).
    -Địa chỉ người gửi (IP Address): Để biết ai đang gửi đến.
    -Ruột hàng hóa (Body): Chính là cục JSON { "productId": 1 }.
Và HttpServletRequest chính là cái Bưu kiện đó khi nó đã nằm gọn trong tay của Server (Java)!

2. Spring Boot đã giấu nó đi như thế nào?
Bình thường, Spring Boot là một "người hầu" rất chu đáo. Nó tự động bóc cái Bưu kiện đó ra, lấy cục JSON nhét vào @RequestBody,
lấy cái mã số trên URL nhét vào @PathVariable, nên ở tầng Controller bạn hiếm khi phải tận tay sờ vào cái HttpServletRequest.

Ví dụ:
    // Spring Boot tự động bóc ruột hàng hóa đưa cho bạn qua chữ @RequestBody
    public ResponseEntity<?> createOrder(@RequestBody OrderRequest request)

Spring Boot có thể tự bóc và dâng tận tay cho bạn thông qua các Annotation sau:
    -Lấy Body (JSON): Dùng @RequestBody
    -Lấy số trên đường dẫn (ví dụ /users/5): Dùng @PathVariable
    -Lấy tham số sau dấu hỏi (ví dụ ?page=2&size=10): Dùng @RequestParam
    -Lấy giấy tờ hải quan (Header): Dùng @RequestHeader("Authorization")
    -Lấy Cookie: Dùng @CookieValue("session_id")
Nếu bạn dùng các Annotation trên, bạn KHÔNG CẦN phải khai báo HttpServletRequest nữa.

3. Vậy khi nào ta phải tận tay gọi HttpServletRequest ra?
    -Lấy những thứ "hiếm" mà Spring Boot không có Annotation hỗ trợ: Ví dụ bạn muốn biết Địa chỉ IP mạng của thằng
    đang gọi API để khóa mỏ nó lại vì nó spam. Spring không có @RequestIp đâu, bạn bắt buộc phải móc từ cục tổng ra:
        String ip = request.getRemoteAddr();

    -Đứng canh gác ở cổng ngoài cùng (Filter/Interceptor): Nhìn lại dự án của chúng ta, file JwtAuthenticationFilter là
    "ông bảo vệ" đứng ở tít ngoài cổng, lúc này Request còn chưa thèm đi vào trong tòa nhà (Controller). Ở ngoài cổng
    thì làm gì có các Annotation @RequestBody hay @RequestHeader để mà xài! Ở đây, ông bảo vệ bắt buộc phải tự tay cầm
    cái bưu kiện tổng (HttpServletRequest) lên, rạch ra và moi cái Header chứa Token:
        String header = request.getHeader("Authorization");

    -Ở Bệnh viện tổng (GlobalExceptionHandler): Lúc code bị ném ra lỗi (Exception), luồng chạy đã văng khỏi Controller
    rồi. Mấy cái biến bóc sẵn như @RequestBody bay mất tiêu hết. Lúc này, ở Bệnh viện, để ghi vào sổ Log (nhật ký)
    xem bệnh nhân ngã ở đoạn đường nào, ta phải lôi cái bưu kiện gốc request ra để lấy lại địa chỉ request.getRequestURI().

Ví dụ 1: Trong file GlobalExceptionHandler.java Bạn sẽ thấy mình viết thế này:
    public ResponseEntity<ApiResponse<Void>> handleAppException(AppException e, HttpServletRequest request) {
        // In ra màn hình console đen thui đường dẫn bị lỗi
        log.warn("AppException xảy ra tại [{}]: {}", request.getRequestURI(), e.getMessage());
    }
Ở đây, ta dùng request.getRequestURI() để moi cái đường dẫn (ví dụ: /api/v1/auth/login) từ bưu kiện ra.
Nhờ đó log in ra sẽ biết chính xác user đang gọi API nào thì bị lỗi.

Ví dụ 2: Lấy Token ra để kiểm tra bảo mật Trong file JwtAuthenticationFilter, bạn bắt buộc phải nhận cái
HttpServletRequest, sau đó lục lọi trong đống giấy tờ hải quan (Header) để tìm cái Token:
    String bearerToken = request.getHeader("Authorization");

Ví dụ 3: Lấy IP để block Spam
    String userIp = request.getRemoteAddr(); // Trả về IP của khách hàng
    // Nếu thấy IP này gọi API quá 100 lần/giây thì khóa mỏ nó lại!

Tóm lại: HttpServletRequest là đại diện cho TOÀN BỘ CHUYẾN XE chở dữ liệu từ khách hàng lên Server. Bạn có thể lục lọi
mọi ngóc ngách của chuyến xe đó (từ IP, Header, đến Body) thông qua đối tượng này.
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
        // Lấy bộ từ điển lỗi (ErrorCode) được nhét bên trong AppException.
        // Line dưới có thể bỏ qua và ở những chỗ khác có thể thay thế bằng e.getErrorCode()....() .
        // Nhưng khi thêm line dưới giúp tránh lặp lại code dài dòng và khi lưu ra 1 biến tạm thì tối ưu hóa bộ nhớ và đọc code.

        /*
        1.Java không cho phép throw một cái Enum
        chữ throw chỉ được phép ném ra một Đối tượng (Object) thuộc họ hàng nhà Exception hoặc Throwable

        2.Sự ra đời của "Chiếc xe tải" AppException
        Vì Java bắt ép phải ném ra một Exception, nên chúng ta bắt buộc phải tạo ra một class có tên là AppException
        kế thừa từ RuntimeException.

        Bạn hãy tưởng tượng:
        + ErrorCode chính là "Kiện hàng" (Chứa 3 thông tin: mã số 404, chữ "AUTH_1001", thông báo "User không tồn tại").
        + AppException chính là "Chiếc xe tải" dùng để vận chuyển kiện hàng đó.
        => Lệnh ném lỗi ở tầng Service thực chất là việc bạn chất kiện hàng lên xe tải và đạp ga
        Khi chiếc xe tải văng qua các tầng code và rơi vào lưới bắt lỗi GlobalExceptionHandler, thứ mà cái lưới này túm
        được là chiếc xe tải AppException e, chứ nó không hề biết bên trong xe đang chở cái gì!
        Lúc này, bạn đang cầm cái xe tải (e). Để biết được lỗi cụ thể là 404 hay 400, "User không tồn tại" hay "Sản phẩm hết hàng",
        bạn bắt buộc phải mở nắp thùng xe tải ra để lấy kiện hàng bên trong bằng line ở dưới
        */
        ErrorCode errorCode = e.getErrorCode();
        
        // In ra màn hình console đen thui để Dev/Admin biết đường fix
        log.warn("AppException xảy ra tại [{}]: {}", request.getRequestURI(), e.getMessage());

        // Ưu tiên lấy thông báo custom (nếu có truyền vào), không thì lấy thông báo mặc định của Enum
        String message = e.getCustomMessage() != null ? e.getCustomMessage() : errorCode.getMessage();

        // Gói lại thành cục JSON thống nhất (ApiResponse) rồi trả về cho Frontend
        // Nếu muốn gộp chung thành một dòng return y hệt như ở tầng Controller thì hoàn toàn được và code vẫn chạy đúng 100%.
        // Việc tách riêng bước khởi tạo ApiResponse ra thành một biến độc lập trước khi return là vì đi làm thực tế
        // (Clean Code & Debugging):
        /*
        * 1. Phục vụ cho việc gỡ lỗi (Debug) dễ dàng hơn
            GlobalExceptionHandler là "Bệnh viện" của hệ thống. Khi API bị lỗi, chỗ này là nơi lập trình viên phải nhảy vào để
            * kiểm tra xem rốt cuộc nguyên nhân là gì.
            Khi bạn tách ra thành 1 biến response, bạn có thể dễ dàng đặt một dấu chấm đỏ (Breakpoint) ở ngay cái dòng return.
            * Lúc code dừng lại, bạn chỉ việc rê chuột vào chữ response để xem trước xem cấu trúc JSON chuẩn bị trả về cho
            * Frontend trông như thế nào, chữ tiếng Việt có bị lỗi font không, mã code có đúng số 404 không. Nếu bạn gộp
            * chung một cục vào chữ return, việc "soi" từng giá trị bên trong lúc debug sẽ khó khăn hơn nhiều.

          2. Logic xử lý lỗi phức tạp hơn Controller (Tính dễ đọc)
            Ở các Controller, đó là "Luồng màu hồng" (Happy Path) - dữ liệu cứ thế đi thẳng từ Service ra
            ngoài nên câu lệnh rất đơn giản, gộp 1 dòng cho gọn.

            Nhưng ở ExceptionHandler, trước khi xây dựng cái phản hồi, ta phải xử lý một mớ logic nhùng nhằng:
                Lôi cái Enum ra (e.getErrorCode())
                In log cảnh báo màu đỏ ra màn hình (log.warn(...))
                Dùng toán tử 3 ngôi kiểm tra xem nên xài câu thông báo tùy biến hay thông báo mặc định (String message = ... ? ... : ...)
                Sau khi xử lý xong đống logic lằng nhằng đó, việc "đóng gói" nó vào một cái hộp ApiResponse tĩnh lặng riêng biệt,rồi mới bưng cái hộp đó
                đem đi trả (return) sẽ giúp đoạn code trông thoáng mắt, rành mạch và dễ hiểu hơn một khối
                code lồng ghép chằng chịt vào nhau.
*/
        ApiResponse<Void> response = ApiResponse.<Void>builder()
                .status(errorCode.getStatusCode())
                .message(message)
                // Ép kiểu String cho code để Frontend lấy đúng định dạng (VD: "AUTH_1001")
                .code(errorCode.getCode())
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
