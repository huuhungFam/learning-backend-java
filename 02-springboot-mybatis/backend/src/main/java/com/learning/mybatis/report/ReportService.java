// Package gom các class cùng nghiệp vụ; đường dẫn thư mục phản chiếu tên package.
package com.learning.mybatis.report;

// LocalDate: Ngày không có giờ.
import java.time.LocalDate;
// List: Danh sách có thứ tự.
import java.util.List;
// HttpStatus: Các mã HTTP như 400, 401, 404.
import org.springframework.http.HttpStatus;
// Service: dùng tên ngắn cho kiểu được sử dụng bên dưới.
import org.springframework.stereotype.Service;
// Transactional: Mở/ghép transaction qua proxy Spring.
import org.springframework.transaction.annotation.Transactional;
// ResponseStatusException: Lỗi nghiệp vụ mang HTTP status.
import org.springframework.web.server.ResponseStatusException;

@Service // Giữ quy tắc báo cáo và mapping ngoài controller, giống các module khác.
public class ReportService { // Khai báo class ReportService; các field giữ dữ liệu/dependency, các method định nghĩa hành vi.
    private final ReportMapper mapper; // COUNT/SUM/GROUP BY trong XML.
    public ReportService(ReportMapper mapper) { this.mapper = mapper; } // Constructor injection.
    @Transactional(readOnly = true) // Use case chỉ đọc.
    public SalesResponse summary(LocalDate from, LocalDate to) { // Đọc tổng đơn DELIVERED theo ngày tạo trong khoảng yêu cầu.
        validate(from, to); // Kiểm khoảng trước khi đụng database.
        var row = mapper.summary(from.atStartOfDay(), to.plusDays(1).atStartOfDay()); // Ngày cuối inclusive thành timestamp exclusive.
        return new SalesResponse(row.getOrderCount(), row.getRevenue()); // Mapping constructor thủ công.
    } // Kết thúc summary.
    @Transactional(readOnly = true) // Mỗi báo cáo là một query GROUP BY.
    public List<DailySalesResponse> daily(LocalDate from, LocalDate to) { // Đọc query GROUP BY và mapping từng dòng báo cáo.
        validate(from, to); // Cùng quy tắc khoảng ngày.
        return mapper.daily(from.atStartOfDay(), to.plusDays(1).atStartOfDay()).stream().map(row -> new DailySalesResponse(row.getDay(), row.getOrderCount(), row.getRevenue())).toList(); // Chỉ các ngày có dữ liệu xuất hiện.
    } // Kết thúc daily.
    private void validate(LocalDate from, LocalDate to) { // Kiểm thứ tự ngày và giới hạn 367 ngày tính cả hai đầu.
        if (from.isAfter(to) || to.toEpochDay() - from.toEpochDay() > 366 || to.equals(LocalDate.MAX)) { throw new ResponseStatusException(HttpStatus.BAD_REQUEST, "Khoảng ngày phải đúng thứ tự và không quá 367 ngày"); } // Giới hạn tải và tránh overflow khi cộng một ngày.
    } // Kết thúc validate.
} // Kết thúc ReportService.

