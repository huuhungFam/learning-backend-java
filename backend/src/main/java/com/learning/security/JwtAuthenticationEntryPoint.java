package com.learning.security;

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
        // Chuyển lỗi sang GlobalExceptionHandler để dùng chung JSON contract.
        // Phần lớn AuthenticationException trả 401; DisabledException được tách riêng thành 403.
        resolver.resolveException(request, response, null, authException);
    }
}
