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
 * [TẦNG SECURITY - NHÀ MÁY IN TIỀN / IN THẺ JWT]
 * Class này là trái tim của hệ thống Xác thực. 
 * Nhiệm vụ 1: Nhận thông tin user (sau khi họ gõ đúng pass), đúc thành một Thẻ JWT (chuỗi ngoằn ngoèo).
 * Nhiệm vụ 2: Nhận một Thẻ JWT từ bên ngoài gửi vào, soi đèn laze xem nó là thẻ xịn hay thẻ fake.
 */
@Component
@Slf4j
public class JwtTokenProvider {

    // Đây là "Con dấu mộc đỏ" của Nhà máy. Chỉ có server mới biết chuỗi này.
    // Nếu hacker lấy được thẻ JWT về tự sửa thành "quyền Admin", hacker không thể có con dấu này để đóng lại, 
    // nên mang lên Server soi sẽ bị phát hiện ngay lập tức là thẻ fake.
    @Value("${jwt.secret}")
    private String jwtSecret;

    // JWT (Access Token) chỉ nên sống 15-30 phút để nếu bị trộm cũng ít rủi ro. 
    @Value("${jwt.expiration}")
    private long jwtExpirationInMs;

    /**
     * Giải mã chuỗi Base64 thành byte khóa HMAC; đây không phải thao tác băm secret.
     * Keys.hmacShaKeyFor kiểm tra độ dài khóa phù hợp với thuật toán được hỗ trợ.
     */
    private SecretKey getSigningKey() {
        byte[] keyBytes = Decoders.BASE64.decode(jwtSecret);
        return Keys.hmacShaKeyFor(keyBytes);
    }

    /**
     * HÀM IN THẺ (Sinh token)
     * Được gọi ở AuthService sau khi User đã chứng minh họ nhập đúng Email + Password.
     */
    public String generateToken(Authentication authentication) {
        CustomUserDetails userPrincipal = (CustomUserDetails) authentication.getPrincipal();

        Date now = new Date();
        Date expiryDate = new Date(now.getTime() + jwtExpirationInMs);

        // Quy tắc chung: Không bao giờ nhét Mật Khẩu hay Dữ liệu nhảy cảm vào JWT. 
        // Vì JWT chỉ KÝ (chống sửa) chứ KHÔNG MÃ HÓA (ai mang lên jwt.io cũng đọc được nội dung).
        // Cho nên ta chỉ nhét mỗi cái ID của user vào để nhận diện là đủ.
        return Jwts.builder()
                .subject(Long.toString(userPrincipal.getId())) // subject chứa ID người dùng
                .issuedAt(now) // Dùng cùng một mốc thời gian để tránh sai lệch mili-giây không cần thiết
                .expiration(expiryDate) // Thời điểm hết hạn (VD: 15 phút sau)
                .signWith(getSigningKey()) // Rập con dấu mộc đỏ lên
                .compact(); // Nén lại thành 1 chuỗi string
    }

    /**
     * HÀM BÓC THẺ (Đọc token lấy ID)
     * Thường dùng ở JwtAuthenticationFilter: Khi user ném token lên, ta bóc token lấy ID, 
     * rồi dùng ID chọc xuống DB lấy quyền hạn (Role) của user ra.
     */
    public Long getUserIdFromJWT(String token) {
        Claims claims = Jwts.parser()
                .verifyWith(getSigningKey()) // Phải lấy đúng con dấu ra để soi
                .build()
                .parseSignedClaims(token) // Bóc tách dữ liệu
                .getPayload(); // Lấy cục lõi (Payload)

        return Long.parseLong(claims.getSubject());
    }

    /**
     * HÀM KIỂM TRA THẺ CÓ HỢP LỆ HAY KHÔNG
     * Đây chính là "Bảo vệ cổng". Bất cứ token nào hết hạn, cấu trúc linh tinh, hoặc bị hacker lén sửa nội dung
     * (làm sai chữ ký so với mộc đỏ ban đầu) thì sẽ bị chặn đứng tại đây.
     */
    public boolean validateToken(String authToken) {
        try {
            Jwts.parser().verifyWith(getSigningKey()).build().parseSignedClaims(authToken);
            return true;
        } catch (MalformedJwtException ex) {
            log.warn("Invalid JWT token - Token sai định dạng");
        } catch (ExpiredJwtException ex) {
            log.debug("Expired JWT token - JWT đã hết thời gian sử dụng");
        } catch (UnsupportedJwtException ex) {
            log.warn("Unsupported JWT token - JWT thuộc loại hệ thống không hỗ trợ");
        } catch (JwtException ex) {
            log.warn("Invalid JWT signature or claims: {}", ex.getMessage());
        } catch (IllegalArgumentException ex) {
            log.warn("JWT claims string is empty - Chuỗi JWT trống");
        }
        return false;
    }
}
