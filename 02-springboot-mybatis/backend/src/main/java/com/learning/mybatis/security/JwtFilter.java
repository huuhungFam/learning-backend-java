// Package gom các class cùng nghiệp vụ; đường dẫn thư mục phản chiếu tên package.
package com.learning.mybatis.security;

// AuthMapper: dùng tên ngắn cho kiểu được sử dụng bên dưới.
import com.learning.mybatis.auth.AuthMapper;
// JwtException: dùng tên ngắn cho kiểu được sử dụng bên dưới.
import io.jsonwebtoken.JwtException;
// FilterChain: dùng tên ngắn cho kiểu được sử dụng bên dưới.
import jakarta.servlet.FilterChain;
// ServletException: dùng tên ngắn cho kiểu được sử dụng bên dưới.
import jakarta.servlet.ServletException;
// HttpServletRequest: dùng tên ngắn cho kiểu được sử dụng bên dưới.
import jakarta.servlet.http.HttpServletRequest;
// HttpServletResponse: dùng tên ngắn cho kiểu được sử dụng bên dưới.
import jakarta.servlet.http.HttpServletResponse;
// IOException: dùng tên ngắn cho kiểu được sử dụng bên dưới.
import java.io.IOException;
// HttpStatus: Các mã HTTP như 400, 401, 404.
import org.springframework.http.HttpStatus;
// UsernamePasswordAuthenticationToken: dùng tên ngắn cho kiểu được sử dụng bên dưới.
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
// SecurityContextHolder: Lấy Authentication của request hiện tại.
import org.springframework.security.core.context.SecurityContextHolder;
// WebAuthenticationDetailsSource: dùng tên ngắn cho kiểu được sử dụng bên dưới.
import org.springframework.security.web.authentication.WebAuthenticationDetailsSource;
// Component: dùng tên ngắn cho kiểu được sử dụng bên dưới.
import org.springframework.stereotype.Component;
// OncePerRequestFilter: dùng tên ngắn cho kiểu được sử dụng bên dưới.
import org.springframework.web.filter.OncePerRequestFilter;

@Component // Bean filter sẽ được thêm vào SecurityFilterChain.
public class JwtFilter extends OncePerRequestFilter { // Khai báo class JwtFilter; các field giữ dữ liệu/dependency, các method định nghĩa hành vi.
    private final JwtService jwt; // Kiểm tra chữ ký/expiration.
    private final AuthMapper mapper; // Đọc lại user, role và quyền mới nhất.
    private final SecurityErrorWriter errors; // Trả JSON lỗi ngay tại filter.
    public JwtFilter(JwtService jwt, AuthMapper mapper, SecurityErrorWriter errors) { // Nhận dependency/cấu hình và gán vào field để object sẵn sàng hoạt động.
        this.jwt = jwt; // Gán dịch vụ token.
        this.mapper = mapper; // Gán mapper database.
        this.errors = errors; // Gán writer dùng chung.
    } // Kết thúc constructor.
    @Override // OncePerRequestFilter gọi method này trong chuỗi filter.
    protected void doFilterInternal(HttpServletRequest request, HttpServletResponse response, FilterChain chain) throws ServletException, IOException { // Tham gia pipeline filter, xử lý hoặc chuyển tiếp request.
        String header = request.getHeader("Authorization"); // Header Bearer do client chủ động gửi.
        if (header != null && header.startsWith("Bearer ")) { // Request không có token sẽ được luật endpoint quyết định public/401.
            try { // Chỉ bao phần xác thực, không nuốt exception nghiệp vụ của controller.
                Long id = jwt.userId(header.substring(7)); // Bỏ prefix "Bearer " rồi kiểm tra JWT.
                var user = mapper.findById(id); // JWT đúng chữ ký chưa đủ: user phải còn tồn tại.
                if (user.isEmpty()) { errors.write(request, response, HttpStatus.UNAUTHORIZED, "Tài khoản không còn tồn tại"); return; } // Dừng filter nếu danh tính đã bị xóa.
                if (!user.get().isActive()) { errors.write(request, response, HttpStatus.FORBIDDEN, "Tài khoản đã bị khóa"); return; } // Access token còn hạn cũng không vượt qua active=false.
                var principal = new UserPrincipal(user.get(), mapper.roles(id), mapper.permissions(id)); // Quyền không lấy từ claim cũ.
                var authentication = new UsernamePasswordAuthenticationToken(principal, null, principal.getAuthorities()); // Constructor này biểu diễn Authentication đã xác thực.
                authentication.setDetails(new WebAuthenticationDetailsSource().buildDetails(request)); // Gắn metadata như remote address.
                SecurityContextHolder.getContext().setAuthentication(authentication); // Service/@PreAuthorize biết ai đang gọi.
            } catch (JwtException | IllegalArgumentException exception) { // Token giả, hết hạn, hỏng subject đều là 401.
                SecurityContextHolder.clearContext(); // Không để sót danh tính từ lần xác thực thất bại.
                errors.write(request, response, HttpStatus.UNAUTHORIZED, "Access token không hợp lệ hoặc đã hết hạn"); // Không lộ chi tiết chữ ký.
                return; // Không đi tiếp controller sau khi đã ghi response lỗi.
            } // Kết thúc khối xác thực JWT.
        } // Kết thúc xử lý Bearer header.
        chain.doFilter(request, response); // Chuyển cho filter tiếp theo rồi controller nếu đủ quyền.
    } // Kết thúc doFilterInternal.
} // Kết thúc JwtFilter.

