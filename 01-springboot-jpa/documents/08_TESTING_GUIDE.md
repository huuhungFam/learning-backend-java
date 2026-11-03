# Hướng dẫn kiểm thử Backend

Nếu mục tiêu trước mắt là nhận một function trong Service/Controller rồi viết hai file Excel Test Scenario và Test Case, hãy đọc [14_BACKEND_DEVELOPER_PRACTICAL_TESTING_BOOK.md](14_BACKEND_DEVELOPER_PRACTICAL_TESTING_BOOK.md) trước. File này tập trung vào automated testing với JUnit, Mockito, MockMvc, Testcontainers và concurrency để dùng khi team yêu cầu chuyển test case thành code hoặc cần regression tự động.

Lượt đầu học mục 1–8 để phân biệt unit/MVC/integration test và đọc source tương ứng. Mục 9–10 về Testcontainers/concurrency là bước nâng cấp sau khi đã viết được test cơ bản; các ví dụ đó cần bổ sung dependency và cấu hình như hướng dẫn.

---

## 1. Triết lý Kiểm thử

Project ưu tiên automated test để có thể chạy lặp lại. Manual/exploratory test bằng Swagger hoặc frontend vẫn hữu ích để kiểm tra trải nghiệm và tình huống chưa nghĩ tới; nó không thay thế automated test và ngược lại.

Dự án có unit test bằng Mockito, MVC slice test bằng `@WebMvcTest` và integration test toàn ứng dụng bằng `@SpringBootTest`.

Một test cần ba phần: chuẩn bị đầu vào/trạng thái, gọi chức năng, rồi so kết quả với điều mong đợi (assert). Ví dụ kho còn 2, yêu cầu mua 3: test cần thấy lỗi hết hàng và kho vẫn là 2. Test xanh chỉ xác nhận tình huống đã viết, không tự kiểm tra tất cả đầu vào.

Unit test cô lập một class bằng dependency giả (mock); MVC slice chỉ bật phần web để kiểm tra URL/JSON/validation/quyền; integration test ghép các tầng thật với database test. Bảng mục 8 giúp chọn loại test, không cần chọn loại chậm nhất cho mọi case.

---

## 2. Unit Test (Kiểm thử mức Đơn vị) - "Kiểm tra từng bánh răng"

Bạn sẽ thấy code unit test nằm trong `src/test/java/com/learning/...`.

- **Mục tiêu:** Chỉ cô lập test riêng đúng cái logic phức tạp trong 1 hàm của `Service` (như hàm `createOrder`).
- **Đặc điểm:** Thường chạy nhanh vì không bật Spring Context và không dùng database thật. Tốc độ cụ thể phụ thuộc số lượng và nội dung test.
- **Mockito:** `@Mock` tạo dependency giả. Ví dụ cấu hình `productRepository.findAllByIdForUpdate(Set.of(1L))` trả danh sách Product đã chuẩn bị để chỉ kiểm tra logic của `OrderService`.
  - Có thể chủ động dựng nhánh hết kho (`OUT_OF_STOCK`) hoặc customer không tồn tại. Mock chỉ trả điều test cấu hình, không thực thi query hay lock thật.

---

## 3. Integration Test (Kiểm thử Tích hợp) - "Chạy thử nguyên cả chiếc xe"

Bạn sẽ thấy nó trong class `src/test/java/com/learning/IntegrationTest.java`.

- **Mục tiêu:** Kiểm tra xem mọi "bánh răng" (Controller, Service, Repository, Database, Security) ghép lại với nhau chạy có mượt không.
- **Đặc điểm:** Chạy chậm hơn unit test vì nó kích hoạt cả Spring Boot context.
- **Môi trường:** `@ActiveProfiles("test")` dùng H2 in-memory để test nhanh và tách khỏi database dev.
- **Cách thức hoạt động hiện tại:** MockMvc kiểm tra login, permission/ownership, refresh rotation, đăng ký rồi tự tạo đơn, chặn access token của tài khoản bị khóa và contract lỗi HTTP.
- **Giá trị thực tế:** Test này bắt được lỗi mà unit test không thấy, ví dụ Entity đổi tên cột nhưng Flyway migration chưa đổi theo.

## 4. Hướng nâng cấp tiếp theo

H2 giúp test nhanh, nhưng PostgreSQL thật vẫn có khác biệt về SQL dialect và kiểu dữ liệu. Khi muốn sát môi trường đi làm hơn, hãy thêm Testcontainers để integration test chạy với PostgreSQL container thật.

## 5. Test matrix nên có cho project này

