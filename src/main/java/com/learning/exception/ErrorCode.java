package com.learning.exception;

import lombok.Getter;

/**
 * Enum chứa toàn bộ Mã lỗi Nội bộ (Internal Error Codes) của toàn hệ thống.
 * Quản lý tập trung tại đây giúp dễ dàng bảo trì và hỗ trợ Đa ngôn ngữ (i18n) cho Frontend.
 */
@Getter
public enum ErrorCode {
    
    // -- Lỗi chung (Common) --
    UNCATEGORIZED_EXCEPTION(500, "SYS_5000", "Lỗi hệ thống không lường trước"),
    INVALID_INPUT(400, "SYS_4000", "Dữ liệu đầu vào không hợp lệ"),

    // -- Lỗi Auth & Security --
    USER_NOT_FOUND(404, "AUTH_1001", "Người dùng không tồn tại"),
    EMAIL_ALREADY_EXISTS(400, "AUTH_1002", "Email đã được sử dụng"),
    ROLE_NOT_FOUND(404, "AUTH_1003", "Role không tồn tại trong DB"),
    INVALID_TOKEN(401, "AUTH_1004", "Xác thực thất bại. Vui lòng kiểm tra lại token."),
    REFRESH_TOKEN_NOT_FOUND(401, "AUTH_1005", "Refresh token không tồn tại trong hệ thống!"),
    REFRESH_TOKEN_REVOKED(401, "AUTH_1006", "Refresh token đã bị thu hồi. Vui lòng đăng nhập lại."),
    REFRESH_TOKEN_EXPIRED(401, "AUTH_1007", "Refresh token đã hết hạn. Vui lòng đăng nhập lại"),
    UNAUTHORIZED(401, "AUTH_1008", "Không có quyền truy cập (Chưa đăng nhập)"),
    FORBIDDEN(403, "AUTH_1009", "Không có quyền truy cập tài nguyên này (Sai Role)"),

    // -- Lỗi Category --
    CATEGORY_NOT_FOUND(404, "CAT_2001", "Không tìm thấy danh mục"),
    CATEGORY_ALREADY_EXISTS(400, "CAT_2002", "Tên danh mục đã tồn tại"),

    // -- Lỗi Product --
    PRODUCT_NOT_FOUND(404, "PROD_3001", "Không tìm thấy sản phẩm"),
    PRODUCT_INACTIVE(409, "PROD_3002", "Sản phẩm đã ngừng kinh doanh"),
    OUT_OF_STOCK(409, "PROD_3003", "Sản phẩm không đủ số lượng trong kho"),

    // -- Lỗi Customer --
    CUSTOMER_NOT_FOUND(404, "CUST_4001", "Không tìm thấy khách hàng"),

    // -- Lỗi Order --
    ORDER_NOT_FOUND(404, "ORD_5001", "Không tìm thấy đơn hàng"),
    CANNOT_RESTORE_ORDER(409, "ORD_5002", "Không thể khôi phục đơn hàng vì sản phẩm không đủ số lượng trong kho");

    private final int statusCode; // Mã HTTP chuẩn (200, 400, 404, 500)
    private final String code;    // Mã lỗi nội bộ (Ví dụ: AUTH_1002)
    private final String message; // Câu thông báo mặc định

    ErrorCode(int statusCode, String code, String message) {
        this.statusCode = statusCode;
        this.code = code;
        this.message = message;
    }
}
