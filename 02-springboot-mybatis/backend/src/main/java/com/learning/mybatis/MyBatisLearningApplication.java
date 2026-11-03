// Package gom các class cùng nghiệp vụ; đường dẫn thư mục phản chiếu tên package.
package com.learning.mybatis;

// SpringApplication: dùng tên ngắn cho kiểu được sử dụng bên dưới.
import org.springframework.boot.SpringApplication;
// SpringBootApplication: dùng tên ngắn cho kiểu được sử dụng bên dưới.
import org.springframework.boot.autoconfigure.SpringBootApplication;
// Auto-configuration này tạo user/password mẫu nếu app chưa khai báo UserDetailsService; luồng login ở đây do AuthService xử lý.
import org.springframework.boot.autoconfigure.security.servlet.UserDetailsServiceAutoConfiguration;

@SpringBootApplication(exclude = UserDetailsServiceAutoConfiguration.class) // Quét bean và auto-config; tắt tài khoản in-memory mẫu vì project dùng AuthService/MyBatis/JWT.
public class MyBatisLearningApplication { // Khai báo class MyBatisLearningApplication; các field giữ dữ liệu/dependency, các method định nghĩa hành vi.
    public static void main(String[] args) { // JVM gọi đây khi chạy ứng dụng.
        SpringApplication.run(MyBatisLearningApplication.class, args); // Boot dựng ApplicationContext, datasource, Flyway, mapper và HTTP server.
    } // Kết thúc main.
} // Kết thúc class khởi động.