| Nhóm | Happy path | Failure path quan trọng |
|---|---|---|
| Auth | login, refresh rotation, logout | sai password, token expired/revoked, account disabled |
| Permission | ADMIN/STAFF gọi API quản lý | USER gọi API thiếu permission trả 403 |
| Ownership | USER tạo/xem đơn của mình | USER dùng customerId của người khác trả 403 |
| Product | tạo/cập nhật/xóa mềm | category không tồn tại/inactive, sort field sai |
| Order | tạo nhiều item, tính tổng, trừ kho | hết hàng, trùng product, status transition sai |
| Giới hạn số | tổng tiền/kho đúng tại giới hạn vẫn hợp lệ | tổng vượt DECIMAL(15,2) → ORD_5006; hoàn kho tràn Integer → ORD_5007; dữ liệu giữ nguyên |
| Concurrency | hai request tranh chấp sản phẩm cuối: chỉ một đơn thành công | kiểm tra bằng PostgreSQL/Testcontainers; tồn kho không âm, đơn thất bại không để lại dữ liệu dở dang |
| Error contract | validation trả fieldErrors | JSON sai, enum sai, unique/FK conflict |

Unit test chứng minh logic trong một class. Integration test chứng minh các tầng thật ghép đúng. Riêng locking và SQL dialect nên có Testcontainers vì mock/H2 không phản ánh đầy đủ hành vi PostgreSQL.

---

## 6. JUnit 5 cần thuộc

```java
class PriceCalculatorTest {
    private PriceCalculator calculator;

    @BeforeEach
    void setUp() {
        calculator = new PriceCalculator();
    }

    @AfterEach
    void tearDown() {
        // Chỉ dọn tài nguyên do test tạo; đa số unit test không cần phần này.
    }

    @Test
    void calculate_WithValidInput_ReturnsTotal() {
        BigDecimal result = calculator.calculate(new BigDecimal("10.00"), 3);
        assertEquals(new BigDecimal("30.00"), result);
        assertTrue(result.signum() > 0);
    }

    @Test
    void calculate_WithNegativeQuantity_ThrowsException() {
        assertThrows(IllegalArgumentException.class,
                () -> calculator.calculate(BigDecimal.TEN, -1));
    }
}
```

- Tên test nên nói rõ điều kiện và kết quả.
- Mỗi test tự chuẩn bị dữ liệu, không phụ thuộc thứ tự chạy.
- Kiểm tra hành vi quan trọng, không kiểm tra implementation detail vô nghĩa.
- Test phải cho cùng kết quả khi chạy một mình hoặc cả suite.

## 7. Mockito đầy đủ: stub, verify và ArgumentCaptor

```java
@ExtendWith(MockitoExtension.class)
class ProductServiceTest {
    @Mock ProductRepository productRepository;
    @Mock CategoryRepository categoryRepository;
    @Mock ProductMapper productMapper;
    @InjectMocks ProductService productService;

    @Test
    void create_SavesProductWithResolvedCategory() {
        ProductRequest request = new ProductRequest();
        request.setCategoryId(1L);

        Category category = new Category();
        category.setId(1L);
        category.setActive(true);

        Product mappedProduct = new Product();

        when(categoryRepository.findById(1L))
                .thenReturn(Optional.of(category));
        when(productMapper.toEntity(request))
                .thenReturn(mappedProduct);

        when(productRepository.save(any(Product.class)))
                .thenAnswer(invocation -> invocation.getArgument(0));
        when(productMapper.toResponse(any(Product.class)))
                .thenReturn(new ProductResponse());

        productService.create(request);

        ArgumentCaptor<Product> captor = ArgumentCaptor.forClass(Product.class);
        verify(productRepository).save(captor.capture());
        assertSame(category, captor.getValue().getCategory());
    }
}
```

Ví dụ phải stub đủ dependency mà nhánh đang test thực sự gọi: `CategoryRepository`, mapper và `ProductRepository`. `when(...).thenReturn(...)` định nghĩa hành vi dependency giả; `ArgumentCaptor` kiểm tra object đã truyền sang dependency. Không mock value object đơn giản; hãy tạo object thật. Tránh verify mọi getter/setter hoặc dùng `verifyNoMoreInteractions` không có mục đích nghiệp vụ vì test sẽ giòn khi refactor.

## 8. Controller slice với `@WebMvcTest`

`@WebMvcTest` chỉ bật tầng MVC liên quan, nhanh hơn `@SpringBootTest`. Service thường được mock. Khi có Spring Security, phải cấu hình user/token hoặc import security phù hợp thay vì vô hiệu hóa toàn bộ rồi tưởng rằng endpoint đã an toàn.

