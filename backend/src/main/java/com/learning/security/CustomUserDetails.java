package com.learning.security;

import com.learning.user.User;
import lombok.AllArgsConstructor;
import lombok.Getter;
import org.springframework.security.core.GrantedAuthority;
import org.springframework.security.core.authority.SimpleGrantedAuthority;
import org.springframework.security.core.userdetails.UserDetails;

import java.util.Collection;
import java.util.LinkedHashSet;
import java.util.Set;
import java.util.stream.Collectors;

/**
 * Lớp này là đại diện của người dùng (User) nhưng được gói lại theo chuẩn của Spring Security (UserDetails).
 * Spring Security chỉ làm việc với UserDetails chứ không biết User entity của chúng ta là gì.
 */
@Getter
@AllArgsConstructor
public class CustomUserDetails implements UserDetails {

    private final Long id;
    private final String email;
    private final String password;
    private final boolean active;
    private final Collection<? extends GrantedAuthority> authorities;

    // Hàm chuyển đổi từ Entity User -> CustomUserDetails
    public static CustomUserDetails create(User user) {
        // Chuyển danh sách các Role (Entity) thành danh sách GrantedAuthority của Spring Security
        // Lưu ý: Spring Security quy định Role phải có tiền tố "ROLE_"
        Set<GrantedAuthority> authorities = user.getRoles().stream()
                .flatMap(role -> {
                    var roleAuthority = new SimpleGrantedAuthority("ROLE_" + role.getName());
                    var permissionAuthorities = role.getPermissions().stream()
                            .map(permission -> (GrantedAuthority) new SimpleGrantedAuthority(permission.getName()));
                    return java.util.stream.Stream.concat(java.util.stream.Stream.of(roleAuthority), permissionAuthorities);
                })
                .collect(Collectors.toCollection(LinkedHashSet::new));

        return new CustomUserDetails(
                user.getId(),
                user.getEmail(),
                user.getPassword(),
                user.isActive(),
                authorities
        );
    }

    // Các hàm bắt buộc của interface UserDetails
    @Override
    public Collection<? extends GrantedAuthority> getAuthorities() {
        return authorities;
    }

    @Override
    public String getPassword() {
        return password;
    }

    @Override
    public String getUsername() {
        return email; // Sử dụng email làm định danh (username) trong hệ thống
    }

    @Override
    public boolean isAccountNonExpired() { return true; }

    @Override
    public boolean isAccountNonLocked() { return true; }

    @Override
    public boolean isCredentialsNonExpired() { return true; }

    @Override
    public boolean isEnabled() { return active; } // Nếu active = false, Spring sẽ cấm đăng nhập
}
