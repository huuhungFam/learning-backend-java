package com.learning.exception;

/**
 * Exception ném ra khi người dùng chưa đăng nhập hoặc token đã hết hạn / không hợp lệ.
 * Trả về lỗi 401 (Unauthorized).
 */
public class UnauthorizedException extends RuntimeException {
    public UnauthorizedException(String message) {
        super(message);
    }
}
