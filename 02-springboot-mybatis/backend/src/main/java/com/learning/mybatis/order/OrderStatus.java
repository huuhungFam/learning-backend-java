// Package gom các class cùng nghiệp vụ; đường dẫn thư mục phản chiếu tên package.
package com.learning.mybatis.order;



public enum OrderStatus { // Enum giới hạn các giá trị trạng thái tại tầng Java.
    PENDING, // Mới đặt, tồn kho đã được giữ/trừ.
    PROCESSING, // Nhân viên đã xác nhận và đang chuẩn bị.
    SHIPPED, // Đã giao cho bên vận chuyển, không hủy trực tiếp trong mô hình này.
    DELIVERED, // Hoàn tất, được tính vào báo cáo doanh thu đơn đã giao.
    CANCELLED; // Đã hủy và hoàn tồn kho.
    public boolean canMoveTo(OrderStatus target) { // Trả true nếu được chuyển từ trạng thái hiện tại sang target.
        if (this == target) { return true; } // Gọi lại cùng trạng thái là idempotent, không được hoàn kho lần hai.
        return switch (this) { // Mỗi trạng thái chỉ có các bước đi hợp lệ.
            case PENDING -> target == PROCESSING || target == CANCELLED; // Chờ có thể xác nhận hoặc hủy.
            case PROCESSING -> target == SHIPPED || target == CANCELLED; // Đang chuẩn bị có thể giao hoặc hủy.
            case SHIPPED -> target == DELIVERED; // Chưa mô hình hóa hoàn hàng sau vận chuyển.
            case CANCELLED -> target == PENDING; // Khôi phục phải kiểm lại kho và trừ lại.
            case DELIVERED -> false; // Đơn hoàn tất không mở lại tùy ý.
        }; // Kết thúc switch expression.
    } // Kết thúc luật chuyển trạng thái.
} // Kết thúc OrderStatus.

