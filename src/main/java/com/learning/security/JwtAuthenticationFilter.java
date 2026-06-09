package com.learning.security;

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
