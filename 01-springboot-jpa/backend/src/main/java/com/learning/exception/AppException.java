package com.learning.exception;

import lombok.Getter;

/**
 * [TẦNG EXCEPTION - LỖI NGHIỆP VỤ CÓ CHỦ ĐÍCH]
 * Custom Exception (Ngoại lệ tự định nghĩa) đại diện cho các lỗi logic nghiệp vụ.
 * 
 * Câu hỏi: Được sử dụng ở đâu và khi nào?
 * Trả lời: 
 * - ĐƯỢC SỬ DỤNG TRONG: Bất kỳ hàm Service nào có logic kiểm tra (if/else).
 * - KHI NÀO: Khi phát hiện dữ liệu không hợp lệ theo quy tắc kinh doanh (Ví dụ: Mua hàng nhưng hết hàng).
 *   Cú pháp sử dụng: throw new AppException(ErrorCode.OUT_OF_STOCK);
 * 
 * Tại sao phải tạo class này?
 * - Trong Java có RuntimeException. Nhưng RuntimeException là lỗi "không kiểm soát được" (ví dụ: rớt mạng, chia cho 0).
 * - Ta tạo ra AppException để ám chỉ: Đây là lỗi DO TA CHỦ ĐỘNG NÉM RA. Hệ thống vẫn đang khỏe mạnh, 
 *   chỉ là người dùng làm sai thao tác. Khi ném ra, GlobalExceptionHandler sẽ bắt lấy nó và trả về thông báo tử tế.
 */
@Getter
public class AppException extends RuntimeException {
    
    // Gói ghém cái ErrorCode (chứa mã lỗi, thông báo, HTTP Status) vào bên trong Exception này
    private final ErrorCode errorCode;
    private final String customMessage;

    // Cách gọi 1: Chỉ quăng mã lỗi gốc.
    // Ví dụ: throw new AppException(ErrorCode.USER_NOT_FOUND)
    public AppException(ErrorCode errorCode) {
        super(errorCode.getMessage());
        this.errorCode = errorCode;
        this.customMessage = null;
    }

    // Cách gọi 2: Quăng mã lỗi nhưng chèn thêm thông điệp riêng cho chi tiết hơn.
    // Ví dụ: throw new AppException(ErrorCode.OUT_OF_STOCK, "Sản phẩm iPhone 15 chỉ còn 2 chiếc!")
    public AppException(ErrorCode errorCode, String customMessage) {
        super(customMessage != null ? customMessage : errorCode.getMessage());
        this.errorCode = errorCode;
        this.customMessage = customMessage;
    }
}
