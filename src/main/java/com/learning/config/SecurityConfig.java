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

    // Đây là class tự viết để bắt các lỗi 401 (Chưa đăng nhập) trả về dạng JSON thay vì trang báo lỗi trắng phớ
    private final JwtAuthenticationEntryPoint unauthorizedHandler;
    
    // Đây là Bác Bảo Vệ (Filter) đã được ta tự viết để moi cái thẻ JWT từ request ra và xác thực
    private final JwtAuthenticationFilter jwtAuthenticationFilter;

    /**
     * BỘ MÃ HÓA MẬT KHẨU (HIỆN ĐẠI HƠN BCRYPT)
     * Thay vì dùng BCrypt truyền thống, ta dùng Argon2 - thuật toán chiến thắng cuộc thi Password Hashing Competition.
     * Nó không chỉ chống tấn công Brute-force bằng CPU mà còn chống cả tấn công bằng phần cứng chuyên dụng (GPU/ASIC)
     * nhờ cơ chế ngốn RAM (Memory-hard).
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
                // Tắt tính năng phòng chống CSRF. Vì sao? 
                // Vì CSRF chỉ nguy hiểm khi ta dùng Session/Cookie (Lưu trạng thái). 
                // Còn ứng dụng này dùng JWT (Stateless - không trạng thái), nên không sợ CSRF.
                .csrf(AbstractHttpConfigurer::disable) 
                
                // Nếu ai đó gọi API cần quyền mà KHÔNG CÓ TOKEN, ném họ vào `unauthorizedHandler` để trả về lỗi 401 JSON.
                .exceptionHandling(exception -> exception.authenticationEntryPoint(unauthorizedHandler))
                
                // Khai báo rõ ràng: "Không lưu bất kỳ phiên làm việc (Session) nào vào Server". 
                // Mỗi request bay lên là một cá thể độc lập, Server không thèm nhớ ai là ai, trừ khi họ trình ra cái Token.
                .sessionManagement(session -> session.sessionCreationPolicy(SessionCreationPolicy.STATELESS)) 
                
                // Thiết lập quyền hạn cho từng tuyến đường (Endpoint)
                .authorizeHttpRequests(auth -> auth
                        // Cho phép truy cập tự do vào luồng Xác thực (Đăng ký, Đăng nhập, Xin token mới). 
                        // Vì chưa có token thì làm sao mà bắt họ trình token được!
                        .requestMatchers("/api/v1/auth/**").permitAll() 
                        
                        // Cho phép truy cập tự do vào tài liệu API (Swagger). Cực kỳ quan trọng để Frontend có cái mà đọc.
                        .requestMatchers("/v3/api-docs/**", "/swagger-ui/**", "/swagger-ui.html").permitAll() 
                        
                        // Cho phép Spring tự do văng ra trang lỗi mặc định nếu có (Thường ta đã chặn bằng GlobalExceptionHandler rồi)
                        .requestMatchers("/error").permitAll() 
                        
                        // TẤT CẢ các đường dẫn còn lại BẮT BUỘC phải Đã-Xác-Thực (Có Token Hợp Lệ) mới được đi qua.
                        .anyRequest().authenticated() 
                );

        // Chèn Bác Bảo Vệ "JwtAuthenticationFilter" lên ĐỨNG TRƯỚC Bác Bảo Vệ mặc định của Spring (UsernamePasswordAuthenticationFilter).
        // Mục đích: Ép các request phải được soi xét bằng thuật toán JWT của chúng ta trước khi đi sâu vào hệ thống.
        http.addFilterBefore(jwtAuthenticationFilter, UsernamePasswordAuthenticationFilter.class);

        return http.build();
    }
}
