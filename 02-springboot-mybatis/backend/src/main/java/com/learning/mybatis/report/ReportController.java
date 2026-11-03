// Package gom các class cùng nghiệp vụ; đường dẫn thư mục phản chiếu tên package.
package com.learning.mybatis.report;

// LocalDate: Ngày không có giờ.
import java.time.LocalDate;
// List: Danh sách có thứ tự.
import java.util.List;
// DateTimeFormat: dùng tên ngắn cho kiểu được sử dụng bên dưới.
import org.springframework.format.annotation.DateTimeFormat;
// PreAuthorize: Kiểm quyền trước khi thực thi method qua proxy.
import org.springframework.security.access.prepost.PreAuthorize;
// Các annotation nối URL, HTTP method và dữ liệu request với controller.
import org.springframework.web.bind.annotation.*;

@RestController // Chuyển HTTP request/response cho báo cáo.
@RequestMapping("/api/v1/reports") // Prefix báo cáo.
@PreAuthorize("hasAuthority('REPORT_READ')") // Tất cả method cần quyền đọc số liệu hệ thống.
public class ReportController { // Khai báo class ReportController; các field giữ dữ liệu/dependency, các method định nghĩa hành vi.
    private final ReportService service; // Quy tắc/mapping ở service.
    public ReportController(ReportService service) { this.service = service; } // Constructor injection.
    @GetMapping("/sales") // Tổng số đơn và tổng tiền.
    public SalesResponse summary( // Nhận khoảng ngày và trả số đơn/tổng tiền do service tính.
        @RequestParam @DateTimeFormat(iso = DateTimeFormat.ISO.DATE) LocalDate from, // Ngày đầu inclusive, định dạng yyyy-MM-dd.
        @RequestParam @DateTimeFormat(iso = DateTimeFormat.ISO.DATE) LocalDate to) { // Ngày cuối inclusive.
        return service.summary(from, to); // Báo cáo theo ngày tạo của các đơn đã DELIVERED, chưa phải cashflow.
    } // Kết thúc summary.
    @GetMapping("/sales/daily") // Bảng tổng hợp theo ngày.
    public List<DailySalesResponse> daily( // Nhận khoảng ngày và trả tổng hợp từng ngày có dữ liệu.
        @RequestParam @DateTimeFormat(iso = DateTimeFormat.ISO.DATE) LocalDate from, // Ngày đầu được tính.
        @RequestParam @DateTimeFormat(iso = DateTimeFormat.ISO.DATE) LocalDate to) { // Ngày cuối được tính.
        return service.daily(from, to); // GROUP BY do DB xử lý.
    } // Kết thúc daily.
} // Kết thúc ReportController.

