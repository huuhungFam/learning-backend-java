package com.learning.token;

import com.learning.user.User;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Modifying;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import java.util.Optional;

public interface RefreshTokenRepository extends JpaRepository<RefreshToken, Long> {
    Optional<RefreshToken> findByToken(String token);

    // Hủy bỏ (Revoke) toàn bộ token cũ của User khi tạo token mới hoặc khi đăng xuất
    @Modifying // Đánh dấu đây là hàm làm thay đổi dữ liệu (Update/Delete)
    @Query("UPDATE RefreshToken r SET r.revoked = true WHERE r.user = :user")
    void revokeAllUserTokens(@Param("user") User user);
}
