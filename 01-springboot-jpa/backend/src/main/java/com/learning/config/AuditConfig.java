package com.learning.config;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.data.domain.AuditorAware;
import org.springframework.data.jpa.repository.config.EnableJpaAuditing;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContextHolder;

import java.util.Optional;

/**
 * Cấu hình hệ thống Kiểm toán (Auditing) của JPA.
 * Tính năng này giúp tự động điền các cột created_by, updated_by mỗi khi lưu Entity.
 */
@Configuration
// Tách khỏi @SpringBootApplication để MVC slice không bị buộc khởi tạo JPA.
@EnableJpaAuditing(auditorAwareRef = "auditorProvider")
public class AuditConfig {

    @Bean
    public AuditorAware<String> auditorProvider() {
        return () -> {
            // Lấy thông tin user đang đăng nhập từ Spring Security Context
            Authentication authentication = SecurityContextHolder.getContext().getAuthentication();

            // Nếu user chưa đăng nhập hoặc là khách (anonymous), mặc định ghi là SYSTEM
            if (authentication == null || !authentication.isAuthenticated() || authentication.getPrincipal().equals("anonymousUser")) {
                return Optional.of("SYSTEM"); 
            }

            // Trả về tên (email) của User đang đăng nhập. JPA sẽ tự lấy tên này lưu vào cột created_by / updated_by
            return Optional.of(authentication.getName()); 
        };
    }
}
