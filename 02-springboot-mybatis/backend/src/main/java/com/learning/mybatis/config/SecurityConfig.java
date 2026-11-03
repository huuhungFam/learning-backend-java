// Package gom các class cùng nghiệp vụ; đường dẫn thư mục phản chiếu tên package.
package com.learning.mybatis.config;

// JwtFilter: dùng tên ngắn cho kiểu được sử dụng bên dưới.
import com.learning.mybatis.security.JwtFilter;
// SecurityErrorWriter: dùng tên ngắn cho kiểu được sử dụng bên dưới.
import com.learning.mybatis.security.SecurityErrorWriter;
// Arrays: dùng tên ngắn cho kiểu được sử dụng bên dưới.
import java.util.Arrays;
// List: Danh sách có thứ tự.
import java.util.List;
// Value: dùng tên ngắn cho kiểu được sử dụng bên dưới.
import org.springframework.beans.factory.annotation.Value;
// FilterRegistrationBean: dùng tên ngắn cho kiểu được sử dụng bên dưới.
import org.springframework.boot.web.servlet.FilterRegistrationBean;
// Bean: dùng tên ngắn cho kiểu được sử dụng bên dưới.
import org.springframework.context.annotation.Bean;
// Configuration: dùng tên ngắn cho kiểu được sử dụng bên dưới.
import org.springframework.context.annotation.Configuration;
// HttpMethod: dùng tên ngắn cho kiểu được sử dụng bên dưới.
import org.springframework.http.HttpMethod;
// HttpStatus: Các mã HTTP như 400, 401, 404.
import org.springframework.http.HttpStatus;
// EnableMethodSecurity: dùng tên ngắn cho kiểu được sử dụng bên dưới.
import org.springframework.security.config.annotation.method.configuration.EnableMethodSecurity;
// HttpSecurity: dùng tên ngắn cho kiểu được sử dụng bên dưới.
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
// SessionCreationPolicy: dùng tên ngắn cho kiểu được sử dụng bên dưới.
import org.springframework.security.config.http.SessionCreationPolicy;
// BCryptPasswordEncoder: dùng tên ngắn cho kiểu được sử dụng bên dưới.
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
// PasswordEncoder: Hợp đồng hash/đối chiếu password.
import org.springframework.security.crypto.password.PasswordEncoder;
// SecurityFilterChain: dùng tên ngắn cho kiểu được sử dụng bên dưới.
import org.springframework.security.web.SecurityFilterChain;
// UsernamePasswordAuthenticationFilter: dùng tên ngắn cho kiểu được sử dụng bên dưới.
import org.springframework.security.web.authentication.UsernamePasswordAuthenticationFilter;
// CorsConfiguration: dùng tên ngắn cho kiểu được sử dụng bên dưới.
import org.springframework.web.cors.CorsConfiguration;
// UrlBasedCorsConfigurationSource: dùng tên ngắn cho kiểu được sử dụng bên dưới.
import org.springframework.web.cors.UrlBasedCorsConfigurationSource;

@Configuration // Nơi khai báo các bean cấu hình hạ tầng.
@EnableMethodSecurity // Bật @PreAuthorize trên method controller.
public class SecurityConfig { // Khai báo class SecurityConfig; các field giữ dữ liệu/dependency, các method định nghĩa hành vi.
    @Bean // Bean mã hóa dùng chung khi đăng ký và xác minh password.
    public PasswordEncoder passwordEncoder() { return new BCryptPasswordEncoder(12); } // BCrypt có salt riêng, cost 12 cho bản học này.
    @Bean // Security quản lý JwtFilter; tắt đăng ký servlet tự động để tránh chạy hai lần.
    public FilterRegistrationBean<JwtFilter> jwtRegistration(JwtFilter filter) { // Ngăn JwtFilter chạy trùng tại servlet và security chain.
        var registration = new FilterRegistrationBean<>(filter); // Spring Boot mặc định đăng ký Filter bean vào servlet container.
        registration.setEnabled(false); // Chỉ để filter chạy tại vị trí đã chọn trong security chain.
        return registration; // Trả cấu hình vô hiệu hóa servlet registration.
    } // Kết thúc bean filter registration.
    @Bean // Chuỗi luật bảo mật HTTP.
    public SecurityFilterChain security(HttpSecurity http, JwtFilter jwt, SecurityErrorWriter errors, @Value("${app.cors-origins}") String origins) throws Exception { // Dựng luật URL, CORS, session stateless và vị trí JWT filter.
        var cors = new CorsConfiguration(); // Chính sách trình duyệt gọi chéo origin.
        cors.setAllowedOrigins(Arrays.stream(origins.split(",")).map(String::trim).toList()); // Allowlist origin cụ thể.
        cors.setAllowedMethods(List.of("GET", "POST", "PUT", "PATCH", "DELETE", "OPTIONS")); // Method API dùng.
        cors.setAllowedHeaders(List.of("Authorization", "Content-Type", "X-Request-Id")); // Header được frontend gửi.
        cors.setExposedHeaders(List.of("X-Request-Id", "Location")); // Cho phép frontend đọc các header này.
        var source = new UrlBasedCorsConfigurationSource(); // Nối policy với đường dẫn.
        source.registerCorsConfiguration("/**", cors); // Áp dụng cho mọi endpoint.
        http.cors(config -> config.configurationSource(source)); // CORS được xử lý trước việc xác thực.
        http.csrf(config -> config.disable()); // API nhận Bearer header, chưa dùng auth cookie; chuyển cookie phải thiết kế lại CSRF.
        http.sessionManagement(config -> config.sessionCreationPolicy(SessionCreationPolicy.STATELESS)); // Không lưu session đăng nhập trên server.
        http.exceptionHandling(config -> config.authenticationEntryPoint((request, response, exception) -> errors.write(request, response, HttpStatus.UNAUTHORIZED, "Bạn cần đăng nhập"))); // Thiếu danh tính là 401.
        http.exceptionHandling(config -> config.accessDeniedHandler((request, response, exception) -> errors.write(request, response, HttpStatus.FORBIDDEN, "Bạn không có quyền thực hiện thao tác"))); // Có danh tính nhưng thiếu quyền là 403.
        http.authorizeHttpRequests(auth -> auth // Mở lambda nối URL với luật public/đăng nhập trong security chain.
            .requestMatchers(HttpMethod.POST, "/api/v1/auth/register", "/api/v1/auth/login", "/api/v1/auth/refresh").permitAll() // Người chưa login cần truy cập ba endpoint này.
            .requestMatchers(HttpMethod.GET, "/api/v1/categories/**", "/api/v1/products/**").permitAll() // Catalog được xem công khai.
            .requestMatchers("/actuator/health", "/v3/api-docs/**", "/swagger-ui/**", "/swagger-ui.html", "/error").permitAll() // Health và tài liệu local.
            .anyRequest().authenticated()); // Các endpoint còn lại cần Bearer token hợp lệ.
        http.addFilterBefore(jwt, UsernamePasswordAuthenticationFilter.class); // Xác thực JWT trước bước kiểm tra quyền.
        return http.build(); // Chốt SecurityFilterChain cho Spring.
    } // Kết thúc cấu hình HTTP.
} // Kết thúc SecurityConfig.

