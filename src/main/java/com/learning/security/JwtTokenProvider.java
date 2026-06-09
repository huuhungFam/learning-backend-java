package com.learning.security;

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
