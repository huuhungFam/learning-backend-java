package com.learning.user;

import org.springframework.data.jpa.repository.JpaRepository;
import java.util.Optional;

public interface UserRepository extends JpaRepository<User, Long> {
    Optional<String> findEmailById(Long id);
    Optional<User> findByEmail(String email); // Tìm User theo email (dùng cho hàm Login)
    boolean existsByEmail(String email);      // Kiểm tra trùng lặp email khi đăng ký
}
