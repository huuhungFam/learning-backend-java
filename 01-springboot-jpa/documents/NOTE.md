# Sổ tay hỏi đáp về project Spring Boot

File này trả lời các câu hỏi phát sinh khi đọc source. Nếu nội dung ở đây khác code hiện tại, ưu tiên theo thứ tự:

1. Acceptance criteria hoặc API specification đã được team xác nhận.
2. Test chứng minh hành vi mong muốn.
3. Source và cấu hình đang chạy.
4. Tài liệu giải thích như file này.

Tài liệu không phải bằng chứng rằng một công nghệ đã được triển khai. Muốn ghi vào CV, bạn phải chỉ được code, chạy được và giải thích được trade-off.

---

## 1. Có nên comment tiếng Việt ở mọi nơi không?

Không nên comment mọi dòng. Comment tốt giải thích điều code chưa tự nói được:

- Vì sao có business rule này.
- Vì sao chọn transaction, lock hoặc cách mapping này.
- Điều gì có thể hỏng nếu sửa thiếu bước.
- Contract hoặc giới hạn nào đến từ hệ thống bên ngoài.

Không cần comment lại câu lệnh hiển nhiên như `repository.save(entity)`. Comment quá nhiều dễ lỗi thời và làm người học bỏ qua tên class, method và test.

Các class phức tạp như `OrderService`, `AuthService`, `SecurityConfig` và `JwtAuthenticationFilter` có thể cần comment dài hơn. Controller hoặc DTO đơn giản chỉ cần comment khi có quyết định không rõ ràng.

---

## 2. Các file Python từng dùng để làm gì?

Một script Python có thể được dùng tạm thời để kiểm tra hoặc chỉnh sửa hàng loạt file. Nó không phải thành phần runtime của Spring Boot trừ khi build hoặc source gọi đến nó.

Project hiện không có file Python trong repository. Backend được build và chạy bằng Java 21 cùng Maven Wrapper. Nếu sau này xuất hiện script hỗ trợ, phải đọc nội dung và xác nhận phạm vi trước khi chạy; không nên ghi đè hàng loạt source chỉ để thêm comment.

---

## 3. Có bắt buộc dùng enum cho error code không?

Không bắt buộc, nhưng `ErrorCode` enum phù hợp với project này vì tập lỗi được quản lý tập trung. Mỗi hằng số mang:

- HTTP status.
- Mã lỗi nội bộ ổn định.
- Message mặc định.

Lợi ích là tránh hard-code lặp lại và giúp frontend xử lý bằng `code` thay vì so sánh message. Với hệ thống cần cấu hình lỗi động hoặc i18n phức tạp, team có thể dùng message bundle, class/record hoặc cơ chế khác. Enum là một lựa chọn thiết kế, không phải tiêu chuẩn duy nhất.

---

## 4. Vì sao `ErrorCode` không dùng `@NoArgsConstructor`?

Mỗi hằng số hiện phải có đủ `statusCode`, `code` và `message`, ví dụ:

```java
CATEGORY_NOT_FOUND(404, "CAT_2001", "Không tìm thấy danh mục")
```

Constructor có tham số buộc người thêm hằng số mới cung cấp đủ dữ liệu. Java không cấm enum có constructor không tham số, nhưng nếu dùng nó ở đây thì ba field không còn được bắt buộc khởi tạo đúng cho từng error code. Vì vậy project chủ động chỉ dùng constructor đầy đủ tham số.

---

## 5. `HttpServletRequest` và `HttpStatus.UNAUTHORIZED.getReasonPhrase()` là gì?

`HttpServletRequest` đại diện request HTTP đang được xử lý. Nó chứa method, URI, header, query parameter, cookie và metadata kết nối. `GlobalExceptionHandler` dùng `request.getRequestURI()` để ghi endpoint gây lỗi vào response.

Không tin trực tiếp các header như `X-Forwarded-For` nếu proxy chưa được cấu hình tin cậy.

`HttpStatus.UNAUTHORIZED` là HTTP 401. `getReasonPhrase()` trả chuỗi mô tả chuẩn như `Unauthorized`. Client nên xử lý dựa trên HTTP status và mã lỗi nội bộ, không dựa vào reason phrase để điều khiển nghiệp vụ.

---

## 6. `ApiResponse` và `PageResponse` khác nhau thế nào?

