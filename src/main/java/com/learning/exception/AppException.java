package com.learning.exception;

import lombok.Getter;

/**
 * Class Exception duy nhất dùng cho toàn bộ lỗi Logic Nghiệp Vụ trong hệ thống.
 * Nó gói gọn ENUM ErrorCode vào trong.
 */
@Getter
public class AppException extends RuntimeException {
    private final ErrorCode errorCode;
    private final String dynamicMessage; // Dành cho các lỗi cần gán thêm tham số động (VD: "Sản phẩm A hết hàng")

    // Constructor chỉ nhận ErrorCode (dùng cho các lỗi thông thường, có thông báo cố định)
    public AppException(ErrorCode errorCode) {
        super(errorCode.getMessage());
        this.errorCode = errorCode;
        this.dynamicMessage = null;
    }

    // Constructor nhận ErrorCode + Chuỗi thông báo tùy chỉnh (Ghi đè thông báo mặc định của Enum)
    public AppException(ErrorCode errorCode, String dynamicMessage) {
        super(dynamicMessage);
        this.errorCode = errorCode;
        this.dynamicMessage = dynamicMessage;
    }
}
