package com.learning.exception;

/**
 * Exception ném ra khi người dùng ĐÃ ĐĂNG NHẬP nhưng không đủ quyền (Role) để xem tài nguyên.
 * Ví dụ: Role USER cố gắng xóa sản phẩm (chỉ ADMIN mới được làm). Sẽ trả về 403 (Forbidden).
 */
public class ForbiddenException extends RuntimeException {
    public ForbiddenException(String message) {
        super(message);
    }
}
