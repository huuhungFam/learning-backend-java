// Package gom các class cùng nghiệp vụ; đường dẫn thư mục phản chiếu tên package.
package com.learning.mybatis.report;

// BigDecimal: Tính tiền chính xác bằng số thập phân.
import java.math.BigDecimal;

/** Model nhận một dòng tổng hợp SQL COUNT/SUM. */
// public cho phép module khác dùng model; mỗi object biểu diễn một bản ghi hoặc một request.
public class SalesSummary { // Khai báo class SalesSummary; các field giữ dữ liệu/dependency, các method định nghĩa hành vi.
    // Số đơn hoàn tất trong khoảng.
    private long orderCount; // private bảo vệ field; bên ngoài truy cập qua getter/setter.
    // Tổng tiền của các đơn hoàn tất.
    private BigDecimal revenue; // private bảo vệ field; bên ngoài truy cập qua getter/setter.
    // Constructor rỗng để Jackson/MyBatis tạo object trước rồi gán từng property.
    public SalesSummary() { } // Constructor rỗng: tạo object trước, sau đó gán từng field bằng setter.
    // Đọc orderCount: Số đơn hoàn tất trong khoảng.
    public long getOrderCount() { return orderCount; } // Trả field orderCount; không nhận tham số và không query DB.
    // Gán orderCount vào object Java; riêng thao tác này chưa ghi gì xuống database.
    public void setOrderCount(long orderCount) { this.orderCount = orderCount; } // Gán field orderCount; setter không tự validate hay ghi DB.
    // Đọc revenue: Tổng tiền của các đơn hoàn tất.
    public BigDecimal getRevenue() { return revenue; } // Trả field revenue; không nhận tham số và không query DB.
    // Gán revenue vào object Java; riêng thao tác này chưa ghi gì xuống database.
    public void setRevenue(BigDecimal revenue) { this.revenue = revenue; } // Gán field revenue; setter không tự validate hay ghi DB.
} // Kết thúc model SalesSummary.

