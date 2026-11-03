// Package gom các class cùng nghiệp vụ; đường dẫn thư mục phản chiếu tên package.
package com.learning.mybatis.config;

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
// UUID: dùng tên ngắn cho kiểu được sử dụng bên dưới.
import java.util.UUID;
// MDC: dùng tên ngắn cho kiểu được sử dụng bên dưới.
import org.slf4j.MDC;
// Ordered: dùng tên ngắn cho kiểu được sử dụng bên dưới.
import org.springframework.core.Ordered;
// Order: dùng tên ngắn cho kiểu được sử dụng bên dưới.
import org.springframework.core.annotation.Order;
// Component: dùng tên ngắn cho kiểu được sử dụng bên dưới.
import org.springframework.stereotype.Component;
// OncePerRequestFilter: dùng tên ngắn cho kiểu được sử dụng bên dưới.
import org.springframework.web.filter.OncePerRequestFilter;

@Component // Boot đăng ký filter hạ tầng độc lập với security filter.
@Order(Ordered.HIGHEST_PRECEDENCE) // Đặt requestId trước cả log/xử lý lỗi security.
public class RequestIdFilter extends OncePerRequestFilter { // Khai báo class RequestIdFilter; các field giữ dữ liệu/dependency, các method định nghĩa hành vi.
    @Override // Mỗi request được xử lý qua method này.
    protected void doFilterInternal(HttpServletRequest request, HttpServletResponse response, FilterChain chain) throws ServletException, IOException { // Tham gia pipeline filter, xử lý hoặc chuyển tiếp request.
        String supplied = request.getHeader("X-Request-Id"); // Client có thể gửi ID tương quan.
        String id = supplied != null && supplied.matches("[A-Za-z0-9_-]{1,64}") ? supplied : UUID.randomUUID().toString(); // Giới hạn input tránh ký tự xuống dòng và ID quá dài.
        response.setHeader("X-Request-Id", id); // Người gọi dùng ID để tra log.
        MDC.put("requestId", id); // Log pattern đọc từ MDC của thread hiện tại.
        try { chain.doFilter(request, response); } // Gọi toàn bộ phần còn lại của pipeline.
        finally { MDC.remove("requestId"); } // Thread pool tái sử dụng thread nên phải dọn sau request.
    } // Kết thúc filter.
} // Kết thúc RequestIdFilter.

