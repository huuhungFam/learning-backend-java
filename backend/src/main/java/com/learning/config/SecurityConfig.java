package com.learning.config;

import com.learning.security.JwtAuthenticationEntryPoint;
import com.learning.security.JwtAuthenticationFilter;
import lombok.RequiredArgsConstructor;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.config.annotation.authentication.configuration.AuthenticationConfiguration;
import org.springframework.security.config.annotation.method.configuration.EnableMethodSecurity;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.config.annotation.web.configuration.EnableWebSecurity;
import org.springframework.security.config.annotation.web.configurers.AbstractHttpConfigurer;
import org.springframework.security.config.http.SessionCreationPolicy;
import org.springframework.security.crypto.argon2.Argon2PasswordEncoder;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.security.web.SecurityFilterChain;
import org.springframework.security.web.authentication.UsernamePasswordAuthenticationFilter;
import org.springframework.http.HttpMethod;
import org.springframework.web.cors.CorsConfiguration;
import org.springframework.web.cors.CorsConfigurationSource;
import org.springframework.web.cors.UrlBasedCorsConfigurationSource;
import org.springframework.beans.factory.annotation.Value;

import java.util.Arrays;
import java.util.List;

/**
 * TRUNG TÂM ĐẦU NÃO CẤU HÌNH BẢO MẬT (SECURITY CONFIG)
 * Chịu trách nhiệm quyết định "Ai được vào, ai bị chặn" ở tầm mức hệ thống.
 * Toàn bộ các API đều phải đi qua chốt chặn cấu hình này trước khi vào Controller.
 */
@Configuration
@EnableWebSecurity // Kích hoạt lưới bảo mật Web của Spring Security
@EnableMethodSecurity // Kích hoạt khả năng phân quyền từng phương thức (Ví dụ dùng @PreAuthorize("hasRole('ADMIN')") trên đầu Controller)
@RequiredArgsConstructor
public class SecurityConfig {

    @Value("${app.cors.allowed-origins:http://localhost:5173}")
    private String allowedOrigins;

    // Đây là class tự viết để bắt các lỗi 401 (Chưa đăng nhập) trả về dạng JSON thay vì trang báo lỗi trắng phớ
    private final JwtAuthenticationEntryPoint unauthorizedHandler;
    
    // Đây là Bác Bảo Vệ (Filter) đã được ta tự viết để moi cái thẻ JWT từ request ra và xác thực
    private final JwtAuthenticationFilter jwtAuthenticationFilter;

    /**
     * BỘ MÃ HÓA MẬT KHẨU (HIỆN ĐẠI HƠN BCRYPT)
     * Dự án chọn Argon2 để học hướng password hashing hiện đại.
     * Argon2 có cơ chế memory-hard: ngoài CPU, quá trình dò mật khẩu còn cần nhiều bộ nhớ hơn,
     * làm brute-force bằng phần cứng trở nên tốn kém hơn.
     */
    @Bean
    public PasswordEncoder passwordEncoder() {
        return Argon2PasswordEncoder.defaultsForSpringSecurity_v5_8();
    }

    /**
     * QUẢN LÝ XÁC THỰC
     * Cung cấp Bean AuthenticationManager để chúng ta có thể gọi nó bên trong AuthService 
     * (Chính là cái hàm authenticationManager.authenticate(email, pass)).
     */
    @Bean
    public AuthenticationManager authenticationManager(AuthenticationConfiguration authenticationConfiguration) throws Exception {
        return authenticationConfiguration.getAuthenticationManager();
    }

