# Sách thực hành Java 17, Spring Boot và MyBatis

Cuốn sách này đi cùng source thật. Mục tiêu là đọc được code, dự đoán được dữ liệu thay đổi, tự viết một use case và biết kiểm chứng khi sửa yêu cầu. Tên class/method trong sách khớp source để bạn có thể đặt breakpoint và theo dõi.

Đường dẫn src/... được tính từ backend của nhánh MyBatis. Không cần mở toàn bộ các class cùng lúc.

Nếu chưa học biến, `if`, vòng lặp và class, hãy làm chương 3-5 của [sách Java căn bản](../../01-springboot-jpa/documents/01_JAVA_SPRING_BEGINNER_BOOK.md) trước. Chỉ tra phần ngôn ngữ ở đó; project đang học vẫn dùng Java 17/MyBatis.

## Mục lục

1. Cách học cùng source
2. Một request đi đâu
3. Đọc một dòng Java
4. Spring tạo và nối object
5. Thiết kế dữ liệu
6. Ứng dụng khởi động
7. Category từ JSON tới database
8. Đọc MyBatis interface và XML
9. Product, JOIN và phân trang
10. Customer và tài khoản
11. Authentication, role và permission
12. Refresh token
13. Order và OrderDetail
14. Transaction và rollback
15. Khóa và request đồng thời
16. Vòng đời đơn hàng
17. Báo cáo và thời gian
18. Lỗi HTTP và log
19. Đọc và viết test
20. Docker và cấu hình triển khai
21. Debug từng nhóm lỗi
22. Tra method và annotation
23. Bài tập và hướng giải
24. Tự đánh giá trước khi ứng tuyển

## Chương 1. Cách học cùng source

### Những từ cần hiểu trước

| Từ trong sách | Hiểu trong project này |
|---|---|
| Backend / client | Chương trình xử lý yêu cầu / bên gửi yêu cầu như Swagger, trình duyệt hoặc PowerShell |
| API / endpoint | Cách gọi chức năng qua HTTP; một endpoint gồm method và URL, ví dụ POST /api/v1/categories |
| Request / response | Yêu cầu client gửi / kết quả backend trả |
| JSON | Dữ liệu dạng văn bản, ví dụ `{"name":"Books"}` |
| Method / field | Phần code được gọi để làm việc / biến thuộc object hoặc class |
| Database (DB) / SQL | Nơi lưu dữ liệu / ngôn ngữ đọc và thay đổi dữ liệu |
| Query | Lệnh truy vấn DB; trong sách thường là SELECT để đọc |
| Module | Nhóm file cùng nghiệp vụ, ví dụ category quản lý danh mục |
| DTO | Object mang dữ liệu: Request DTO nhận JSON, Response DTO trả JSON |
| Mapping | Chuyển dữ liệu giữa hai dạng, như cột SQL → model hoặc model → response |
| Token | Chuỗi backend cấp sau đăng nhập để client gửi ở những lần gọi sau |

Ví dụ đầu sách chỉ là tạo danh mục Books: gửi JSON → kiểm tên → INSERT vào categories → trả ID và tên. Chưa cần hiểu sâu JWT hay khóa DB để theo ví dụ này.

Học một chức năng theo ba lượt. Lượt đầu đọc yêu cầu và thử API để biết đầu vào/đầu ra. Lượt hai mở source theo controller -> service -> mapper -> XML -> DB. Lượt ba tự sửa một yêu cầu nhỏ và viết test. Khi chưa rõ, quay lại đúng method liên quan thay vì cố đọc tiếp cả module.

Comment cạnh code giải thích cú pháp và vai trò của dòng đó tại thời điểm chạy. Sách giải thích bức tranh chung, lý do chọn thiết kế, tình huống lỗi và bài tập. Có thể đọc lặp lại; việc phải tra getter, Optional hay transaction nhiều lần là bình thường.

Maven Wrapper trong .mvn/, mvnw và mvnw.cmd là công cụ bên thứ ba được giữ nguyên. V1 được giữ nguyên để DB đã chạy starter nâng lên V2; phần giải thích từng cột V1 nằm ở chương 5. Java, test, SQL/XML mới và cấu hình tự viết có comment tiếng Việt.

Lộ trình đọc: Category -> Product -> Customer -> Auth/Security -> Order -> Report -> Test/PostgreSQL. Dùng admin mẫu theo [bài thực hành API](05_API_PRACTICE_AND_TESTING.md) để thử API ghi.

Lượt đầu chỉ cần chương 1-10 và CRUD Category. Phần proxy chi tiết, isolation và test đồng thời có thể đọc lại khi học Order; chưa cần thuộc để viết API đầu tiên.

Sau mỗi method, trả lời: ai gọi nó, tham số từ đâu, kiểu trả về là gì, có query/ghi DB không, ném lỗi nào và ai bắt lỗi đó. Dùng dữ liệu cụ thể để giải thích thay vì chỉ đọc tên annotation.

## Chương 2. Một request đi đâu

Backend nhận HTTP request, kiểm dữ liệu/quyền, thực hiện nghiệp vụ, đọc/ghi database rồi trả response. Object trong RAM không tự trở thành dòng DB.

| Nhóm file | Trách nhiệm | Ví dụ Category |
|---|---|---|
| Controller | Nối HTTP với lời gọi Java, chọn status/header | Nhận POST /categories |
| Request DTO | Dữ liệu đầu vào và ràng buộc hình dạng | name không trống |
| Service | Quyết định nghiệp vụ và phối hợp thao tác | Chuẩn hóa tên, tạo danh mục active |
| Mapper + XML | Đọc/ghi DB bằng SQL | INSERT categories |
| Model | Chứa dữ liệu đang xử lý | Category có id/name/description/active |
| Response DTO | Chọn dữ liệu trả client | id/name/description |

Filter là bước xử lý request trước controller. Proxy là object bọc mà Spring dùng để chạy thêm bước như kiểm quyền hoặc transaction khi gọi method. Transaction gom thao tác DB; commit là chấp nhận các thay đổi, rollback là hoàn tác. Ở lượt đầu chỉ cần hiểu vai trò này; cơ chế chi tiết nằm ở chương 4 và 14.

