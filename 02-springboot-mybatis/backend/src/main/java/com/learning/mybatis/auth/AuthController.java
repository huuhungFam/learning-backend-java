// Package gom các class cùng nghiệp vụ; đường dẫn thư mục phản chiếu tên package.
package com.learning.mybatis.auth;

// Valid: Kiểm các ràng buộc trên object input.
import jakarta.validation.Valid;
// Positive: dùng tên ngắn cho kiểu được sử dụng bên dưới.
import jakarta.validation.constraints.Positive;
// HttpStatus: Các mã HTTP như 400, 401, 404.
import org.springframework.http.HttpStatus;
// ResponseEntity: Chọn status/header/body của response.
import org.springframework.http.ResponseEntity;
// PreAuthorize: Kiểm quyền trước khi thực thi method qua proxy.
import org.springframework.security.access.prepost.PreAuthorize;
// Validated: Bật kiểm ràng buộc tham số method theo cấu hình.
import org.springframework.validation.annotation.Validated;
// Các annotation nối URL, HTTP method và dữ liệu request với controller.
import org.springframework.web.bind.annotation.*;

@RestController // API xác thực.
@RequestMapping("/api/v1") // Cùng controller quản trị vài thao tác user để giữ module nhỏ, rõ.
@Validated // Validate id và tham số đơn giản.
public class AuthController { // Khai báo class AuthController; các field giữ dữ liệu/dependency, các method định nghĩa hành vi.
    private final AuthService service; // Điều phối bảo mật ở service.
    public AuthController(AuthService service) { this.service = service; } // Constructor injection.
    @PostMapping("/auth/register") // Public, luôn tạo role USER.
    @ResponseStatus(HttpStatus.CREATED) // Đăng ký thành công là 201.
    public AccountResponse register(@Valid @RequestBody RegisterRequest request) { return service.register(request); } // Response không có hash.
    @PostMapping("/auth/login") // Public, xác minh password trong service.
    public TokenResponse login(@Valid @RequestBody LoginRequest request) { return service.login(request); } // Trả cặp token.
    @PostMapping("/auth/refresh") // Public theo nghĩa không cần access token; vẫn phải có refresh token hợp lệ.
    public TokenResponse refresh(@Valid @RequestBody RefreshRequest request) { return service.refresh(request); } // Token cũ bị thu hồi sau mỗi rotation.
    @GetMapping("/auth/me") // SecurityConfig yêu cầu đăng nhập.
    public AccountResponse me() { return service.me(); } // Đọc lại roles/permissions từ DB.
    @PostMapping("/auth/logout") // Cần Bearer token của user đang logout.
    public ResponseEntity<Void> logout() { // Thu hồi refresh của user hiện tại.
        service.logout(); // Thu hồi refresh token.
        return ResponseEntity.noContent().build(); // 204, frontend xóa token đang giữ.
    } // Kết thúc logout.
    @PutMapping("/users/{id}/roles") // Thay toàn bộ tập role của user.
    @PreAuthorize("hasAuthority('USER_MANAGE')") // Chỉ ADMIN được seed quyền này.
    public ResponseEntity<Void> roles(@PathVariable @Positive Long id, @Valid @RequestBody RolesRequest request) { // Nhận yêu cầu admin thay tập role của tài khoản mục tiêu.
        service.replaceRoles(id, request); // Service kiểm tên role và không cho tự tước quyền.
        return ResponseEntity.noContent().build(); // Không trả password hay dữ liệu user nội bộ.
    } // Kết thúc thay role.
    @PatchMapping("/users/{id}/active") // Đổi một thuộc tính trạng thái.
    @PreAuthorize("hasAuthority('USER_MANAGE')") // STAFF không được khóa tài khoản.
    public ResponseEntity<Void> active(@PathVariable @Positive Long id, @RequestParam boolean active) { // Nhận yêu cầu admin bật/tắt trạng thái tài khoản.
        service.setActive(id, active); // JWT filter đọc cờ active ở mỗi request.
        return ResponseEntity.noContent().build(); // Thành công không có body.
    } // Kết thúc đổi active.
} // Kết thúc AuthController.

