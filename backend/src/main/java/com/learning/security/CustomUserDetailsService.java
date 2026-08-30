package com.learning.security;

import com.learning.exception.AppException;
import com.learning.exception.ErrorCode;
import com.learning.user.User;
import com.learning.user.UserRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.stereotype.Service;

/**
 * Service đặc biệt của Spring Security dùng để tìm người dùng từ Database dựa vào username (email).
 */
@Service
@RequiredArgsConstructor
public class CustomUserDetailsService implements UserDetailsService {

    private final UserRepository userRepository;

    // Hàm này được Spring Security gọi ngầm khi người dùng thực hiện Đăng nhập (Login)
    @Override
    public UserDetails loadUserByUsername(String email) throws UsernameNotFoundException {
        User user = userRepository.findByEmail(email)
                .orElseThrow(() -> new UsernameNotFoundException("Không tìm thấy user với email: " + email));

        return CustomUserDetails.create(user); // Trả về dạng chuẩn của Spring Security
    }

    // Hàm này tự viết thêm để lấy User theo ID, dùng trong việc xác thực JWT token (ở Filter)
    public UserDetails loadUserById(Long id) {
        User user = userRepository.findWithRolesAndPermissionsById(id)
                .orElseThrow(() -> new AppException(ErrorCode.USER_NOT_FOUND, "Không tìm thấy user với id: " + id));

        return CustomUserDetails.create(user);
    }
}
