// Package gom các class cùng nghiệp vụ; đường dẫn thư mục phản chiếu tên package.
package com.learning.mybatis.report;

// LocalDate: Ngày không có giờ.
import java.time.LocalDate;
// BigDecimal: Tính tiền chính xác bằng số thập phân.
import java.math.BigDecimal;

/** Model nhận kết quả GROUP BY theo ngày tạo đơn. */
// public cho phép module khác dùng model; mỗi object biểu diễn một bản ghi hoặc một request.
public class DailySales { // Khai báo class DailySales; các field giữ dữ liệu/dependency, các method định nghĩa hành vi.
    // Ngày UTC được GROUP BY.
    private LocalDate day; // private bảo vệ field; bên ngoài truy cập qua getter/setter.
    // Số đơn DELIVERED được tạo trong ngày.
    private long orderCount; // private bảo vệ field; bên ngoài truy cập qua getter/setter.
    // Tổng tiền các đơn đó.
    private BigDecimal revenue; // private bảo vệ field; bên ngoài truy cập qua getter/setter.
    // Constructor rỗng để Jackson/MyBatis tạo object trước rồi gán từng property.
    public DailySales() { } // Constructor rỗng: tạo object trước, sau đó gán từng field bằng setter.
    // Đọc day: Ngày UTC được GROUP BY.
    public LocalDate getDay() { return day; } // Trả field day; không nhận tham số và không query DB.
    // Gán day vào object Java; riêng thao tác này chưa ghi gì xuống database.
    public void setDay(LocalDate day) { this.day = day; } // Gán field day; setter không tự validate hay ghi DB.
    // Đọc orderCount: Số đơn DELIVERED được tạo trong ngày.
    public long getOrderCount() { return orderCount; } // Trả field orderCount; không nhận tham số và không query DB.
    // Gán orderCount vào object Java; riêng thao tác này chưa ghi gì xuống database.
    public void setOrderCount(long orderCount) { this.orderCount = orderCount; } // Gán field orderCount; setter không tự validate hay ghi DB.
    // Đọc revenue: Tổng tiền các đơn đó.
    public BigDecimal getRevenue() { return revenue; } // Trả field revenue; không nhận tham số và không query DB.
    // Gán revenue vào object Java; riêng thao tác này chưa ghi gì xuống database.
    public void setRevenue(BigDecimal revenue) { this.revenue = revenue; } // Gán field revenue; setter không tự validate hay ghi DB.
} // Kết thúc model DailySales.