`ApiResponse<T>` là envelope chung. Source hiện có các field:

```text
timestamp, status, code, error, message, path, data, fieldErrors
```

Nhờ `@JsonInclude(NON_NULL)`, field null không xuất hiện trong JSON. Response thành công thường có `status`, `message`, `data`; response lỗi thường có thêm `code`, `path` hoặc `fieldErrors`.

`PageResponse<T>` là dữ liệu phân trang được đặt bên trong `ApiResponse.data`. Source hiện có:

```text
content, page, size, totalElements, totalPages, last
```

Method `PageResponse.of(Page<T>)` đổi page index của Spring Data từ 0-based thành page 1-based cho API.

---

## 7. Comment ở Service và Security nên dài đến đâu?

Comment nên tập trung ở điểm có quyết định hoặc rủi ro:

- Transaction boundary và rollback.
- Ownership/permission.
- Refresh-token rotation.
- Pessimistic lock và thứ tự khóa.
- State transition.
- Side effect như trừ hoặc hoàn kho.

Tên method, test và cấu trúc code vẫn phải đủ rõ khi bỏ comment. Khi logic đổi, cập nhật comment trong cùng pull request.

---

## 8. Thứ tự đọc tài liệu nào là đúng?

Dùng `00_READ_ME_FIRST.md` làm mục lục chính. Với backend, đọc `01` đến `08`, sau đó đọc `14` để học cách viết Test Scenario/Test Case và `09` để tự đánh giá mức sẵn sàng.

`03_LEARNING_GUIDE.md` hướng dẫn đọc source theo module. Nguyên tắc là học lý thuyết đến đâu, mở Controller → DTO → Service → Repository/Entity → migration → test của chức năng đó đến đấy.

---

## 9. Project đang hash password bằng gì?

Project dùng `Argon2PasswordEncoder.defaultsForSpringSecurity_v5_8()` và Bouncy Castle. Argon2 là password-hashing algorithm có chi phí bộ nhớ; đây không phải mã hóa có thể giải mã ngược.

Hash Argon2id có dạng gần như:

```text
$argon2id$v=19$m=...,t=...,p=...$salt$hash
```

Không tự giảm cost chỉ để test chạy nhanh trong production. Khi thay cấu hình encoder, cần chiến lược nâng cấp hash và kiểm tra khả năng đăng nhập của dữ liệu cũ.

---

## 10. Project dùng database nào?

- Runtime/local: PostgreSQL 15 từ `backend/docker-compose.yml`.
- Automated test hiện tại: H2 in-memory với profile `test`, chạy Flyway V1–V5.

H2 giúp test nhanh nhưng không thay thế PostgreSQL thật cho dialect, lock, isolation và concurrency. Các trường hợp đó nên dùng Testcontainers PostgreSQL.

---

## 11. Lộ trình tài liệu và lộ trình đọc source có mâu thuẫn không?

Không. `00_READ_ME_FIRST.md` trả lời “đọc tài liệu nào trước”; `03_LEARNING_GUIDE.md` trả lời “mở source nào theo từng ngày”. Chúng là hai lớp của cùng một lộ trình, không cần có danh sách giống hệt nhau.

---

## 12. Project đã đủ để học và ứng tuyển chưa?

Ở phạm vi Fresher/Junior, project đủ để học và chứng minh:

- MVC, REST, DTO và validation.
- JPA, PostgreSQL và Flyway.
- JWT, refresh-token rotation, permission và ownership.
- Transaction, pessimistic lock và chống overselling.
- Unit/integration test, Docker, CI và Actuator.

Source chưa triển khai hoàn chỉnh Redis, message queue, cloud file storage, dynamic search, Testcontainers/concurrency integration test và observability nâng cao. Tài liệu có lý thuyết về một công nghệ không có nghĩa project đã dùng công nghệ đó.

---

## 13. Vì sao tách `CategoryRequest` và `CategoryResponse`?

Input và output thường có nhu cầu khác nhau:

- Request chỉ chứa field client được phép gửi và đặt validation cho use case ghi dữ liệu.
- Response chứa ID, trạng thái hoặc audit data mà server muốn công bố.
- Tách DTO giảm nguy cơ mass assignment, nhưng Service/Mapper vẫn phải kiểm soát field được cập nhật; riêng việc tách class không tự tạo ra bảo mật.

