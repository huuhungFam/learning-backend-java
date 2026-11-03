// Package gom các class cùng nghiệp vụ; đường dẫn thư mục phản chiếu tên package.
package com.learning.mybatis.customer;

// PageResponse: dùng tên ngắn cho kiểu được sử dụng bên dưới.
import com.learning.mybatis.common.PageResponse;
// Valid: Kiểm các ràng buộc trên object input.
import jakarta.validation.Valid;
// Các annotation ràng buộc input như NotBlank, Min, Max và Size.
import jakarta.validation.constraints.*;
// URI: dùng tên ngắn cho kiểu được sử dụng bên dưới.
import java.net.URI;
// ResponseEntity: Chọn status/header/body của response.
import org.springframework.http.ResponseEntity;
// PreAuthorize: Kiểm quyền trước khi thực thi method qua proxy.
import org.springframework.security.access.prepost.PreAuthorize;
// Validated: Bật kiểm ràng buộc tham số method theo cấu hình.
import org.springframework.validation.annotation.Validated;
// Các annotation nối URL, HTTP method và dữ liệu request với controller.
import org.springframework.web.bind.annotation.*;

@RestController // API JSON cho hồ sơ khách hàng.
@RequestMapping("/api/v1/customers") // Prefix tài nguyên.
@Validated // Kiểm query và path parameter.
public class CustomerController { // Khai báo class CustomerController; các field giữ dữ liệu/dependency, các method định nghĩa hành vi.
    private final CustomerService service; // Nghiệp vụ nằm ở service.
    public CustomerController(CustomerService service) { this.service = service; } // Constructor injection.
    @GetMapping("/me") // Route literal me ưu tiên hơn biến {id}.
    public CustomerResponse me() { return service.me(); } // Mọi tài khoản đăng nhập chỉ đọc hồ sơ của mình.
    @PutMapping("/me") // Tự cập nhật thông tin liên hệ.
    public CustomerResponse updateMe(@Valid @RequestBody CustomerRequest request) { return service.updateMe(request); } // Không có userId trong body.
    @GetMapping // Danh sách khách dành cho nhân viên.
    @PreAuthorize("hasAuthority('CUSTOMER_WRITE')") // Không public dữ liệu cá nhân khách hàng.
    public PageResponse<CustomerResponse> list( // Đọc trang và COUNT cùng bộ lọc.
        @RequestParam(defaultValue = "") @Size(max = 100) String keyword, // Tìm tên/email.
        @RequestParam(defaultValue = "1") @Min(1) int page, // Trang bắt đầu từ 1.
        @RequestParam(defaultValue = "20") @Min(1) @Max(100) int size) { // Giới hạn số hồ sơ trả.
        return service.list(keyword, page, size); // Response có content và metadata.
    } // Kết thúc list.
    @GetMapping("/{id}") // Staff/admin xem một hồ sơ bất kỳ.
    @PreAuthorize("hasAuthority('CUSTOMER_WRITE')") // USER dùng /me.
    public CustomerResponse get(@PathVariable @Positive Long id) { return service.get(id); } // Không truy cập DB trong controller.
    @PostMapping // Nhân viên tạo khách vãng lai.
    @PreAuthorize("hasAuthority('CUSTOMER_WRITE')") // Không cho người ngoài tạo tràn hồ sơ.
    public ResponseEntity<CustomerResponse> create(@Valid @RequestBody CustomerRequest request) { // Tạo tài nguyên theo nghiệp vụ.
        var result = service.create(request); // Service giữ userId null.
        return ResponseEntity.created(URI.create("/api/v1/customers/" + result.getId())).body(result); // Trả 201.
    } // Kết thúc create.
    @PutMapping("/{id}") // Cập nhật hồ sơ theo ID.
    @PreAuthorize("hasAuthority('CUSTOMER_WRITE')") // Cần quyền quản trị khách.
    public CustomerResponse update(@PathVariable @Positive Long id, @Valid @RequestBody CustomerRequest request) { return service.update(id, request); } // Không đổi liên kết user.
    @DeleteMapping("/{id}") // Soft delete hồ sơ.
    @PreAuthorize("hasAuthority('CUSTOMER_WRITE')") // Cùng quyền quản trị.
    public ResponseEntity<Void> delete(@PathVariable @Positive Long id) { // Soft delete, giữ lịch sử/FK.
        service.delete(id); // Giữ dữ liệu đơn cũ.
        return ResponseEntity.noContent().build(); // 204.
    } // Kết thúc delete.
} // Kết thúc CustomerController.