~~~text
POST /api/v1/products + JSON + Bearer token
  -> RequestIdFilter: gắn mã tra log
  -> Các filter Spring Security, trong đó JwtFilter kiểm JWT/đọc quyền
  -> Luật URL: endpoint này có cần đăng nhập không?
  -> Spring MVC: Jackson đọc JSON, @Valid kiểm body
  -> Proxy controller: @PreAuthorize kiểm CATALOG_WRITE
  -> Thân ProductController: gọi service
  -> ProductService: kiểm danh mục, quyết định ghi gì
  -> ProductMapper + XML: INSERT
  -> PostgreSQL: kiểm ràng buộc và sinh ID trong transaction chưa commit
  -> service: tạo ProductResponse
  -> Transaction commit trước khi service trả thành công cho controller
  -> controller/Jackson: HTTP 201 + JSON + Location
~~~

JwtFilter nằm trong SecurityFilterChain. Luật URL kiểm trước MVC; còn với ví dụ @Valid @RequestBody này, MVC đọc/validate đối số trước khi gọi method qua proxy @PreAuthorize. Vì vậy body sai có thể trả 400 trước bước kiểm quyền của method. Không suy luận mọi lỗi quyền đều xuất hiện trước mọi validation. [Spring: RequestBody và validation](https://docs.spring.io/spring-framework/reference/6.2/web/webmvc/mvc-controller/ann-methods/requestbody.html)

Service ném ResponseStatusException sẽ thoát khỏi method; transaction ghi rollback theo chính sách, rồi ApiExceptionHandler chuyển lỗi thành ProblemDetail. Lỗi tại JWT filter nằm trước MVC nên SecurityErrorWriter ghi JSON ở filter.

## Chương 3. Đọc một dòng Java

Mở [Category.java](../backend/src/main/java/com/learning/mybatis/category/Category.java) và [CategoryService.java](../backend/src/main/java/com/learning/mybatis/category/CategoryService.java).

### 3.1. Package, import và class

Package là nhóm và không gian tên. Category thuộc com.learning.mybatis.category được phân biệt với Category ở package khác. Import cho phép dùng tên ngắn; import không tạo bean, không query DB và không chạy constructor.

Class định nghĩa kiểu object. `new Category()` tạo một instance, tức một object cụ thể có các field riêng. Hai object có cùng ID DB không tự trở thành cùng một object trong RAM.

Public cho phép bên ngoài truy cập class/method. Private giới hạn field/method trong class. Getter/setter theo quy ước JavaBean cho phép code đọc/gán property. Property name trong XML phải khớp getName/setName của Java.

### 3.2. Field, tham số, biến cục bộ và this

Field thuộc object và nằm trong class. Tham số nằm trong cặp ngoặc method/constructor. Biến cục bộ tạo trong thân method. Chúng có thể cùng tên nhưng phạm vi khác nhau.

~~~java
// Field giữ dependency trong vòng đời bean.
private final CategoryMapper categoryMapper;
// Constructor nhận mapper do Spring truyền vào.
public CategoryService(CategoryMapper categoryMapper) {
    // this.categoryMapper là field; tên bên phải là tham số.
    this.categoryMapper = categoryMapper;
} // Field đã nhận dependency sau khi constructor hoàn tất.
~~~

Final ngăn gán lại biến/field sau khởi tạo. Final của List không tự làm mọi phần tử bất biến. PageResponse dùng List.copyOf để ngăn bên ngoài đổi cấu trúc list.

Static gắn với class thay vì từng instance. SecureRandom của AuthService dùng chung. PASSWORD trong test là fixture, không phải secret triển khai.

### 3.3. Kiểu dữ liệu và null

Long/Integer là wrapper, có thể null. ID trước INSERT thường null. int/long/boolean là primitive, không null. Request dùng Integer quantity để phân biệt thiếu field với gửi quantity=0; @NotNull và @Min xử lý hai lỗi khác nhau.

`String` bất biến: không sửa nội dung object String đã tạo. `trim()` trả kết quả chuỗi, không sửa chuỗi gốc. `equals()` so nội dung; `==` với object so tham chiếu. `Objects.equals(a, b)` so được cả khi có null.

`BigDecimal` dùng cho tiền. Ví dụ `new BigDecimal("10.00")` tránh sai số đầu vào của double. `compareTo()` so giá trị số; `equals()` còn xét scale (số chữ số sau dấu thập phân), nên 10.0 và 10.00 không bằng nhau theo equals.

`var` nhờ compiler (trình biên dịch) suy ra kiểu từ giá trị bên phải. `var rows` ở ProductService vẫn có kiểu `List<Product>` cố định; không thể gán String vào rows sau đó.

### 3.4. Collection, generic, stream và Optional

List giữ thứ tự và có thể trùng. Set loại trùng, như tập productId. Map nối key với value, như productId -> Product đã khóa. PageResponse<T> tái dùng cấu trúc trang cho nhiều DTO và vẫn kiểm kiểu lúc compile.

`stream().map(...)` biến đổi từng phần tử, không mặc định tạo thread mới. `this::toResponse` tương đương `row -> toResponse(row)`. Dấu `->` viết một hàm ngắn (lambda): nhận row rồi trả DTO. `toList()` gom các DTO thành danh sách. Các hàm mapping này không query DB.

`Optional<Category>` chứa một Category hoặc không có kết quả. `findById()` đọc DB; `filter(Category::isActive)` chỉ giữ object active; `orElseThrow()` ném lỗi khi rỗng. Đây không phải ba query SQL. Không gọi get() khi chưa biết có dữ liệu.

orElseThrow(this::notFound) chỉ gọi notFound khi rỗng. `throw` ném exception và ngắt luồng bình thường; `return` trả kết quả về nơi gọi. Handler của Spring mới chuyển exception thành HTTP response.

### 3.5. Annotation, getter và setter

Annotation bắt đầu bằng @, khai báo thông tin để Java/framework áp dụng hành vi. @NotNull không tự chặn mọi lần gọi setter; trong luồng HTTP này validation được kích hoạt qua @Valid/@Validated.

@NotBlank khác @NotNull: chuỗi chỉ có dấu cách không null nhưng vẫn trống. @Size giới hạn độ dài, không tự cấm null. @Positive kiểm số > 0, không kiểm ID có thật trong DB; service kiểm tồn tại riêng.

@jakarta.validation.constraints.NotBlank là tên đầy đủ của cùng annotation @NotBlank sau khi import. Tên dài trong DTO không tạo ra cơ chế kiểm tra khác.

Đoạn Java trong sách là phần trích bên trong class. File chạy được đầy đủ package/import/class nằm trong source; không dán một field private ra ngoài class rồi chạy như chương trình riêng.

## Chương 4. Spring tạo và nối object

Bean là object do Spring quản lý. Dependency là object mà class cần để làm việc, ví dụ CategoryService cần CategoryMapper. Constructor injection là truyền dependency vào constructor.

@Service đánh dấu nghiệp vụ; @RestController nhận/trả HTTP; @Component đăng ký helper/filter; @Configuration khai báo cấu hình. @Mapper được MyBatis starter dùng để tạo proxy SQL.

Constructor injection nói rõ class cần dependency nào. Spring tìm bean cùng kiểu rồi truyền vào constructor. Không tự new ProductMapper vì đây là interface cần proxy. Tự new service ngoài Spring có thể làm mất transaction/method security.

@Bean đặt trên method cấu hình. PasswordEncoder bean được các service inject qua interface. Field final giữ dependency không bị đổi giữa chừng.

Bean service thường singleton, nhiều request dùng chung instance. Không lưu currentUser, giỏ hàng hoặc tổng tiền đang tính vào field mutable của service. Dữ liệu theo request là biến cục bộ; SecurityContext do hạ tầng quản lý theo request.

Proxy là lớp trung gian có thể mở transaction/kiểm quyền trước khi gọi method thật. Gọi method khác bằng this trong cùng object không đi lại qua proxy. ProductService.create() gọi get() trong transaction ghi bên ngoài; không mở transaction readOnly mới vì lời gọi nội bộ đó.

## Chương 5. Thiết kế dữ liệu

### Đọc bảng và SQL trước khi đọc quan hệ

Bảng (table) có nhiều dòng (row). Một dòng categories là một danh mục; các cột (column) id/name/active mô tả nó. Category trong Java chỉ chứa dữ liệu của một dòng, không phải chính bảng DB.

| SQL | Công dụng | Ví dụ |
|---|---|---|
| SELECT | Đọc dữ liệu | Tìm danh mục theo id |
| INSERT | Thêm dòng | Tạo danh mục |
| UPDATE | Sửa dòng | Đổi tên hoặc active=false |
| DELETE | Xóa dòng thật | Dọn fixture test; API Category không dùng xóa thật |
| WHERE | Chọn dòng phù hợp | Chỉ lấy active=true |
| JOIN | Ghép dữ liệu theo quan hệ | Product ghép Category để lấy categoryName |

Trong sơ đồ, 1 --- n nghĩa là một danh mục có nhiều sản phẩm; mỗi sản phẩm thuộc một danh mục. 0..1 nghĩa là không có hoặc có một hồ sơ liên kết. n --- n là nhiều-nhiều, cài bằng bảng nối.

Schema có 11 bảng: categories, products, customers, users, roles, permissions, user_roles, role_permissions, orders, order_details, refresh_tokens.

~~~text
categories 1 --- n products
users 1 --- 0..1 customers
customers 1 --- n orders 1 --- n order_details n --- 1 products
users n --- n roles n --- n permissions
users 1 --- n refresh_tokens
~~~

### 5.1. Giải thích V1 từng thành phần

CREATE TABLE categories tạo bảng. ID BIGINT GENERATED BY DEFAULT AS IDENTITY là khóa số DB sinh. Name VARCHAR(100) NOT NULL là tên bắt buộc. Description VARCHAR(500) cho phép null. Active BOOLEAN NOT NULL DEFAULT TRUE là cờ xóa mềm.

PRIMARY KEY (PK, khóa chính) định danh duy nhất dòng. FOREIGN KEY (FK, khóa ngoại) yêu cầu ID tham chiếu tồn tại ở bảng đích. NOT NULL cấm thiếu giá trị; UNIQUE cấm trùng; CHECK kiểm điều kiện. Ví dụ UNIQUE(name) ngăn trùng tên chính xác; CHECK LENGTH(TRIM(name)) > 0 ngăn tên toàn dấu cách.

Dấu phẩy phân cách cột/ràng buộc, dấu chấm phẩy kết thúc statement. V1 được giữ nguyên. V2 thêm timestamp Category và schema bán hàng. DB đã chạy V1 chỉ cần chạy V2; thêm field tiếp theo bằng V3, không sửa migration đã áp dụng trên DB dùng chung.

### 5.2. Khóa ngoại và bảng nối

Products.category_id phải trỏ tới Category tồn tại. FK không tự kiểm active; service kiểm trạng thái. Orders.customer_id bắt buộc để mỗi đơn có chủ nghiệp vụ.

Customers.user_id UNIQUE và nullable: một user tối đa một hồ sơ, guest có thể không có tài khoản. User_roles có primary key kép để một user mang nhiều role mà không gán lặp một cặp.

Role_permissions nối vai trò với quyền hành động. Query DISTINCT hợp quyền khi nhiều role cùng chứa một permission.

### 5.3. Tiền, snapshot và index

Product dùng NUMERIC(14,2), tổng Order dùng NUMERIC(22,2) vì nhiều dòng và số lượng tạo tổng lớn hơn giá lẻ. Ứng dụng hiện dùng một đơn vị tiền thống nhất do người học quy ước; chưa có currency/tax/discount.

Snapshot là bản sao lưu tại một thời điểm. Detail chép product_name/unit_price lúc đặt, đơn chép địa chỉ nhận. Mai sản phẩm đổi giá thì đơn hôm nay vẫn giữ giá đã chép. Catalog là dữ liệu danh mục/sản phẩm đang bán, khác lịch sử đơn.

Soft delete không giải phóng giá trị UNIQUE. Muốn dùng lại tên/email sau khi ẩn cần thiết kế constraint/index theo luật rõ ràng.

Index hỗ trợ query nhưng tốn dung lượng và chi phí ghi. Schema có index theo category, customer/time, status/time và chủ refresh token. Dựa trên query và EXPLAIN để quyết định thêm index.

## Chương 6. Ứng dụng khởi động

Main gọi SpringApplication.run. Boot đọc cấu hình/profile, tạo datasource Hikari, chạy Flyway, đăng ký mapper/XML, dựng service/controller/security rồi mở HTTP server.

Ứng dụng tắt UserDetailsServiceAutoConfiguration vì AuthService tự kiểm BCrypt/MyBatis và JwtFilter xác thực request. Không có user in-memory ngẫu nhiên cần lấy password trong log.

SeedAdminRunner gọi AuthService.bootstrapAdmin qua bean proxy. Khi seed bật và email chưa có, nó tạo ADMIN local kèm Customer. Không reset password admin đã tồn tại.

Profile Spring chọn nhóm cấu hình lúc chạy app/test: test dùng H2, prod yêu cầu credentials riêng. Profile Maven postgres-it thêm bước PostgreSQL test lúc build, không tự bật profile Spring prod. Fixture là dữ liệu do test chủ động tạo để kiểm tra điều kiện xác định.

## Chương 7. Category từ JSON tới database

Mở CategoryController.create(), CategoryRequest, CategoryService.create(), CategoryMapper.insert() và statement XML insert.

Bước 1: MVC dùng Jackson đọc JSON thành CategoryRequest. @RequestBody lấy body; @Valid kích hoạt kiểm ràng buộc. Tên trống trả 400 trước khi vào thân controller/service.

Bước 2: Khi gọi method qua proxy, @PreAuthorize kiểm CATALOG_WRITE. STAFF/ADMIN có quyền ghi catalog, USER không có. Nếu đủ quyền, thân controller gọi CategoryService.create().

Bước 3: Service gọi `new Category()`, ID còn null. `applyRequest()` trim name và xử lý description null. `setActive(true)` là quyết định server.

Bước 4: Mapper proxy gọi INSERT. XML khai báo `useGeneratedKeys="true"` và `keyProperty="id"` để gán khóa mới vào chính object category. Sau `categoryMapper.insert(category)`, `category.getId()` có giá trị.

Bước 5: `toResponse()` tạo DTO có id/name/description. Sau khi transaction của service commit thành công, controller trả 201 và Location là URL của danh mục mới.

Update đọc active rồi gọi SQL UPDATE; setName một mình chỉ đổi RAM. Delete gọi deactivate. List chạy SELECT phân trang và COUNT cùng bộ lọc, trả PageResponse thay JSON array của starter ban đầu.

Đặt breakpoint trước/sau INSERT để thấy ID; trước/sau UPDATE để phân biệt object và DB. Dùng request GET mới để kiểm chứng dữ liệu đã lưu.

## Chương 8. Đọc MyBatis interface và XML

### 8.1. Interface và proxy

MyBatis tạo implementation động. Namespace XML khớp tên đầy đủ interface; statement id khớp method. Không tự viết CategoryMapperImpl.

@Param("id") nối tên tham số Java với #{id}. Nhiều tham số nên đặt tên rõ. Sai tên thường dẫn tới Parameter not found.

MyBatis Mapper làm việc với database. MapStruct Mapper biến đổi object Java. Cùng từ mapper không đồng nghĩa hai vai trò giống nhau.

### 8.2. Kết quả SQL thành object

ResultMap mô tả category_id -> categoryId và từng cột/property. Getter/setter phải khớp tên property. Alias sai có thể làm null hoặc reflection exception.

Type handler chuyển JDBC NUMERIC thành BigDecimal, TIMESTAMP thành LocalDateTime. Status lưu chuỗi có CHECK rồi parse enum ở service. JSONB/enum DB đặc thù là phần nâng cao.

Report dùng resultType với alias camelCase có quote; day cũng quote để tránh keyword ở H2. Đây là ví dụ cần chạy SQL trên engine thật thay vì chỉ nhìn Java compile.

### 8.3. Tham số và SQL động

#{value} bind giá trị PreparedStatement. ${value} thay text vào SQL; không dùng input không kiểm soát để tạo cấu trúc query. Sort ở project dùng choose chọn cột cố định.

If thêm filter khi có dữ liệu. Include tái dùng filter giữa content và COUNT. Foreach tạo các placeholder trong IN để khóa danh sách product.

Dấu < trong XML phải escape thành &lt;. Đây là yêu cầu XML parser; SQL thật nhận lại operator so sánh bình thường.

### 8.4. Ghi dữ liệu

Insert/update/deactivate trả số dòng ảnh hưởng; đó không phải ID mới. Generated key được gán riêng vào object qua keyProperty.

Không có JPA cascade: add detail vào List không INSERT. Không có dirty checking: setName không UPDATE. Mỗi thay đổi DB tương ứng statement rõ ràng.

## Chương 9. Product, JOIN và phân trang

Request kiểm categoryId, name, price, stock. Validation kiểm hình dạng: giá dương, tối đa hai số thập phân, stock không âm. Service kiểm nghiệp vụ: Category tồn tại và active.

Query JOIN lấy categoryName trong một lần. Tránh một query Category cho mỗi Product trong trang; đó là dạng N+1 query dễ gặp khi tự điều phối đọc dữ liệu.

Catalog ẩn Product inactive và Product thuộc Category inactive. Chi tiết trả 404 theo cùng chính sách, để danh sách/chi tiết nhất quán.

Page bắt đầu 1, OFFSET bắt đầu 0. TotalElements từ COUNT toàn bộ tập phù hợp, không phải content.size(). Trang vượt tổng có thể rỗng nhưng tổng vẫn đúng.

Sắp xếp (sort) chỉ nhận id/name/price, direction nhận asc/desc chữ thường; đó là allowlist, tức danh sách giá trị backend cho phép. ID là cột sắp xếp phụ để kết quả ổn định khi tên/giá trùng. Trong LIKE, % khớp một chuỗi bất kỳ và _ khớp một ký tự; muốn tìm đúng ký tự %/_ phải xử lý escape và có test riêng.

Admin sửa Product cũng khóa dòng trước khi sửa stock. Nếu cập nhật từ dữ liệu cũ mà không phối hợp với Order, một UPDATE có thể ghi đè tồn kho vừa trừ.

## Chương 10. Customer và tài khoản

User phục vụ bảo mật: email đăng nhập, hash, active và role. Customer phục vụ bán hàng: contact, địa chỉ và liên kết userId tùy chọn. UserAccount không được trả trực tiếp qua API vì chứa passwordHash.

Register tạo cả hai trong transaction. USER dùng /customers/me để backend suy hồ sơ từ token. STAFF dùng /customers để quản lý khách vãng lai và đặt hộ.

Contact email đổi không tự đổi login email. Đổi danh tính đăng nhập là use case khác, thường cần xác minh. CustomerRequest không có userId để client tự chuyển liên kết hồ sơ.

Register bằng email đang thuộc guest trả 409 và rollback User vừa tạo. Chuyển guest sang account cần use case quản trị/xác minh riêng.

User inactive chặn login/JWT/refresh. Customer inactive giữ tài khoản nhưng chặn đơn mới cho hồ sơ đó; lịch sử đơn được giữ.

## Chương 11. Authentication, role và permission

Authentication là xác thực: ai đang gọi? Authorization là phân quyền: được làm gì? Ownership là kiểm quyền với từng dữ liệu: đơn này có thuộc người gọi không? JWT hợp lệ chưa đủ để xem đơn người khác, nên OrderService còn kiểm ownership.

### 11.1. Password và login

Source gọi `passwords.encode(...)` và `passwords.matches(...)` qua PasswordEncoder; implementation là BCryptPasswordEncoder. Hash là kết quả một chiều để đối chiếu password, không phải bản mã để giải mã. Salt là dữ liệu ngẫu nhiên BCrypt dùng khi tạo hash; không encode lại rồi so hai chuỗi hash.

BCrypt giới hạn 72 bytes. UTF-8 có ký tự nhiều bytes, nên @Size(max=64) theo ký tự chưa đủ. Source kiểm bytes và có test Unicode để không văng 500.

Login normalize email, kiểm password, khóa User, kiểm active, thu hồi refresh cũ rồi cấp cặp mới. Message sai email/password giống nhau; khi triển khai thật vẫn cần chống brute-force/rate limit.

### 11.2. JWT và danh tính hiện tại

JWT là token có ba phần, ngăn bằng dấu chấm: header.payload.signature. Payload chứa các trường dữ liệu gọi là claim; ở đây subject là userId, issuedAt là lúc phát hành và expiration là hạn dùng. Chữ ký giúp phát hiện token bị sửa; không mã hóa payload. Người giữ token có thể đọc payload, nên không đưa password/bí mật vào đó.

JwtFilter xác minh chữ ký/hạn, đọc User/role/permission từ DB rồi tạo UserPrincipal. Quyền đổi hoặc tài khoản khóa có hiệu lực ở request sau. Đổi lại, mỗi request có chi phí đọc DB; cache quyền cần cơ chế invalidation.

SecurityContextHolder giữ Authentication theo request. CurrentUser đọc ID từ principal; không tin userId tự gửi trong body. Filter không ghi token vào log.

### 11.3. Quyền hiện tại

| Hành động | USER | STAFF | ADMIN |
|---|---|---|---|
| Xem catalog public | Có | Có | Có |
| Sửa Category/Product | Không | Có | Có |
| Hồ sơ và đơn của mình | Có | Có | Có |
| Quản lý mọi Customer | Không | Có | Có |
| Đặt hộ/xem mọi đơn/đổi status | Không | Có | Có |
| Báo cáo bán hàng | Không | Có | Có |
| Gán role/khóa User | Không | Không | Có |

Một user có nhiều role khi làm nhiều nhiệm vụ; permission được hợp từ các role. Bản này không có deny ghi đè.

ADMIN được gán tường minh mọi permission hiện tại. Thêm permission mới phải gán lại bằng migration/quy trình quản trị, không tự có chỉ vì tên role ADMIN.

HasRole("ADMIN") tương ứng ROLE_ADMIN. HasAuthority("CATALOG_WRITE") so đúng tên quyền. Controller dùng permission để gắn với hành động.

## Chương 12. Refresh token

Access token dùng gọi API, sống 15 phút. Refresh token dùng xin cặp token mới, sống 7 ngày. Không dùng refresh token làm Bearer gọi Order. Refresh endpoint không cần access token nhưng yêu cầu refresh token hợp lệ trong JSON body.

Refresh token trong project là chuỗi ngẫu nhiên, không phải một JWT khác. Nó được tạo từ 32 bytes ngẫu nhiên rồi đổi sang Base64 URL-safe. DB lưu SHA-256 để tra và kiểm token. Cách hash nhanh này phù hợp dữ liệu khó đoán do máy sinh; không dùng SHA-256 đơn thuần thay BCrypt cho password do người dùng nghĩ ra.

Rotation nghĩa là đổi token: thu hồi refresh cũ và tạo token mới trong cùng transaction. Client thay cả cặp đang giữ. Refresh cũ dùng lại nhận 401.

“Khóa dòng User” là khóa DB tạm thời để phối hợp request, không phải khóa tài khoản và không đổi active. Thứ tự: đọc hash lấy userId -> khóa dòng User -> khóa dòng Token -> kiểm active/revoked/expiry -> thu hồi cũ -> insert mới. Login/logout cùng dùng thứ tự này; commit/rollback giải phóng khóa DB.

Logout thu hồi refresh token. Access token vẫn dùng tới expiration nếu User chưa bị khóa; source có test giới hạn này. Vô hiệu JWT ngay khi logout cần thêm session/token version hoặc denylist.

Bản học trả refresh token trong JSON để thử Swagger/PowerShell. Web production cần quyết định nơi giữ token; Secure/HttpOnly cookie yêu cầu thiết kế CSRF/SameSite/CORS phù hợp.

## Chương 13. Order và OrderDetail

Một Order là một lần đặt hàng. Một OrderDetail là một sản phẩm trong lần đó, có quantity và unitPrice. Một đơn có thể có nhiều detail.

Mua 2 sản phẩm First giá 10.00 và 3 sản phẩm Second giá 2.50 tạo một Order, hai OrderDetail, tổng 27.50. Quantity không phải số dòng detail.

Create nhận shippingAddress/note/items. USER bỏ customerId để backend lấy hồ sơ từ token. STAFF/ADMIN phải chỉ rõ customerId khi đặt hộ. USER gửi ID của người khác bị 403.

Một product chỉ có một dòng trong đơn. Muốn mua thêm thì tăng quantity. Request giới hạn 1..50 mặt hàng và 1..10000 đơn vị mỗi dòng; DB còn có UNIQUE(order_id,product_id).

Sau khi khóa Product, backend lấy tên/giá thật, kiểm trạng thái và kho. Mỗi dòng được UPDATE kho, tính tiền bằng BigDecimal, chuẩn bị snapshot. INSERT Order lấy ID rồi INSERT từng detail.

Danh sách trả OrderSummaryResponse để không tải items cho từng đơn. Endpoint chi tiết chạy thêm một query lấy toàn bộ detail. Không có vòng lặp query detail trong endpoint danh sách.

CustomerName hiện được JOIN từ profile nên tên khách đổi có thể làm tên hiển thị đơn đổi. ProductName/unitPrice/shippingAddress là snapshot. Hóa đơn pháp lý cần thêm snapshot thông tin xuất hóa đơn theo yêu cầu thật.

## Chương 14. Transaction và rollback

Transaction (giao dịch DB) gom các thao tác thành một nhóm. Commit chấp nhận toàn bộ thay đổi; rollback hoàn tác thay đổi trong nhóm đó. Trừ kho xong mà lưu detail lỗi thì phải rollback. @Transactional tại OrderService.create thiết lập ranh giới này qua proxy Spring.

SQL UPDATE có thể đã chạy và giữ lock trước khi method kết thúc. Transaction không có nghĩa DB chưa làm gì; nó bảo đảm các thay đổi chưa commit có thể được hoàn tác khi use case thất bại.

Test laterOutOfStockRollsBackEarlierStockWrite cho sản phẩm đầu đủ kho, dòng sau thiếu. Dòng đầu đã UPDATE; dòng sau ném lỗi. Test kiểm kho đầu trở về số cũ, không có Order/Detail dở dang.

Spring mặc định rollback với RuntimeException/Error; checked exception có quy tắc khác, đôi khi cần rollbackFor. ResponseStatusException là RuntimeException. Không bắt lỗi rồi im lặng trả thành công vì transaction có thể không nhận được tín hiệu rollback.

ReadOnly biểu đạt ý định và là hint cho transaction/driver, không thay phân quyền và không phải hàng rào tuyệt đối chống mọi SQL ghi. Ở isolation mặc định, query content và COUNT có thể nhìn hai thời điểm commit khi dữ liệu đang thay đổi. Nếu cần snapshot nghiêm ngặt, phải thiết kế isolation phù hợp.

MyBatis-Spring dùng transaction Spring với cùng datasource. Không tự gọi commit/rollback/close trên SqlSession do Spring quản lý. Source inject mapper, không tự mở session trong từng service.

Self-invocation không đi lại qua proxy. UpdateMe gọi update trong cùng CustomerService vẫn nằm trong transaction ghi của updateMe, không phải mở thêm một transaction nhờ annotation của method bên trong.

## Chương 15. Khóa và request đồng thời

Concurrency là nhiều request chạy cùng thời gian. Race condition là lỗi do chúng xen kẽ không được phối hợp. Tồn kho 1: A/B cùng SELECT thường có thể cùng thấy 1 và cùng nhận đơn. @Transactional riêng lẻ chưa chống bán vượt kho ở mức isolation (cách các transaction nhìn dữ liệu nhau) mặc định.

Row lock là khóa dòng DB bằng SELECT ... FOR UPDATE. A giữ khóa Product; B muốn khóa cùng dòng phải đợi. A trừ về 0 rồi commit; B đọc giá trị mới, thấy thiếu và trả 409. SELECT thường không bị chặn giống SELECT FOR UPDATE; các luồng ghi liên quan phải tuân thủ cách phối hợp đã chọn.

Nhiều sản phẩm được khóa ORDER BY id. Giỏ A=[2,1], B=[1,2] vẫn cùng giữ khóa theo [1,2]. Thứ tự cố định giảm deadlock, không chứng minh không bao giờ có deadlock với mọi luồng tương lai.

Hủy còn phải khóa Order trước Product. Nếu chỉ khóa Product, hai request có thể cùng đọc PENDING trước khi lần lượt cộng kho. Khóa Order giúp request sau thấy CANCELLED và không hoàn thêm. Gọi lặp mà không tạo tác động bổ sung gọi là idempotent: hủy hai lần vẫn hoàn kho một lần.

Khóa giữ tới commit/rollback. Không gọi API ngoài chậm hoặc chờ người dùng trong transaction đang giữ lock. Gửi email/thanh toán cần thiết kế tách khỏi transaction DB phù hợp.

Trong project, stockQuantity là số lượng **còn có thể bán**, nên giảm ngay khi tạo đơn và tăng lại khi hủy. Nó không phải mô hình đầy đủ của kho vật lý, hàng đang giữ và hàng đã xuất; đừng suy luận các cột trạng thái kho chưa được triển khai.

Test race dùng hai worker và CountDownLatch để xuất phát cùng cửa. Không dựa vào sleep đoán timing. Kiểm status cùng dữ liệu cuối để biết nghiệp vụ đúng.

## Chương 16. Vòng đời đơn hàng

| Hiện tại | Được chuyển sang | Tác động kho |
|---|---|---|
| PENDING | PROCESSING, CANCELLED | Hủy thì hoàn |
| PROCESSING | SHIPPED, CANCELLED | Hủy thì hoàn |
| SHIPPED | DELIVERED | Không đổi |
| DELIVERED | Chỉ giữ nguyên | Không đổi |
| CANCELLED | PENDING | Kiểm và trừ lại |
| Bất kỳ | Chính trạng thái đó | Không lặp tác động kho |

CanMoveTo là luật nghiệp vụ. Enum không tồn tại là 400. Enum có thật nhưng chuyển sai quy trình là 409.

Restore không chỉ đổi status: phải kiểm Customer active, Product/category active, đủ kho rồi trừ lại. Nếu một dòng thiếu, rollback mọi phần trừ trước đó và giữ CANCELLED.

Source để STAFF/ADMIN đổi trạng thái. USER không tự xác nhận đã giao. Hủy sau SHIPPED, trả hàng sau DELIVERED, payment/refund cần use case/trạng thái riêng và chưa có trong source.

## Chương 17. Báo cáo và thời gian

Summary COUNT/SUM trong một query. SUM của tập rỗng có thể null, COALESCE đưa về 0. Daily GROUP BY CAST(created_at AS DATE), mỗi dòng là ngày có dữ liệu.

Chỉ tính đơn DELIVERED nhưng lọc theo created_at. Đơn tạo ngày 1, giao ngày 3 được tính vào ngày tạo 1 khi xem báo cáo hiện tại. Đây không phải báo cáo theo ngày giao hoặc dòng tiền thanh toán.

API nhận from/to theo ngày inclusive. Service đổi to thành đầu ngày kế tiếp rồi dùng timestamp < toExclusive. Khoảng nửa mở tránh đoán 23:59:59.999999 và không đếm trùng ranh giới hai ngày.

Quy ước timestamp là UTC. Connection set UTC, thời gian token tính UTC. JSON LocalDateTime không có hậu tố Z; người nối frontend phải hiểu contract UTC. Domain phức tạp hơn có thể dùng Instant/OffsetDateTime.

Report giới hạn tối đa 367 ngày inclusive. Daily không tự thêm ngày zero. Muốn thay đổi các quy tắc này cần sửa contract, SQL và test cùng nhau.

## Chương 18. Lỗi HTTP và log

ProblemDetail có type/title/status/detail/instance. HTTP status phải khớp status trong body, không trả 200 rồi bắt frontend đoán lỗi qua message.

| Status | Tình huống thực tế |
|---|---|
| 400 | JSON/query/enum/validation sai |
| 401 | Thiếu/sai/hết hạn token, login sai |
| 403 | Thiếu permission, sai ownership, tài khoản khóa |
| 404 | ID không tồn tại/đã ẩn, endpoint không có |
| 405 | URL không hỗ trợ method đang gửi |
| 409 | Trùng UNIQUE, thiếu kho, chuyển trạng thái sai |
| 415 | Content-Type không hỗ trợ |
| 500 | Lỗi server chưa dự kiến, cần tra log |

Handler hiện trả lỗi field đầu tiên khi validation body thất bại. Muốn trả tất cả lỗi cần thêm extension fieldErrors và test contract. Không đưa rejectedValue/password hay SQL nội bộ ra response.

RequestIdFilter trả X-Request-Id và đặt vào MDC. Filter luôn remove sau request vì server tái sử dụng thread. Header client gửi chỉ được chấp nhận nếu đúng giới hạn ký tự/độ dài.

Không log Authorization hoặc refresh token. MockMvc có thể dump fixture khi test fail để debug; không dùng token thật trong fixture. Lỗi 500 giữ stack trace ở server và message an toàn ở client.

## Chương 19. Đọc và viết test

Các lớp hiện tại chủ yếu là integration test: dựng context, chạy Flyway, đi qua HTTP/Security/mapper/DB. JUnit là công cụ chạy test, không tự làm một test trở thành unit test.

SalesTestSupport xóa bảng con trước cha để giữ FK, giữ role/permission từ migration, đăng ký admin fixture rồi cấp role bằng SQL test setup. Không có public register-admin endpoint.

H2 chạy nhanh không cần Docker. PostgreSQL Testcontainers kiểm SQL/constraint/lock trên engine thật. Kết quả H2 không đủ để kết luận mọi hành vi PostgreSQL tương đương.

PostgresSalesIT kế thừa OrderIntegrationTest nên chạy lại các scenario Order trên PostgreSQL và thêm ba bài race. Số lượt chạy vì vậy khác số scenario duy nhất; không cộng các lần lặp thành chức năng mới.

Các bài chính: nhiều mặt hàng/snapshot; rollback trừ kho và restore; ownership; idempotence; token rotation/expiry/logout; role/active; contact/guest; filter/paging; report và lỗi HTTP.

Khi thêm chức năng, test hành vi quan sát được. Sau UPDATE, GET mới hoặc query DB độc lập. Chỉ assert object đã đổi field có thể bỏ sót lỗi không gọi SQL UPDATE.

Unit test phù hợp luật thuần Java như canMoveTo. Khi project lớn lên, kết hợp unit test cho luật nhỏ và integration test cho ranh giới có rủi ro.

## Chương 20. Docker và cấu hình triển khai

Compose mặc định bật PostgreSQL; profile full thêm app. App trong container dùng host postgres và port 5432. Localhost bên trong container là chính container đó, không phải Windows.

Host dùng API 8081, PostgreSQL 5433, volume riêng với JPA. Named volume giữ dữ liệu qua restart. Đổi password environment không tự đổi password DB đã tạo trong volume.

Dockerfile có stage Maven/JDK 17 build và stage JRE chạy. Runtime dùng user ít quyền. Test chạy trước khi tin image; image build skip test để không cần Docker lồng nhau cho Testcontainers.

Prod yêu cầu DB_URL, DB_USERNAME, DB_PASSWORD, JWT_SECRET, CORS_ALLOWED_ORIGINS và tắt seed/Swagger. Chưa bao gồm HTTPS termination, secret manager, backup/restore, rate limiting và monitoring production đầy đủ.

Không commit credentials thật. Khi thực tập, nhận cấu hình/quy trình từ nhóm rồi kiểm quyền DB, endpoint được mở và dữ liệu được phép dùng.

## Chương 21. Debug từng nhóm lỗi

| Dấu hiệu | Kiểm tra | Source |
|---|---|---|
| Không kết nối DB | Docker health, host port, URL, credentials, profile | application.yml, Compose |
| Flyway checksum mismatch | Migration đã chạy có bị sửa không; xem lịch sử trước repair | db/migration |
| Invalid bound statement | Namespace/id/method/mapper-locations | Interface/XML |
| Parameter not found | Tên @Param và placeholder | Mapper/XML |
| Property null | Alias/resultMap/getter/setter | Model/XML |
| 400 trước service | JSON/type/enum/validation | Request/Controller |
| 401 | Bearer header, expiry, key, user tồn tại | JwtFilter/JwtService |
| 403 | Active, permission, ownership | Security/OrderService |
| Response đổi nhưng DB không đổi | Có UPDATE không, có rollback sau đó không | Service/XML |
| Tổng tiền sai | Giá client/double/giá catalog mới thay snapshot | OrderService/details |
| Chỉ PostgreSQL test fail | SQL đặc thù, lock, isolation, timeout | PostgresSalesIT |

Đọc cause gốc gần lỗi SQL/tham số. Đặt breakpoint trước/sau mapper, xem input thật và SQL tương ứng. Đừng đổi hàng loạt dependency trước khi hiểu lỗi.

Log SQL có thể giúp học với dữ liệu local; tránh để token/password vào log. Cấu hình debug chi tiết không tự trở thành cấu hình production.

## Chương 22. Tra method và annotation

| Thành phần | Công dụng ở project | Hiểu nhầm cần tránh |
|---|---|---|
| @RequestBody | JSON -> request DTO | Tự kiểm nghiệp vụ |
| @Valid | Validate object/child được đánh dấu | Tự kiểm quyền/kho |
| @RequestParam | Lấy query string | Nhầm field JSON |
| @PathVariable | Lấy ID trên URL | Biết ID là có quyền |
| @Transactional | Proxy bao use case bằng transaction | Tự chống mọi race |
| @PreAuthorize | Kiểm quyền trước method | Quên EnableMethodSecurity |
| @Mapper | Proxy SQL MyBatis | Nhầm MapStruct |
| @Param | Nối tên Java/XML | Sai placeholder |
| setXxx | Đổi RAM | Tự UPDATE như JPA |
| mapper.insert | INSERT và gán generated key nếu cấu hình | Int trả về là ID |
| mapper.update | Số dòng tác động | Luôn thành công dù 0 dòng |
| Optional.filter | Giữ nếu predicate đúng | Query DB thêm |
| orElseThrow | Ném lỗi khi rỗng | Dùng get trước kiểm |
| stream.map | Biến đổi phần tử | Tự song song |
| BigDecimal.add/multiply | Tính decimal | Dùng double trước rồi mới đổi |
| PasswordEncoder.matches | So raw với hash | Encode lại rồi equals |
| JJWT verifyWith | Kiểm chữ ký khi parse | Decode Base64 là đủ |
| SHA-256 | Hash token entropy cao | Dùng đơn thuần cho password |
| ResponseEntity.created | 201 + Location | Mọi API trả 200 |
| CountDownLatch.await | Chờ tín hiệu worker | Sleep tùy ý để giả đồng thời |

Tra đúng method đang dùng rồi thử input nhỏ. Không cần thuộc tất cả API trước khi viết được module.

## Chương 23. Bài tập và hướng giải

### Bài 1. Viết Java không Lombok

Tự viết request tương tự CategoryRequest. Giải thích this.name=name, private, getter/setter và cách Jackson gán dữ liệu. Hướng giải: thử bind JSON trước khi thêm service.

### Bài 2. SKU duy nhất

Định nghĩa hoa/thường, khả năng đổi SKU và có giữ SKU sau soft delete không. Tạo V3, sửa model/request/response/XML/service/test. Hướng giải: UNIQUE ở DB bảo vệ race, kiểm service chỉ bổ sung message.

### Bài 3. Filter inStock

Thêm tùy chọn chỉ lấy stock > 0. Hướng giải: thêm query parameter/@Param và điều kiện vào fragment dùng chung của SELECT/COUNT. Test cả totalElements và content.

### Bài 4. Tìm literal %

Muốn % là ký tự thật thay wildcard. Hướng giải: chọn escape character, escape input thống nhất, LIKE ... ESCAPE và test %, _, escape character trên cả H2/PostgreSQL.

### Bài 5. Snapshot thông tin hóa đơn

Customer đổi tên/email nhưng hóa đơn cũ không đổi. Hướng giải: xác định snapshot, thêm migration/mapping và test đổi profile rồi đọc đơn cũ. Invoice/payment chưa có trong source nên đây là phần mở rộng.

### Bài 6. Quan sát rollback

Trên branch thực hành, cố ý làm use case lỗi sau khi trừ kho. Hướng giải: dùng test rollback có sẵn, dự đoán stock/order/detail trước/sau lỗi. Dọn thay đổi thử nghiệm trước commit chức năng.

### Bài 7. Permission mới

Chỉ ADMIN được xuất dữ liệu khách. Hướng giải: migration tạo/gán permission, @PreAuthorize, giới hạn field xuất, test USER/STAFF 403 và ADMIN 200. ADMIN không tự có permission mới chỉ nhờ tên role.

### Bài 8. Report theo deliveredAt

Đề bài thống kê theo ngày giao thay createdAt. Hướng giải: thêm timestamp, set đúng lúc chuyển DELIVERED, sửa SQL/index/test đơn tạo hôm trước giao hôm sau.

### Bài 9. SourceTree và review

Branch cho một việc nhỏ, đọc diff, stage đúng source/migration/test/docs, chạy test rồi commit mô tả hành vi. Khi conflict, hiểu cả hai phía trước khi chọn; không discard phần chưa hiểu.

## Chương 24. Tự đánh giá trước khi ứng tuyển

Tự làm được module nhỏ từ yêu cầu tới migration/API/test. Giải thích JOIN, auth/permission/ownership, lỗi SQL, rollback và race. Thử sửa yêu cầu khi không có người chỉ từng dòng.

Project có phạm vi backend bán hàng cho Fresher: catalog, customer, account/security, order, report, test và vận hành cơ bản. Chưa có payment, invoice pháp lý, tax/discount, email/upload, refresh cookie, JWT denylist, audit nghiệp vụ đầy đủ, rate limit và monitoring production.

Một công ty có thể dùng DB, auth, IDE và quy trình khác. Java/SQL/transaction/debug giúp thích nghi; ảnh chia sẻ không mô tả toàn bộ hệ thống nội bộ.

## Tài liệu chính thức

- [Java 17 language](https://docs.oracle.com/en/java/javase/17/language/)
- [MyBatis mapper XML](https://mybatis.org/mybatis-3/sqlmap-xml.html)
- [MyBatis dynamic SQL](https://mybatis.org/mybatis-3/dynamic-sql.html)
- [MyBatis-Spring transactions](https://mybatis.org/spring/transactions.html)
- [Spring method security](https://docs.spring.io/spring-security/reference/servlet/authorization/method-security.html)
- [JJWT](https://github.com/jwtk/jjwt)
- [Testcontainers PostgreSQL](https://java.testcontainers.org/modules/databases/postgres/)

Sách diễn giải source và thiết kế của project. Khi tra tài liệu thư viện, chọn version khớp pom.xml vì ví dụ nhánh mới hơn có thể đổi API.
