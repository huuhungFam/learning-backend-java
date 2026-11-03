# Hướng dẫn các thư viện hỗ trợ trong project

File này giải thích các thư viện đang dùng trong `pom.xml`, các annotation/method phổ biến, dùng ở đâu trong project, và cách dùng sao cho gần thực tế đi làm.

Đây là sổ tra cứu, không phải sách cần đọc hết một lượt. Gặp annotation trong source thì tìm đúng tên ở file này, xem ví dụ rồi quay lại chức năng đang học. Phần giải thích luồng và bài tập chính nằm ở sách `01` và lộ trình `03`.

Thứ tự nội dung được sắp theo đúng lộ trình học ở cuối file:

```text
Lombok
-> Bean Validation
-> Spring Data JPA
-> MapStruct
-> Flyway
-> Spring Security
-> JJWT
-> Springdoc OpenAPI
-> JUnit + Mockito
-> Spring Boot Test + MockMvc + H2
```

Mục tiêu không phải là học thuộc toàn bộ API của từng thư viện. Mục tiêu là biết thư viện này giải quyết vấn đề gì, khi nào dùng, dùng method/annotation nào trước, và lỗi thường gặp là gì.

## 1. Lombok

### 1.1. Lombok dùng để làm gì?

Lombok giúp giảm code lặp như getter, setter, constructor, builder, logger. Thay vì tự viết hàng trăm dòng `getName()`, `setName()`, constructor..., ta dùng annotation để Lombok sinh code lúc compile.

Field là thuộc tính của object; getter là hàm đọc field, setter là hàm gán field; constructor chạy khi tạo object. Annotation là dấu như `@Getter` đặt lên class/field để cung cấp thông tin cho công cụ/framework. Đánh dấu `@Getter` không lưu gì vào database: ở đây nó chỉ giúp sinh hàm Java.

Trong project này Lombok xuất hiện nhiều ở:

- Entity: `User`, `Role`, `Category`, `Product`, `Order`, `OrderDetail`.
- DTO: `ProductRequest`, `ProductResponse`, `ApiResponse`, `TokenResponse`.
- Service/Controller: dùng `@RequiredArgsConstructor`.
- Service/Exception handler: dùng `@Slf4j` để log.

### 1.2. `@Getter`

Sinh getter cho field.

```java
@Getter
public class AppException extends RuntimeException {
    private final ErrorCode errorCode;
}
```

Sau khi compile, bạn gọi được:

```java
exception.getErrorCode();
```

Dùng khi class chỉ cần đọc dữ liệu, không muốn mở setter bừa bãi.

### 1.3. `@Setter`

Sinh setter cho field.

```java
@Setter
public class Product {
    private String name;
}
```

Sau khi compile, bạn gọi được:

```java
product.setName("MacBook");
```

Dùng nhiều trong Entity vì Hibernate/MapStruct thường cần set dữ liệu.

### 1.4. `@Data`

`@Data` là combo gồm getter, setter, `toString`, `equals`, `hashCode`, required constructor.

```java
@Data
public class ProductRequest {
    private String name;
    private BigDecimal price;
}
```

Dùng tốt cho DTO như `Request`, `Response`.

Không nên lạm dụng `@Data` trên Entity có quan hệ hai chiều như `Order` - `OrderDetail`, vì `toString`, `equals`, `hashCode` có thể kéo theo lazy loading hoặc vòng lặp quan hệ. Với Entity, project đang dùng `@Getter`, `@Setter`, `@NoArgsConstructor`, `@AllArgsConstructor` là hợp lý hơn.

### 1.5. `@NoArgsConstructor`

Sinh constructor rỗng:

```java
public Product() {}
```

Entity JPA gần như luôn cần constructor rỗng để Hibernate tạo object.

### 1.6. `@AllArgsConstructor`

Sinh constructor chứa tất cả field:

```java
public Role(Long id, String name) {
    this.id = id;
    this.name = name;
}
```

Hữu ích trong test hoặc khi muốn tạo object nhanh.

### 1.7. `@RequiredArgsConstructor`

Sinh constructor cho các field `final` hoặc field có `@NonNull`.

```java
@Service
@RequiredArgsConstructor
public class ProductService {
    private final ProductRepository productRepository;
    private final CategoryRepository categoryRepository;
    private final ProductMapper productMapper;
}
```

Spring sẽ inject dependency qua constructor. Đây là cách chuẩn hơn field injection kiểu:

```java
@Autowired
private ProductRepository productRepository;
```

Khi đi làm, ưu tiên constructor injection với `final` + `@RequiredArgsConstructor`.

### 1.8. `@Builder`

