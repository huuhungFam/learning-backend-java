package com.learning.order;

/**
 * Trạng thái của một Đơn hàng.
 */
public enum OrderStatus {
    PENDING,    // Chờ xử lý (Vừa đặt xong, chưa thanh toán hoặc chưa xác nhận)
    PROCESSING, // Đang xử lý (Đã xác nhận, đang đóng gói)
    SHIPPED,    // Đã giao cho đơn vị vận chuyển
    DELIVERED,  // Giao hàng thành công
    CANCELLED;  // Đã hủy (Do khách đổi ý hoặc kho hết hàng)

    /**
     * Luật chuyển trạng thái giúp một đơn không thể "nhảy cóc" tùy ý.
     * Cùng trạng thái được coi là idempotent: gọi lại không làm thay đổi dữ liệu.
     */
    public boolean canTransitionTo(OrderStatus target) {
        if (this == target) {
            return true;
        }
        return switch (this) {
            case PENDING -> target == PROCESSING || target == CANCELLED;
            case PROCESSING -> target == SHIPPED || target == CANCELLED;
            case SHIPPED -> target == DELIVERED;
            case CANCELLED -> target == PENDING;
            case DELIVERED -> false;
        };
    }
}
