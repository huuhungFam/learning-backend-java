package com.learning.security;

import jakarta.servlet.FilterChain;
import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.lang.NonNull;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.authentication.DisabledException;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.web.authentication.WebAuthenticationDetailsSource;
import org.springframework.stereotype.Component;
import org.springframework.util.StringUtils;
import org.springframework.web.filter.OncePerRequestFilter;

import java.io.IOException;

/**
 * BẢO VỆ CỬA KHẨU (JWT FILTER)
 * 
 * Lớp này giống như "Bác bảo vệ" đứng ở cổng của hệ thống API.
 * MỖI MỘT LẦN (OncePerRequestFilter) có ai đó gọi bất kỳ API nào, request đó đều phải đi qua cái phễu này trước tiên.
 * Nhiệm vụ của nó: Chặn xe lại, soi xem ông khách này có mang theo Tấm Thẻ Bài (JWT) không, 
 * thẻ đó có phải hàng thật không, và nếu thật thì ông này là ai.
 */
@Component
@RequiredArgsConstructor
@Slf4j
public class JwtAuthenticationFilter extends OncePerRequestFilter {

    private final JwtTokenProvider tokenProvider;
    private final CustomUserDetailsService customUserDetailsService;
    private final JwtAuthenticationEntryPoint authenticationEntryPoint;

    /**
     * Hàm lõi xử lý mọi request đi qua.
     */
    @Override
    protected void doFilterInternal(
            @NonNull HttpServletRequest request,
            @NonNull HttpServletResponse response,
            @NonNull FilterChain filterChain
    ) throws ServletException, IOException {
        try {
            // BƯỚC 1: Lấy thẻ bài từ trong túi của khách (Lấy JWT từ HTTP Header)
            String jwt = getJwtFromRequest(request);

            // BƯỚC 2: Mày có thẻ thật không? Có bị làm giả không? Có hết hạn chưa?
            if (StringUtils.hasText(jwt) && tokenProvider.validateToken(jwt)) {
                
                // BƯỚC 3: Thẻ thật! Đọc thông tin ID giấu bên trong thẻ.
                Long userId = tokenProvider.getUserIdFromJWT(jwt);

                // BƯỚC 4: Vào Database kiểm tra xem người này có thật sự tồn tại không (Lỡ bị khóa tài khoản hôm qua rồi thì sao?)
                UserDetails userDetails = customUserDetailsService.loadUserById(userId);
                if (!userDetails.isEnabled()) {
                    throw new DisabledException("Tài khoản đã bị khóa");
                }

                // BƯỚC 5: Đóng dấu giáp lai - Xác nhận người này hợp lệ và gán Quyền (Authorities) cho họ.
                UsernamePasswordAuthenticationToken authentication = new UsernamePasswordAuthenticationToken(
                        userDetails, null, userDetails.getAuthorities()
                );
                
                // Lưu thêm thông tin IP, Browser của người dùng vào vé
                authentication.setDetails(new WebAuthenticationDetailsSource().buildDetails(request));

                // BƯỚC 6: Trao thẻ vào tay Hệ Thống (Cất vào SecurityContextHolder)
                // Từ giây phút này trở đi, ở bất kỳ đâu trong dự án, ta cũng có thể gọi:
                // SecurityContextHolder.getContext().getAuthentication() để biết được "Đứa nào đang gọi hàm này vậy?".
                SecurityContextHolder.getContext().setAuthentication(authentication);
            }
        } catch (DisabledException ex) {
            // Access token vẫn có thể còn hạn sau khi Admin khóa tài khoản.
            // Phải kiểm tra trạng thái DB ở mỗi request và dừng ngay tại đây.
            SecurityContextHolder.clearContext();
            authenticationEntryPoint.commence(request, response, ex);
            return;
        } catch (Exception ex) {
            // Nếu có ai cố tình hack, sửa chữ ký token, hoặc token hết hạn... thì tóm lại và in ra log.
            log.debug("Không thể xác thực JWT trong Filter: {}", ex.getMessage());
            // LƯU Ý: Ở đây ta không throw lỗi văng ra ngoài, vì việc chặn cửa (Trả về 401/403) 
            // sẽ do cấu hình SecurityConfig đảm nhiệm ở bước tiếp theo.
        }

        // Token không hợp lệ sẽ đi tiếp mà không có Authentication để SecurityConfig trả 401.
        // Riêng tài khoản bị khóa đã được trả 403 và return ở nhánh catch phía trên.
        filterChain.doFilter(request, response);
    }

    /**
     * HÀM NỘI BỘ: Cắt tỉa cái vé (JWT) cho sạch sẽ.
     * Quy chuẩn quốc tế (OAuth2) yêu cầu thẻ JWT khi gửi lên phải có chữ "Bearer " đứng đằng trước.
     * Ví dụ Header: "Authorization: Bearer eyJhbGciOiJIUzUxMiJ9..."
     * Hàm này sẽ kiểm tra xem Header có đúng chuẩn không, nếu đúng thì chặt bỏ chữ "Bearer " 
     * để lấy ra đúng chuỗi mã hóa "eyJhb..."
     */
    private String getJwtFromRequest(HttpServletRequest request) {
        String bearerToken = request.getHeader("Authorization");
        // Kiểm tra Token có tồn tại và có bắt đầu bằng "Bearer " không
        if (StringUtils.hasText(bearerToken) && bearerToken.startsWith("Bearer ")) {
            return bearerToken.substring(7); // Cắt 7 ký tự đầu đi
        }
        return null;
    }
}