Tạo object theo kiểu builder:

```java
TokenResponse response = TokenResponse.builder()
        .accessToken(accessToken)
        .refreshToken(refreshToken)
        .tokenType("Bearer")
        .build();
```

Dùng tốt cho response object có nhiều field. Code đọc rõ hơn constructor dài.

### 1.9. `@Builder.Default`

Giữ giá trị mặc định khi dùng builder:

```java
@Builder.Default
private String tokenType = "Bearer";
```

Nếu không có `@Builder.Default`, Lombok builder có thể bỏ qua giá trị mặc định ban đầu.

### 1.10. `@Slf4j`

Tự tạo biến `log`:

```java
@Slf4j
public class OrderService {
    public void create() {
        log.info("Bắt đầu tạo đơn hàng");
    }
}
```

Các method log thường dùng:

- `log.info(...)`: thông tin luồng chạy bình thường.
- `log.warn(...)`: cảnh báo, lỗi nghiệp vụ hoặc dữ liệu bất thường.
- `log.error(...)`: lỗi hệ thống, exception cần điều tra.
- `log.debug(...)`: thông tin debug, thường tắt ở production.

Cách viết chuẩn:

```java
log.info("Tạo đơn hàng cho customerId={}", customerId);
```

Không nên viết:

```java
log.info("Tạo đơn hàng cho customerId=" + customerId);
```

Vì `{}` giúp logging framework tối ưu hơn và dễ đọc hơn.

### 1.11. Checklist Lombok

- DTO có thể dùng `@Data`.
- Entity nên ưu tiên `@Getter`, `@Setter`, `@NoArgsConstructor`, `@AllArgsConstructor`.
- Service/Controller nên dùng `@RequiredArgsConstructor` với field `final`.
- Log nên dùng `@Slf4j`, không dùng `System.out.println` trong code chính.
- Nếu dùng `@Builder` với field có giá trị mặc định, nhớ `@Builder.Default`.

## 2. Bean Validation

### 2.1. Bean Validation dùng để làm gì?

Bean Validation kiểm tra dữ liệu đầu vào trước khi vào Service.

Ví dụ frontend gửi product không có tên, backend chặn ngay ở Controller thay vì để Service xử lý dữ liệu bẩn.

Trong project này, Validation thường nằm ở các file `Request`:

- `RegisterRequest`
- `LoginRequest`
- `ProductRequest`
- `OrderRequest`
- `OrderDetailRequest`
- `CustomerRequest`

### 2.2. `@Valid`

Đặt ở Controller để kích hoạt validation trong DTO:

```java
public ResponseEntity<?> create(@Valid @RequestBody ProductRequest request)
```

Nếu không có `@Valid`, các annotation như `@NotBlank`, `@Email`, `@NotNull` trong DTO có thể không chạy.

### 2.3. `@NotBlank`

Dùng cho `String`, không cho null, không cho rỗng, không cho toàn dấu cách.

```java
@NotBlank(message = "Tên sản phẩm không được để trống")
private String name;
```

Dùng cho: name, email, password, shippingAddress.

Không dùng `@NotBlank` cho `Long`, `Integer`, `BigDecimal`.

### 2.4. `@NotNull`

Không cho null. Dùng cho object, số, id.

```java
@NotNull(message = "Danh mục không được để trống")
private Long categoryId;
```

Nếu cần kiểm tra số lớn hơn 0, kết hợp thêm `@Min` hoặc `@Positive`.

### 2.5. `@Email`

Kiểm tra định dạng email.

```java
@NotBlank(message = "Email không được để trống")
@Email(message = "Email không đúng định dạng")
private String email;
```

Thường kết hợp với `@NotBlank`, vì `@Email` một mình không nên dùng để thay thế kiểm tra rỗng.

### 2.6. `@Size`

Kiểm tra độ dài chuỗi hoặc collection.

```java
@Size(min = 6, message = "Mật khẩu phải có ít nhất 6 ký tự")
private String password;
```

### 2.7. `@Min`

Giá trị số tối thiểu.

```java
@Min(value = 1, message = "Số lượng phải lớn hơn 0")
private Integer quantity;
```

### 2.8. `@NotEmpty`

Không cho collection rỗng.

```java
@NotEmpty(message = "Đơn hàng phải có ít nhất 1 sản phẩm")
private List<OrderDetailRequest> items;
```

### 2.9. `@Valid` cho object con trong list

```java
@Valid
@NotEmpty
private List<@NotNull OrderDetailRequest> items;
```

Nếu thiếu `@Valid`, validation bên trong từng `OrderDetailRequest` có thể không chạy.

