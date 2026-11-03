// Package gom các class cùng nghiệp vụ; đường dẫn thư mục phản chiếu tên package.
package com.learning.mybatis.security;

// UserAccount: dùng tên ngắn cho kiểu được sử dụng bên dưới.
import com.learning.mybatis.auth.UserAccount;
// Jwts: Tạo và xác minh JWT bằng JJWT.
import io.jsonwebtoken.Jwts;
// Decoders: Đổi Base64 của secret thành bytes.
import io.jsonwebtoken.io.Decoders;
// Keys: Dựng khóa HMAC, kiểm độ dài tối thiểu.
import io.jsonwebtoken.security.Keys;
// SecretKey: Khóa mật mã Java để ký/kiểm chữ ký JWT.
import javax.crypto.SecretKey;
// Date: dùng tên ngắn cho kiểu được sử dụng bên dưới.
import java.util.Date;
// Value: dùng tên ngắn cho kiểu được sử dụng bên dưới.
import org.springframework.beans.factory.annotation.Value;
// Component: dùng tên ngắn cho kiểu được sử dụng bên dưới.
import org.springframework.stereotype.Component;

@Component // Chuyên trách tạo/kiểm tra JWT, không tự làm thuật toán chữ ký.
public class JwtService { // Khai báo class JwtService; các field giữ dữ liệu/dependency, các method định nghĩa hành vi.
    private final SecretKey key; // Khóa HMAC đã chuyển từ Base64 sang bytes.
    private final long seconds; // Access token ngắn hạn theo cấu hình.
    public JwtService(@Value("${jwt.secret}") String secret, @Value("${jwt.access-seconds}") long seconds) { // Nhận dependency/cấu hình và gán vào field để object sẵn sàng hoạt động.
        this.key = Keys.hmacShaKeyFor(Decoders.BASE64.decode(secret)); // JJWT kiểm độ dài tối thiểu; độ khó đoán phụ thuộc cách sinh secret.
        if (seconds < 60 || seconds > 3600) { throw new IllegalArgumentException("Access token phải sống từ 60 tới 3600 giây"); } // Fail fast cấu hình sai.
        this.seconds = seconds; // Chốt cấu hình sau khi bean được tạo.
    } // Kết thúc constructor.
    public String create(UserAccount user) { // Tạo JWT có ID tài khoản ở subject và các mốc phát hành/hết hạn.
        Date now = new Date(); // issuedAt là thời điểm phát hành.
        Date expiry = new Date(now.getTime() + seconds * 1000); // Date dùng milliseconds, cấu hình dùng seconds.
        return Jwts.builder().subject(user.getId().toString()).issuedAt(now).expiration(expiry).signWith(key).compact(); // JWT có ID và thời gian; không chứa password hay role/permission cũ.
    } // Kết thúc tạo token.
    public Long userId(String rawToken) { // Xác minh JWT rồi trả ID trong subject dưới dạng Long.
        String subject = Jwts.parser().verifyWith(key).build().parseSignedClaims(rawToken).getPayload().getSubject(); // Kiểm chữ ký và expiration trước khi lấy subject.
        return Long.valueOf(subject); // Subject không phải số hợp lệ sẽ bị filter trả 401.
    } // Kết thúc đọc userId.
    public long expiresIn() { return seconds; } // Trả thời gian sống để client biết lúc cần refresh.
} // Kết thúc JwtService.

