package com.learning.exception;

/**
 * Exception ném ra khi cố gắng tìm một bản ghi không tồn tại trong DB.
 * Ví dụ: Tìm User ID 9999 nhưng không có. Sẽ bị GlobalExceptionHandler bắt và trả về mã lỗi 404 (Not Found).
 */
public class ResourceNotFoundException extends RuntimeException {
    public ResourceNotFoundException(String message) {
        super(message);
    }
}
