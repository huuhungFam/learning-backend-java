// Package gom các class cùng nghiệp vụ; đường dẫn thư mục phản chiếu tên package.
package com.learning.mybatis.report;

// BigDecimal: Tính tiền chính xác bằng số thập phân.
import java.math.BigDecimal;

/** Mapping được service gọi bằng constructor, không cần MapStruct. */
public class SalesResponse { // DTO chỉ xuất dữ liệu cho API, không mang SQL hay nghiệp vụ.
    private final long orderCount; // Số đơn đã DELIVERED trong khoảng thời gian.
    private final BigDecimal revenue; // Tổng tiền của các đơn đó, chưa trừ chi phí hay hoàn tiền.
    // Constructor nhận đầy đủ dữ liệu; final ngăn thay field sau khi tạo response.
    public SalesResponse(long orderCount, BigDecimal revenue) { // Nhận dữ liệu để tạo DTO trả client; đây không phải constructor inject bean.
        this.orderCount = orderCount; // Chốt giá trị orderCount vào response.
        this.revenue = revenue; // Chốt giá trị revenue vào response.
    } // Kết thúc constructor.
    public long getOrderCount() { return orderCount; } // Số đơn đã DELIVERED trong khoảng thời gian.
    public BigDecimal getRevenue() { return revenue; } // Tổng tiền của các đơn đó, chưa trừ chi phí hay hoàn tiền.
} // Kết thúc SalesResponse.

