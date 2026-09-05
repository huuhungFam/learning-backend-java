package com.learning.security;

import com.learning.exception.AppException;
import com.learning.exception.ErrorCode;
import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.security.authentication.DisabledException;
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
        // Tài khoản bị khóa là trường hợp riêng: giữ nguyên exception để handler trả 403/AUTH_1011.
        if (authException instanceof DisabledException) {
            resolver.resolveException(request, response, null, authException);
            return;
        }

        // Entry point bảo vệ API, không phải endpoint đăng nhập. Vì vậy thiếu/sai access token
        // phải là AUTH_1008; AUTH_1010 chỉ dành cho email/mật khẩu sai tại /auth/login.
        resolver.resolveException(request, response, null, new AppException(ErrorCode.UNAUTHORIZED));
    }
}
