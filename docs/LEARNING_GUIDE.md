# Hướng dẫn học Spring Boot qua Source Code

Tài liệu này được thiết kế để bạn đọc song song với mã nguồn.

## Chương 1: Tổng quan project và kiến trúc thư mục
- **Mục tiêu**: Nắm được các thành phần chính của một project Spring Boot thực tế.
- **File cần đọc**: Xem cấu trúc thư mục `src/main/java/com/learning`
- **Giải thích**:
  - `config`: Chứa cấu hình Security, Swagger, JPA Auditing.
  - `exception`: Bắt toàn bộ lỗi (Exception) và trả về format chuẩn.
  - `common/dto`: Các class dùng chung như `ApiResponse`, `PageResponse`.
  - Các module `auth`, `category`, `product`, `customer`, `order`: Chứa nghiệp vụ cụ thể. Mỗi module có cấu trúc: Controller -> Service -> Repository -> Entity/DTO.
- **Trả lời câu hỏi**: Tại sao lại chia theo module (feature) thay vì chia theo layer?
  - **Lý do 1:** Đóng gói tốt (Encapsulation). Có thể để Repository ở mức package-private, các tính năng khác không thể tự ý chọc vào DB của tính năng này.
  - **Lý do 2:** Dễ điều hướng. Khi cần sửa tính năng Product, Dev chỉ cần mở đúng thư mục `product` là thấy toàn bộ vòng đời thay vì nhảy cóc qua 5 thư mục khác nhau.
  - **Lý do 3:** Dễ cắt ra thành Microservices sau này.

## Chương 2: Luồng request đi qua Controller -> Service -> Repository
- **Mục tiêu**: Hiểu đường đi của 1 API.
- **File cần đọc**: `CategoryController.java` -> `CategoryService.java` -> `CategoryRepository.java`
- **Giải thích**:
  - Khi client gọi GET `/api/v1/categories`, `CategoryController` tiếp nhận.
  - Controller gọi `categoryService.findAll()`.
  - Service gọi `categoryRepository.findAll()` để lấy data từ Database.
  - Service dùng `CategoryMapper` để biến Entity thành DTO và trả về cho Controller.
- **Giải bài tập**: Thêm log ở `CategoryController`.
  ```java
  // Trong CategoryController.java
  @GetMapping
  public ResponseEntity<ApiResponse<List<CategoryResponse>>> getAll() {
      log.info("Có request gọi vào API lấy danh sách danh mục"); // Code thêm vào
      return ResponseEntity.ok(...);
  }
  ```
  **Kết quả hiển thị trên Console:**
  `2023-10-27 10:00:00 INFO  com.learning.category.CategoryController - Có request gọi vào API lấy danh sách danh mục`

## Chương 3: Vì sao không dùng Entity làm request/response
- **Mục tiêu**: Hiểu sự cần thiết của DTO.
- **File cần đọc**: `Product.java`, `ProductRequest.java`, `ProductResponse.java`
- **Giải thích**:
  - Entity `Product` chứa các cột thực tế trong database. Nếu trả thẳng ra ngoài, có thể làm lộ thông tin nhạy cảm hoặc bị lỗi vòng lặp (Circular Reference) khi có quan hệ `@ManyToOne`.
  - DTO (Data Transfer Object) giúp giấu đi cấu trúc DB thực sự và chỉ nhận/trả đúng các trường cần thiết. `ProductMapper` dùng thư viện MapStruct để tự động copy dữ liệu từ Entity sang DTO.

## Chương 4: Validation hoạt động thế nào
- **Mục tiêu**: Ngăn dữ liệu rác vào Database.
- **File cần đọc**: `ProductRequest.java`, `ProductController.java` (hàm create)
- **Giải thích**:
  - Trong `ProductRequest`, ta dùng `@NotBlank`, `@DecimalMin`, `@NotNull`.
  - Trong `ProductController`, ta đặt `@Valid` trước `@RequestBody`. Spring sẽ tự động kiểm tra data gửi lên. Nếu sai, nó ném ra `MethodArgumentNotValidException`.

