package com.learning.exception;

import lombok.Getter;

/**
 * [TẦNG EXCEPTION - BỘ TỪ ĐIỂN MÃ LỖI]
 * Enum chứa toàn bộ Mã lỗi Nội bộ (Internal Error Codes) của toàn hệ thống.
 * 
 * Câu hỏi: Được sử dụng ở đâu và khi nào?
 * Trả lời: 
 * - ĐƯỢC SỬ DỤNG TRONG: Các file Service (ví dụ: AuthService, OrderService) và Security Filters.
 * - KHI NÀO: Khi một logic kinh doanh bị vi phạm (Ví dụ: Tìm không thấy user, Đặt hàng nhưng kho hết hàng, Sai mật khẩu).
 *   Lúc đó ta sẽ ném lỗi bằng lệnh: throw new AppException(ErrorCode.USER_NOT_FOUND);
 * 
 * Lợi ích: Thay vì hard-code dòng chữ "Không tìm thấy user" ở hàng chục file, ta gom chung vào đây. 
 * Sếp muốn đổi thành "Người dùng không tồn tại", ta chỉ cần vào đây sửa 1 lần là xong.
 */
@Getter
public enum ErrorCode {
    
    // -- Lỗi chung (Common) --
    // Dùng trong GlobalExceptionHandler khi hệ thống dính lỗi Java rớt mạng, NullPointer... (không phải do logic mình code)
    UNCATEGORIZED_EXCEPTION(500, "SYS_5000", "Lỗi hệ thống không lường trước"),
    // Dùng trong GlobalExceptionHandler khi người dùng vi phạm @Valid (Ví dụ: để trống trường Name)
    INVALID_INPUT(400, "SYS_4000", "Dữ liệu đầu vào không hợp lệ"),

    // -- Lỗi Auth & Security --
    // Dùng ở AuthService (hàm login)
    USER_NOT_FOUND(404, "AUTH_1001", "Người dùng không tồn tại"),
    // Dùng ở AuthService (hàm register) khi email đã có người đăng ký
    EMAIL_ALREADY_EXISTS(400, "AUTH_1002", "Email đã được sử dụng"),
    ROLE_NOT_FOUND(404, "AUTH_1003", "Role không tồn tại trong DB"),
    // Dùng ở JwtAuthenticationFilter khi token gửi lên bị sai chữ ký hoặc rỗng
    INVALID_TOKEN(401, "AUTH_1004", "Xác thực thất bại. Vui lòng kiểm tra lại token."),
    // Dùng ở AuthService (hàm refreshToken)
    REFRESH_TOKEN_NOT_FOUND(401, "AUTH_1005", "Refresh token không tồn tại trong hệ thống!"),
    REFRESH_TOKEN_REVOKED(401, "AUTH_1006", "Refresh token đã bị thu hồi. Vui lòng đăng nhập lại."),
    REFRESH_TOKEN_EXPIRED(401, "AUTH_1007", "Refresh token đã hết hạn. Vui lòng đăng nhập lại"),
    // Dùng ở JwtAuthenticationEntryPoint khi user gọi API nội bộ mà quên đính kèm Token
    UNAUTHORIZED(401, "AUTH_1008", "Không có quyền truy cập (Chưa đăng nhập)"),
    // Dùng mặc định bởi Spring Security khi một USER bình thường cố tình gọi API của ADMIN
    FORBIDDEN(403, "AUTH_1009", "Không có quyền truy cập tài nguyên này (Sai Role)"),

    // -- Lỗi Category --
    // Dùng ở CategoryService (hàm getById, update, delete)
    CATEGORY_NOT_FOUND(404, "CAT_2001", "Không tìm thấy danh mục"),
    // Dùng ở CategoryService (hàm create, update) khi tạo trùng tên
    CATEGORY_ALREADY_EXISTS(400, "CAT_2002", "Tên danh mục đã tồn tại"),

    // -- Lỗi Product --
    PRODUCT_NOT_FOUND(404, "PROD_3001", "Không tìm thấy sản phẩm"),
    // Dùng ở OrderService (hàm create) khi cố mua sản phẩm đã ngừng bán
    PRODUCT_INACTIVE(409, "PROD_3002", "Sản phẩm đã ngừng kinh doanh"),
    // Dùng ở OrderService (hàm create) khi số lượng mua vượt quá số lượng trong kho
    OUT_OF_STOCK(409, "PROD_3003", "Sản phẩm không đủ số lượng trong kho"),

    // -- Lỗi Customer --
    CUSTOMER_NOT_FOUND(404, "CUST_4001", "Không tìm thấy khách hàng"),

    // -- Lỗi Order --
    ORDER_NOT_FOUND(404, "ORD_5001", "Không tìm thấy đơn hàng"),
    // Dùng ở OrderService (hàm updateStatus) khi Admin muốn khôi phục đơn hàng bị hủy nhưng kho đã cạn
    CANNOT_RESTORE_ORDER(409, "ORD_5002", "Không thể khôi phục đơn hàng vì sản phẩm không đủ số lượng trong kho");

    private final int statusCode; // Mã HTTP chuẩn (200, 400, 404, 500) giúp Frontend biết loại lỗi để hiển thị màu đỏ/vàng
    private final String code;    // Mã lỗi nội bộ (Ví dụ: AUTH_1002) giúp Frontend đa ngôn ngữ (i18n)
    private final String message; // Câu thông báo mặc định bằng tiếng Việt để đọc hiểu nhanh

    /**
     * TẠI SAO ENUM LẠI CẦN CONSTRUCTOR NÀY (ALL ARGUMENTS CONSTRUCTOR)?
     * - Bản chất Enum trong Java là một Class đặc biệt.
     * - Mỗi khi ta khai báo `USER_NOT_FOUND(404, "AUTH_1001", "...")` ở phía trên, bản chất là ta đang tạo ra một ĐỐI TƯỢNG (Instance)
     *   và truyền 3 giá trị đó vào Constructor.
     * - Nếu không có Constructor này, Java sẽ báo lỗi vì nó không biết cách gán số 404 vào biến `statusCode`,
     *   gán chữ "AUTH_1001" vào biến `code`, v.v.
     * 
     * Lưu ý: Constructor của Enum luôn luôn là `private` (kể cả khi bạn không ghi chữ private).
     * Lý do là vì Java không cho phép ai "đẻ" thêm hằng số Enum bằng lệnh `new ErrorCode(...)` ở bên ngoài.
     * Tất cả các giá trị (hằng số) phải được định nghĩa cứng ở trên cùng của file này.
     */
    ErrorCode(int statusCode, String code, String message) {
        this.statusCode = statusCode;
        this.code = code;
        this.message = message;
    }
}
