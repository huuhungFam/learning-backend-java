// Package gom các class cùng nghiệp vụ; đường dẫn thư mục phản chiếu tên package.
package com.learning.mybatis.order;

// PageResponse: dùng tên ngắn cho kiểu được sử dụng bên dưới.
import com.learning.mybatis.common.PageResponse;
// Valid: Kiểm các ràng buộc trên object input.
import jakarta.validation.Valid;
// Các annotation ràng buộc input như NotBlank, Min, Max và Size.
import jakarta.validation.constraints.*;
// URI: dùng tên ngắn cho kiểu được sử dụng bên dưới.
import java.net.URI;
// LocalDateTime: Ngày/giờ không mang múi giờ; project quy ước UTC.
import java.time.LocalDateTime;
// DateTimeFormat: dùng tên ngắn cho kiểu được sử dụng bên dưới.
import org.springframework.format.annotation.DateTimeFormat;
// ResponseEntity: Chọn status/header/body của response.
import org.springframework.http.ResponseEntity;
// PreAuthorize: Kiểm quyền trước khi thực thi method qua proxy.
import org.springframework.security.access.prepost.PreAuthorize;
// Validated: Bật kiểm ràng buộc tham số method theo cấu hình.
import org.springframework.validation.annotation.Validated;
// Các annotation nối URL, HTTP method và dữ liệu request với controller.
import org.springframework.web.bind.annotation.*;

@RestController // API đơn hàng JSON.
@RequestMapping("/api/v1/orders") // Prefix tài nguyên.
@Validated // Kiểm page/size/id.
public class OrderController { // Khai báo class OrderController; các field giữ dữ liệu/dependency, các method định nghĩa hành vi.
    private final OrderService service; // Service chịu trách nhiệm transaction và ownership.
    public OrderController(OrderService service) { this.service = service; } // Constructor injection.
    @PostMapping // Mọi tài khoản đăng nhập được tạo đơn của mình.
    public ResponseEntity<OrderResponse> create(@Valid @RequestBody OrderRequest request) { // Tạo tài nguyên theo nghiệp vụ.
        var result = service.create(request); // Backend tính tổng tiền/trừ kho, không tin price từ client.
        return ResponseEntity.created(URI.create("/api/v1/orders/" + result.getId())).body(result); // 201 và Location.
    } // Kết thúc create.
    @GetMapping("/{id}") // Xem một đơn; ownership được kiểm trong service.
    public OrderResponse get(@PathVariable @Positive Long id) { return service.get(id); } // USER không xem được đơn người khác.
    @GetMapping // Danh sách quản trị.
    @PreAuthorize("hasAuthority('ORDER_READ_ALL')") // STAFF/ADMIN có quyền đọc toàn bộ.
    public PageResponse<OrderSummaryResponse> list( // Đọc trang và COUNT cùng bộ lọc.
        @RequestParam(required = false) @Positive Long customerId, // Lọc khách tùy chọn.
        @RequestParam(required = false) String status, // Trạng thái enum chữ hoa.
        @RequestParam(required = false) @DateTimeFormat(iso = DateTimeFormat.ISO.DATE_TIME) LocalDateTime from, // Đầu khoảng UTC, bao gồm.
        @RequestParam(required = false) @DateTimeFormat(iso = DateTimeFormat.ISO.DATE_TIME) LocalDateTime to, // Cuối khoảng UTC, không gồm.
        @RequestParam(defaultValue = "1") @Min(1) int page, // Trang 1-based.
        @RequestParam(defaultValue = "20") @Min(1) @Max(100) int size) { // Giới hạn tải dữ liệu.
        return service.list(false, customerId, status, from, to, page, size); // Không query details theo từng dòng.
    } // Kết thúc list.
    @GetMapping("/me") // Danh sách đơn của user hiện tại, kể cả user có role admin.
    public PageResponse<OrderSummaryResponse> mine( // Trả trang đơn của chính người gọi, không lấy customerId từ client.
        @RequestParam(required = false) String status, // Bộ lọc trạng thái tùy chọn.
        @RequestParam(defaultValue = "1") @Min(1) int page, // Trang hiện tại.
        @RequestParam(defaultValue = "20") @Min(1) @Max(100) int size) { // Size hợp lệ.
        return service.list(true, null, status, null, null, page, size); // mine=true ép customer từ token.
    } // Kết thúc mine.
    @PatchMapping("/{id}/status") // Đổi trạng thái, không thay nội dung đơn.
    @PreAuthorize("hasAuthority('ORDER_WRITE_ALL')") // USER không tự cho đơn DELIVERED hoặc tự khôi phục tồn kho.
    public OrderResponse status(@PathVariable @Positive Long id, @RequestParam OrderStatus status) { return service.updateStatus(id, status); } // Enum sai bị framework trả lỗi validation/request.
} // Kết thúc OrderController.

