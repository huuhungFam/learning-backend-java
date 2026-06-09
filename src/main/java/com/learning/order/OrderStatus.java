package com.learning.order;

/**
 * Trạng thái của một Đơn hàng.
 */
public enum OrderStatus {
    PENDING,    // Chờ xử lý (Vừa đặt xong, chưa thanh toán hoặc chưa xác nhận)
    PROCESSING, // Đang xử lý (Đã xác nhận, đang đóng gói)
    SHIPPED,    // Đã giao cho đơn vị vận chuyển
    DELIVERED,  // Giao hàng thành công
    CANCELLED   // Đã hủy (Do khách đổi ý hoặc kho hết hàng)
}
