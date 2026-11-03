// Package gom các class cùng nghiệp vụ; đường dẫn thư mục phản chiếu tên package.
package com.learning.mybatis.security;

// HttpStatus: Các mã HTTP như 400, 401, 404.
import org.springframework.http.HttpStatus;
// SecurityContextHolder: Lấy Authentication của request hiện tại.
import org.springframework.security.core.context.SecurityContextHolder;
// Component: dùng tên ngắn cho kiểu được sử dụng bên dưới.
import org.springframework.stereotype.Component;
// ResponseStatusException: Lỗi nghiệp vụ mang HTTP status.
import org.springframework.web.server.ResponseStatusException;

@Component // Helper dùng chung cho service, được inject bằng constructor.
public class CurrentUser { // Khai báo class CurrentUser; các field giữ dữ liệu/dependency, các method định nghĩa hành vi.
    public Long id() { return principal().getId(); } // ID được lấy từ Authentication đã xác thực.
    public boolean has(String permission) { // Trả true nếu người gọi có permission này.
        return principal().getAuthorities().stream().anyMatch(authority -> authority.getAuthority().equals(permission)); // Kiểm tra quyền hiện tại từ DB.
    } // Kết thúc kiểm tra quyền.
    private UserPrincipal principal() { // Lấy danh tính đã xác thực; thiếu danh tính thì trả lỗi 401.
        var authentication = SecurityContextHolder.getContext().getAuthentication(); // Context gắn riêng với request/thread hiện tại.
        if (authentication == null || !(authentication.getPrincipal() instanceof UserPrincipal user)) { // Anonymous không phải user của ứng dụng.
            throw new ResponseStatusException(HttpStatus.UNAUTHORIZED, "Bạn cần đăng nhập"); // Trả 401 nếu service được gọi thiếu danh tính.
        } // Sau nhánh throw, biến user chắc chắn có kiểu UserPrincipal.
        return user; // Trả danh tính đã xác thực.
    } // Kết thúc principal.
} // Kết thúc CurrentUser.

