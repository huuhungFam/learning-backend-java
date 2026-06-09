import os

base_dir = r"c:\CODING\Hojc\learning_spring_code+doc\src\main\java\com\learning"

files = {
    # ======= USER & ROLE ENTITIES =======
    "user/Role.java": """package com.learning.user;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

/**
 * Entity lưu danh sách các chức danh/quyền hạn (Role).
 * Ví dụ: ADMIN, STAFF, USER
 */
@Entity
@Table(name = "roles")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class Role {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false, unique = true, length = 50)
    private String name;
}
""",
    "user/User.java": """package com.learning.user;

import com.learning.common.entity.BaseAuditEntity;
import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.util.HashSet;
import java.util.Set;

/**
 * Entity lưu thông tin người dùng trong hệ thống (Tài khoản đăng nhập).
 */
@Entity
@Table(name = "users")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class User extends BaseAuditEntity {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false, unique = true, length = 100)
    private String email;

    @Column(nullable = false)
    private String password;

    @Column(name = "full_name", nullable = false, length = 100)
    private String fullName;

    // Trạng thái tài khoản (true = hoạt động, false = bị khóa)
    @Column(nullable = false)
    private boolean active = true;

    /**
     * Mối quan hệ Many-to-Many giữa User và Role. (Một User có thể có nhiều Role).
     * fetch = FetchType.EAGER: Vì Spring Security cần load toàn bộ Role mỗi khi xác thực user, 
     * nên ta để EAGER để load Role lên cùng với User ngay lập tức để tránh lỗi LazyInitializationException.
     */
    @ManyToMany(fetch = FetchType.EAGER)
    @JoinTable(
            name = "users_roles",
            joinColumns = @JoinColumn(name = "user_id"),
            inverseJoinColumns = @JoinColumn(name = "role_id")
    )
    private Set<Role> roles = new HashSet<>();
}
""",
    "user/UserRepository.java": """package com.learning.user;

import org.springframework.data.jpa.repository.JpaRepository;
import java.util.Optional;

public interface UserRepository extends JpaRepository<User, Long> {
    Optional<String> findEmailById(Long id);
    Optional<User> findByEmail(String email); // Tìm User theo email (dùng cho hàm Login)
    boolean existsByEmail(String email);      // Kiểm tra trùng lặp email khi đăng ký
}
""",
    "user/RoleRepository.java": """package com.learning.user;

import org.springframework.data.jpa.repository.JpaRepository;
import java.util.Optional;

public interface RoleRepository extends JpaRepository<Role, Long> {
    Optional<Role> findByName(String name);
}
""",
    # ======= REFRESH TOKEN =======
    "token/RefreshToken.java": """package com.learning.token;

import com.learning.user.User;
import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.time.LocalDateTime;

/**
 * Entity lưu trữ Refresh Token của người dùng.
 * Refresh Token dùng để đổi lấy Access Token mới khi Access Token hết hạn, 
 * giúp user không phải nhập mật khẩu liên tục.
 */
@Entity
@Table(name = "refresh_tokens")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class RefreshToken {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false, unique = true)
    private String token;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "user_id", nullable = false)
    private User user;

    @Column(name = "expiry_date", nullable = false)
    private LocalDateTime expiryDate;

    // Cờ đánh dấu token bị vô hiệu hóa (Khi user đăng xuất hoặc đổi pass)
    @Column(nullable = false)
    private boolean revoked = false;
}
""",
    "token/RefreshTokenRepository.java": """package com.learning.token;

import com.learning.user.User;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Modifying;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import java.util.Optional;

public interface RefreshTokenRepository extends JpaRepository<RefreshToken, Long> {
    Optional<RefreshToken> findByToken(String token);

    // Hủy bỏ (Revoke) toàn bộ token cũ của User khi tạo token mới hoặc khi đăng xuất
    @Modifying // Đánh dấu đây là hàm làm thay đổi dữ liệu (Update/Delete)
    @Query("UPDATE RefreshToken r SET r.revoked = true WHERE r.user = :user")
    void revokeAllUserTokens(@Param("user") User user);
}
""",
    # ======= SECURITY =======
    "security/CustomUserDetails.java": """package com.learning.security;

import com.learning.user.User;
import lombok.AllArgsConstructor;
import lombok.Getter;
import org.springframework.security.core.GrantedAuthority;
import org.springframework.security.core.authority.SimpleGrantedAuthority;
import org.springframework.security.core.userdetails.UserDetails;

import java.util.Collection;
import java.util.stream.Collectors;

/**
 * Lớp này là đại diện của người dùng (User) nhưng được gói lại theo chuẩn của Spring Security (UserDetails).
 * Spring Security chỉ làm việc với UserDetails chứ không biết User entity của chúng ta là gì.
 */
@Getter
@AllArgsConstructor
public class CustomUserDetails implements UserDetails {

    private final Long id;
    private final String email;
    private final String password;
    private final boolean active;
    private final Collection<? extends GrantedAuthority> authorities;

    // Hàm chuyển đổi từ Entity User -> CustomUserDetails
    public static CustomUserDetails create(User user) {
        // Chuyển danh sách các Role (Entity) thành danh sách GrantedAuthority của Spring Security
        // Lưu ý: Spring Security quy định Role phải có tiền tố "ROLE_"
        Collection<GrantedAuthority> authorities = user.getRoles().stream()
                .map(role -> new SimpleGrantedAuthority("ROLE_" + role.getName()))
                .collect(Collectors.toList());

        return new CustomUserDetails(
                user.getId(),
                user.getEmail(),
                user.getPassword(),
                user.isActive(),
                authorities
        );
    }

    // Các hàm bắt buộc của interface UserDetails
    @Override
    public Collection<? extends GrantedAuthority> getAuthorities() {
        return authorities;
    }

    @Override
    public String getPassword() {
        return password;
    }

    @Override
    public String getUsername() {
        return email; // Sử dụng email làm định danh (username) trong hệ thống
    }

    @Override
    public boolean isAccountNonExpired() { return true; }

    @Override
    public boolean isAccountNonLocked() { return true; }

    @Override
    public boolean isCredentialsNonExpired() { return true; }

    @Override
    public boolean isEnabled() { return active; } // Nếu active = false, Spring sẽ cấm đăng nhập
}
""",
    "security/CustomUserDetailsService.java": """package com.learning.security;

import com.learning.exception.ResourceNotFoundException;
import com.learning.user.User;
import com.learning.user.UserRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.stereotype.Service;

/**
 * Service đặc biệt của Spring Security dùng để tìm người dùng từ Database dựa vào username (email).
 */
@Service
@RequiredArgsConstructor
public class CustomUserDetailsService implements UserDetailsService {

    private final UserRepository userRepository;

    // Hàm này được Spring Security gọi ngầm khi người dùng thực hiện Đăng nhập (Login)
    @Override
    public UserDetails loadUserByUsername(String email) throws UsernameNotFoundException {
        User user = userRepository.findByEmail(email)
                .orElseThrow(() -> new UsernameNotFoundException("Không tìm thấy user với email: " + email));

        return CustomUserDetails.create(user); // Trả về dạng chuẩn của Spring Security
    }

    // Hàm này tự viết thêm để lấy User theo ID, dùng trong việc xác thực JWT token (ở Filter)
    public UserDetails loadUserById(Long id) {
        User user = userRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Không tìm thấy user với id: " + id));

        return CustomUserDetails.create(user);
    }
}
""",
    "security/JwtTokenProvider.java": """package com.learning.security;

import io.jsonwebtoken.*;
import io.jsonwebtoken.io.Decoders;
import io.jsonwebtoken.security.Keys;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.security.core.Authentication;
import org.springframework.stereotype.Component;

import javax.crypto.SecretKey;
import java.util.Date;

/**
 * Component chuyên sinh ra và giải mã JSON Web Token (JWT).
 */
@Component
@Slf4j
public class JwtTokenProvider {

    // Lấy secret key từ file cấu hình (application.yml)
    @Value("${jwt.secret}")
    private String jwtSecret;

    // Lấy thời gian sống của token từ cấu hình (thường là 1 tiếng)
    @Value("${jwt.expiration}")
    private long jwtExpirationInMs;

    // Mã hóa chuỗi secret thành khóa bí mật theo chuẩn của thư viện jjwt mới
    private SecretKey getSigningKey() {
        byte[] keyBytes = Decoders.BASE64.decode(jwtSecret);
        return Keys.hmacShaKeyFor(keyBytes);
    }

    // Hàm sinh token sau khi user đăng nhập thành công
    public String generateToken(Authentication authentication) {
        CustomUserDetails userPrincipal = (CustomUserDetails) authentication.getPrincipal();

        Date now = new Date();
        Date expiryDate = new Date(now.getTime() + jwtExpirationInMs);

        return Jwts.builder()
                .subject(Long.toString(userPrincipal.getId())) // subject thường chứa ID của user
                .issuedAt(new Date()) // Thời gian phát hành
                .expiration(expiryDate) // Thời gian hết hạn
                .signWith(getSigningKey()) // Ký điện tử để chống giả mạo
                .compact();
    }

    // Hàm giải mã JWT để lấy ra ID của User
    public Long getUserIdFromJWT(String token) {
        Claims claims = Jwts.parser()
                .verifyWith(getSigningKey())
                .build()
                .parseSignedClaims(token)
                .getPayload();

        return Long.parseLong(claims.getSubject());
    }

    // Hàm kiểm tra token có hợp lệ không (Đã hết hạn? Bị giả mạo? Không đúng cấu trúc?)
    public boolean validateToken(String authToken) {
        try {
            Jwts.parser().verifyWith(getSigningKey()).build().parseSignedClaims(authToken);
            return true;
        } catch (MalformedJwtException ex) {
            log.error("Invalid JWT token - Sai định dạng JWT");
        } catch (ExpiredJwtException ex) {
            log.error("Expired JWT token - JWT đã hết hạn");
        } catch (UnsupportedJwtException ex) {
            log.error("Unsupported JWT token - JWT không được hỗ trợ");
        } catch (IllegalArgumentException ex) {
            log.error("JWT claims string is empty - Chuỗi JWT trống rỗng");
        }
        return false;
    }
}
""",
    "security/JwtAuthenticationFilter.java": """package com.learning.security;

import jakarta.servlet.FilterChain;
import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.web.authentication.WebAuthenticationDetailsSource;
import org.springframework.stereotype.Component;
import org.springframework.util.StringUtils;
import org.springframework.web.filter.OncePerRequestFilter;

import java.io.IOException;

/**
 * Tấm lá chắn (Filter) chặn mọi request gửi tới Server.
 * Nhiệm vụ: Đọc JWT Token trong Header, nếu token xịn thì cho đi tiếp và ghi nhận danh tính user vào Spring.
 */
@Component
@RequiredArgsConstructor
@Slf4j
public class JwtAuthenticationFilter extends OncePerRequestFilter {

    private final JwtTokenProvider tokenProvider;
    private final CustomUserDetailsService customUserDetailsService;

    @Override
    protected void doFilterInternal(HttpServletRequest request, HttpServletResponse response, FilterChain filterChain)
            throws ServletException, IOException {
        try {
            // Bước 1: Lấy chuỗi JWT từ header
            String jwt = getJwtFromRequest(request);

            // Bước 2: Nếu có chuỗi JWT và chuỗi đó hợp lệ (do hàm validateToken kiểm tra)
            if (StringUtils.hasText(jwt) && tokenProvider.validateToken(jwt)) {
                
                // Bước 3: Lấy ID người dùng ra từ JWT
                Long userId = tokenProvider.getUserIdFromJWT(jwt);

                // Bước 4: Lấy đầy đủ thông tin User từ Database để biết họ có quyền (Role) gì
                UserDetails userDetails = customUserDetailsService.loadUserById(userId);

                // Bước 5: Cấp the bài (Authentication) cho người dùng này trong hệ thống Spring
                UsernamePasswordAuthenticationToken authentication = new UsernamePasswordAuthenticationToken(
                        userDetails, null, userDetails.getAuthorities());
                authentication.setDetails(new WebAuthenticationDetailsSource().buildDetails(request));

                // Lưu thẻ bài vào SecurityContextHolder để các Controller có thể biết "Ai đang gọi API"
                SecurityContextHolder.getContext().setAuthentication(authentication);
            }
        } catch (Exception ex) {
            log.error("Lỗi khi xác thực token ở Filter", ex);
        }

        // Bước 6: Cho phép request đi tiếp tới Controller hoặc Filter tiếp theo
        filterChain.doFilter(request, response);
    }

    // Hàm tiện ích lấy Token từ Authorization Header chuẩn "Bearer <token>"
    private String getJwtFromRequest(HttpServletRequest request) {
        String bearerToken = request.getHeader("Authorization");
        if (StringUtils.hasText(bearerToken) && bearerToken.startsWith("Bearer ")) {
            return bearerToken.substring(7); // Cắt bỏ 7 ký tự "Bearer " để lấy đúng chuỗi JWT
        }
        return null;
    }
}
""",
    "security/JwtAuthenticationEntryPoint.java": """package com.learning.security;

import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.security.core.AuthenticationException;
import org.springframework.security.web.AuthenticationEntryPoint;
import org.springframework.stereotype.Component;
import org.springframework.web.servlet.HandlerExceptionResolver;

import java.io.IOException;

/**
 * Lớp này giống như người bảo vệ cửa.
 * Nếu một người khách (Client) vãng lai chưa đăng nhập mà dám gọi API yêu cầu thẻ bài (Token),
 * Spring Security sẽ quăng AuthenticationException và lớp này sẽ chặn lại, không cho văng lỗi tùm lum.
 */
@Component
public class JwtAuthenticationEntryPoint implements AuthenticationEntryPoint {

    private final HandlerExceptionResolver resolver;

    public JwtAuthenticationEntryPoint(@Qualifier("handlerExceptionResolver") HandlerExceptionResolver resolver) {
        this.resolver = resolver;
    }

    @Override
    public void commence(HttpServletRequest request, HttpServletResponse response, AuthenticationException authException)
            throws IOException, ServletException {
        // Gom luôn lỗi này ném thẳng sang GlobalExceptionHandler để nó dịch lỗi ra JSON đẹp đẽ (trả về 401)
        resolver.resolveException(request, response, null, authException);
    }
}
""",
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
 * Trung tâm đầu não cấu hình Bảo mật toàn hệ thống.
 */
@Configuration
@EnableWebSecurity // Bật tính năng bảo mật Web
@EnableMethodSecurity // Bật tính năng chặn quyền ở từng method (dùng @PreAuthorize("hasRole('ADMIN')"))
@RequiredArgsConstructor
public class SecurityConfig {

    private final JwtAuthenticationEntryPoint unauthorizedHandler;
    private final JwtAuthenticationFilter jwtAuthenticationFilter;

    // Cung cấp công cụ mã hóa mật khẩu (BCrypt) cho Spring dùng
    @Bean
    public PasswordEncoder passwordEncoder() {
        return new BCryptPasswordEncoder();
    }

    // Công cụ làm nhiệm vụ so sánh mật khẩu lúc User đăng nhập
    @Bean
    public AuthenticationManager authenticationManager(AuthenticationConfiguration authenticationConfiguration) throws Exception {
        return authenticationConfiguration.getAuthenticationManager();
    }

    // Cấu hình các luật lệ giao thông (Luật chặn API)
    @Bean
    public SecurityFilterChain filterChain(HttpSecurity http) throws Exception {
        http
                .csrf(AbstractHttpConfigurer::disable) // Tắt CSRF vì ứng dụng REST API dùng JWT không bị lỗi này
                .exceptionHandling(exception -> exception.authenticationEntryPoint(unauthorizedHandler)) // Lỗi 401 nhảy vào đây
                .sessionManagement(session -> session.sessionCreationPolicy(SessionCreationPolicy.STATELESS)) // Tắt Session (Cookie) vì ta dùng Token
                .authorizeHttpRequests(auth -> auth
                        // Các API được thả rông (permitAll), ai cũng gọi được
                        .requestMatchers("/api/v1/auth/**").permitAll() 
                        .requestMatchers("/v3/api-docs/**", "/swagger-ui/**", "/swagger-ui.html").permitAll() // Thả rông Swagger
                        .requestMatchers("/error").permitAll() // Thả rông đường dẫn lỗi nội bộ
                        // Toàn bộ các API khác BẮT BUỘC phải mang theo Token
                        .anyRequest().authenticated() 
                );

        // Đặt tấm lá chắn JwtAuthenticationFilter đứng ngay trước cánh cửa chính của Spring Security
        // Để nó kiểm tra Token trước khi đưa vào hệ thống
        http.addFilterBefore(jwtAuthenticationFilter, UsernamePasswordAuthenticationFilter.class);

        return http.build();
    }
}
"""
}

for rel_path, content in files.items():
    abs_path = os.path.join(base_dir, rel_path.replace("/", os.sep))
    os.makedirs(os.path.dirname(abs_path), exist_ok=True)
    with open(abs_path, "w", encoding="utf-8") as f:
        f.write(content)

print("Updated security classes with comments.")
