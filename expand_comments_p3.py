import os

base_dir = r"c:\CODING\Hojc\learning_spring_code+doc\src\main\java\com\learning"

files = {
    "config/SecurityConfig.java": """package com.learning.config;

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
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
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
     * BỘ MÃ HÓA MẬT KHẨU
     * Spring Security không bao giờ tin tưởng mật khẩu lưu thô. 
     * Ta khai báo BCryptPasswordEncoder ở đây để Spring biết dùng thuật toán gì để băm (Hash) mật khẩu.
     */
    @Bean
    public PasswordEncoder passwordEncoder() {
        return new BCryptPasswordEncoder();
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
""",
    "customer/CustomerService.java": """package com.learning.customer;

import com.learning.exception.AppException;
import com.learning.exception.ErrorCode;
import com.learning.user.User;
import com.learning.user.UserRepository;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.stream.Collectors;

/**
 * CUSTOMER SERVICE - LƯU TRỮ HỒ SƠ KHÁCH HÀNG
 * Khác biệt giữa User và Customer:
 * - User: Dùng để ĐĂNG NHẬP (Chứa Email, Password, Phân quyền).
 * - Customer: Chứa THÔNG TIN GIAO HÀNG (Địa chỉ, SĐT). 
 * Khách vãng lai (không có tài khoản) vẫn có thể mua hàng, lúc này họ sẽ có 1 bản ghi Customer riêng biệt 
 * nhưng trường userId sẽ bị null.
 */
@Service
@RequiredArgsConstructor
@Slf4j
public class CustomerService {

    private final CustomerRepository customerRepository;
    private final UserRepository userRepository;
    private final CustomerMapper customerMapper;

    public List<CustomerResponse> getAll() {
        return customerRepository.findAll().stream()
                .map(customerMapper::toResponse)
                .collect(Collectors.toList());
    }

    public CustomerResponse getById(Long id) {
        Customer customer = customerRepository.findById(id)
                .orElseThrow(() -> new AppException(ErrorCode.CUSTOMER_NOT_FOUND));
        return customerMapper.toResponse(customer);
    }

    /**
     * TẠO HỒ SƠ KHÁCH HÀNG
     */
    @Transactional
    public CustomerResponse create(CustomerRequest request) {
        log.info("Khởi tạo hồ sơ khách hàng mới: {}", request.getFullName());
        Customer customer = customerMapper.toEntity(request);

        // LƯU Ý KHI LIÊN KẾT:
        // Khách hàng có quyền "Không liên kết với User" nếu họ mua hàng ẩn danh (Không đăng nhập).
        // Nhưng nếu họ ĐÃ có tài khoản (truyền lên userId), ta phải bắt buộc check xem tài khoản đó có thực trong DB không.
        if (request.getUserId() != null) {
            User user = userRepository.findById(request.getUserId())
                    .orElseThrow(() -> new AppException(ErrorCode.USER_NOT_FOUND, "Không tìm thấy user với id: " + request.getUserId()));
            customer.setUser(user); // Móc nối Customer vào User (Làm cơ sở để sau này khách hàng đăng nhập xem lại lịch sử mua hàng)
        }

        customer = customerRepository.save(customer);
        return customerMapper.toResponse(customer);
    }

    /**
     * CẬP NHẬT HỒ SƠ KHÁCH HÀNG
     */
    @Transactional
    public CustomerResponse update(Long id, CustomerRequest request) {
        Customer customer = customerRepository.findById(id)
                .orElseThrow(() -> new AppException(ErrorCode.CUSTOMER_NOT_FOUND));

        customerMapper.updateEntity(customer, request);
        
        // Quá trình cập nhật cũng phải cân nhắc rủi ro Link/Unlink với User
        if (request.getUserId() != null) {
            User user = userRepository.findById(request.getUserId())
                    .orElseThrow(() -> new AppException(ErrorCode.USER_NOT_FOUND, "Không tìm thấy user với id: " + request.getUserId()));
            customer.setUser(user);
        } else {
            // Nếu người ta gỡ userId ra, ta gỡ liên kết đi
            customer.setUser(null);
        }

        customer = customerRepository.save(customer);
        return customerMapper.toResponse(customer);
    }

    /**
     * XÓA HỒ SƠ KHÁCH HÀNG
     * Xóa thẳng tay (Hard delete). Tuy nhiên cần cực kỳ lưu ý nếu khách này đã mua hàng 
     * (Bảng Order sẽ chỏ Foreign Key đến Customer). Nếu xóa Customer sẽ gây sụp đổ Database.
     * Cách xử lý tối ưu ở dự án thật: Dùng Soft Delete.
     */
    @Transactional
    public void delete(Long id) {
        if (!customerRepository.existsById(id)) {
            throw new AppException(ErrorCode.CUSTOMER_NOT_FOUND);
        }
        customerRepository.deleteById(id);
    }
}
"""
}

for rel_path, content in files.items():
    abs_path = os.path.join(base_dir, rel_path.replace("/", os.sep))
    os.makedirs(os.path.dirname(abs_path), exist_ok=True)
    with open(abs_path, "w", encoding="utf-8") as f:
        f.write(content)

print("Updated SecurityConfig, CustomerService with extensive context comments.")
