package com.learning.user;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

/**
 * Permission là một hành động nhỏ mà hệ thống cho phép thực hiện.
 * Ví dụ: PRODUCT_WRITE hoặc ORDER_STATUS_UPDATE.
 *
 * Role trả lời "người này thuộc nhóm nào?"; Permission trả lời
 * "nhóm đó được làm hành động cụ thể nào?".
 */
@Entity
@Table(name = "permissions")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class Permission {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false, unique = true, length = 100)
    private String name;

    @Column(length = 255)
    private String description;
}