`@NotEmpty` kiểm tra list có phần tử; `@NotNull` ở type argument kiểm tra từng phần tử không null; `@Valid` mới đi sâu kiểm tra `productId` và `quantity`. Ba việc khác nhau: `[null]` không rỗng nhưng vẫn phải bị từ chối. Tham khảo [Hibernate Validator: container element constraints](https://docs.hibernate.org/validator/8.0/reference/en-US/html_single/#section-container-element-constraints).

Với giá tiền, source còn dùng `@Digits(integer = 13, fraction = 2)` cùng `@NotNull` và `@DecimalMin` để khớp `DECIMAL(15,2)`. `@Digits` giới hạn số chữ số; nó không thay điều kiện không âm hoặc không null.

### 2.10. Validation lỗi thì đi đâu?

Khi validation fail, Spring ném `MethodArgumentNotValidException`. Project bắt lỗi này trong `GlobalExceptionHandler`, gom lỗi theo từng field rồi trả JSON cho frontend.

Luồng dễ nhớ:

```text
Request JSON
-> Controller có @Valid
-> DTO có @NotBlank/@NotNull/...
-> Nếu sai: MethodArgumentNotValidException
-> GlobalExceptionHandler
-> ApiResponse lỗi 400
```

### 2.11. Checklist Validation

- DTO nhận request phải có rule validation.
- Controller phải có `@Valid`.
- String dùng `@NotBlank`.
- ID/số dùng `@NotNull`, `@Min`, `@Positive`.
- List dùng `@NotEmpty`.
- List object con dùng thêm `@Valid`.

## 3. Spring Data JPA

### 3.1. Spring Data JPA dùng để làm gì?

Spring Data JPA giúp thao tác database qua Repository, hạn chế viết SQL thủ công cho CRUD cơ bản.

Trong project, các repository đều extend `JpaRepository`, ví dụ:

```java
public interface ProductRepository extends JpaRepository<Product, Long> {
}
```

### 3.2. `JpaRepository<Entity, ID>`

Sau khi extend `JpaRepository`, bạn có sẵn nhiều method:

- `findAll()`
- `findById(id)`
- `save(entity)`
- `deleteById(id)`
- `existsById(id)`
- `count()`

### 3.3. `findById`

```java
Product product = productRepository.findById(id)
        .orElseThrow(() -> new AppException(ErrorCode.PRODUCT_NOT_FOUND));
```

`findById` trả về `Optional<T>`, nên cần xử lý trường hợp không tìm thấy bằng `orElseThrow`.

Không nên viết:

```java
Product product = productRepository.findById(id).get();
```

Vì `.get()` có thể ném lỗi khó hiểu nếu không có dữ liệu.

### 3.4. `save`

Dùng cho cả create và update:

```java
productRepository.save(product);
```

Nếu entity chưa có id -> insert.

Nếu entity đã có id và đang được quản lý trong transaction -> update.

### 3.5. `existsBy...`

Spring Data JPA tự sinh query theo tên method:

```java
boolean existsByName(String name);
boolean existsByEmail(String email);
```

Dùng để kiểm tra trùng trước khi tạo.

Ví dụ:

```java
if (categoryRepository.existsByName(request.getName())) {
    throw new AppException(ErrorCode.CATEGORY_ALREADY_EXISTS);
}
```

### 3.6. `findBy...`

```java
Optional<User> findByEmail(String email);
```

Spring hiểu là:

```sql
SELECT * FROM users WHERE email = ?
```

### 3.7. `PageRequest.of`

Dùng để phân trang:

```java
Pageable pageable = PageRequest.of(page - 1, size, sort);
Page<Product> productPage = productRepository.findAll(pageable);
```

Lưu ý: Spring Data JPA đếm page từ 0, còn frontend thường đếm từ 1. Vì vậy project dùng `page - 1`.

### 3.8. `Sort.by`

```java
Sort sort = Sort.by("createdAt").descending();
```

Hoặc:

```java
Sort sort = sortDir.equalsIgnoreCase("asc")
        ? Sort.by(sortField).ascending()
        : Sort.by(sortField).descending();
```

Thực tế nên validate `sortField`, không để frontend truyền field tùy ý nếu API public.

### 3.9. `@Query`

Dùng khi method name không đủ rõ.

```java
@Query("UPDATE RefreshToken r SET r.revoked = true WHERE r.user = :user")
void revokeAllUserTokens(@Param("user") User user);
```

### 3.10. `@Modifying`

Dùng với query update/delete:

```java
@Modifying
@Query("UPDATE RefreshToken r SET r.revoked = true WHERE r.user = :user")
void revokeAllUserTokens(@Param("user") User user);
```

Nếu thiếu `@Modifying`, Spring có thể hiểu query này là query đọc dữ liệu.

### 3.11. `@Transactional`

`@Transactional` thuộc Spring Transaction, nhưng nên học cùng JPA vì nó quyết định nhiều thao tác DB có rollback hay không.

```java
@Transactional
public OrderResponse create(OrderRequest request) {
    // kiểm tra customer
    // kiểm tra product
    // trừ tồn kho
    // lưu order
}
```

Nếu đang trừ kho mà lưu order lỗi, transaction rollback để tránh mất hàng nhưng không có đơn.

Chuẩn thực tế:

- Đặt `@Transactional` ở Service, không đặt lung tung ở Controller.
- Dùng cho hàm ghi dữ liệu: create, update, delete, checkout, payment.
- Hàm chỉ đọc có thể dùng `@Transactional(readOnly = true)` trong project lớn.

### 3.12. Checklist JPA

- Entity phải khớp Flyway migration.
- Repository chỉ lo truy vấn DB, không chứa nghiệp vụ.
- `findById` phải xử lý trường hợp không tìm thấy.
- Không lấy toàn bộ dữ liệu lớn bằng `findAll()` không phân trang.
- Nghiệp vụ ghi nhiều bảng nên nằm trong `@Transactional`.

## 4. MapStruct

### 4.1. MapStruct dùng để làm gì?

MapStruct tự sinh code chuyển đổi giữa Entity và DTO.

Không dùng MapStruct thì bạn phải viết thủ công:

```java
ProductResponse response = new ProductResponse();
response.setId(product.getId());
response.setName(product.getName());
response.setCategoryId(product.getCategory().getId());
response.setCategoryName(product.getCategory().getName());
```

Với MapStruct, bạn khai báo interface, MapStruct tự sinh class implementation trong `target/generated-sources/annotations`.

### 4.2. `@Mapper(componentModel = "spring")`

```java
@Mapper(componentModel = "spring", unmappedTargetPolicy = ReportingPolicy.IGNORE)
public interface ProductMapper {
}
```

`componentModel = "spring"` giúp mapper tự sinh thành Spring Bean, từ đó inject được bằng constructor:

```java
private final ProductMapper productMapper;
```

### 4.3. `unmappedTargetPolicy = ReportingPolicy.IGNORE`

Bỏ qua field không map được.

Ví dụ DTO có ít field hơn Entity, MapStruct sẽ không báo lỗi.

Thực tế đi làm:

- Dùng `IGNORE` khi project còn đang học hoặc DTO thay đổi nhiều.
- Dùng `WARN` hoặc mặc định khi muốn kiểm soát chặt mapping, tránh quên field.

### 4.4. Method `toEntity`

```java
Product toEntity(ProductRequest request);
```

Dùng khi nhận request từ frontend và cần tạo Entity để lưu DB.

### 4.5. Method `toResponse`

```java
ProductResponse toResponse(Product entity);
```

Dùng khi lấy Entity từ DB và muốn trả DTO ra ngoài.

### 4.6. `@Mapping`

Dùng khi tên field hoặc đường dẫn field không giống nhau.

```java
@Mapping(target = "categoryId", source = "category.id")
@Mapping(target = "categoryName", source = "category.name")
ProductResponse toResponse(Product entity);
```

Ý nghĩa:

- `target`: field bên DTO đích.
- `source`: field bên object nguồn.

Ví dụ `Product` không có field `categoryName`, nó có object `category`. Ta phải nói rõ: lấy `product.category.name` đưa vào `ProductResponse.categoryName`.

### 4.7. `@MappingTarget`

Dùng khi update entity cũ thay vì tạo entity mới.

```java
void updateEntity(@MappingTarget Product entity, ProductRequest request);
```

Chuẩn thực tế:

```java
Product product = productRepository.findById(id)
        .orElseThrow(() -> new AppException(ErrorCode.PRODUCT_NOT_FOUND));

productMapper.updateEntity(product, request);
productRepository.save(product);
```

Không nên update bằng cách tạo Entity mới rồi set id, vì dễ mất dữ liệu cũ, mất quan hệ, hoặc ghi đè field không mong muốn.

### 4.8. MapStruct cần annotation processor

Trong `pom.xml`, project cấu hình:

```xml
<annotationProcessorPaths>
    <path>
        <groupId>org.mapstruct</groupId>
        <artifactId>mapstruct-processor</artifactId>
    </path>
</annotationProcessorPaths>
```

Nếu thiếu `mapstruct-processor`, MapStruct không sinh `ProductMapperImpl`, `OrderMapperImpl`, và Spring có thể báo không tìm thấy bean mapper.

### 4.9. Checklist MapStruct

- Mapper không chứa nghiệp vụ.
- Dùng `@Mapping` khi field nguồn và field đích lệch tên.
- Dùng `@MappingTarget` khi update.
- Không trả Entity thẳng ra API chỉ vì ngại viết DTO/Mapper.
- Sau khi build, có thể xem class sinh ra ở `target/generated-sources/annotations`.

## 5. Flyway

### 5.1. Flyway dùng để làm gì?

Flyway quản lý phiên bản database bằng file SQL.

Project dùng:

```text
src/main/resources/db/migration/V1__init_schema.sql
src/main/resources/db/migration/V2__insert_data.sql
```

### 5.2. Tên file migration

```text
V1__init_schema.sql
V2__insert_data.sql
V3__add_coupon_table.sql
```

Phải có:

- Chữ `V`.
- Số version.
- Hai dấu gạch dưới `__`.
- Tên mô tả.
- Đuôi `.sql`.

### 5.3. Không sửa migration cũ đã chạy ở môi trường chung

Khi đi làm, nếu `V1` đã chạy trên máy người khác hoặc server, không sửa nội dung `V1`. Muốn đổi schema thì tạo migration mới:

```text
V3__add_active_to_products.sql
```

Trong project học cá nhân, bạn có thể sửa `V1` nếu database còn mới và bạn chấp nhận xóa DB để chạy lại. Nhưng cần hiểu quy tắc thực tế là không sửa migration đã release.

### 5.4. Bảng `flyway_schema_history`

Flyway tự tạo bảng này để nhớ migration nào đã chạy.

Nếu migration đã chạy rồi, lần sau app start Flyway nhìn vào bảng này và không chạy lại file cũ.

### 5.5. PostgreSQL driver

Dependency `postgresql` cho phép app kết nối PostgreSQL qua JDBC.

Bạn không gọi trực tiếp method của driver trong code business. Spring Boot DataSource và Hibernate dùng nó dưới nền.

Cấu hình nằm trong `application.yml`:

```yaml
spring:
  datasource:
    url: jdbc:postgresql://localhost:5432/mini_order_db
    username: admin
    password: admin_password
```

### 5.6. Checklist Flyway

- Tạo bảng cha trước bảng con.
- Tên bảng/cột trong migration phải khớp Entity.
- Không tạo DB bằng tay rồi quên viết migration.
- Sau khi đổi Entity, kiểm tra migration có cần đổi không.
- Integration test nên chạy Flyway để bắt lỗi lệch schema.

## 6. Spring Security

### 6.1. Spring Security dùng để làm gì?

Spring Security xử lý xác thực và phân quyền.

Trong project này, luồng chính là:

1. User login.
2. Backend tạo access token JWT.
3. Frontend gửi token ở header `Authorization: Bearer ...`.
4. `JwtAuthenticationFilter` đọc token.
5. Nếu token hợp lệ, Spring lưu user vào `SecurityContextHolder`.
6. `@PreAuthorize` kiểm tra quyền trước khi vào method.

### 6.2. `@EnableMethodSecurity`

Bật kiểm tra phân quyền bằng annotation như `@PreAuthorize`.

```java
@EnableMethodSecurity
public class SecurityConfig {
}
```

### 6.3. `@PreAuthorize`

```java
@PreAuthorize("hasAuthority('PRODUCT_WRITE')")
```

Chặn trước khi method chạy. Nếu user không có quyền, trả 403.

Hay dùng:

```java
@PreAuthorize("hasRole('ADMIN')")
@PreAuthorize("hasAnyRole('ADMIN', 'STAFF')")
@PreAuthorize("hasAuthority('ORDER_STATUS_UPDATE')")
@PreAuthorize("hasAnyAuthority('ORDER_VIEW_ALL', 'ORDER_VIEW_OWN')")
@PreAuthorize("isAuthenticated()")
```

`hasRole('ADMIN')` tự thêm tiền tố `ROLE_` và tìm authority `ROLE_ADMIN`. `hasAuthority(...)` so sánh đúng chuỗi được truyền vào, nên phù hợp với permission chi tiết.

Annotation chỉ trả lời “có được gọi chức năng không”. Quy tắc “chỉ xem đơn của chính mình” vẫn phải kiểm tra ownership ở Service dựa trên user hiện tại và dữ liệu Order/Customer.

### 6.4. `SecurityFilterChain`

Cấu hình đường nào được mở, đường nào cần token:

```java
.requestMatchers(HttpMethod.POST,
        "/api/v1/auth/register",
        "/api/v1/auth/login",
        "/api/v1/auth/refresh").permitAll()
.anyRequest().authenticated()
```

Không nên mở toàn bộ `/auth/**`, vì endpoint `/auth/logout` cần user đã đăng nhập.

### 6.5. `PasswordEncoder`

Interface dùng để hash và verify password:

```java
passwordEncoder.encode(rawPassword);
passwordEncoder.matches(rawPassword, encodedPassword);
```

Project dùng:

```java
Argon2PasswordEncoder.defaultsForSpringSecurity_v5_8()
```

### 6.6. Bouncy Castle và Argon2

Project thêm `bcprov-jdk18on` để hỗ trợ thuật toán mã hóa cần thiết cho Argon2 trong Spring Security.

Bạn thường không gọi trực tiếp method của Bouncy Castle trong code hiện tại. Nó là thư viện nền để `Argon2PasswordEncoder` hoạt động.

Bạn cần nhớ:

- Không tự viết thuật toán hash password.
- Dùng `PasswordEncoder`.
- Không lưu raw password.
- Không log password.

### 6.7. `AuthenticationManager.authenticate`

Dùng khi login:

```java
Authentication authentication = authenticationManager.authenticate(
        new UsernamePasswordAuthenticationToken(email, password)
);
```

Nếu email/password sai, Spring Security ném exception.

### 6.8. `SecurityContextHolder`

Nơi Spring lưu thông tin user hiện tại trong request:

```java
Authentication authentication = SecurityContextHolder.getContext().getAuthentication();
```

Project dùng trong `AuditConfig` để biết ai đang tạo/sửa dữ liệu.

### 6.9. Checklist Security

- API login/register/refresh phải `permitAll`.
- API nghiệp vụ cần token thì để `authenticated`.
- API nghiệp vụ nên kiểm tra permission cụ thể bằng `@PreAuthorize`.
- Kiểm tra ownership ở Service cho dữ liệu riêng của từng user.
- Password luôn hash bằng `PasswordEncoder`.
- Không lưu JWT secret thật trong code khi lên production.
- Không đặt logic nghiệp vụ phức tạp trong filter.

## 7. JJWT

### 7.1. JJWT dùng để làm gì?

JJWT là thư viện tạo, ký, đọc và verify JWT.

Trong project này dùng ở `JwtTokenProvider`.

### 7.2. `Jwts.builder()`

Dùng để tạo token:

```java
return Jwts.builder()
        .subject(Long.toString(userPrincipal.getId()))
        .issuedAt(new Date())
        .expiration(expiryDate)
        .signWith(getSigningKey())
        .compact();
```

Ý nghĩa:

- `subject(...)`: định danh chính của token, ở đây là user id.
- `issuedAt(...)`: thời điểm phát hành.
- `expiration(...)`: thời điểm hết hạn.
- `signWith(...)`: ký token bằng secret key.
- `compact()`: xuất ra chuỗi JWT.

Không nên nhét password, thông tin nhạy cảm hoặc dữ liệu quá lớn vào JWT. JWT có ký nhưng không mặc định mã hóa nội dung.

### 7.3. `Jwts.parser()`

Dùng để đọc và verify token:

```java
Claims claims = Jwts.parser()
        .verifyWith(getSigningKey())
        .build()
        .parseSignedClaims(token)
        .getPayload();
```

Nếu token sai chữ ký, hết hạn, sai định dạng, thư viện sẽ ném exception.

### 7.4. `Decoders.BASE64.decode`

```java
byte[] keyBytes = Decoders.BASE64.decode(jwtSecret);
```

Decode secret từ Base64 thành byte array.

### 7.5. `Keys.hmacShaKeyFor`

```java
return Keys.hmacShaKeyFor(keyBytes);
```

Tạo signing key đúng chuẩn cho thuật toán HMAC.

### 7.6. Checklist JJWT

- Secret phải đủ dài và đúng format.
- Access token nên sống ngắn hơn refresh token.
- Không nhét password vào token.
- Luôn verify chữ ký trước khi tin payload.
- Bắt lỗi token hết hạn, sai định dạng, sai chữ ký.

## 8. Springdoc OpenAPI / Swagger

### 8.1. Springdoc dùng để làm gì?

Springdoc quét Controller và sinh tài liệu OpenAPI/Swagger UI.

Sau khi chạy app:

```text
http://localhost:8080/swagger-ui.html
```

### 8.2. Annotation đang dùng

Project hiện có `OpenApiConfig` với:

- `@OpenAPIDefinition`
- `@SecurityScheme`
- `@SecurityRequirement`

Ý nghĩa:

- Khai báo thông tin API.
- Khai báo cơ chế Bearer JWT để Swagger có nút Authorize.

### 8.3. Annotation có thể học thêm

```java
@Operation(summary = "Tạo sản phẩm")
@Parameter(description = "ID sản phẩm")
@Schema(description = "Tên sản phẩm")
```

Những annotation này giúp Swagger đẹp và rõ hơn, nhưng project hiện chưa cần bắt buộc dùng nhiều.

### 8.4. Checklist Swagger

- Chạy app rồi mở Swagger để tự test API.
- Login lấy token trước.
- Dán token vào nút Authorize.
- API nào cần quyền mà thiếu token phải trả 401.
- API nào thiếu role phải trả 403.

## 9. JUnit 5 và Mockito

### 9.1. JUnit dùng để làm gì?

JUnit là framework viết test.

### 9.2. Mockito dùng để làm gì?

Mockito tạo object giả để unit test Service mà không cần database thật.

Unit test phù hợp để kiểm tra logic nhỏ trong Service:

- Tạo sản phẩm thành công.
- Category không tồn tại thì ném lỗi.
- Tạo đơn nhưng hết hàng thì ném lỗi.

### 9.3. `@Test`

Đánh dấu một method là test case:

```java
@Test
void create_Success() {
}
```

### 9.4. `@BeforeEach`

Chạy trước mỗi test:

```java
@BeforeEach
void setUp() {
}
```

### 9.5. Assertions

Các method thường dùng:

```java
assertNotNull(result);
assertEquals(expected, actual);
assertThrows(AppException.class, () -> service.create(request));
```

Chuẩn đặt tên test:

```text
methodName_Condition_ExpectedResult
```

Ví dụ:

```java
create_ShouldThrowAppException_WhenProductOutOfStock()
```

### 9.6. `@ExtendWith(MockitoExtension.class)`

Bật Mockito trong JUnit 5:

```java
@ExtendWith(MockitoExtension.class)
class ProductServiceTest {
}
```

### 9.7. `@Mock`

Tạo dependency giả:

```java
@Mock
private ProductRepository productRepository;
```

### 9.8. `@InjectMocks`

Tạo object thật và inject các mock vào:

```java
@InjectMocks
private ProductService productService;
```

### 9.9. `when(...).thenReturn(...)`

Giả lập kết quả:

```java
when(categoryRepository.findById(1L)).thenReturn(Optional.of(category));
```

### 9.10. `verify`

Kiểm tra method có được gọi không:

```java
verify(productRepository, times(1)).save(any(Product.class));
```

### 9.11. `any`, `anyString`

Matcher cho tham số:

```java
when(passwordEncoder.encode(anyString())).thenReturn("encodedPassword");
```

### 9.12. Checklist Unit Test

- Test Service trước, không cần bật cả app.
- Mock Repository/Mapper/PasswordEncoder.
- Test cả case thành công và case lỗi.
- Dùng `assertThrows` cho lỗi nghiệp vụ.
- Unit test bằng Mockito không kiểm tra được lỗi mapping thật, schema thật, query thật. Vì vậy cần thêm integration test.

## 10. Spring Boot Test, MockMvc và H2

### 10.1. Nhóm này dùng để làm gì?

Nhóm này dùng để viết integration test: bật Spring Context, chạy Flyway, dùng H2 database, rồi gọi API bằng MockMvc.

Trong project hiện có `IntegrationTest` test API login thật:

```text
POST /api/v1/auth/login
```

### 10.2. `@SpringBootTest`

Bật cả Spring Application Context để test nhiều tầng cùng lúc.

```java
@SpringBootTest
class IntegrationTest {
}
```

### 10.3. `@AutoConfigureMockMvc`

Tạo `MockMvc` để gọi API trong test mà không cần mở server thật.

### 10.4. `@ActiveProfiles("test")`

Dùng cấu hình test trong `application-test.yml`.

### 10.5. `MockMvc.perform`

Gửi request giả lập:

```java
mockMvc.perform(post("/api/v1/auth/login")
        .contentType(MediaType.APPLICATION_JSON)
        .content(objectMapper.writeValueAsString(request)))
```

### 10.6. `andExpect`

Kiểm tra response:

```java
.andExpect(status().isOk())
.andExpect(jsonPath("$.data.accessToken").isNotEmpty())
```

### 10.7. H2 database

H2 hỗ trợ cả in-memory và lưu file. Project chọn chế độ in-memory (`jdbc:h2:mem:`) cho test.

Trong `application-test.yml`:

```yaml
spring:
  datasource:
    url: jdbc:h2:mem:testdb;DB_CLOSE_DELAY=-1;MODE=PostgreSQL
```

Ưu điểm:

- Chạy nhanh.
- Không cần Docker.
- Phù hợp học và test cơ bản.

Hạn chế:

- Không giống PostgreSQL 100%.
- Một số SQL/dialect có thể khác.

Muốn sát thực tế hơn, học thêm Testcontainers để test với PostgreSQL container thật.

### 10.8. Integration test bắt được lỗi gì?

- Controller mapping sai.
- Validation sai.
- Security config sai.
- Flyway lệch Entity.
- Login/token lỗi.
- Bean Spring không inject được.
- Mapper implementation không được sinh.

### 10.9. Checklist Integration Test

- Dùng profile `test`.
- Test phải chạy được bằng `.\mvnw.cmd clean test`.
- Không phụ thuộc database thật của dev.
- Test ít nhất một luồng API quan trọng.
- Khi đổi migration/entity/security, chạy lại integration test.

## 11. Spring Boot Actuator

Actuator cung cấp endpoint phục vụ vận hành, không phải API nghiệp vụ.

### 11.1. Endpoint phổ biến

- `/actuator/health`: ứng dụng và dependency quan trọng có hoạt động không.
- `/actuator/info`: thông tin build/app khi được cấu hình.
- `/actuator/metrics`: danh sách metric; project chưa public endpoint này.
- `/actuator/prometheus`: dữ liệu cho Prometheus khi thêm Micrometer registry.

Project chỉ expose `health,info`. Không nên expose toàn bộ actuator ra Internet vì một số endpoint có thể lộ config hoặc trạng thái nội bộ.

### 11.2. HealthIndicator

Spring tự cấu hình health indicator cho DataSource. Khi cần kiểm tra dependency tự viết:

```java
@Component
class PaymentHealthIndicator implements HealthIndicator {
    @Override
    public Health health() {
        return paymentReachable()
                ? Health.up().build()
                : Health.down().withDetail("reason", "timeout").build();
    }
}
```

Health check phải nhanh và không tạo tải lớn lên hệ thống phụ thuộc.

### 11.3. Checklist Actuator

- Chỉ expose endpoint thật sự cần.
- Health cơ bản có thể public; chi tiết nhạy cảm cần authentication.
- Phân biệt liveness (process còn sống) và readiness (đã sẵn sàng nhận traffic).

## 12. Maven Compiler Plugin và annotation processor

Lombok và MapStruct đều cần annotation processing.

Trong `pom.xml`, project cấu hình:

```xml
<annotationProcessorPaths>
    <path>
        <groupId>org.projectlombok</groupId>
        <artifactId>lombok</artifactId>
    </path>
    <path>
        <groupId>org.mapstruct</groupId>
        <artifactId>mapstruct-processor</artifactId>
    </path>
</annotationProcessorPaths>
```

Nếu thiếu phần này, có thể gặp lỗi:

- Lombok không sinh getter/setter/constructor.
- MapStruct không sinh `ProductMapperImpl`, `OrderMapperImpl`.
- Spring báo không tìm thấy bean mapper.

Phần này đặt gần cuối vì bạn không dùng trực tiếp hằng ngày, nhưng cần biết khi build lỗi.

## 13. Checklist khi dùng thư viện cho đúng

- DTO nhận request phải có validation.
- Controller nhận DTO phải có `@Valid`.
- Entity không trả thẳng ra API.
- Mapper không chứa nghiệp vụ.
- Service chứa nghiệp vụ chính.
- Repository chỉ lo truy vấn DB.
- Password luôn dùng `PasswordEncoder`.
- JWT không chứa password hoặc dữ liệu nhạy cảm.
- Migration và Entity phải khớp tên bảng, tên cột.
- Unit test dùng Mockito cho logic nhỏ.
- Integration test dùng MockMvc để bắt lỗi wiring/schema/security.

## 14. Tự kiểm tra sau khi học xong file này

Nếu bạn hiểu file này, bạn nên tự trả lời được:

1. Vì sao Entity không nên trả thẳng ra API?
2. Vì sao Controller phải có `@Valid`?
3. Vì sao Service nên dùng `@Transactional` khi tạo đơn hàng?
4. Vì sao `ProductMapper` cần `@Mapping(target = "categoryName", source = "category.name")`?
5. Vì sao Flyway migration phải khớp Entity?
6. Vì sao không nên dùng `.get()` trực tiếp sau `findById`?
7. Vì sao JWT không nên chứa password?
8. Unit test và integration test khác nhau ở đâu?
9. Khi nào dùng Mockito, khi nào dùng MockMvc?
10. Nếu MapStruct không sinh `MapperImpl`, cần kiểm tra phần nào trong `pom.xml`?