Ví dụ `@WithMockUser` bên dưới cần dependency test `org.springframework.security:spring-security-test`; project hiện đã khai báo dependency này trong `pom.xml`.

```java
@WebMvcTest(ProductController.class)
@Import({SecurityConfig.class, JwtAuthenticationFilter.class, JwtAuthenticationEntryPoint.class})
class ProductControllerTest {
    @Autowired MockMvc mockMvc;
    @MockitoBean ProductService productService;
    @MockitoBean JwtTokenProvider tokenProvider;
    @MockitoBean CustomUserDetailsService userDetailsService;

    @Test
    @WithMockUser(authorities = "PRODUCT_READ")
    void getOne_WhenFound_Returns200() throws Exception {
        when(productService.getById(1L))
                .thenReturn(new ProductResponse());

        mockMvc.perform(get("/api/v1/products/1"))
                .andExpect(status().isOk())
                .andExpect(content().contentTypeCompatibleWith(MediaType.APPLICATION_JSON));
    }
}
```

Đây là bản rút gọn của [ProductControllerTest.java](../backend/src/test/java/com/learning/product/ProductControllerTest.java), nơi có đủ import và các test 200/400/401/403. `@MockitoBean` thuộc `org.springframework.test.context.bean.override.mockito`. Import SecurityConfig thật giúp giữ `@PreAuthorize` và chính sách CSRF của project; mock hai dependency của JWT filter để MVC slice không cần database. `@WithMockUser` chỉ tạo Authentication giả, không chứng minh việc ký/xác minh JWT; phần đó nằm trong integration test.

`@EnableJpaAuditing` đặt trong `AuditConfig`, không đặt trên `MiniOrderManagementApplication`: nếu bật auditing ngay trên lớp khởi động, MVC slice có thể lỗi thiếu `jpaMappingContext` dù không cần JPA.

Chọn loại test:

| Mục tiêu | Công cụ |
|---|---|
| Logic một Service | JUnit + Mockito |
| Mapping, JSON, validation, status | `@WebMvcTest` + MockMvc |
| Repository/query riêng | `@DataJpaTest` |
| Cả ứng dụng ghép lại | `@SpringBootTest` + MockMvc |
| PostgreSQL/Flyway/lock thật | Testcontainers |

## 9. Testcontainers với PostgreSQL thật

H2 nhanh nhưng không chứng minh được toàn bộ dialect, index, lock và isolation của PostgreSQL. Testcontainers khởi động database thật bằng Docker trong vòng đời test.

Dependency Maven tham khảo:

```xml
<dependency>
    <groupId>org.testcontainers</groupId>
    <artifactId>postgresql</artifactId>
    <scope>test</scope>
</dependency>
<dependency>
    <groupId>org.testcontainers</groupId>
    <artifactId>junit-jupiter</artifactId>
    <scope>test</scope>
</dependency>
<dependency>
    <groupId>org.springframework.boot</groupId>
    <artifactId>spring-boot-testcontainers</artifactId>
    <scope>test</scope>
</dependency>
```

Ví dụ integration test:

```java
@Testcontainers
@SpringBootTest
@AutoConfigureMockMvc
class PostgreSqlIntegrationTest {
    @Container
    @ServiceConnection
    static PostgreSQLContainer<?> postgres =
            new PostgreSQLContainer<>("postgres:15-alpine");

    @Autowired MockMvc mockMvc;

    @Test
    void contextStartsAndFlywayCreatesSchema() throws Exception {
        mockMvc.perform(get("/actuator/health"))
                .andExpect(status().isOk());
    }
}
```

`spring-boot-testcontainers` cung cấp `@ServiceConnection`. Cách thay thế không dùng annotation này là `@DynamicPropertySource`:

```java
@DynamicPropertySource
static void databaseProperties(DynamicPropertyRegistry registry) {
    registry.add("spring.datasource.url", postgres::getJdbcUrl);
    registry.add("spring.datasource.username", postgres::getUsername);
    registry.add("spring.datasource.password", postgres::getPassword);
}
```

Điều kiện chạy:

- Docker daemon phải hoạt động.
- Không cố định host port; để Testcontainers chọn port ngẫu nhiên.
- Container nên dùng chung cho một test class/suite phù hợp để giảm thời gian.
- `static @Container` do JUnit quản lý thường dừng sau test class. Nếu Spring TestContext có thể cache/reuse ApplicationContext qua nhiều class, container dừng trước context có thể gây lỗi; khi cần lifecycle đi cùng cached context, cân nhắc container dạng Spring bean hoặc `@ImportTestcontainers` theo hướng dẫn Spring Boot.
- Test vẫn phải dọn dữ liệu hoặc rollback để độc lập.
- Không dùng tag `latest`; dùng cùng major PostgreSQL với production.

