// Package gom các class cùng nghiệp vụ; đường dẫn thư mục phản chiếu tên package.
package com.learning.mybatis.config;

// OpenAPIDefinition: dùng tên ngắn cho kiểu được sử dụng bên dưới.
import io.swagger.v3.oas.annotations.OpenAPIDefinition;
// Info: dùng tên ngắn cho kiểu được sử dụng bên dưới.
import io.swagger.v3.oas.annotations.info.Info;
// SecurityRequirement: dùng tên ngắn cho kiểu được sử dụng bên dưới.
import io.swagger.v3.oas.annotations.security.SecurityRequirement;
// SecurityScheme: dùng tên ngắn cho kiểu được sử dụng bên dưới.
import io.swagger.v3.oas.annotations.security.SecurityScheme;
// SecuritySchemeType: dùng tên ngắn cho kiểu được sử dụng bên dưới.
import io.swagger.v3.oas.annotations.enums.SecuritySchemeType;
// Configuration: dùng tên ngắn cho kiểu được sử dụng bên dưới.
import org.springframework.context.annotation.Configuration;

@Configuration // Đăng ký metadata để springdoc sinh tài liệu.
@OpenAPIDefinition(info = @Info(title = "MyBatis Sales Learning API", version = "1"), security = @SecurityRequirement(name = "bearerAuth")) // Swagger có nút Authorize dùng cho API được bảo vệ.
@SecurityScheme(name = "bearerAuth", type = SecuritySchemeType.HTTP, scheme = "bearer", bearerFormat = "JWT") // Client nhập access token, Swagger tự gắn Authorization: Bearer.
public class OpenApiConfig { // Annotation đã đủ metadata, không cần method rỗng chỉ để cấu hình.
} // Kết thúc OpenApiConfig.

