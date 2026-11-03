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
 * [TẦNG CONFIG - TÀI LIỆU API SỐNG CỦA DỰ ÁN]
 * Swagger (hay OpenAPI) là công cụ ma thuật giúp tự động quét toàn bộ Controller trong dự án
 * và vẽ ra một trang web cực xịn (thường ở /swagger-ui/index.html) để Test API mà không cần Postman.
 */
@Configuration
@OpenAPIDefinition(
        info = @Info(
                title = "Mini Order Management API",
                version = "1.0",
                description = "REST API cho hệ thống Mini Order Management",
                contact = @Contact(name = "Backend Learner")
        ),
        // Áp dụng lớp khóa 'bearerAuth' (được định nghĩa bên dưới) cho TẤT CẢ các API trong hệ thống.
        // Nghĩa là API nào trên Swagger cũng sẽ hiện ra ổ khóa để nhét JWT vào.
        security = {
                @SecurityRequirement(name = "bearerAuth")
        }
)
// Định nghĩa chi tiết 'bearerAuth' là cái gì: Nó là một cơ chế xác thực xài JWT, nhét token vào phần HEADER của request HTTP.
@SecurityScheme(
        name = "bearerAuth",
        description = "JWT authentication",
        scheme = "bearer",
        type = SecuritySchemeType.HTTP,
        bearerFormat = "JWT",
        in = SecuritySchemeIn.HEADER 
)
public class OpenApiConfig {
}
