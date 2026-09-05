package com.learning.token;

import com.learning.user.User;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Lock;
import org.springframework.data.jpa.repository.Modifying;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import jakarta.persistence.LockModeType;

import java.util.Optional;
/**
 * HAI KHÁI NIỆM CẦN NHỚ
 *
 * 1. Optional là "chiếc hộp có thể rỗng"
 *
 * Nếu repository trả thẳng RefreshToken, trường hợp không tìm thấy thường được
 * biểu diễn bằng null. Người gọi quên kiểm tra rồi gọi token.getId() sẽ gặp
 * NullPointerException. Optional buộc khả năng "không có kết quả" xuất hiện
 * ngay trong kiểu trả về:
 *
 *   Optional<RefreshToken> result = repository.findByTokenForUpdate(tokenHash);
 *   RefreshToken token = result.orElseThrow(
 *       () -> new AppException(ErrorCode.REFRESH_TOKEN_NOT_FOUND));
 *
 * Optional không xóa mọi NullPointerException khỏi chương trình; nó chỉ giúp
 * biểu diễn rõ trường hợp có/không có kết quả. Bản thân method vẫn không nên
 * trả về null thay cho Optional.empty().
 *
 * 2. @Param nối tham số Java với placeholder trong JPQL
 *
 * Trong câu query bên dưới, :user là placeholder:
 *
 *   UPDATE RefreshToken r SET r.revoked = true WHERE r.user = :user
 *
 * @Param("user") nói rõ đối số User của method sẽ được gắn vào placeholder
 * :user. Khai báo tường minh giúp query dễ đọc và không phụ thuộc việc compiler
 * có giữ lại tên tham số Java trong bytecode hay không.
 */

public interface RefreshTokenRepository extends JpaRepository<RefreshToken, Long> {
    // Chỉ đọc ID để xác định dòng User cần khóa; không tải entity token cũ vào persistence context.
    @Query("SELECT r.user.id FROM RefreshToken r WHERE r.token = :token")
    Optional<Long> findUserIdByToken(@Param("token") String token);

    /**
     * PESSIMISTIC_WRITE khiến hai request đồng thời không thể cùng đổi một
     * refresh token thành hai cặp token mới.
     */
    @Lock(LockModeType.PESSIMISTIC_WRITE)
    @Query("SELECT r FROM RefreshToken r WHERE r.token = :token")
    Optional<RefreshToken> findByTokenForUpdate(@Param("token") String token);

    // Hủy bỏ (Revoke) toàn bộ token cũ của User khi tạo token mới hoặc khi đăng xuất
    @Modifying // Đánh dấu đây là hàm làm thay đổi dữ liệu (Update/Delete)
    @Query("UPDATE RefreshToken r SET r.revoked = true WHERE r.user = :user")
    void revokeAllUserTokens(@Param("user") User user);
}
