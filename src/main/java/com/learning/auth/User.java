package com.learning.auth;

import com.learning.common.entity.BaseAuditEntity;
import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.util.HashSet;
import java.util.Set;

/**
 * [TẦNG ENTITY - NGƯỜI DÙNG HỆ THỐNG]
 * Quản lý tài khoản đăng nhập (Admin, Staff, User). Khác với Customer (chỉ lưu thông tin mua hàng).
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

    // Email đăng nhập
    @Column(nullable = false, unique = true, length = 100)
    private String email;

    // Mật khẩu (đã được băm bằng Argon2)
    @Column(nullable = false)
    private String password;

    @Column(nullable = false, length = 100)
    private String fullName;

    @Column(nullable = false)
    private boolean active = true;

    /**
     * @ManyToMany: 1 User có nhiều Role, 1 Role thuộc về nhiều User.
     * @JoinTable: Hibernate sẽ tự động tạo ra một bảng trung gian tên là 'user_roles' 
     * để nối 'user_id' và 'role_id' lại với nhau. Cực kỳ tiện lợi.
     */
    @ManyToMany(fetch = FetchType.EAGER)
    @JoinTable(
            name = "user_roles",
            joinColumns = @JoinColumn(name = "user_id"),
            inverseJoinColumns = @JoinColumn(name = "role_id")
    )
    private Set<Role> roles = new HashSet<>();
}
