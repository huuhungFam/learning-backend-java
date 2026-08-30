package com.learning.common.dto;

import com.fasterxml.jackson.annotation.JsonInclude;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDateTime;

/**
 * Class định dạng chung cho toàn bộ Response của API.
 * Bất kể là API thành công hay thất bại, Frontend luôn nhận được một JSON có cấu trúc như này.
 */
@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
@JsonInclude(JsonInclude.Include.NON_NULL) // Những trường nào bị null thì lúc parse JSON sẽ ẩn đi cho gọn
public class ApiResponse<T> {
    @Builder.Default
    private LocalDateTime timestamp = LocalDateTime.now(); // Thời gian Backend tạo response
    private int status;              // Mã HTTP (200, 400, 404, 500)
    private String code;             // Mã lỗi nội bộ (Ví dụ: USER_1001) - Rất quan trọng cho Frontend
    private String error;            // Tên lỗi ngắn gọn (Ví dụ: Not Found)
    private String message;          // Câu thông báo chi tiết (Ví dụ: Không tìm thấy người dùng)
    private String path;             // Đường dẫn API bị lỗi (Ví dụ: /api/v1/users/1)
    private T data;                  // Dữ liệu trả về (Ví dụ: Object User)
    private Object fieldErrors;      // Danh sách các trường dữ liệu nhập bị lỗi (khi xài @Valid)
}
