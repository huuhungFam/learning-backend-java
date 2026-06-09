package com.learning.exception;

/**
 * Exception dùng cho các lỗi nghiệp vụ chung.
 * Ví dụ: Sản phẩm ngừng kinh doanh, Kho không đủ hàng.
 */
public class BusinessException extends RuntimeException {
    public BusinessException(String message) {
        super(message);
    }
}
