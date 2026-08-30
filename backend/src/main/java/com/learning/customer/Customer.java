package com.learning.customer;

import com.learning.common.entity.BaseAuditEntity;
import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

/**
 * [TẦNG ENTITY - KHÁCH HÀNG]
 */
@Entity
@Table(name = "customers")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class Customer extends BaseAuditEntity {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @OneToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "user_id", unique = true)
    private com.learning.user.User user;

    @Column(nullable = false, length = 100)
    private String fullName;

    @Column(nullable = false, unique = true, length = 100)
    private String email;

    // Hồ sơ được tạo cùng lúc đăng ký có thể chưa có số điện thoại.
    // API quản trị Customer vẫn yêu cầu phone qua CustomerRequest.
    @Column(unique = true, length = 20)
    private String phone;

    @Column(length = 500)
    private String address;

    @Column(nullable = false)
    private boolean active = true;
}
