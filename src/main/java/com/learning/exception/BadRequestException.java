package com.learning.exception;

/**
 * Exception ném ra khi dữ liệu đầu vào không hợp lệ hoặc sai logic cơ bản.
 * Sẽ trả về mã lỗi 400 (Bad Request).
 */
public class BadRequestException extends RuntimeException {
    public BadRequestException(String message) {
        super(message);
    }
}