## 10. Kiểm tra concurrency thật

Một test tuần tự không chứng minh pessimistic lock. Cần hai tác vụ bắt đầu gần nhau, cùng mua sản phẩm chỉ còn một đơn vị:

```java
ExecutorService executor = Executors.newFixedThreadPool(2);
CountDownLatch ready = new CountDownLatch(2);
CountDownLatch start = new CountDownLatch(1);

Callable<Result> buyer = () -> {
    ready.countDown();
    start.await();
    return placeOrderThroughApi();
};

Future<Result> first = executor.submit(buyer);
Future<Result> second = executor.submit(buyer);
ready.await();
start.countDown();
```

Kết quả cần chứng minh bằng PostgreSQL thật:

1. Chỉ một đơn thành công.
2. Đơn còn lại nhận lỗi nghiệp vụ nhất quán.
3. Tồn kho không âm.
4. Không có order/detail dở dang do transaction rollback.

Không khẳng định test tạo ra “đồng thời tuyệt đối”; latch chỉ tăng khả năng tranh chấp có kiểm soát. Có thể cần lặp test hoặc điểm đồng bộ ở ranh giới transaction để test ổn định.

Đoạn trên là khung minh họa: phải tự định nghĩa `Result`/`placeOrderThroughApi()`, lấy kết quả bằng `Future.get(timeout, unit)`, assert database và đóng executor trong `finally`. Đừng để executor hoặc latch chờ vô hạn trong test thật.

Các regression hiện có cần đọc thêm: `items: [null]` trả 400 và không đổi kho; giá sai precision/scale trả field error; Product update/delete lấy khóa trước khi ghi; refresh lấy khóa User trước token rồi kiểm tra lại revoked. Test Mockito chỉ kiểm tra giao thức gọi và logic; chưa chứng minh lịch chạy đồng thời của PostgreSQL.

## 11. Test pyramid và lỗi thường gặp

Nên có nhiều unit test nhanh, ít integration test hơn và một số ít end-to-end test quan trọng. Đây là định hướng chi phí, không phải tỷ lệ cứng.

Các lỗi phổ biến:

- Chỉ test happy path.
- Mock chính class đang test.
- Dùng database dev chung khiến test phá dữ liệu.
- Test phụ thuộc thời gian thật; nên inject `Clock` khi nghiệp vụ thời gian phức tạp.
- Dùng `Thread.sleep` để đồng bộ concurrency test.
- Chỉ assert status 200 mà không kiểm tra state/response.
- Vô hiệu hóa Security trong test rồi bỏ sót 401/403.
- Testcontainers chạy PostgreSQL nhưng tắt Flyway hoặc dùng schema khác production.

Project đã cấu hình `maven-surefire-plugin` trong `pom.xml` để nạp JAR `mockito-core` từ `${settings.localRepository}` bằng `-javaagent` khi chạy test; tên thư mục và tên JAR dùng `${mockito.version}` do Spring Boot quản lý. Cấu hình này dành cho Java 21+, tránh việc Mockito phải tự gắn agent động và tránh warning của JVM mà không cần chạy `maven-dependency-plugin` trong build production. Không thay bằng cờ `-XX:+EnableDynamicAgentLoading`: cờ đó chỉ tiếp tục cho phép cơ chế gắn động, không giải quyết gốc vấn đề. Nếu warning xuất hiện lại sau khi nâng Spring Boot hoặc Mockito, kiểm tra `mvn dependency:tree`, giá trị `argLine` của Surefire và hướng dẫn Mockito của đúng phiên bản đang dùng.

## 12. Checklist hoàn tất ngày Testing

- [ ] Viết được JUnit lifecycle và assertion thông dụng.
- [ ] Phân biệt mock, stub và verify.
- [ ] Dùng `ArgumentCaptor` khi cần xem object đã gửi đi.
- [ ] Chọn đúng `@WebMvcTest`, `@DataJpaTest` hoặc `@SpringBootTest`.
- [ ] Giải thích vì sao H2 không thay PostgreSQL.
- [ ] Viết được Testcontainers PostgreSQL và để Flyway chạy.
- [ ] Test auth, permission, ownership, validation và error contract.
- [ ] Có test concurrency thật cho locking quan trọng.
