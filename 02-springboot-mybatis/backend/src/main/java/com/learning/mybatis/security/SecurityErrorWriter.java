// Package gom các class cùng nghiệp vụ; đường dẫn thư mục phản chiếu tên package.
package com.learning.mybatis.security;

// ObjectMapper: Chuyển object Java ↔ JSON.
import com.fasterxml.jackson.databind.ObjectMapper;
// HttpServletRequest: dùng tên ngắn cho kiểu được sử dụng bên dưới.
import jakarta.servlet.http.HttpServletRequest;
// HttpServletResponse: dùng tên ngắn cho kiểu được sử dụng bên dưới.
import jakarta.servlet.http.HttpServletResponse;
// IOException: dùng tên ngắn cho kiểu được sử dụng bên dưới.
import java.io.IOException;
// URI: dùng tên ngắn cho kiểu được sử dụng bên dưới.
import java.net.URI;
// HttpStatus: Các mã HTTP như 400, 401, 404.
import org.springframework.http.HttpStatus;
// ProblemDetail: Định dạng JSON lỗi.
import org.springframework.http.ProblemDetail;
// Component: dùng tên ngắn cho kiểu được sử dụng bên dưới.
import org.springframework.stereotype.Component;

@Component // Filter đứng ngoài controller nên cần writer riêng, vẫn giữ JSON ProblemDetail thống nhất.
public class SecurityErrorWriter { // Khai báo class SecurityErrorWriter; các field giữ dữ liệu/dependency, các method định nghĩa hành vi.
    private final ObjectMapper json; // Bean Jackson do Spring Boot cấu hình.
    public SecurityErrorWriter(ObjectMapper json) { this.json = json; } // Constructor injection.
    public void write(HttpServletRequest request, HttpServletResponse response, HttpStatus status, String detail) throws IOException { // Ghi HTTP status và JSON lỗi tại filter, trước khi vào controller.
        ProblemDetail problem = ProblemDetail.forStatusAndDetail(status, detail); // Chứa type, title, status và detail.
        problem.setInstance(URI.create(request.getRequestURI())); // Chỉ rõ endpoint xảy ra lỗi.
        response.setStatus(status.value()); // HTTP status phải khớp trường status trong body.
        response.setContentType("application/problem+json"); // Media type dành cho ProblemDetail.
        response.setCharacterEncoding("UTF-8"); // Giữ tiếng Việt đúng encoding.
        json.writeValue(response.getOutputStream(), problem); // Ghi JSON bằng serializer, không nối chuỗi thủ công.
    } // Kết thúc writer.
} // Kết thúc SecurityErrorWriter.

