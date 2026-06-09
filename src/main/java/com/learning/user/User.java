package com.learning.user;

import com.learning.common.entity.BaseAuditEntity;
import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.util.HashSet;
import java.util.Set;

/**
 * Entity lưu thông tin người dùng trong hệ thống (Tài khoản đăng nhập).
 */
@Entity
@Table(name = "users")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class User extends BaseAuditEntity {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false, unique = true, length = 100)
    private String email;

    @Column(nullable = false)
    private String password;

    @Column(name = "full_name", nullable = false, length = 100)
    private String fullName;

    // Trạng thái tài khoản (true = hoạt động, false = bị khóa)
    @Column(nullable = false)
    private boolean active = true;

    /**
     * Mối quan hệ Many-to-Many giữa User và Role. (Một User có thể có nhiều Role).
     * fetch = FetchType.EAGER: Vì Spring Security cần load toàn bộ Role mỗi khi xác thực user, 
     * nên ta để EAGER để load Role lên cùng với User ngay lập tức để tránh lỗi LazyInitializationException.
     */
    @ManyToMany(fetch = FetchType.EAGER)
    @JoinTable(
            name = "users_roles",
            joinColumns = @JoinColumn(name = "user_id"),
            inverseJoinColumns = @JoinColumn(name = "role_id")
    )
    private Set<Role> roles = new HashSet<>();
}
