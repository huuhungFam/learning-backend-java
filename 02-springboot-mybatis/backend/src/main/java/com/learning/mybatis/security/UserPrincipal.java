// Package gom các class cùng nghiệp vụ; đường dẫn thư mục phản chiếu tên package.
package com.learning.mybatis.security;

// UserAccount: dùng tên ngắn cho kiểu được sử dụng bên dưới.
import com.learning.mybatis.auth.UserAccount;
// Collection: dùng tên ngắn cho kiểu được sử dụng bên dưới.
import java.util.Collection;
// List: Danh sách có thứ tự.
import java.util.List;
// GrantedAuthority: dùng tên ngắn cho kiểu được sử dụng bên dưới.
import org.springframework.security.core.GrantedAuthority;
// SimpleGrantedAuthority: dùng tên ngắn cho kiểu được sử dụng bên dưới.
import org.springframework.security.core.authority.SimpleGrantedAuthority;
// UserDetails: Hợp đồng thông tin tài khoản trong Spring Security.
import org.springframework.security.core.userdetails.UserDetails;

public class UserPrincipal implements UserDetails { // Định dạng người đăng nhập mà Spring Security hiểu.
    private final Long id; // ID nội bộ để xác định ownership.
    private final String email; // Tên đăng nhập dùng trong log bảo mật.
    private final String hash; // Hash chỉ phục vụ hợp đồng UserDetails, không trả API.
    private final boolean active; // Trạng thái mới đọc từ database.
    private final List<SimpleGrantedAuthority> authorities; // Role và permission đã được chuyển sang kiểu của Security.
    public UserPrincipal(UserAccount user, List<String> roles, List<String> permissions) { // Nhận dữ liệu tài khoản/quyền để dựng danh tính cho request; không inject bean.
        this.id = user.getId(); // Không lấy userId từ body.
        this.email = user.getEmail(); // Danh tính đã kiểm chứng.
        this.hash = user.getPasswordHash(); // Không lưu raw password.
        this.active = user.isActive(); // User bị khóa phải bị chặn dù JWT còn hạn.
        this.authorities = new java.util.ArrayList<>(); // List riêng cho request hiện tại.
        roles.forEach(role -> authorities.add(new SimpleGrantedAuthority("ROLE_" + role))); // hasRole dùng prefix ROLE_.
        permissions.forEach(permission -> authorities.add(new SimpleGrantedAuthority(permission))); // hasAuthority kiểm tra chuỗi đúng nguyên tên.
    } // Kết thúc constructor.
    public Long getId() { return id; } // Service dùng ID để tìm hồ sơ khách.
    @Override // Thực hiện hợp đồng của UserDetails.
    public String getUsername() { return email; } // Spring dùng email làm username.
    @Override // Password ở đây là hash, không phải mật khẩu thô.
    public String getPassword() { return hash; } // Không serialize principal làm response.
    @Override // Trả tập quyền để @PreAuthorize kiểm tra.
    public Collection<? extends GrantedAuthority> getAuthorities() { return List.copyOf(authorities); } // Không cho caller sửa list gốc.
    @Override // Cờ hoạt động tài khoản.
    public boolean isEnabled() { return active; } // false nghĩa là bị vô hiệu hóa.
    @Override // Project chưa có chính sách hết hạn tài khoản.
    public boolean isAccountNonExpired() { return true; } // NonExpired nghĩa là chưa hết hạn.
    @Override // Khóa tài khoản được biểu diễn bằng active.
    public boolean isAccountNonLocked() { return active; } // false là khóa.
    @Override // Chưa triển khai buộc thay password theo tuổi.
    public boolean isCredentialsNonExpired() { return true; } // Không đồng nghĩa JWT không hết hạn.
} // Kết thúc principal.