    /**
     * LUẬT LỆ GIAO THÔNG (SECURITY FILTER CHAIN)
     * Thiết lập danh sách các con đường được thả rông và các con đường cần kiểm tra vé.
     */
    @Bean
    public SecurityFilterChain filterChain(HttpSecurity http) throws Exception {
        http
                // Project hiện nhận access token từ Authorization header; trình duyệt không tự gắn header này,
                // nên có thể tắt CSRF cho API stateless. Nếu sau này chuyển token sang Cookie, phải đánh giá lại
                // SameSite và CSRF token; không được hiểu đơn giản rằng "có JWT thì không có CSRF".
                .csrf(AbstractHttpConfigurer::disable) 
                .cors(cors -> cors.configurationSource(corsConfigurationSource()))
                
                // Nếu ai đó gọi API cần quyền mà KHÔNG CÓ TOKEN, ném họ vào `unauthorizedHandler` để trả về lỗi 401 JSON.
                .exceptionHandling(exception -> exception.authenticationEntryPoint(unauthorizedHandler))
                
                // Khai báo rõ ràng: "Không lưu bất kỳ phiên làm việc (Session) nào vào Server". 
                // Mỗi request bay lên là một cá thể độc lập, Server không thèm nhớ ai là ai, trừ khi họ trình ra cái Token.
                .sessionManagement(session -> session.sessionCreationPolicy(SessionCreationPolicy.STATELESS)) 
                
                // Thiết lập quyền hạn cho từng tuyến đường (Endpoint)
                .authorizeHttpRequests(auth -> auth
                        // Cho phép truy cập tự do vào luồng Xác thực (Đăng ký, Đăng nhập, Xin token mới). 
                        // Vì chưa có token thì làm sao mà bắt họ trình token được!
                        .requestMatchers(HttpMethod.POST,
                                "/api/v1/auth/register",
                                "/api/v1/auth/login",
                                "/api/v1/auth/refresh").permitAll()
                        
                        // Cho phép truy cập tự do vào tài liệu API (Swagger). Cực kỳ quan trọng để Frontend có cái mà đọc.
                        .requestMatchers("/v3/api-docs/**", "/swagger-ui/**", "/swagger-ui.html").permitAll() 
                        .requestMatchers("/actuator/health").permitAll()
                        
                        // Cho phép request nội bộ tới /error đi qua security. Các exception đã biết vẫn được
                        // GlobalExceptionHandler chuẩn hóa thành JSON trước khi cần tới fallback này.
                        .requestMatchers("/error").permitAll() 
                        
                        // TẤT CẢ các đường dẫn còn lại BẮT BUỘC phải Đã-Xác-Thực (Có Token Hợp Lệ) mới được đi qua.
                        .anyRequest().authenticated() 
                );

        // Chèn Bác Bảo Vệ "JwtAuthenticationFilter" lên ĐỨNG TRƯỚC Bác Bảo Vệ mặc định của Spring (UsernamePasswordAuthenticationFilter).
        // Mục đích: Ép các request phải được soi xét bằng thuật toán JWT của chúng ta trước khi đi sâu vào hệ thống.
        http.addFilterBefore(jwtAuthenticationFilter, UsernamePasswordAuthenticationFilter.class);

        return http.build();
    }

    @Bean
    public CorsConfigurationSource corsConfigurationSource() {
        CorsConfiguration configuration = new CorsConfiguration();
        configuration.setAllowedOrigins(Arrays.stream(allowedOrigins.split(","))
                .map(String::trim)
                .filter(origin -> !origin.isEmpty())
                .toList());
        configuration.setAllowedMethods(List.of("GET", "POST", "PUT", "PATCH", "DELETE", "OPTIONS"));
        configuration.setAllowedHeaders(List.of("Authorization", "Content-Type", RequestIdFilter.HEADER_NAME));
        // Browser chỉ đọc được custom response header nếu server expose rõ qua CORS.
        configuration.setExposedHeaders(List.of(RequestIdFilter.HEADER_NAME));
        configuration.setAllowCredentials(true);

        UrlBasedCorsConfigurationSource source = new UrlBasedCorsConfigurationSource();
        source.registerCorsConfiguration("/**", configuration);
        return source;
    }
}