Đây là tách command model và response model ở biên API. Nó có nét gần với command/query separation nhưng không đủ để khẳng định toàn hệ thống đang áp dụng CQRS.

---

## 14. Các file DTO cũ còn tồn tại không?

Source hiện không có `CategoryDto`, `CustomerDto`, `OrderItem`, `OrderItemRequest` hoặc `OrderItemResponse`. Module Order đang dùng `OrderDetail`, `OrderDetailRequest` và `OrderDetailResponse`.

Khi nghi một class là tàn dư, dùng tìm kiếm reference và chạy toàn bộ test trước khi xóa. Không kết luận file thừa chỉ dựa vào tên gần giống.

---

## 15. Vì sao endpoint là `/api/v1/categories`?

- `/api`: namespace do project chọn cho API.
- `/v1`: URL versioning, giúp duy trì contract cũ khi cần thay đổi không tương thích.
- `/categories`: tên resource dạng danh từ số nhiều, một convention REST phổ biến.

Đây là convention hợp lý, không phải quy tắc bắt buộc của giao thức HTTP. Điều quan trọng là URL nhất quán, dùng đúng HTTP method/status và có chiến lược versioning rõ ràng.

---

## 16. `ApiResponse.<List<CategoryResponse>>builder()` có ý nghĩa gì?

Phần `<List<CategoryResponse>>` là explicit type witness cho method generic `builder()`. Nó nói rõ `T` của `ApiResponse<T>` là `List<CategoryResponse>`:

```java
ApiResponse.<List<CategoryResponse>>builder()
```

Trong một số ngữ cảnh Java có thể tự suy luận kiểu, nhưng viết rõ type witness giúp chuỗi builder ổn định và dễ đọc khi inference không đủ thông tin. Dấu cần chú ý là `<...>`, không phải dấu `~`.

---

## 17. Nếu muốn thêm phân trang cho Category thì viết thế nào?

Source hiện tại trả toàn bộ category bằng `List<CategoryResponse>`; đoạn dưới là bài mở rộng, chưa phải implementation đang có.

Controller nhận page 1-based:

```java
@GetMapping
public ResponseEntity<ApiResponse<PageResponse<CategoryResponse>>> getAll(
        @RequestParam(defaultValue = "1") int page,
        @RequestParam(defaultValue = "10") int size
) {
    return ResponseEntity.ok(ApiResponse.<PageResponse<CategoryResponse>>builder()
            .status(HttpStatus.OK.value())
            .message("Lấy danh sách danh mục thành công")
            .data(categoryService.getAll(page, size))
            .build());
}
```

Service đổi về page index 0-based trước khi gọi Spring Data:

```java
public PageResponse<CategoryResponse> getAll(int page, int size) {
    Pageable pageable = PageRequest.of(page - 1, size);
    Page<CategoryResponse> mappedPage = categoryRepository.findAll(pageable)
            .map(categoryMapper::toResponse);
    return PageResponse.of(mappedPage);
}
```

Trước khi dùng cần validation `page >= 1`, giới hạn `size` và quy định sort field được phép để tránh request quá lớn hoặc sort theo field không hợp lệ.

---

## 18. Vì sao update Category phải so sánh tên cũ và tên mới?

Đoạn code:

```java
if (!category.getName().equals(request.getName())
        && categoryRepository.existsByName(request.getName())) {
    throw new AppException(ErrorCode.CATEGORY_ALREADY_EXISTS);
}
```

Nếu tên không đổi, bản ghi hiện tại đương nhiên đã sở hữu tên đó nên không cần query kiểm tra trùng. Nếu tên đổi, Service mới kiểm tra tên mới có thuộc bản ghi khác hay không.

Đây là validation nghiệp vụ và tối ưu một query, không phải cơ chế bảo mật. Unique constraint trong database vẫn cần thiết để chặn race condition giữa hai request đồng thời.

---

## 19. Vì sao có package `auth` và `token`?

- `auth`: request/response và quy trình đăng ký, đăng nhập, refresh token.
- `token`: entity `RefreshToken` và repository lưu token trong database.

Tách package giúp trách nhiệm rõ hơn: `AuthService` điều phối use case và gọi `RefreshTokenRepository` khi cần. Đây là package-by-feature kết hợp tách persistence concern; không cần gọi nó là Domain-Driven Design đầy đủ nếu project chưa áp dụng các thành phần DDD khác.
