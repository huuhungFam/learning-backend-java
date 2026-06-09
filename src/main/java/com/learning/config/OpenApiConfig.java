package com.learning.config;

import io.swagger.v3.oas.annotations.OpenAPIDefinition;
import io.swagger.v3.oas.annotations.enums.SecuritySchemeIn;
import io.swagger.v3.oas.annotations.enums.SecuritySchemeType;
import io.swagger.v3.oas.annotations.info.Contact;
import io.swagger.v3.oas.annotations.info.Info;
import io.swagger.v3.oas.annotations.security.SecurityRequirement;
import io.swagger.v3.oas.annotations.security.SecurityScheme;
import org.springframework.context.annotation.Configuration;

/**
 * Cấu hình Swagger/OpenAPI để tạo giao diện test API trực quan.
 * Hỗ trợ hiển thị nút "Authorize" nhập JWT token.
 */
@Configuration
@OpenAPIDefinition(
        info = @Info(
                title = "Mini Order Management API",
                version = "1.0",
                description = "REST API cho hệ thống Mini Order Management",
                contact = @Contact(name = "Backend Learner")
        ),
        security = {
                // Đòi hỏi truyền Bearer Token cho mọi API
                @SecurityRequirement(name = "bearerAuth")
        }
)
@SecurityScheme(
        name = "bearerAuth",
        description = "JWT authentication",
        scheme = "bearer",
        type = SecuritySchemeType.HTTP,
        bearerFormat = "JWT",
        in = SecuritySchemeIn.HEADER // Đọc token từ HTTP Header
)
public class OpenApiConfig {
}
