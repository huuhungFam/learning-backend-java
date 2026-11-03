// Package gom các class cùng nghiệp vụ; đường dẫn thư mục phản chiếu tên package.
package com.learning.mybatis.report;

// LocalDate: Ngày không có giờ.
import java.time.LocalDate;
// BigDecimal: Tính tiền chính xác bằng số thập phân.
import java.math.BigDecimal;

/** Báo cáo theo ngày tạo đơn, không phải báo cáo dòng tiền thanh toán. */
public class DailySalesResponse { // DTO chỉ xuất dữ liệu cho API, không mang SQL hay nghiệp vụ.
    private final LocalDate day; // Ngày UTC.
    private final long orderCount; // Số đơn hoàn tất.
    private final BigDecimal revenue; // Tổng tiền theo ngày tạo đơn.
    // Constructor nhận đầy đủ dữ liệu; final ngăn thay field sau khi tạo response.
    public DailySalesResponse(LocalDate day, long orderCount, BigDecimal revenue) { // Nhận dữ liệu để tạo DTO trả client; đây không phải constructor inject bean.
        this.day = day; // Chốt giá trị day vào response.
        this.orderCount = orderCount; // Chốt giá trị orderCount vào response.
        this.revenue = revenue; // Chốt giá trị revenue vào response.
    } // Kết thúc constructor.
    public LocalDate getDay() { return day; } // Ngày UTC.
    public long getOrderCount() { return orderCount; } // Số đơn hoàn tất.
    public BigDecimal getRevenue() { return revenue; } // Tổng tiền theo ngày tạo đơn.
} // Kết thúc DailySalesResponse.

