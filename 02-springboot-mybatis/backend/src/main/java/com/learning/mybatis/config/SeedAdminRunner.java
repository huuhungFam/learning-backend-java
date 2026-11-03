// Package gom các class cùng nghiệp vụ; đường dẫn thư mục phản chiếu tên package.
package com.learning.mybatis.config;

// AuthService: dùng tên ngắn cho kiểu được sử dụng bên dưới.
import com.learning.mybatis.auth.AuthService;
// Value: dùng tên ngắn cho kiểu được sử dụng bên dưới.
import org.springframework.beans.factory.annotation.Value;
// ApplicationArguments: dùng tên ngắn cho kiểu được sử dụng bên dưới.
import org.springframework.boot.ApplicationArguments;
// ApplicationRunner: dùng tên ngắn cho kiểu được sử dụng bên dưới.
import org.springframework.boot.ApplicationRunner;
// ConditionalOnProperty: dùng tên ngắn cho kiểu được sử dụng bên dưới.
import org.springframework.boot.autoconfigure.condition.ConditionalOnProperty;
// Component: dùng tên ngắn cho kiểu được sử dụng bên dưới.
import org.springframework.stereotype.Component;

@Component // Chạy sau khi Spring/Flyway đã khởi động thành công.
@ConditionalOnProperty(name = "app.seed-admin.enabled", havingValue = "true") // Chỉ tạo admin mẫu khi cấu hình bật rõ ràng.
public class SeedAdminRunner implements ApplicationRunner { // Khai báo class SeedAdminRunner; các field giữ dữ liệu/dependency, các method định nghĩa hành vi.
    private final AuthService auth; // Gọi service qua proxy để có transaction.
    private final String email; // Email bootstrap từ cấu hình.
    private final String password; // Password bootstrap local, không in log.
    public SeedAdminRunner(AuthService auth, @Value("${app.seed-admin.email}") String email, @Value("${app.seed-admin.password}") String password) { // Nhận dependency/cấu hình và gán vào field để object sẵn sàng hoạt động.
        this.auth = auth; // Dependency service.
        this.email = email; // Cấu hình danh tính admin ban đầu.
        this.password = password; // Cấu hình secret cục bộ.
    } // Kết thúc constructor.
    @Override // Hợp đồng ApplicationRunner được Boot gọi khi app sẵn sàng.
    public void run(ApplicationArguments args) { auth.bootstrapAdmin(email, password); } // Không thay password nếu tài khoản đã có.
} // Kết thúc runner.

