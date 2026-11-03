package com.learning.token;

import com.learning.user.User;
import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.time.LocalDateTime;

/**
 * Entity lưu trữ Refresh Token của người dùng.
 * Refresh Token dùng để đổi lấy Access Token mới khi Access Token hết hạn, 
    giúp user không phải nhập mật khẩu liên tục.
 */
@Entity
@Table(name = "refresh_tokens")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class RefreshToken {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false, unique = true)
    private String token;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "user_id", nullable = false)
    private User user;

    @Column(name = "expiry_date", nullable = false)
    private LocalDateTime expiryDate;

    // Cờ đánh dấu token bị vô hiệu hóa (Khi user đăng xuất hoặc đổi pass)
    @Column(nullable = false)
    private boolean revoked = false;
}