## Chương 5: Global Exception Handler
- **Mục tiêu**: Trả lỗi JSON chuẩn hóa.
- **File cần đọc**: `GlobalExceptionHandler.java`, `ApiResponse.java`
- **Giải thích**:
  - Thay vì mỗi Controller try-catch, `@RestControllerAdvice` bắt tất cả lỗi.
  - Khi `MethodArgumentNotValidException` xảy ra, nó sẽ nhóm các lỗi lại và trả về fieldErrors.
- **Giải câu hỏi**: Thử ném ra `AppException(ErrorCode.CATEGORY_NOT_FOUND)` ở một API.
  ```json
  {
      "timestamp": "2023-10-27T10:05:00",
      "status": 404,
      "code": "CAT_2001",
      "error": "Not Found",
      "message": "Không tìm thấy danh mục",
      "path": "/api/v1/categories/999"
  }
  ```

## Chương 6: Spring Security + JWT
- **Mục tiêu**: Bảo mật API.
- **File cần đọc**: `SecurityConfig.java`, `JwtAuthenticationFilter.java`, `AuthService.java`
- **Giải thích**:
  - `SecurityConfig` chặn các request chưa có token (trừ login/register).
  - Khi login thành công, `JwtTokenProvider` tạo 1 chuỗi JWT.
  - Khi gọi API, client truyền JWT vào header. `JwtAuthenticationFilter` sẽ cắt chuỗi này, xác thực và báo cho Spring biết user này là ai.

## Chương 7: Refresh token
- **Mục tiêu**: Giữ người dùng đăng nhập mà không cần bắt họ nhập mật khẩu liên tục.
- **File cần đọc**: `RefreshToken.java`, `AuthService.java` (hàm login và refreshToken)
- **Giải thích**:
  - Access Token sống ngắn (1 tiếng). Khi hết hạn, client gửi Refresh Token (sống lâu hơn, VD 24h) lên API `/refresh` để đổi lấy Access Token mới.
  - Refresh Token được lưu trong DB để có thể thu hồi (Revoke) khi user logout hoặc đổi mật khẩu.

## Chương 8: Transaction khi tạo order và trừ tồn kho
- **Mục tiêu**: Đảm bảo tính toàn vẹn dữ liệu (ACID).
- **File cần đọc**: `OrderService.java` (hàm create)
- **Giải thích**:
  - Hàm `create` đánh dấu `@Transactional`.
  - Trong hàm, ta làm nhiều việc: Check tồn kho -> Trừ tồn kho -> Lưu OrderItem -> Lưu Order.
  - Giả sử lưu Order bị lỗi DB, nhờ có `@Transactional`, việc trừ tồn kho ở bước trước đó sẽ bị hoàn tác (rollback), đảm bảo kho không bị trừ oan.

## Chương 9: Flyway migration và seed data
- **Mục tiêu**: Quản lý phiên bản Database.
- **File cần đọc**: `application.yml`, `db/migration/V1__init_schema.sql`, `V2__insert_data.sql`
- **Giải thích**:
  - Khi chạy app, Flyway sẽ tạo bảng lịch sử `flyway_schema_history`. Nó kiểm tra xem V1, V2 đã chạy chưa, nếu chưa sẽ chạy để tạo bảng và dữ liệu.
  - Tuyệt đối không được sửa file migration đã chạy ở môi trường thật, phải tạo V3, V4...

## Chương 10: Cách đọc test
- **Mục tiêu**: Đảm bảo code không bị lỗi khi sửa đổi.
- **File cần đọc**: `OrderServiceTest.java`, `IntegrationTest.java`
- **Giải thích**:
  - `OrderServiceTest` dùng Mockito để làm giả (mock) database, tập trung test logic "Trừ tồn kho".
  - `IntegrationTest` chạy cả server với database ảo H2 để test luồng từ API gọi vào Database.
