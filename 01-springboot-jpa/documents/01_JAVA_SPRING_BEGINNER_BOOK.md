# Java & Spring Boot từ số 0

> Giáo trình nhập môn bám sát project **Mini Order Management**
> Đối tượng: người mới học lập trình, chưa quen Java hoặc Spring Boot
> Công nghệ trong project: Java 21, Spring Boot 3.5.16, Maven, PostgreSQL 15, Spring Data JPA/Hibernate, Flyway, Spring Security, JWT, JUnit và Mockito

---

## Cách dùng cuốn sách này

Đừng cố học thuộc mọi annotation. Mỗi chương hãy làm theo vòng lặp:

1. Đọc khái niệm.
2. Tự gõ lại ví dụ ngắn.
3. Mở file thật được nhắc đến trong project.
4. Chạy ứng dụng hoặc test để nhìn kết quả.
5. Làm bài tập cuối chương mà không nhìn đáp án.

Mục tiêu cuối cùng không phải là nhớ hết cú pháp, mà là có thể tự trả lời bốn câu hỏi:

- Dữ liệu đi vào hệ thống từ đâu?
- Lớp nào xử lý dữ liệu?
- Dữ liệu được lưu ở đâu?
- Khi có lỗi hoặc người dùng không đủ quyền thì chuyện gì xảy ra?

### Bản đồ project

Lượt đầu đọc chương 1–16 và thực hành một CRUD. Chương 17–20 dùng để luyện; chương 21 dùng tự vấn đáp; chương 22–26 là phần bổ sung/tra cứu. Nếu vướng cú pháp Java ở chương 3–5, tra ngay chương 22–23 rồi quay lại, không cần học hết phần nâng cao trước khi viết API.

Code trong sách thường lược import/getter/setter để tập trung vào ý đang giải thích. Đoạn có `...` là minh họa cần hoàn thiện; test Java trong `backend/src/test/java` mới là file đầy đủ để chạy trực tiếp. Tên method repository trong ví dụ phải khớp source thật, không thay tùy ý bằng một method gần giống.

```text
01-springboot-jpa/
├── backend/
│   ├── pom.xml                         # Thư viện và cấu hình build Maven
│   ├── docker-compose.yml              # PostgreSQL và profile full có backend
│   ├── src/main/java/com/learning/
│   │   ├── MiniOrderManagementApplication.java
│   │   ├── category/                   # Quản lý danh mục
│   │   ├── product/                    # Quản lý sản phẩm
│   │   ├── customer/                   # Quản lý khách hàng
│   │   ├── order/                      # Quản lý đơn hàng
│   │   ├── auth/, security/, token/    # Đăng nhập, JWT, phân quyền
│   │   ├── user/                       # User, Role, Permission
│   │   ├── exception/                  # Xử lý lỗi tập trung
│   │   ├── config/                     # Security, CORS, auditing, request ID
│   │   └── common/                     # Thành phần dùng chung
│   ├── src/main/resources/
│   │   ├── application.yml             # Cấu hình ứng dụng
│   │   └── db/migration/               # Migration V1 đến V5
│   └── src/test/java/com/learning/      # Unit test và integration test
├── frontend/                            # TypeScript/React tùy chọn
└── documents/                           # Giáo trình đang đọc
```

---

## Mục lục

1. [Bức tranh lớn: một ứng dụng backend hoạt động thế nào?](#1-bức-tranh-lớn-một-ứng-dụng-backend-hoạt-động-thế-nào)
2. [Chuẩn bị và chạy project](#2-chuẩn-bị-và-chạy-project)
3. [Java căn bản](#3-java-căn-bản)
4. [Lập trình hướng đối tượng](#4-lập-trình-hướng-đối-tượng)
5. [Collections, Generic, Optional, Stream và Exception](#5-collections-generic-optional-stream-và-exception)
6. [Web, HTTP, REST và JSON](#6-web-http-rest-và-json)
7. [Spring Boot, IoC và Dependency Injection](#7-spring-boot-ioc-và-dependency-injection)
8. [Kiến trúc nhiều tầng của project](#8-kiến-trúc-nhiều-tầng-của-project)
9. [Xây dựng một CRUD Product](#9-xây-dựng-một-crud-product)
10. [Database, SQL, JPA và quan hệ bảng](#10-database-sql-jpa-và-quan-hệ-bảng)
11. [DTO, Validation, Mapper và định dạng response](#11-dto-validation-mapper-và-định-dạng-response)
12. [Transaction và nghiệp vụ tạo đơn hàng](#12-transaction-và-nghiệp-vụ-tạo-đơn-hàng)
13. [Xử lý lỗi tập trung](#13-xử-lý-lỗi-tập-trung)
14. [Đăng nhập, JWT và phân quyền](#14-đăng-nhập-jwt-và-phân-quyền)
15. [Testing với JUnit, Mockito và MockMvc](#15-testing-với-junit-mockito-và-mockmvc)
16. [Debug và các lỗi người mới thường gặp](#16-debug-và-các-lỗi-người-mới-thường-gặp)
17. [Bài thực hành lớn](#17-bài-thực-hành-lớn)
18. [Lộ trình học 6 tuần](#18-lộ-trình-học-6-tuần)
19. [Từ điển thuật ngữ](#19-từ-điển-thuật-ngữ)
20. [Phiếu tự kiểm tra](#20-phiếu-tự-kiểm-tra)
21. [Bảo vệ thesis và phỏng vấn](#21-bảo-vệ-thesis-và-phỏng-vấn)
22. [Java Core, OOP, SOLID và Maven bổ sung](#22-phần-bổ-sung-java-core-oop-solid-và-maven)
23. [Collections, Generic, Lambda, Stream và Exception nâng cao](#23-collections-generic-lambda-stream-và-exception-nâng-cao)
24. [SQL và thiết kế PostgreSQL đầy đủ](#24-sql-và-thiết-kế-postgresql-đầy-đủ)
25. [Network, HTTP và REST từ dây mạng đến Controller](#25-network-http-và-rest-từ-dây-mạng-đến-controller)
26. [Checklist hoàn tất Spring, JPA và Security](#26-checklist-hoàn-tất-spring-jpa-và-security)

---

## 1. Bức tranh lớn: một ứng dụng backend hoạt động thế nào?

Backend là chương trình xử lý dữ liệu và quy tắc phía máy chủ. **API** là cách chương trình khác gọi chức năng của nó: client gửi **request** (yêu cầu), backend trả **response** (kết quả). Ví dụ “lấy sản phẩm số 5” là một yêu cầu đọc dữ liệu.

Ứng dụng này giống một cửa hàng có nhiều bộ phận:

- **Frontend** là quầy mà khách nhìn thấy.
- **Controller** là nhân viên tiếp nhận yêu cầu.
- **Service** là người xử lý quy tắc kinh doanh.
- **Repository** là nhân viên làm việc với kho dữ liệu.
- **Database** là kho lưu trữ lâu dài.
- **Security** là bảo vệ kiểm tra danh tính và quyền.
- **Exception handler** là bộ phận xử lý sự cố.

Ví dụ người dùng gọi API lấy sản phẩm số 5:

```text
GET /api/v1/products/5
        │
        ▼
Security kiểm tra JWT
        │ hợp lệ
        ▼
ProductController.getById(5)
        │
        ▼
ProductService.getById(5)
        │
        ▼
ProductRepository.findByIdAndActiveTrueAndCategoryActiveTrue(5)
        │
        ▼
PostgreSQL → Entity → DTO → JSON
```

Trong sơ đồ, Entity là object Java ánh xạ dữ liệu bảng; DTO là object dành cho dữ liệu API vào/ra; JSON là định dạng văn bản như `{"id":5,"name":"Bàn phím"}`. Tên repository dài vì query chỉ lấy sản phẩm và danh mục còn hoạt động. Lúc này chỉ cần hiểu đường đi; cách viết từng lớp nằm ở chương 7–11.

Nếu không có sản phẩm số 5, Service ném `AppException`. `GlobalExceptionHandler` bắt lỗi và biến nó thành JSON rõ ràng thay vì trả một trang lỗi khó hiểu.

### Chương trình, tiến trình và server

- **Chương trình** là code nằm trên ổ đĩa.
- **Tiến trình** là chương trình đang chạy trong bộ nhớ.
- **Server** là chương trình chạy và chờ request từ client.
- **Port** giống số phòng. Project này mặc định nghe ở port `8080`.

Khi chạy Spring Boot, một web server nhúng được khởi động. Trình duyệt, Swagger hoặc frontend gửi HTTP request tới server đó.

---

## 2. Chuẩn bị và chạy project

### Công cụ cần có

- JDK 21: bộ công cụ biên dịch và chạy Java.
- IntelliJ IDEA hoặc VS Code: trình soạn thảo code; IntelliJ là một IDE, tức môi trường hỗ trợ viết, chạy và debug.
- Docker Desktop có Docker Compose: chạy PostgreSQL theo cấu hình project. Chưa cần dùng Docker khi luyện HelloJava ở chương 3.
- Git: quản lý lịch sử thay đổi code, có thể học sau bài chạy đầu tiên.

Terminal/PowerShell là cửa sổ để nhập lệnh. Mở PowerShell tại `01-springboot-jpa/`; nhập từng dòng, không nhập ký hiệu hàng rào code. `cd backend` chuyển thư mục làm việc vào `backend/`.

Kiểm tra Java:

```powershell
java -version
cd backend
```

### Chạy database

Từ thư mục `backend/` vừa chuyển vào:

```powershell
docker compose up -d
docker compose ps
```

`docker-compose.yml` tạo PostgreSQL với database `mini_order_db` ở port `5432`.

Mở Docker Desktop và chờ engine sẵn sàng trước khi chạy lệnh. Trong kết quả `docker compose ps`, service `postgres` cần ở trạng thái chạy và health là `healthy`; nếu chưa đạt, xem lỗi ở sách Docker chương 19.

### Chạy backend

```powershell
.\mvnw.cmd spring-boot:run
```

Khi thấy ứng dụng khởi động thành công, mở:

```text
http://localhost:8080/swagger-ui.html
```

Giữ terminal chạy backend mở; lệnh này chạy liên tục để chờ request. Mở terminal thứ hai tại `backend/` khi cần chạy test. Nhấn `Ctrl+C` trong terminal thứ nhất để dừng backend.

Thử API đầu tiên: trong Swagger mở `POST /api/v1/auth/login` → `Try it out`, nhập `email: admin@example.com`, `password: Admin@123` theo mẫu JSON rồi Execute. Thành công trả HTTP 200 và `data.accessToken`. Bấm Authorize, dán riêng access token vào ô Bearer rồi thử `GET /api/v1/categories`; kết quả thành công có `data` là danh sách. `accessToken` là chuỗi dùng chứng minh lần đăng nhập; chương 14 giải thích cách kiểm tra nó.

### Chạy test

```powershell
.\mvnw.cmd test
```

Test hiện dùng database H2 tạm trong bộ nhớ, tách khỏi PostgreSQL học tập; không cần bật Docker để chạy. Kết quả đúng là `BUILD SUCCESS`, số `Failures` và `Errors` bằng 0. Lần đầu Maven có thể cần mạng để tải thư viện.

### Maven là gì?

Maven làm ba việc chính:

1. Tải thư viện được khai báo trong `pom.xml`.
2. Biên dịch code Java.
3. Chạy test và đóng gói ứng dụng.

Một số lệnh quan trọng:

```powershell
.\mvnw.cmd clean       # Xóa sản phẩm build cũ trong target
.\mvnw.cmd compile     # Biên dịch code chính
.\mvnw.cmd test        # Chạy test
.\mvnw.cmd package     # Tạo file jar
```

`mvnw.cmd` là Maven Wrapper. Nhờ nó, project tự chỉ định công cụ Maven phù hợp và người học không bắt buộc cài Maven toàn hệ thống.

---

## 3. Java căn bản

### 3.1 Class `main` và câu lệnh đầu tiên

```java
public class HelloJava {
    public static void main(String[] args) {
        System.out.println("Xin chào Java!");
    }
}
```

- `class` là khuôn để tổ chức dữ liệu và hành vi.
- `main` là điểm bắt đầu của chương trình Java thông thường.
- Mỗi câu lệnh thường kết thúc bằng dấu `;`.
- Java phân biệt chữ hoa và chữ thường: `product` khác `Product`.

Lưu ví dụ thành `HelloJava.java` trong một thư mục luyện tập riêng, giữ đúng tên file và class. Mở PowerShell tại thư mục đó rồi chạy:

```powershell
javac -encoding UTF-8 HelloJava.java
java HelloJava
```

`javac` biên dịch `.java` thành `.class`; `java HelloJava` chạy chương trình và phải in `Xin chào Java!`. Nếu không tìm thấy lệnh, kiểm tra JDK/PATH theo phần chuẩn bị môi trường. Nếu muốn sửa thông báo, sửa file `.java`, biên dịch lại rồi chạy lại.

Trong `public static void main(String[] args)`, `public` cho phép truy cập, `static` cho phép gọi mà chưa tạo object, `void` nghĩa không trả kết quả, `args` nhận tham số dòng lệnh. Chưa cần tự thiết kế tất cả thành phần này; giữ nguyên dòng khai báo khi làm các ví dụ đầu.

Các đoạn lệnh ngắn ở chương 3 đặt trong thân `main`. Nếu có `BigDecimal`, thêm `import java.math.BigDecimal;` ở đầu file; các ví dụ collection ở chương 3–5 có thể dùng `import java.util.*;` để nhập List/Set/Map và các class liên quan. Phương thức có khai báo riêng như `calculateLineTotal(...)` đặt trong class, bên ngoài `main`. Mỗi class public lưu trong file cùng tên; ví dụ ở các chương là các bài luyện riêng, không ghép mọi đoạn vào một file.

Trong Spring Boot, điểm bắt đầu nằm ở `MiniOrderManagementApplication.java`:

```java
@SpringBootApplication
public class MiniOrderManagementApplication {
    public static void main(String[] args) {
        SpringApplication.run(MiniOrderManagementApplication.class, args);
    }
}
```

### 3.2 Biến và kiểu dữ liệu

Biến là tên dùng giữ một giá trị; kiểu dữ liệu quy định giá trị nào được phép lưu và thao tác nào có thể thực hiện.

```java
String productName = "Bàn phím";
int stockQuantity = 10;
long productId = 1L;
double weight = 0.85;
boolean active = true;
char grade = 'A';
```

Java là ngôn ngữ có kiểu tĩnh: một biến đã khai báo `int` không thể nhận chuỗi.

```java
int quantity = 10;
// quantity = "mười"; // Lỗi biên dịch
```

Trong dự án, tiền dùng `BigDecimal`, không dùng `double`:

```java
BigDecimal price = new BigDecimal("199000.50");
BigDecimal quantity = BigDecimal.valueOf(2);
BigDecimal total = price.multiply(quantity);
```

`double` biểu diễn số thực dạng nhị phân nên có thể sai số. Tiền cần kết quả chính xác, vì vậy `BigDecimal` an toàn hơn.

`new BigDecimal("199000.50")` tạo giá trị từ chuỗi thập phân; `multiply` trả kết quả nhân, không sửa biến ban đầu. Ví dụ trên có `total` bằng `398001.00`. Không tạo tiền bằng `new BigDecimal(0.1)` vì đã đưa sai số của double vào trước đó.

### 3.3 Toán tử và điều kiện

```java
int stock = 8;
int requested = 3;

if (stock >= requested) {
    stock = stock - requested;
    System.out.println("Đủ hàng");
} else {
    System.out.println("Không đủ hàng");
}
```

Các toán tử hay dùng:

| Nhóm | Toán tử | Ví dụ |
|---|---|---|
| Số học | `+ - * / %` | `total + itemPrice` |
| So sánh | `== != > >= < <=` | `stock >= quantity` |
| Logic | `&& \|\| !` | `active && stock > 0` |
| Gán | `= += -=` | `total += price` |

So sánh object, đặc biệt là `String`, hãy dùng `equals`:

```java
String status = "PENDING";
if (status.equals("PENDING")) {
    System.out.println("Đơn đang chờ xử lý");
}
```

### 3.4 Vòng lặp

```java
List<String> names = List.of("Chuột", "Bàn phím", "Màn hình");

for (String name : names) {
    System.out.println(name);
}
```

Ví dụ đếm tổng số lượng trong một mảng. Mảng giữ nhiều giá trị cùng kiểu; `for` lấy lần lượt từng giá trị:

```java
int[] quantities = {2, 3, 1};
int totalQuantity = 0;
for (int quantity : quantities) {
    totalQuantity += quantity;
}
System.out.println(totalQuantity); // 6
```

### 3.5 Phương thức

Phương thức (method/hàm) là khối code có tên, có thể nhận tham số và trả kết quả. Trong ví dụ dưới, `price` và `quantity` là đầu vào; `return` trả thành tiền cho nơi gọi. `throw` dừng nhánh xử lý và báo lỗi khi số lượng không hợp lệ.

```java
public static BigDecimal calculateLineTotal(BigDecimal price, int quantity) {
    if (quantity <= 0) {
        throw new IllegalArgumentException("Số lượng phải lớn hơn 0");
    }
    return price.multiply(BigDecimal.valueOf(quantity));
}
```

Đặt dòng sau trong `main` để gọi hàm vừa viết: `System.out.println(calculateLineTotal(new BigDecimal("100"), 2));` → in `200`. Hàm ở bài này có `static` nên gọi trực tiếp từ `main`; phương thức của object sẽ học ở chương 4.

Cấu trúc một phương thức:

```text
phạm_vi  [static nếu cần]  kiểu_trả_về  tên_hàm(tham_số có kiểu) { thân_hàm }
public    static           BigDecimal   calculateLineTotal(BigDecimal price, int quantity) { ... }
```

### Bài tập chương 3

Viết hàm nhận `price`, `quantity`, `discountPercent` và trả về số tiền sau giảm giá. Chặn trường hợp giá âm, số lượng nhỏ hơn 1 hoặc phần trăm giảm không nằm trong khoảng 0–100.

Bài này giả định hai giá trị BigDecimal không null. Ví dụ `price=100000`, `quantity=2`, `discountPercent=10` phải trả giá trị tương đương `180000`. Trước khi làm bài tiền, hãy tự viết được hàm đơn giản `int add(int a, int b)` trả tổng hai số.

<details>
<summary>Gợi ý đáp án</summary>

```java
public static BigDecimal calculateTotal(
        BigDecimal price,
        int quantity,
        BigDecimal discountPercent
) {
    if (price.signum() < 0 || quantity < 1
            || discountPercent.compareTo(BigDecimal.ZERO) < 0
            || discountPercent.compareTo(BigDecimal.valueOf(100)) > 0) {
        throw new IllegalArgumentException("Dữ liệu không hợp lệ");
    }

    BigDecimal beforeDiscount = price.multiply(BigDecimal.valueOf(quantity));
    BigDecimal discountRate = discountPercent
            .divide(BigDecimal.valueOf(100));
    return beforeDiscount.multiply(BigDecimal.ONE.subtract(discountRate));
}
```

</details>

---

## 4. Lập trình hướng đối tượng

Lập trình hướng đối tượng (OOP) tổ chức chương trình quanh các object có trạng thái và hành vi.

### 4.1 Class và object

```java
public class Product {
    private Long id;
    private String name;
    private BigDecimal price;
    private int stockQuantity;

    public Product(String name, BigDecimal price, int stockQuantity) {
        this.name = name;
        this.price = price;
        this.stockQuantity = stockQuantity;
    }

    public void decreaseStock(int quantity) {
        if (quantity <= 0 || quantity > stockQuantity) {
            throw new IllegalArgumentException("Số lượng không hợp lệ");
        }
        stockQuantity -= quantity;
    }

    public int getStockQuantity() {
        return stockQuantity;
    }
}
```

Tạo object:

```java
Product keyboard = new Product(
        "Bàn phím cơ",
        new BigDecimal("990000"),
        20
);
keyboard.decreaseStock(2);
```

Class là khuôn, còn `keyboard` giữ tham chiếu tới một object được tạo bằng `new`. Constructor có cùng tên class, không có kiểu trả về và chạy lúc tạo object; `this.name` là field của object, còn `name` là tham số đầu vào. Gọi `keyboard.getStockQuantity()` sau ví dụ trên trả `18`. Đây là Product luyện OOP, rút gọn so với entity Product thật ở chương 9.

### 4.2 Đóng gói

Thuộc tính để `private` nhằm không cho code bên ngoài sửa tùy tiện. Object cung cấp phương thức hợp lệ để thay đổi trạng thái.

Không tốt:

```java
product.stockQuantity = -999;
```

Tốt hơn:

```java
product.decreaseStock(2);
```

### 4.3 Kế thừa

Project có `BaseAuditEntity` chứa các trường dùng chung như `createdAt`, `updatedAt`. Các entity khác kế thừa nó:

```java
public class Product extends BaseAuditEntity {
    private Long id;
    private String name;
}
```

Kế thừa phù hợp khi quan hệ thật sự là “A là một B”. Đừng dùng chỉ để tái sử dụng vài dòng code.

### 4.4 Interface và đa hình

```java
public interface PaymentService {
    void pay(BigDecimal amount);
}

public class CashPaymentService implements PaymentService {
    @Override
    public void pay(BigDecimal amount) {
        System.out.println("Thanh toán tiền mặt: " + amount);
    }
}
```

Code gọi chỉ cần biết `PaymentService`, không cần phụ thuộc chặt vào cách thanh toán cụ thể. Đây là nền tảng để Spring Dependency Injection hoạt động hiệu quả.

Lưu hai kiểu public thành hai file `PaymentService.java` và `CashPaymentService.java`. Ví dụ gọi: `PaymentService payment = new CashPaymentService();` rồi `payment.pay(BigDecimal.TEN);`. Interface mô tả thao tác cần có, `implements` cung cấp cách làm cụ thể, `@Override` đánh dấu phương thức đang thực hiện khai báo đó. PaymentService là ví dụ Java riêng; project hiện chưa có chức năng thanh toán.

### 4.5 Enum

Trạng thái đơn hàng là một tập giá trị cố định, vì vậy project dùng enum:

```java
public enum OrderStatus {
    PENDING,
    PROCESSING,
    SHIPPED,
    DELIVERED,
    CANCELLED
}
```

Enum an toàn hơn chuỗi tự do vì compiler phát hiện lỗi chính tả.

### 4.6 Record

Java 21 hỗ trợ `record`, phù hợp với dữ liệu bất biến đơn giản:

```java
public record PriceSummary(
        BigDecimal subtotal,
        BigDecimal discount,
        BigDecimal total
) {}
```

Project hiện chọn class DTO với Lombok theo phong cách code đang có. Record cũng có thể dùng với JSON/validation/mapper nếu cấu hình tương thích; không phải dùng Spring là bắt buộc dùng Lombok.

### 4.7 Những phần Java 21 cần biết để bảo vệ project

Project khai báo Java 21 trong `pom.xml`. Điều đó không có nghĩa mọi tính năng Java 21 đều phải xuất hiện, nhưng bạn cần giải thích được vì sao chọn một bản LTS và những nền tảng Java đang được dùng.

#### Access modifier, `static` và `final`

```java
public class PriceCalculator {
    private static final BigDecimal ONE_HUNDRED = BigDecimal.valueOf(100);

    public BigDecimal calculate(BigDecimal price, int quantity) {
        return price.multiply(BigDecimal.valueOf(quantity));
    }
}
```

- `public`: nơi khác có thể gọi.
- `private`: chỉ class hiện tại dùng.
- `protected`: class con và cùng package có thể dùng.
- Không ghi modifier: package-private.
- `static`: thuộc class thay vì từng object.
- `final` với biến: không gán lại reference; không đồng nghĩa object bên trong bất biến.

Project ưu tiên dependency dạng `private final` để constructor injection rõ ràng và tránh dependency bị thay đổi sau khi object được tạo.

#### `equals` và `hashCode`

`equals` quyết định hai object có bằng nhau về mặt logic; `hashCode` được collection như `HashSet` và `HashMap` sử dụng. Nếu override `equals`, phải override `hashCode` nhất quán. Với JPA Entity, cần đặc biệt thận trọng vì ID có thể chưa được cấp trước khi persist và quan hệ lazy không nên bị vô tình truy cập trong `equals`/`toString`.

#### Bất biến và defensive thinking

Object bất biến dễ suy luận và an toàn hơn khi có nhiều luồng. DTO request của project chọn dùng setter để Jackson bind JSON; setter không phải yêu cầu bắt buộc vì Jackson cũng có thể bind qua constructor/record. Các giá trị nghiệp vụ vẫn phải được kiểm tra trước khi thay đổi Entity. Record chỉ bất biến ở reference các component; nếu giữ một List mutable thì nội dung List vẫn đổi được.

#### Date/time API

Project dùng `LocalDateTime` cho thời điểm tạo/cập nhật và hạn refresh token:

```java
LocalDateTime expiry = LocalDateTime.now().plusDays(7);
boolean expired = !expiry.isAfter(LocalDateTime.now());
```

`LocalDateTime` không mang timezone. Hệ thống phân tán thường cân nhắc `Instant` cho mốc thời gian tuyệt đối và chỉ đổi timezone ở biên hiển thị.

#### Concurrency căn bản

Mỗi HTTP request thường được xử lý trên một thread. Bean `@Service` mặc định thường là singleton, vì vậy không lưu dữ liệu thay đổi theo từng request vào field của Service.

```java
@Service
public class BadCartService {
    private Long currentUserId; // Sai: nhiều request có thể ghi đè nhau
}
```

Biến local bên trong method thuộc từng lần gọi, an toàn hơn. Tuy nhiên nhiều thread vẫn có thể cùng sửa một dòng database; đó là lý do project dùng transaction và pessimistic lock cho tồn kho, đơn hàng và refresh token.

#### Một số cú pháp Java hiện đại nên nhận biết

```java
String json = """
        {"status": "PENDING"}
        """; // text block

String message = switch (status) {
    case PENDING -> "Đang chờ";
    case CANCELLED -> "Đã hủy";
    default -> "Đang xử lý";
};
```

Java 21 là LTS, phù hợp cho project cần vòng đời hỗ trợ dài. Không nên nói “dùng Java 21 nên ứng dụng tự động nhanh hơn”; hiệu năng phụ thuộc code, JVM, database và cách đo thực tế.

---

## 5. Collections, Generic, Optional, Stream và Exception

### 5.1 List, Set và Map

```java
List<String> productNames = new ArrayList<>();
productNames.add("Chuột");
productNames.add("Bàn phím");

Set<String> roles = new HashSet<>();
roles.add("ADMIN");
roles.add("ADMIN"); // Set vẫn chỉ giữ một giá trị ADMIN

Map<Long, String> namesById = new HashMap<>();
namesById.put(1L, "Chuột");
String name = namesById.get(1L);
```

- `List`: có thứ tự, cho phép trùng.
- `Set`: không chứa phần tử trùng.
- `Map`: lưu cặp khóa–giá trị.

### 5.2 Generic

Generic giúp một kiểu hoạt động với nhiều loại dữ liệu mà vẫn an toàn kiểu:

```java
ApiResponse<ProductResponse> oneProduct;
ApiResponse<List<ProductResponse>> manyProducts;
```

`T` trong `ApiResponse<T>` là chỗ trống cho kiểu dữ liệu thực tế.

```java
public class ApiResponse<T> {
    private int status;
    private String message;
    private T data;
}
```

### 5.3 Optional

`findById` của JPA trả về `Optional<Product>` vì có thể tìm thấy hoặc không.

```java
Product product = productRepository.findById(id)
        .orElseThrow(() -> new AppException(ErrorCode.PRODUCT_NOT_FOUND));
```

Không nên gọi `optional.get()` khi chưa kiểm tra, vì nó có thể ném `NoSuchElementException` khó hiểu.

### 5.4 Stream

Stream giúp mô tả quá trình biến đổi collection:

```java
List<String> activeNames = products.stream()
        .filter(Product::isActive)
        .map(Product::getName)
        .sorted()
        .toList();
```

Đọc từ trái sang phải: lấy dòng sản phẩm → giữ sản phẩm active → lấy tên → sắp xếp → gom thành list.

### 5.5 Exception

Exception biểu diễn tình huống bất thường:

```java
if (product.getStockQuantity() < quantity) {
    throw new AppException(ErrorCode.OUT_OF_STOCK);
}
```

- Checked exception buộc code xử lý hoặc khai báo, ví dụ một số lỗi I/O.
- Runtime exception không bắt buộc khai báo, thường dùng cho lỗi nghiệp vụ trong Spring.
- Không dùng exception thay cho `if` trong luồng bình thường.
- Không nuốt lỗi bằng `catch (Exception e) {}` rỗng.

---

## 6. Web, HTTP, REST và JSON

### 6.1 Client và server

Frontend là client. Spring Boot là server. Client gửi request và server trả response.

Một request có:

- Method: muốn làm gì.
- URL: muốn làm với tài nguyên nào.
- Header: metadata, loại nội dung, token.
- Body: dữ liệu gửi lên.

### 6.2 HTTP method

| Method | Ý nghĩa phổ biến | Ví dụ |
|---|---|---|
| GET | Đọc dữ liệu | `GET /api/v1/products/1` |
| POST | Tạo mới | `POST /api/v1/products` |
| PUT | Cập nhật toàn bộ | `PUT /api/v1/products/1` |
| PATCH | Cập nhật một phần | `PATCH /api/v1/orders/1/status` |
| DELETE | Xóa/vô hiệu hóa | `DELETE /api/v1/products/1` |

### 6.3 Status code

| Code | Ý nghĩa |
|---|---|
| 200 | Thành công |
| 201 | Tạo thành công |
| 400 | Dữ liệu client gửi không hợp lệ |
| 401 | Chưa xác thực hoặc token sai |
| 403 | Đã xác thực nhưng không đủ quyền |
| 404 | Không tìm thấy tài nguyên |
| 409 | Xung đột dữ liệu |
| 500 | Lỗi không mong muốn phía server |

### 6.4 Path variable, query parameter và body

```text
GET /api/v1/products/10
                    └─ 10 là path variable: ID sản phẩm cần lấy

GET /api/v1/products?page=1&size=5
                    └─ page, size là query parameter: trang và số phần tử
```

Body JSON khi tạo sản phẩm:

```json
{
  "name": "Bàn phím cơ",
  "description": "Switch brown",
  "price": 990000,
  "stockQuantity": 20,
  "categoryId": 1
}
```

### 6.5 REST

REST tổ chức API quanh tài nguyên. URL nên là danh từ:

```text
Tốt:       POST /api/v1/products
Khó mở rộng: POST /api/v1/createProduct
```

REST không phải luật tuyệt đối, nhưng giúp API nhất quán và dễ đoán.

### 6.6 Safe, idempotent và PUT/PATCH

- **Safe**: không chủ ý thay đổi trạng thái server. GET nên safe.
- **Idempotent**: gọi lặp cùng request có hiệu ứng cuối giống gọi một lần. PUT và DELETE được thiết kế theo hướng idempotent; POST tạo mới thường không.

PUT thường gửi biểu diễn cập nhật đầy đủ; PATCH cập nhật một phần. Project dùng PATCH cho chuyển trạng thái đơn:

```text
PATCH /api/v1/orders/{id}/status?status=SHIPPED
```

Đổi trạng thái vẫn phải kiểm tra state transition. Không phải cứ request có enum hợp lệ là nghiệp vụ hợp lệ.

### 6.7 API version, header và content negotiation

Prefix `/api/v1` giúp contract có ranh giới phiên bản. Không tạo `/v2` chỉ vì sửa bug; dùng version mới khi có thay đổi contract không tương thích đáng kể.

Header quan trọng:

```text
Content-Type: application/json
Accept: application/json
Authorization: Bearer <access-token>
X-Request-Id: <id-truy-vết>
```

### 6.8 Pagination contract

Project không chỉ trả `List<T>`, mà bọc metadata:

```json
{
  "content": [],
  "page": 1,
  "size": 10,
  "totalElements": 0,
  "totalPages": 0,
  "last": true
}
```

Sort field phải được allowlist. Pagination ổn định cần thứ tự xác định; nếu nhiều dòng có cùng giá trị sort, thường thêm ID làm tiêu chí phụ.

Ví dụ JSON trên là trang không có dữ liệu: `content` rỗng, tổng 0 phần tử. Nếu có 42 sản phẩm và `size=10` thì cần 5 trang; page đầu có tối đa 10 sản phẩm trong `content`. Allowlist là danh sách field server cho phép sắp xếp; nó không có nghĩa client được tự chọn mọi field của entity.

### 6.9 OpenAPI/Swagger là tài liệu sống

Springdoc sinh OpenAPI từ controller và DTO. Swagger UI giúp thử request nhưng không thay thế test tự động. Khi API đổi, cần kiểm tra đồng thời:

- Request/response DTO.
- Status code.
- Validation và error code.
- Permission/ownership.
- OpenAPI contract.
- Frontend client.

---

## 7. Spring Boot, IoC và Dependency Injection

### 7.1 Spring và Spring Boot khác nhau thế nào?

- **Spring Framework** cung cấp IoC, DI, Web MVC, transaction, security và nhiều module.
- **Spring Boot** cấu hình sẵn nhiều thứ, nhúng web server và cho phép chạy ứng dụng nhanh hơn.

### 7.2 Bean là gì?

Bean là object do Spring tạo và quản lý. Các annotation thường tạo bean:

```java
@RestController
@Service
@Repository
@Component
@Configuration
```

### 7.3 IoC và Dependency Injection

Nếu tự tạo dependency:

```java
ProductRepository repository = new ProductRepository(); // Không làm được với interface JPA
ProductService service = new ProductService(repository);
```

Với Spring, class chỉ khai báo thứ nó cần:

```java
@Service
@RequiredArgsConstructor
public class ProductService {
    private final ProductRepository productRepository;
    private final ProductMapper productMapper;
}
```

Spring tìm bean phù hợp và truyền qua constructor. `@RequiredArgsConstructor` của Lombok sinh constructor cho các field `final`.

Ưu điểm:

- Giảm liên kết cứng giữa các class.
- Dễ thay dependency bằng mock khi test.
- Vòng đời object được quản lý thống nhất.

### 7.4 Component scan

`@SpringBootApplication` nằm trong package `com.learning`, vì vậy Spring quét package đó và tất cả package con. Nếu đặt controller ra ngoài cây package này, Spring có thể không tìm thấy.

### 7.5 Annotation không phải phép thuật

Annotation là metadata. Framework đọc metadata để quyết định hành vi. Ví dụ:

```java
@GetMapping("/{id}")
public ProductResponse getById(@PathVariable Long id) { ... }
```

Spring đọc `@GetMapping` để nối HTTP GET với method, và đọc `@PathVariable` để lấy id trong URL đưa vào tham số.

### 7.6 Starter và auto-configuration

`spring-boot-starter-web` không chỉ là một thư viện đơn lẻ. Nó kéo theo nhóm dependency phù hợp cho Spring MVC, JSON và web server. Spring Boot quan sát classpath, bean và property để tự cấu hình những mặc định hợp lý.

Ví dụ, khi có starter JPA và JDBC driver, Spring Boot có thể tự cấu hình `DataSource`, Hibernate, `EntityManagerFactory` và transaction manager. Auto-configuration có điều kiện; bean do bạn tự định nghĩa có thể thay đổi hoặc làm một cấu hình mặc định không còn áp dụng.

Khi debug startup, đừng chỉ nói “Spring tự làm”. Hãy hỏi:

1. Starter nào đưa class vào classpath?
2. Property nào đang có hiệu lực?
3. Bean nào được tạo hoặc thiếu?
4. Auto-configuration condition nào khớp?

### 7.7 Cấu hình, environment variable và profile

Project dùng placeholder để một image có thể chạy ở nhiều môi trường:

```yaml
spring:
  datasource:
    url: ${DB_URL:jdbc:postgresql://localhost:5432/mini_order_db}
    username: ${DB_USERNAME:admin}
    password: ${DB_PASSWORD:admin_password}
```

Nếu có `DB_URL`, Spring dùng biến môi trường; nếu không có, dùng giá trị local sau dấu `:`. Default trong repository chỉ dành cho học/local, không phải secret production.

Test bật profile `test` và dùng `application-test.yml` để thay PostgreSQL bằng H2:

```java
@ActiveProfiles("test")
class IntegrationTest { }
```

Profile giúp thay cấu hình, nhưng không nên tạo quá nhiều nhánh code khác nhau giữa môi trường.

### 7.8 Bean scope, lifecycle và thread safety

Bean Spring mặc định là singleton trong một ApplicationContext. Singleton không có nghĩa tự động thread-safe. Service nên giữ dependency bất biến và dùng biến local cho dữ liệu từng request.

Một vòng đời đơn giản:

```text
Quét component/configuration
  → tạo BeanDefinition
  → khởi tạo bean và inject dependency
  → post-process/proxy
  → ứng dụng sẵn sàng
  → gọi callback hủy khi đóng context
```

### 7.9 Proxy và lý do `@Transactional` có giới hạn

Spring thường bọc Service bằng proxy. Request đi qua proxy thì transaction được mở trước method và commit/rollback sau method.

```text
Controller → Transaction Proxy → OrderService.create → Repository
```

Nếu một method trong object gọi method `@Transactional` khác của chính object đó bằng `this.someMethod()`, lời gọi có thể không đi qua proxy. Vì vậy thuộc tính transaction mới như propagation có thể không hoạt động như tưởng tượng.

### 7.10 Filter, Request ID, CORS và Actuator

- `JwtAuthenticationFilter`: đọc JWT và xây Authentication.
- `RequestIdFilter`: chấp nhận ID client chỉ khi khớp tập ký tự an toàn, nếu không tự sinh UUID; filter chạy trước Security để cả lỗi 401/403 cũng có request ID.
- CORS: quyết định origin frontend nào được trình duyệt cho phép gọi API.
- Actuator: cung cấp health/info phục vụ vận hành.

Project mở health endpoint:

```text
GET /actuator/health
```

CORS là cơ chế của trình duyệt, không phải authentication. Postman không bị CORS bảo vệ. CORS đúng không thay thế JWT hay permission. Project cho phép frontend gửi `X-Request-Id` và expose header này để JavaScript đọc được từ response.

### 7.11 Vì sao project đặt `open-in-view: false`?

Open Session in View cho phép persistence context sống tới cuối HTTP request, khiến Controller/JSON serializer có thể vô tình phát sinh query lazy. Project tắt nó để ranh giới truy cập dữ liệu rõ hơn: Service/repository phải tải đủ dữ liệu cần trả, thường bằng transaction, `@EntityGraph`, fetch join hoặc DTO query.

---

## 8. Kiến trúc nhiều tầng của project

### Mỗi tầng chịu một trách nhiệm

| Tầng | Trách nhiệm | Không nên làm |
|---|---|---|
| Controller | Nhận HTTP, validate đầu vào, trả HTTP | Viết nghiệp vụ phức tạp |
| Service | Xử lý nghiệp vụ, transaction | Phụ thuộc chi tiết HTTP |
| Repository | Truy cập database | Quyết định luật kinh doanh |
| Entity | Ánh xạ bảng và quan hệ | Trả thẳng dữ liệu nhạy cảm ra API |
| DTO | Hợp đồng dữ liệu vào/ra | Tự truy cập database |
| Mapper | Chuyển Entity ↔ DTO | Chứa nghiệp vụ chính |

### Luồng tạo sản phẩm

```text
JSON
  ↓ Jackson
ProductRequest
  ↓ @Valid
ProductController
  ↓
ProductService
  ├─ CategoryRepository: categoryId có tồn tại?
  ├─ ProductMapper: Request → Entity
  └─ ProductRepository.save
  ↓
ProductMapper: Entity → ProductResponse
  ↓
ApiResponse<ProductResponse>
  ↓ Jackson
JSON
```

### Vì sao không gộp hết vào Controller?

Controller lớn sẽ khó test, khó tái sử dụng và trộn HTTP với nghiệp vụ. Khi tách tầng, ta có thể test `ProductService` mà không cần bật server.

---

## 9. Xây dựng một CRUD Product

CRUD là Create, Read, Update, Delete.

### 9.1 Entity

File thật: `src/main/java/com/learning/product/Product.java`

```java
@Entity
@Table(name = "products")
public class Product extends BaseAuditEntity {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false, length = 200)
    private String name;

    @Column(nullable = false, precision = 15, scale = 2)
    private BigDecimal price;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "category_id", nullable = false)
    private Category category;
}
```

### 9.2 Repository

```java
public interface ProductRepository extends JpaRepository<Product, Long> {
    @EntityGraph(attributePaths = "category")
    Page<Product> findAllByActiveTrueAndCategoryActiveTrue(Pageable pageable);

    @EntityGraph(attributePaths = "category")
    Optional<Product> findByIdAndActiveTrueAndCategoryActiveTrue(Long id);
}
```

Chỉ cần kế thừa đã có `save`, `findById`, `findAll`, `deleteById`, phân trang và sắp xếp. Hai derived query trên thêm luật chỉ đọc sản phẩm/danh mục đang hoạt động. `@EntityGraph` chủ động tải Category để mapper không phát sinh N+1 hoặc truy cập lazy ngoài transaction. Spring Data tạo implementation lúc chạy.

### 9.3 Service

```java
@Service
@RequiredArgsConstructor
public class ProductService {
    private final ProductRepository productRepository;
    private final ProductMapper productMapper;

    @Transactional(readOnly = true)
    public ProductResponse getById(Long id) {
        Product product = productRepository
                .findByIdAndActiveTrueAndCategoryActiveTrue(id)
                .orElseThrow(() ->
                        new AppException(ErrorCode.PRODUCT_NOT_FOUND));
        return productMapper.toResponse(product);
    }
}
```

### 9.4 Controller

```java
@RestController
@RequestMapping("/api/v1/products")
@RequiredArgsConstructor
public class ProductController {
    private final ProductService productService;

    @PreAuthorize("hasAuthority('PRODUCT_READ')")
    @GetMapping("/{id}")
    public ResponseEntity<ApiResponse<ProductResponse>> getById(
            @PathVariable Long id
    ) {
        ProductResponse data = productService.getById(id);
        ApiResponse<ProductResponse> body = ApiResponse
                .<ProductResponse>builder()
                .status(HttpStatus.OK.value())
                .message("Lấy sản phẩm thành công")
                .data(data)
                .build();
        return ResponseEntity.ok(body);
    }
}
```

### 9.5 Phân trang

Không tải hàng triệu dòng bằng `findAll()` không giới hạn. Project dịch trang người dùng từ 1-based sang trang Spring 0-based:

```java
Sort sort = Sort.by("id").descending();
Pageable pageable = PageRequest.of(page - 1, size, sort);
Page<Product> result = productRepository
        .findAllByActiveTrueAndCategoryActiveTrue(pageable);
```

Project giới hạn `page`, `size` và danh sách `sortField` hợp lệ trước khi tạo `PageRequest`. Không truyền thẳng tên cột tùy ý từ client xuống `Sort.by`.

### 9.6 Xóa mềm

Project dùng `active = false` thay vì xóa vật lý sản phẩm. Hóa đơn cũ vẫn cần tham chiếu tới sản phẩm đã ngừng bán.

```java
@Transactional
public void delete(Long id) {
    Product product = productRepository.findByIdForUpdate(id)
            .orElseThrow(() -> new AppException(ErrorCode.PRODUCT_NOT_FOUND));
    product.setActive(false);
}
```

Trong transaction, entity đã được quản lý có thể được cập nhật bằng dirty checking khi commit. Project vẫn gọi `save` để người mới nhìn rõ ý định lưu.

`findByIdForUpdate` lấy khóa trước khi đọc Product, giống luồng đặt/hủy đơn. Nếu soft delete đọc entity cũ rồi save, Hibernate có thể ghi lại cả tồn kho cũ và làm mất lần trừ kho của request khác. Luồng update cũng dùng khóa này; `stockQuantity` trong PUT vẫn là số tồn kho tuyệt đối do quản trị viên nhập, chưa có `@Version` để phát hiện form đã cũ từ phía client.

---

## 10. Database, SQL, JPA và quan hệ bảng

### 10.1 Database quan hệ

Database lưu dữ liệu trong bảng. Mỗi bảng có hàng và cột.

```sql
SELECT id, name, price
FROM products
WHERE active = TRUE
ORDER BY id DESC;
```

Các khái niệm:

- Primary key: định danh duy nhất một hàng.
- Foreign key: nối một hàng tới bảng khác.
- Unique: không cho dữ liệu trùng.
- Not null: bắt buộc có giá trị.
- Index: tăng tốc tìm kiếm, đổi lại tốn bộ nhớ và chi phí ghi.

### 10.2 ORM và JPA

ORM ánh xạ object Java với bảng database. JPA là chuẩn API; Hibernate là implementation được Spring Boot dùng phổ biến.

```text
Product object     ↔     products row
product.name       ↔     products.name
product.category   ↔     products.category_id
```

JPA giúp giảm SQL lặp lại, nhưng lập trình viên vẫn phải hiểu SQL để biết truy vấn có hiệu quả hay không.

### 10.3 Quan hệ Many-to-One

Nhiều sản phẩm thuộc một danh mục:

```java
@ManyToOne(fetch = FetchType.LAZY)
@JoinColumn(name = "category_id")
private Category category;
```

`LAZY` nghĩa là chưa tải Category cho đến khi cần. Nó giúp tránh tải thừa nhưng có thể gây `LazyInitializationException` nếu truy cập quan hệ sau khi persistence context đã đóng.

### 10.4 Quan hệ One-to-Many

Một đơn hàng có nhiều chi tiết:

```java
@OneToMany(
    mappedBy = "order",
    cascade = CascadeType.ALL,
    orphanRemoval = true
)
private List<OrderDetail> orderDetails = new ArrayList<>();
```

- `mappedBy`: phía `OrderDetail` sở hữu khóa ngoại.
- `cascade = ALL`: lưu Order có thể lưu luôn detail.
- `orphanRemoval`: detail bị bỏ khỏi collection có thể bị xóa.

Phải thiết lập cả hai phía của quan hệ hai chiều:

```java
public void addOrderDetail(OrderDetail detail) {
    orderDetails.add(detail);
    detail.setOrder(this);
}
```

### 10.5 N+1 query

N+1 xảy ra khi tải 1 danh sách bằng một query, sau đó mỗi phần tử lại phát sinh thêm một query lấy quan hệ.

```text
1 query lấy 100 products
+ 100 query lấy category
= 101 query
```

Giải pháp tùy tình huống: `join fetch`, entity graph, projection hoặc truy vấn DTO. Không đổi mọi quan hệ sang `EAGER`, vì điều đó thường chỉ che vấn đề và tải thừa.

### 10.6 Persistence context, entity lifecycle và dirty checking

JPA Entity thường đi qua bốn trạng thái:

```text
Transient → Managed → Detached
                └──→ Removed
```

- **Transient**: object mới tạo, chưa thuộc persistence context.
- **Managed**: EntityManager đang theo dõi; thay đổi có thể được dirty checking lúc flush/commit.
- **Detached**: từng được quản lý nhưng persistence context đã đóng hoặc entity bị detach.
- **Removed**: được đánh dấu xóa.

```java
@Transactional
public void deactivate(Long id) {
    Product product = productRepository.findByIdForUpdate(id)
            .orElseThrow(() -> new AppException(ErrorCode.PRODUCT_NOT_FOUND));
    product.setActive(false);
    // product đang managed; Hibernate phát hiện thay đổi khi transaction commit.
}
```

`save` vẫn hữu ích và rõ ý định, nhất là với entity mới. Nhưng hiểu dirty checking giúp bạn không nghĩ mỗi setter tự chạy SQL ngay lập tức. Hibernate thường flush trước commit hoặc trước một số query cần đồng bộ.

### 10.7 Derived query, JPQL, `@Modifying` và `@EntityGraph`

Spring Data phân tích tên method để sinh query:

```java
Optional<Category> findByIdAndActiveTrue(Long id);
Page<Order> findByCustomerId(Long customerId, Pageable pageable);
```

Khi tên method không đủ biểu đạt, project dùng JPQL:

```java
@Query("""
    SELECT p FROM Product p
    WHERE p.active = true
      AND p.category.active = true
      AND LOWER(p.name) LIKE LOWER(CONCAT('%', :keyword, '%'))
    """)
Page<Product> searchActiveByName(
        @Param("keyword") String keyword,
        Pageable pageable
);
```

JPQL truy vấn theo Entity và field Java, không phải trực tiếp tên bảng/cột SQL.

Bulk update cần `@Modifying` và transaction:

```java
@Modifying
@Query("UPDATE RefreshToken r SET r.revoked = true WHERE r.user = :user")
void revokeAllUserTokens(@Param("user") User user);
```

Bulk JPQL không cập nhật từng object đang nằm trong persistence context. Sau bulk update phức tạp, cần hiểu việc clear/refresh để tránh đọc trạng thái cũ.

`@EntityGraph` khai báo relation cần tải cho một query cụ thể:

```java
@EntityGraph(attributePaths = {"customer", "orderDetails", "orderDetails.product"})
Optional<Order> findWithDetailsById(Long id);
```

Nó giải quyết nhu cầu fetch có chủ đích tốt hơn việc đổi mọi association sang `EAGER`.

### 10.8 PostgreSQL: constraint, JOIN và index

Project không chỉ dựa vào validation Java. Database là lớp bảo vệ cuối:

```sql
ALTER TABLE customers
ADD CONSTRAINT uk_customers_user UNIQUE (user_id);

ALTER TABLE order_details
ADD CONSTRAINT uk_order_details_order_product
UNIQUE (order_id, product_id);
```

Nếu hai request cùng vượt qua bước kiểm tra ở Service, unique constraint vẫn ngăn dữ liệu trùng. Service nên bắt/chuẩn hóa lỗi constraint phù hợp thay vì trả stack trace SQL cho client.

Một JOIN cơ bản để xem chi tiết đơn:

```sql
SELECT o.id,
       c.full_name,
       p.name AS product_name,
       od.quantity,
       od.unit_price,
       od.quantity * od.unit_price AS line_total
FROM orders o
JOIN customers c ON c.id = o.customer_id
JOIN order_details od ON od.order_id = o.id
JOIN products p ON p.id = od.product_id
WHERE o.id = :order_id;
```

Index giúp tăng tốc điều kiện tìm kiếm/join nhưng làm ghi tốn thêm chi phí. Chọn index theo query thực tế, không theo cảm giác:

```sql
CREATE INDEX idx_orders_customer_created_at
ON orders (customer_id, created_at DESC);
```

Thứ tự cột trong composite index quan trọng. Dùng PostgreSQL để đo:

```sql
EXPLAIN (ANALYZE, BUFFERS)
SELECT *
FROM orders
WHERE customer_id = 10
ORDER BY created_at DESC
LIMIT 20;
```

`EXPLAIN ANALYZE` thực thi query; thận trọng với câu ghi dữ liệu hoặc query nặng trên production.

Các kiểu đang dùng:

- `BIGSERIAL`: ID tăng tự động dựa trên sequence.
- `DECIMAL(15,2)`: tiền có độ chính xác cố định.
- `TIMESTAMP`: thời gian không kèm timezone trong schema hiện tại.
- `BOOLEAN`, `VARCHAR`, `TEXT`, `INTEGER`.

### 10.9 Transaction isolation, row lock và deadlock

`@Transactional` đảm bảo commit/rollback nhưng không tự ngăn hai transaction cùng đọc một tồn kho. Project dùng pessimistic lock:

```java
@Lock(LockModeType.PESSIMISTIC_WRITE)
@Query("SELECT p FROM Product p WHERE p.id IN :ids ORDER BY p.id")
List<Product> findAllByIdForUpdate(@Param("ids") Collection<Long> ids);
```

PostgreSQL giữ row lock đến khi transaction kết thúc. `ORDER BY p.id` giúp các transaction khóa nhiều sản phẩm theo thứ tự nhất quán, giảm nguy cơ deadlock. Nó không loại bỏ mọi deadlock; production vẫn cần transaction ngắn, log tốt và retry có giới hạn cho lỗi phù hợp.

Isolation level quyết định transaction nhìn thấy thay đổi của transaction khác như thế nào. Mặc định thường là `READ COMMITTED` với PostgreSQL. Mức cao hơn không phải lúc nào cũng tốt hơn vì có thể giảm concurrency hoặc phát sinh retry.

Ba hướng chống overselling thường gặp:

- Pessimistic lock: khóa trước khi đọc/sửa; project đang dùng.
- Optimistic lock với `@Version`: phát hiện xung đột khi update.
- Atomic update: `UPDATE ... SET stock = stock - ? WHERE stock >= ?` và kiểm tra số dòng.

### 10.10 Flyway

Flyway quản lý lịch sử thay đổi database bằng file có phiên bản:

```text
V1__init_schema.sql
V2__insert_data.sql
V3__add_permissions_and_business_constraints.sql
V4__support_self_service_registration.sql
V5__strengthen_data_integrity.sql
```

Quy tắc:

- Không sửa migration đã chạy ở môi trường dùng chung.
- Tạo file phiên bản mới tiếp theo, ví dụ `V6__add_product_sku.sql`.
- Code Entity và schema phải đồng bộ.
- Project dùng `ddl-auto: validate`, để Hibernate kiểm tra thay vì tự ý sửa schema.

Flyway tạo bảng `flyway_schema_history` để lưu version, description, checksum, thời điểm và trạng thái migration. Khi khởi động, Flyway validate lịch sử rồi chỉ chạy migration chưa áp dụng.

Project đặt `baseline-on-migrate: false` theo mặc định vì sở hữu schema từ V1. Chỉ bật baseline có chủ đích khi tiếp quản database đã tồn tại và đã kiểm tra cấu trúc tương thích; không dùng nó như nút “bỏ qua lỗi”.

Nếu migration production cần sửa, ưu tiên **forward-fix** bằng migration mới. Rollback database thường không đơn giản như rollback code, đặc biệt khi migration đã biến đổi hoặc xóa dữ liệu.

Ví dụ migration mới:

```sql
ALTER TABLE products
ADD COLUMN sku VARCHAR(50);

-- Backfill dữ liệu cũ trước khi ép NOT NULL.
UPDATE products
SET sku = 'LEGACY-' || id
WHERE sku IS NULL;

ALTER TABLE products
ALTER COLUMN sku SET NOT NULL;

CREATE UNIQUE INDEX uk_products_sku
ON products (sku);
```

---

## 11. DTO, Validation, Mapper và định dạng response

### 11.1 Vì sao cần DTO?

Không trả Entity trực tiếp vì:

- Có thể lộ dữ liệu nhạy cảm.
- Client có thể gửi field không được phép sửa.
- Quan hệ hai chiều có thể gây vòng lặp JSON.
- API bị gắn chặt với cấu trúc database.

Project tách:

- `ProductRequest`: dữ liệu client được phép gửi.
- `ProductResponse`: dữ liệu server muốn công khai.
- `Product`: dữ liệu nội bộ ánh xạ database.

### 11.2 Validation

```java
public class ProductRequest {
    @NotBlank(message = "Tên sản phẩm không được để trống")
    private String name;

    @NotNull(message = "Giá không được để trống")
    @DecimalMin(value = "0.0", inclusive = true, message = "Giá không được âm")
    @Digits(integer = 13, fraction = 2)
    private BigDecimal price;
}
```

Controller phải có `@Valid`:

```java
public ResponseEntity<?> create(
        @Valid @RequestBody ProductRequest request
) { ... }
```

Validation cấu trúc không thay thế validation nghiệp vụ. Ví dụ `categoryId` không null là validation cấu trúc; category đó có tồn tại hay không là nghiệp vụ và phải kiểm tra ở Service.

`@Digits` khớp giới hạn cột `DECIMAL(15,2)`, tránh DB âm thầm làm tròn giá. Với Order, `@Valid` trên list chưa cấm `[null]`: cần thêm `@NotNull` ở từng phần tử như `List<@NotNull OrderDetailRequest>`.

### 11.3 MapStruct

```java
@Mapper(componentModel = "spring")
public interface ProductMapper {
    @Mapping(target = "categoryId", source = "category.id")
    @Mapping(target = "categoryName", source = "category.name")
    ProductResponse toResponse(Product entity);
}
```

MapStruct sinh code setter/getter lúc compile. Nó nhanh và lỗi mapping thường được phát hiện sớm hơn giải pháp reflection.

### 11.4 Response thống nhất

Project bọc dữ liệu trong `ApiResponse<T>`:

```json
{
  "status": 200,
  "message": "Lấy sản phẩm thành công",
  "data": {
    "id": 1,
    "name": "Laptop",
    "price": 25000000
  }
}
```

Frontend nhờ đó luôn biết vị trí `status`, `message`, `data` và mã lỗi nội bộ.

---

## 12. Transaction và nghiệp vụ tạo đơn hàng

Transaction đảm bảo một nhóm thao tác database hoặc cùng thành công, hoặc cùng rollback.

### Tình huống nguy hiểm

Khi tạo đơn:

1. Trừ kho sản phẩm A.
2. Trừ kho sản phẩm B.
3. Lưu đơn hàng.

Nếu bước 3 lỗi nhưng hai bước đầu đã lưu, dữ liệu sai. `@Transactional` giải quyết vấn đề này:

```java
@Transactional
public OrderResponse create(OrderRequest request) {
    // USER: suy ra Customer từ userId trong SecurityContext.
    // ADMIN/STAFF: tìm Customer theo customerId được truyền lên.
    Customer customer = resolveCustomerForCreate(request.getCustomerId());

    Order order = new Order();
    order.setCustomer(customer);
    order.setStatus(OrderStatus.PENDING);
    order.setShippingAddress(request.getShippingAddress());
    order.setNote(request.getNote());

    BigDecimal total = BigDecimal.ZERO;

    // Repository dùng PESSIMISTIC_WRITE và ORDER BY id để vừa chống overselling,
    // vừa giảm nguy cơ deadlock giữa các đơn có nhiều sản phẩm.
    Set<Long> productIds = request.getItems().stream()
            .map(OrderDetailRequest::getProductId)
            .collect(Collectors.toSet());
    Map<Long, Product> lockedProducts = lockProducts(productIds);

    for (OrderDetailRequest item : request.getItems()) {
        Product product = lockedProducts.get(item.getProductId());

        if (!product.isActive()) {
            throw new AppException(ErrorCode.PRODUCT_INACTIVE);
        }
        if (product.getStockQuantity() < item.getQuantity()) {
            throw new AppException(ErrorCode.OUT_OF_STOCK);
        }

        OrderDetail detail = new OrderDetail();
        detail.setProduct(product);
        detail.setQuantity(item.getQuantity());
        detail.setUnitPrice(product.getPrice());
        order.addOrderDetail(detail);

        total = total.add(product.getPrice()
                .multiply(BigDecimal.valueOf(item.getQuantity())));
        if (total.compareTo(new BigDecimal("9999999999999.99")) > 0) {
            throw new AppException(ErrorCode.ORDER_TOTAL_EXCEEDED);
        }
    }

    for (OrderDetail detail : order.getOrderDetails()) {
        Product product = detail.getProduct();
        product.setStockQuantity(product.getStockQuantity() - detail.getQuantity());
    }
    order.setTotalAmount(total);
    return orderMapper.toResponse(orderRepository.save(order));
}
```

Đoạn trên lược bớt kiểm tra product ID trùng, customer/category active để tập trung vào transaction. Luồng đầy đủ: ownership → chống trùng → lock → kiểm tra mọi dòng và tổng tiền, chốt giá → trừ kho → lưu order. Source đặt giới hạn tiền trong hằng số; ví dụ viết giá trị trực tiếp để dễ đọc. Product đã managed trong transaction được dirty checking cập nhật khi flush; source vẫn gọi `save` tường minh.

Giới hạn tiền là của cột `DECIMAL(15,2)`, không phải giới hạn của BigDecimal. Tổng quá lớn trả `409/ORD_5006`. Khi hủy đơn, hoàn kho vượt `Integer.MAX_VALUE` trả `409/ORD_5007`. Hai lỗi này giữ nguyên dữ liệu và có test biên riêng, không chờ lỗi constraint chung từ database.

### Vì sao lưu `unitPrice`?

Giá sản phẩm có thể đổi trong tương lai. Hóa đơn cũ phải giữ giá tại thời điểm mua, nên `OrderDetail` chụp lại `unitPrice`.

### Quy tắc transaction dễ nhớ

- Service có ghi database: thường dùng `@Transactional`.
- Service chỉ đọc: cân nhắc `@Transactional(readOnly = true)`.
- Exception runtime thoát khỏi method: Spring mặc định rollback.
- Gọi method `@Transactional` từ method khác trong cùng object có thể không đi qua proxy nên transaction mới có thể không hoạt động như kỳ vọng.
- Transaction không tự giải quyết race condition. Hai người cùng mua món hàng cuối vẫn cần locking hoặc atomic update.

### Bài tập tư duy

Hai request cùng đọc `stockQuantity = 1`, cả hai đều kiểm tra đủ hàng và cùng trừ còn 0. Hệ thống đã bán 2 sản phẩm dù chỉ có 1. Tìm hiểu ba hướng sau sau khi hoàn thành phần cơ bản:

- Optimistic locking với `@Version`.
- Pessimistic locking.
- Câu `UPDATE ... WHERE stock_quantity >= ?` và kiểm tra số dòng cập nhật.

---

## 13. Xử lý lỗi tập trung

Không nên đặt `try/catch` giống nhau trong mọi controller. Project dùng `@RestControllerAdvice`:

```java
@RestControllerAdvice
public class GlobalExceptionHandler {
    @ExceptionHandler(AppException.class)
    public ResponseEntity<ApiResponse<Void>> handleAppException(
            AppException exception
    ) {
        ErrorCode error = exception.getErrorCode();
        ApiResponse<Void> body = ApiResponse.<Void>builder()
                .status(error.getStatusCode())
                .code(error.getCode())
                .message(error.getMessage())
                .build();
        return ResponseEntity.status(error.getStatusCode()).body(body);
    }
}
```

### Luồng lỗi

```text
Repository không tìm thấy dữ liệu
        ↓
Service ném AppException(PRODUCT_NOT_FOUND)
        ↓
Controller dừng
        ↓
GlobalExceptionHandler bắt lỗi
        ↓
HTTP 404 + JSON có code/message
```

### Log đúng mức

- `info`: sự kiện nghiệp vụ bình thường.
- `warn`: dữ liệu hoặc hành vi đáng chú ý nhưng hệ thống vẫn kiểm soát được.
- `error`: lỗi hệ thống cần điều tra, thường kèm stack trace.
- Không log mật khẩu, JWT, secret hoặc dữ liệu cá nhân không cần thiết.

---

## 14. Đăng nhập, JWT và phân quyền

### 14.1 Authentication và Authorization

- **Authentication**: bạn là ai?
- **Authorization**: bạn được phép làm gì?

Đăng nhập xác minh email/password là authentication. Kiểm tra `ADMIN` trước khi tạo sản phẩm là authorization.

### 14.2 Mật khẩu

Không lưu mật khẩu dạng text. Project dùng Argon2 để hash:

```java
@Bean
public PasswordEncoder passwordEncoder() {
    return Argon2PasswordEncoder.defaultsForSpringSecurity_v5_8();
}
```

Hash là một chiều. Khi đăng nhập, encoder kiểm tra mật khẩu nhập vào có khớp hash đã lưu hay không.

### 14.3 JWT

JWT thường có ba phần:

```text
header.payload.signature
```

Payload có thể đọc được, không phải dữ liệu mã hóa. Không đưa password hoặc bí mật vào JWT. Chữ ký dùng để phát hiện token bị sửa.

Access token của project:

- Subject chứa `userId`.
- Được ký bằng HMAC secret giải mã từ Base64.
- Sống 15 phút theo cấu hình mặc định.
- Không chứa password.
- Không chứa toàn bộ permission; filter đọc user hiện tại từ database để nhận trạng thái và quyền mới nhất.

Luồng đăng nhập:

```text
Email + password
      ↓
AuthController → AuthService
      ↓
AuthenticationManager xác minh
      ↓
JwtTokenProvider tạo access token
      ↓
AuthService tạo refresh token ngẫu nhiên, lưu SHA-256 hash
      ↓
Client nhận access token + refresh token
      ↓
Client gửi access token ở request sau
Authorization: Bearer <token>
```

Luồng request có token:

```text
Request
  ↓
JwtAuthenticationFilter đọc Authorization header
  ↓
Xác minh chữ ký và hạn dùng
  ↓
Đặt Authentication vào SecurityContext
  ↓
SecurityConfig / @PreAuthorize kiểm tra quyền
  ↓
Controller
```

Refresh token được lưu dạng hash và rotate trong transaction. Login/logout/refresh cùng khóa User trước khi khóa hoặc sửa token. Token hết hạn bị từ chối; project chưa triển khai job dọn token cũ. Đọc `07_SECURITY_GUIDE.md` để phân biệt thu hồi token, xóa bản ghi và rollback khi ném `AppException`.

### 14.4 401 và 403

- `401 Unauthorized`: chưa đăng nhập hoặc token không hợp lệ.
- `403 Forbidden`: đã đăng nhập nhưng không đủ quyền.

### 14.5 Phân quyền method

```java
@PreAuthorize("hasAuthority('PRODUCT_WRITE')")
@PostMapping
public ResponseEntity<?> create(...) { ... }
```

`@EnableMethodSecurity` trong `SecurityConfig` kích hoạt `@PreAuthorize`.

### 14.6 Cấu hình bí mật

`application.yml` hiện có placeholder environment variable kèm default phục vụ local:

```yaml
jwt:
  secret: ${JWT_SECRET:<local-default>}
  expiration: ${JWT_EXPIRATION_MS:900000}
  refresh-expiration: ${JWT_REFRESH_EXPIRATION_MS:604800000}
```

Production phải cấp secret đủ mạnh qua secret manager/environment của nền tảng và không commit secret thật lên Git. Đổi signing secret làm các access token cũ không còn hợp lệ; cần có kế hoạch rotation nếu hệ thống đang phục vụ người dùng.

### 14.7 Role, Permission và Authority

Project dùng ba lớp khái niệm:

```text
User → Role → Permission → GrantedAuthority
```

- **Role**: nhóm trách nhiệm như `ADMIN`, `STAFF`, `USER`.
- **Permission**: hành động nhỏ như `PRODUCT_WRITE`, `ORDER_VIEW_OWN`.
- **Authority**: chuỗi mà Spring Security dùng khi đánh giá `hasAuthority(...)`.

Một Role có nhiều Permission và một Permission có thể thuộc nhiều Role qua bảng `roles_permissions`.

```java
@ManyToMany(fetch = FetchType.LAZY)
@JoinTable(
        name = "roles_permissions",
        joinColumns = @JoinColumn(name = "role_id"),
        inverseJoinColumns = @JoinColumn(name = "permission_id")
)
private Set<Permission> permissions = new HashSet<>();
```

`CustomUserDetails` chuyển permission thành `SimpleGrantedAuthority`. Controller kiểm tra hành động, không gắn cứng mọi nghiệp vụ với tên chức danh. Khi thêm Role mới, có thể gán lại permission mà ít sửa annotation hơn.

### 14.8 Ownership: có permission vẫn chưa đủ

`ORDER_VIEW_OWN` cho biết USER được xem đơn của mình, nhưng không chứng minh một order cụ thể thuộc người đó. Service phải so sánh principal với chủ sở hữu dữ liệu.

```text
Method security: USER có ORDER_VIEW_OWN không?
        ↓ có
Business authorization: order.customer.user.id có bằng principal.id không?
        ↓ có
Cho phép trả dữ liệu
```

Đây là hai lớp khác nhau:

- Permission trả lời “được làm loại hành động này không?”.
- Ownership trả lời “được làm trên bản ghi này không?”.

Không nhận `userId` từ request rồi tin rằng đó là người đang đăng nhập. Lấy danh tính từ `SecurityContext`.

### 14.9 SecurityFilterChain và đường đi của request

Các chặng logic của request trong project:

```text
Servlet filters (RequestId và Security/JWT chain)
  → SecurityFilterChain URL rules
  → @PreAuthorize permission
  → Controller
  → Service ownership/business rules
```

Thứ tự servlet filter chính xác phụ thuộc registration/order. Project đặt `RequestIdFilter` ở `Ordered.HIGHEST_PRECEDENCE` và có integration test, nên cả request bị Security chặn sớm cũng nhận `X-Request-Id` và log cùng mã truy vết.

Các endpoint POST `register`, `login`, `refresh`, Swagger và health được `permitAll`. Những endpoint còn lại cần Authentication. Stateless nghĩa là server không dùng HTTP session để nhớ đăng nhập; nó không có nghĩa server không lưu bất kỳ trạng thái nào—project vẫn lưu user, permission và refresh token trong database.

### 14.10 CORS và CSRF

Project nhận access token từ `Authorization` header. Trình duyệt không tự gắn header này như cookie, nên API stateless hiện tắt CSRF và cấu hình CORS cho frontend được phép.

Không ghi nhớ sai rằng “dùng JWT thì luôn tắt CSRF”. Nếu chuyển token sang cookie, trình duyệt tự gửi cookie và phải đánh giá lại CSRF, `SameSite`, CSRF token và origin policy.

CORS chỉ kiểm soát trình duyệt. Nó không ngăn script server-side, curl hoặc Postman gọi API.

### 14.11 Refresh token, hash và rotation

Access token ngắn hạn giảm thời gian rủi ro nếu bị lộ. Refresh token dài hạn giúp xin cặp token mới mà không nhập lại mật khẩu.

Project sinh refresh token bằng `SecureRandom` 256-bit và chỉ lưu SHA-256 hash:

```text
Client giữ raw refresh token
Database giữ SHA-256(raw refresh token)
```

Nếu database bị đọc trộm, attacker không thể dùng trực tiếp chuỗi hash như raw token.

Luồng refresh:

```text
Client gửi raw refresh token
  → Backend hash bằng SHA-256
  → tìm userId từ hash, khóa User trước (cùng thứ tự với login/logout)
  → SELECT lại token bằng PESSIMISTIC_WRITE
  → kiểm tra tồn tại / revoked / expiry / user active
  → tạo access token mới
  → revoke refresh token cũ
  → tạo và trả refresh token mới
```

Rotation làm token cũ không dùng lại được. Pessimistic lock ngăn hai request đồng thời cùng đổi một token cũ thành hai cặp token mới.

### 14.12 Login và logout thực sự làm gì?

Khi login, project:

1. Chuẩn hóa email.
2. `AuthenticationManager` xác minh Argon2 password hash.
3. Lock user.
4. Revoke toàn bộ refresh token cũ theo chính sách một phiên logic.
5. Phát access token và refresh token mới.

Khi logout, backend revoke refresh token của user. Access token đã phát hành không bị “thu hồi từ xa” vì project không có access-token blacklist; nó còn dùng được đến khi hết hạn 15 phút. Đây là trade-off của JWT stateless.

Nếu cần logout tức thời tuyệt đối, cân nhắc blacklist/token version/opaque token, nhưng mỗi lựa chọn tăng state, query hoặc độ phức tạp.

### 14.13 Lưu token ở client

Frontend học tập hiện dùng localStorage cho tiện. Production web thường cân nhắc:

- Access token giữ ngắn hạn trong memory.
- Refresh token trong cookie `Secure`, `HttpOnly`, `SameSite` phù hợp.
- CSP và chống XSS.
- CSRF strategy nếu dùng cookie.

Không có một lựa chọn đúng cho mọi kiến trúc. Phải trình bày threat model và trade-off, không chỉ nói “localStorage luôn sai” hoặc “HttpOnly cookie luôn đủ an toàn”.

---

## 15. Testing với JUnit, Mockito và MockMvc

### 15.1 Vì sao cần test?

Test là một chương trình kiểm tra chương trình khác. Nó giúp:

- Phát hiện lỗi khi sửa code.
- Ghi lại hành vi mong đợi.
- Cho phép refactor tự tin hơn.
- Kiểm chứng thay vì đoán.

### 15.2 Mẫu Arrange–Act–Assert

```java
@Test
void calculateTotal_returnsPriceTimesQuantity() {
    // Arrange
    BigDecimal price = new BigDecimal("10000");
    int quantity = 3;

    // Act
    BigDecimal result = calculator.calculate(price, quantity);

    // Assert
    assertEquals(new BigDecimal("30000"), result);
}
```

### 15.3 Unit test Service với Mockito

Unit test cô lập Service và thay repository bằng mock:

```java
@ExtendWith(MockitoExtension.class)
class ProductServiceTest {
    @Mock
    ProductRepository productRepository;

    @Mock
    CategoryRepository categoryRepository;

    @Mock
    ProductMapper productMapper;

    @InjectMocks
    ProductService productService;

    @Test
    void getById_whenMissing_throwsProductNotFound() {
        when(productRepository.findByIdAndActiveTrueAndCategoryActiveTrue(99L))
                .thenReturn(Optional.empty());

        AppException exception = assertThrows(
                AppException.class,
                () -> productService.getById(99L)
        );

        assertEquals(
                ErrorCode.PRODUCT_NOT_FOUND,
                exception.getErrorCode()
        );
    }
}
```

- `@Mock`: tạo object giả.
- `when(...).thenReturn(...)`: dạy object giả cách phản hồi.
- `@InjectMocks`: tạo Service và tiêm mock vào.
- `verify`: kiểm tra dependency đã được gọi đúng.

Ví dụ tương ứng nằm trong `ProductServiceTest.getById_WhenMissing_ThrowsProductNotFound`. Mock sai method có thể vẫn nhận exception do Optional mặc định rỗng, nhưng strict Mockito sẽ báo stub không dùng; vì vậy phải đối chiếu đúng lời gọi trong Service.

### 15.4 Integration test

Integration test bật nhiều thành phần cùng nhau: Spring Context, filter, controller, service, repository và database test.

```java
@SpringBootTest
@AutoConfigureMockMvc
@ActiveProfiles("test")
class IntegrationTest {
    @Autowired
    MockMvc mockMvc;

    @Test
    void login_returnsToken() throws Exception {
        mockMvc.perform(post("/api/v1/auth/login")
                .contentType(MediaType.APPLICATION_JSON)
                .content("""
                    {
                      "email": "admin@example.com",
                      "password": "Admin@123"
                    }
                    """))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.data.accessToken").exists());
    }
}
```

`@ActiveProfiles("test")` chọn `application-test.yml` dùng H2 tách khỏi database dev. `@SpringBootTest` một mình không tự chọn profile test; ví dụ trên dùng `org.springframework.test.context.ActiveProfiles`.

### 15.5 Nên test gì?

Với một Service tạo dữ liệu, tối thiểu kiểm tra:

- Happy path thành công.
- Tài nguyên liên quan không tồn tại.
- Dữ liệu trùng.
- Trạng thái không hợp lệ.
- Thiếu tồn kho.
- Repository `save` được gọi hoặc không được gọi đúng tình huống.

Đừng chỉ chạy test từ IDE. Trên Windows, hãy chạy `.\mvnw.cmd test` từ thư mục `backend/` để gần với cách CI kiểm tra project.

### 15.6 Test matrix của project hiện tại

Integration test hiện kiểm tra các contract đáng nói khi bảo vệ thesis:

- Login đúng trả access/refresh token.
- Sai password trả lỗi authentication chuẩn hóa.
- Refresh token được rotation và token cũ không dùng lại.
- USER xem đơn của mình nhưng không xem toàn bộ đơn.
- USER không tạo đơn cho customer khác.
- User mới đăng ký có thể tự tạo đơn mà không cần biết `customerId` nội bộ.
- Thiếu request parameter trả 400 thay vì 500.
- Endpoint không tồn tại trả error contract nhất quán.

Unit test kiểm tra Service với mock; integration test bật Spring Context, Security filter, Flyway V1–V5, JPA và MockMvc trên H2 chế độ PostgreSQL.

H2 giúp test nhanh nhưng không thay PostgreSQL thật 100%. Lock, isolation, SQL dialect và concurrency quan trọng nên được nâng cấp bằng Testcontainers PostgreSQL.

Khi migration/source vừa thay đổi, dùng:

```powershell
.\mvnw.cmd clean test
```

`clean` tránh artifact/resource cũ trong `target` làm kết quả test không phản ánh source hiện tại.

Trên Java 21+, inline mock maker của Mockito cần instrumentation. `pom.xml` của project cấu hình Surefire nạp đúng JAR `mockito-core` trong Maven local repository bằng `-javaagent`; phiên bản lấy từ `${mockito.version}` do Spring Boot quản lý. Nhờ vậy Mockito không phải tự gắn agent động trong lúc JVM đang chạy và build production không cần kích hoạt thêm `maven-dependency-plugin`. Xem giải thích và cách kiểm tra chi tiết trong `08_TESTING_GUIDE.md`.

---

## 16. Debug và các lỗi người mới thường gặp

### Quy trình debug 6 bước

1. Đọc dòng lỗi đầu tiên và phần `Caused by` gần cuối.
2. Xác định lỗi compile, startup, HTTP hay database.
3. Tìm file và số dòng đầu tiên thuộc package `com.learning`.
4. Kiểm tra input thực tế bằng breakpoint hoặc log an toàn.
5. Tạo tình huống tái hiện nhỏ nhất.
6. Viết test tái hiện trước hoặc ngay sau khi sửa.

### Lỗi phổ biến

#### `Connection refused` tới PostgreSQL

Nguyên nhân thường là container chưa chạy hoặc port sai.

```powershell
docker compose ps
docker compose logs
```

#### `JAVA_HOME not found` khi chạy `mvnw.cmd`

`java -version` chạy được chưa đủ để Maven Wrapper biết thư mục JDK. Trên Windows, `JAVA_HOME` phải trỏ tới **thư mục gốc của JDK 21**, không trỏ tới `java.exe` hay thư mục `bin`.

Kiểm tra trong PowerShell:

```powershell
java -version
$env:JAVA_HOME
.\mvnw.cmd --version
```

Đặt tạm cho cửa sổ PowerShell hiện tại, sửa đường dẫn theo máy:

```powershell
$env:JAVA_HOME = 'C:\Program Files\Java\jdk-21'
$env:Path = "$env:JAVA_HOME\bin;$env:Path"
.\mvnw.cmd --version
```

Muốn dùng lâu dài, đặt `JAVA_HOME` trong Windows Environment Variables rồi mở terminal mới. Kết quả Maven phải hiển thị Java 21; đừng trỏ nhầm JRE hoặc JDK 17 chỉ vì `java` trên PATH vẫn chạy.

#### `BeanCreationException`

Đọc `Caused by`. Có thể thiếu bean, mapper chưa sinh, dependency vòng hoặc cấu hình sai.

#### `404 Not Found`

Kiểm tra `@RequestMapping`, `@GetMapping`, port và HTTP method.

#### `401 Unauthorized`

Kiểm tra header:

```text
Authorization: Bearer eyJ...
```

Không thêm dấu ngoặc kép quanh token.

#### `403 Forbidden`

Token hợp lệ nhưng role không thỏa `@PreAuthorize`.

#### `LazyInitializationException`

Code truy cập quan hệ lazy sau khi persistence context đã đóng. Xem lại ranh giới transaction và cách truy vấn DTO/join fetch.

#### Migration checksum mismatch

Migration cũ đã chạy nhưng bị sửa. Khôi phục file cũ và tạo migration phiên bản mới.

#### `NullPointerException`

Đừng chỉ thêm `if (x != null)` ở khắp nơi. Tìm lý do dữ liệu null xuất hiện và quy định rõ field bắt buộc bằng validation, constraint hoặc constructor.

### Cách đọc stack trace

```text
AppException: Không tìm thấy sản phẩm
  at com.learning.product.ProductService.getById(ProductService.java:42)
  at com.learning.product.ProductController.getById(ProductController.java:35)
```

Đọc từ frame đầu tiên thuộc code của project: Service dòng 42 là nơi lỗi bắt đầu có ý nghĩa nghiệp vụ, Controller dòng 35 là nơi gọi nó.

---

## 17. Bài thực hành lớn

### Bài 1: Thêm mã SKU cho sản phẩm

Yêu cầu:

- `sku` không được để trống và không trùng.
- API tạo/cập nhật/đọc sản phẩm phải có SKU.
- Database có unique constraint.
- Có unit test cho trường hợp trùng SKU.

Thứ tự làm:

1. Tạo `V6__add_product_sku.sql` vì project hiện đã có migration V1–V5.
2. Thêm field vào `Product`.
3. Thêm field và validation vào `ProductRequest`.
4. Thêm field vào `ProductResponse`.
5. Thêm `existsBySku` vào repository.
6. Kiểm tra trùng ở Service và thêm `ErrorCode`.
7. Viết test.
8. Chạy toàn bộ test.

### Bài 2: Tìm kiếm sản phẩm

Thiết kế endpoint:

```text
GET /api/v1/products/search?keyword=keyboard&page=1&size=10
```

Yêu cầu:

- Tìm tên không phân biệt hoa thường.
- Chỉ trả sản phẩm active.
- Có phân trang.
- Giới hạn `size` tối đa 100.

Gợi ý repository:

```java
Page<Product> findByNameContainingIgnoreCaseAndActiveTrue(
        String keyword,
        Pageable pageable
);
```

### Bài 3: Chống bán âm kho

Tái hiện hai request mua đồng thời sản phẩm chỉ còn một. So sánh pessimistic locking đang dùng trong project với optimistic locking và atomic update. Viết integration test chạy hai tác vụ đồng thời và chứng minh chỉ một đơn thành công.

### Bài 4: Thêm chức năng ghi chú đơn hàng

Quy tắc:

- Khách chỉ được sửa ghi chú khi đơn còn `PENDING`.
- Ghi chú tối đa 500 ký tự.
- Không cho sửa `totalAmount` từ request.
- Có test cho đơn `PROCESSING`, `SHIPPED`, `DELIVERED` và `CANCELLED`.

### Bài 5: Tự xây module Supplier

Tạo đầy đủ:

```text
Supplier.java
SupplierRequest.java
SupplierResponse.java
SupplierMapper.java
SupplierRepository.java
SupplierService.java
SupplierController.java
SupplierServiceTest.java
```

Đây là bài kiểm tra xem bạn đã hiểu toàn bộ đường đi Entity → Repository → DTO → Mapper → Service → Controller → Test hay chưa.

---

## 18. Lộ trình học 6 tuần

### Tuần 1: Java nền tảng

- Biến, kiểu dữ liệu, điều kiện, vòng lặp, method.
- Class, object, constructor, encapsulation.
- Mỗi ngày làm 3–5 bài nhỏ không dùng Spring.

### Tuần 2: Java dùng trong backend

- Collections, Generic, Optional, Stream.
- Exception, enum, `BigDecimal`, date/time.
- Đọc các DTO và entity trong project.

### Tuần 3: HTTP và Spring Boot

- HTTP method, status code, JSON.
- Controller, Service, DI và Bean.
- Đọc module `category`, tự gọi API bằng Swagger.

### Tuần 4: Database và CRUD

- SQL cơ bản, khóa chính/ngoại, join.
- JPA Entity lifecycle, Repository, EntityGraph, locking và Flyway V1–V5.
- PostgreSQL constraint, composite index và `EXPLAIN ANALYZE`.
- Đọc module `product`, làm bài SKU và search.

### Tuần 5: Nghiệp vụ, transaction và security

- Đọc kỹ `OrderService.create` và `updateStatus`.
- Hiểu rollback, lazy loading và race condition.
- Vẽ lại access token, refresh-token rotation, permission và ownership.
- Giải thích CORS/CSRF và trade-off logout hiện tại.

### Tuần 6: Testing và project cá nhân

- Viết unit test Service.
- Viết integration test API.
- Phân biệt giới hạn của H2 và hướng Testcontainers PostgreSQL.
- Làm module Supplier hoặc một project quản lý thư viện nhỏ.
- Viết README hướng dẫn người khác chạy được project.

Mỗi tuần nên có một sản phẩm nhìn thấy được: code chạy, API gọi được hoặc test xanh. Chỉ xem video mà không gõ code tạo cảm giác hiểu giả.

---

## 19. Từ điển thuật ngữ

| Thuật ngữ | Giải thích ngắn |
|---|---|
| API | Giao diện để các chương trình giao tiếp |
| Authority | Chuỗi quyền Spring Security dùng để quyết định truy cập |
| Backend | Phần server xử lý logic và dữ liệu |
| Bean | Object do Spring quản lý |
| Build | Biên dịch, test và đóng gói chương trình |
| Client | Bên gửi request tới server |
| Controller | Tầng nhận/trả HTTP |
| CRUD | Tạo, đọc, cập nhật, xóa |
| Dependency | Thành phần mà một class cần để hoạt động |
| DI | Spring truyền dependency vào object |
| DTO | Object dùng để truyền dữ liệu vào/ra |
| Entity | Object ánh xạ với bảng database |
| EntityGraph | Fetch plan khai báo relation cần tải cho một query JPA |
| Flyway | Công cụ quản lý phiên bản schema database |
| Framework | Bộ khung cung cấp cấu trúc và tính năng chung |
| HTTP | Giao thức client–server dùng trên web |
| IoC | Framework quản lý việc tạo và nối object |
| JPA | Chuẩn Java để làm việc với dữ liệu quan hệ |
| JSON | Định dạng text trao đổi dữ liệu |
| JWT | Token có chữ ký dùng cho xác thực stateless |
| Lock | Cơ chế phối hợp truy cập dữ liệu đồng thời |
| Migration | Một bước thay đổi schema/database có phiên bản |
| Mock | Object giả dùng trong test |
| ORM | Ánh xạ object với bảng dữ liệu |
| Ownership | Quyền thao tác trên bản ghi thuộc phạm vi người dùng |
| Permission | Một hành động cụ thể mà principal được phép thực hiện |
| Repository | Tầng truy cập dữ liệu |
| Role | Nhóm trách nhiệm tập hợp nhiều permission |
| REST | Phong cách thiết kế API quanh tài nguyên |
| Service | Tầng xử lý nghiệp vụ |
| Transaction | Nhóm thao tác cùng commit hoặc rollback |
| Validation | Kiểm tra dữ liệu đầu vào |

---

## 20. Phiếu tự kiểm tra

Bạn đã nắm nền tảng khi có thể tự trả lời và minh họa bằng code:

- [ ] Vì sao tiền dùng `BigDecimal` thay vì `double`?
- [ ] `==` và `equals` khác nhau thế nào với object?
- [ ] `List`, `Set`, `Map` dùng khi nào?
- [ ] `Optional.orElseThrow` giải quyết vấn đề gì?
- [ ] GET, POST, PUT, PATCH, DELETE khác nhau thế nào?
- [ ] HTTP 401 khác 403 thế nào?
- [ ] Bean, IoC và Dependency Injection là gì?
- [ ] Vì sao Controller không nên chứa nghiệp vụ?
- [ ] Vì sao không trả Entity trực tiếp ra API?
- [ ] `@Valid` hoạt động ở đâu?
- [ ] `@Entity`, `@Id`, `@ManyToOne` có ý nghĩa gì?
- [ ] `LAZY` là gì và N+1 là gì?
- [ ] Vì sao project dùng Flyway và `ddl-auto: validate`?
- [ ] `@Transactional` rollback trong tình huống nào?
- [ ] Vì sao hóa đơn cần lưu `unitPrice`?
- [ ] JWT đi qua những lớp nào trước Controller?
- [ ] Role, Permission, Authority và Ownership khác nhau thế nào?
- [ ] Refresh-token rotation hoạt động thế nào và vì sao cần lock?
- [ ] Logout hiện tại có vô hiệu access token ngay không?
- [ ] Vì sao project tắt CSRF và trường hợp nào phải bật/đánh giá lại?
- [ ] Persistence context và dirty checking hoạt động thế nào?
- [ ] `@EntityGraph`, `@Query`, `@Modifying` dùng trong trường hợp nào?
- [ ] Pessimistic lock chống overselling ra sao và có trade-off gì?
- [ ] PostgreSQL constraint khác Java validation thế nào?
- [ ] Cách dùng `EXPLAIN ANALYZE` để đánh giá index?
- [ ] V1–V5 thay đổi schema theo thứ tự nào và migration tiếp theo mang version gì?
- [ ] Unit test khác integration test ra sao?
- [ ] Bạn có thể tự thêm một field từ migration đến API và test không?

### Thứ tự đọc code đề xuất sau khi học xong

```text
1. category  → CRUD đơn giản
2. product   → quan hệ, DTO, phân trang
3. customer  → dữ liệu khách hàng
4. order     → transaction và nghiệp vụ nhiều bước
5. exception → lỗi tập trung
6. auth      → đăng ký, đăng nhập, refresh token
7. security  → filter, SecurityContext, phân quyền
8. test      → cách kiểm chứng toàn hệ thống
```

### Nguyên tắc cuối cùng

> Đừng hỏi “annotation này phải học thuộc thế nào?”. Hãy hỏi “Spring cần biết thông tin gì để nối request, object và database với nhau?”. Khi hiểu đường đi của dữ liệu, annotation sẽ trở thành biển chỉ đường thay vì phép thuật.

---

## 21. Bảo vệ thesis và phỏng vấn

### 21.1 Cách giới thiệu project trong 90 giây

Bạn có thể trình bày theo khung sau, nhưng phải nói bằng lời của chính mình:

> Mini Order Management là REST API quản lý danh mục, sản phẩm, khách hàng và đơn hàng. Backend dùng Java 21 và Spring Boot 3.5.16, tổ chức theo Controller–Service–Repository. Dữ liệu lưu ở PostgreSQL, schema được quản lý bằng Flyway và JPA/Hibernate dùng để ánh xạ Entity. Hệ thống xác thực bằng JWT access token, dùng refresh-token rotation, Argon2 password hashing và phân quyền theo Permission kết hợp Ownership. Nghiệp vụ tạo đơn chạy trong transaction, khóa pessimistic các dòng sản phẩm theo thứ tự ID để chống overselling và giảm deadlock. API có DTO, validation, error contract thống nhất, Swagger, health check và test bằng JUnit/Mockito/MockMvc.

Sau phần này, người phỏng vấn thường chọn một từ bạn vừa nói và hỏi sâu. Chỉ nói công nghệ bạn có thể giải thích bằng source, trade-off và test.

### 21.2 Bản đồ kiến trúc để tự vẽ

```text
React / Swagger / API Client
            │ HTTP + JSON + Bearer JWT
            ▼
Servlet filters: Request ID và Security/JWT chain
            │
            ▼
Controller  (@Valid, @PreAuthorize, HTTP contract)
            │
            ▼
Service     (business rule, ownership, @Transactional)
            │
            ├── Mapper → DTO
            ▼
Repository  (JPA, JPQL, EntityGraph, Lock, Pageable)
            │
            ▼
Hibernate / JDBC / HikariCP
            │
            ▼
PostgreSQL schema managed by Flyway
```

Hãy tự vẽ lại mà không nhìn. Với mỗi mũi tên, giải thích object nào đi qua và lỗi có thể xảy ra ở đâu.

### 21.3 Câu hỏi Java 21

#### Vì sao dùng `BigDecimal` cho tiền?

`double` biểu diễn số thực nhị phân và có thể sai số. `BigDecimal` cho phép biểu diễn thập phân chính xác và quy định rounding. Database dùng `DECIMAL(15,2)` để giữ contract tương ứng. Khi chia hoặc làm tròn, phải chỉ định scale/rounding phù hợp nghiệp vụ.

#### `==` và `equals` khác nhau thế nào?

Với object, `==` so sánh reference; `equals` so sánh logic nếu class định nghĩa. `BigDecimal.equals` còn xét scale, nên `10.0` và `10.00` không `equals` dù `compareTo` trả 0. Khi so tiền theo giá trị, thường dùng `compareTo`.

#### Vì sao dependency để `private final`?

Dependency được cung cấp qua constructor, bắt buộc có khi tạo object và không bị gán lại. Điều này làm quan hệ phụ thuộc rõ, thuận lợi cho test và giảm mutable state trong singleton bean.

#### Service singleton có an toàn cho nhiều request không?

Chỉ khi Service không giữ mutable state theo request trong field hoặc state đó được đồng bộ đúng. Project giữ repository/mapper dạng final và dữ liệu nghiệp vụ trong biến local. Database concurrency được xử lý bằng transaction/lock, không bằng field Java.

#### Java 21 mang lại điều gì cho project?

Java 21 là LTS. Project dùng cú pháp hiện đại như record nội bộ và text block trong test. Giá trị chính là nền runtime/toolchain ổn định; không nên khẳng định hiệu năng nếu chưa benchmark.

### 21.4 Câu hỏi Spring Boot

#### Spring Framework và Spring Boot khác nhau thế nào?

Spring Framework cung cấp IoC, DI, MVC, transaction và security. Spring Boot thêm starter, auto-configuration, externalized configuration, embedded server và convention để khởi động/vận hành nhanh hơn.

#### `@SpringBootApplication` gồm những gì?

Về ý nghĩa chính, nó kết hợp configuration, component scan và enable auto-configuration. Vì class chính nằm ở `com.learning`, các package con được quét.

#### Tại sao dùng constructor injection?

Dependency bắt buộc, dễ unit test, hỗ trợ field final và tránh object ở trạng thái thiếu dependency. Field injection che dependency và khó tạo object ngoài Spring hơn.

#### `@Transactional` hoạt động thế nào?

Spring thường tạo proxy quanh Service. Proxy mở transaction trước lời gọi, commit khi thành công và rollback mặc định khi runtime exception thoát ra. Self-invocation có thể bỏ qua proxy. Transaction chỉ bao phủ resource tham gia transaction và không tự giải quyết race condition.

#### Vì sao `open-in-view` bằng false?

Để tránh query lazy phát sinh ở Controller/serializer và buộc tầng Service/repository tải dữ liệu có chủ đích. Đổi lại developer phải thiết kế fetch plan bằng EntityGraph/fetch join/DTO.

#### Actuator dùng để làm gì?

Project mở health/info để kiểm tra trạng thái vận hành. Actuator không thay monitoring hoàn chỉnh; production cần giới hạn endpoint, authentication và thu thập metrics/log phù hợp.

### 21.5 Câu hỏi Spring Data JPA

#### JPA khác Hibernate và Spring Data JPA thế nào?

- JPA/Jakarta Persistence là specification.
- Hibernate là implementation ORM.
- Spring Data JPA cung cấp abstraction Repository, derived query, pagination và tích hợp Spring trên JPA provider.

#### `save` luôn INSERT không?

Không. Tùy entity mới hay đã tồn tại, Spring Data có thể persist hoặc merge. Với managed entity trong transaction, dirty checking có thể phát UPDATE lúc flush mà không cần gọi save lần nữa.

#### N+1 là gì và project xử lý ra sao?

Một query tải danh sách rồi N query tải relation. Project dùng LAZY association kết hợp `@EntityGraph` cho query cần Category hoặc Order details. Không chuyển tất cả sang EAGER vì sẽ tải thừa và tạo query khó kiểm soát.

#### Derived query và JPQL khác nhau thế nào?

Derived query sinh từ tên method, phù hợp điều kiện đơn giản. JPQL viết theo Entity/field, phù hợp query phức tạp hơn. SQL native dùng khi cần tính năng database cụ thể nhưng tăng coupling với dialect.

#### Vì sao dùng pessimistic lock khi tạo đơn?

Để transaction khác không cùng sửa tồn kho của dòng đã khóa. Project khóa tất cả product theo thứ tự ID trước khi kiểm tra/trừ kho, chống overselling và giảm deadlock. Trade-off là request có thể chờ lock và throughput giảm khi tranh chấp cao.

#### `@EntityGraph` giải quyết gì?

Nó mô tả association cần fetch cho query cụ thể, tránh N+1 và lazy access ngoài transaction mà không làm association luôn EAGER.

### 21.6 Câu hỏi PostgreSQL

#### Vì sao vẫn cần database constraint khi đã validation ở Java?

Validation cho phản hồi đẹp và nghiệp vụ sớm, nhưng nhiều request/process có thể chạy đồng thời hoặc dữ liệu có thể được ghi từ đường khác. Constraint là lớp bảo vệ cuối đảm bảo invariant trong database.

#### Index có phải càng nhiều càng tốt?

Không. Index tốn storage, RAM cache và chi phí INSERT/UPDATE/DELETE. Chọn theo query/filter/sort thực tế và xác minh bằng `EXPLAIN ANALYZE`.

#### Composite index `(customer_id, created_at)` hoạt động thế nào?

Phù hợp truy vấn lọc theo `customer_id` rồi sort/range theo `created_at`. Quy tắc leftmost prefix khiến thứ tự cột quan trọng; không mặc định tối ưu cho query chỉ lọc `created_at`.

#### Transaction isolation là gì?

Là mức cô lập những thay đổi đồng thời mà transaction có thể nhìn thấy. PostgreSQL mặc định thường READ COMMITTED. Isolation cao hơn có thể giảm anomaly nhưng tăng conflict/retry; row lock được project dùng cho invariant cụ thể.

#### Deadlock là gì?

Hai transaction giữ lock mà transaction kia cần và chờ nhau. PostgreSQL phát hiện rồi hủy một transaction. Project khóa product theo thứ tự ID nhất quán để giảm chu trình chờ; vẫn cần transaction ngắn và retry có kiểm soát nếu production gặp deadlock.

#### H2 test có thay PostgreSQL không?

Không hoàn toàn. H2 PostgreSQL mode bắt nhiều lỗi schema nhanh nhưng khác dialect, lock, isolation và planner. Nghiệp vụ phụ thuộc PostgreSQL/concurrency nên có Testcontainers PostgreSQL.

### 21.7 Câu hỏi Flyway

#### Flyway giải quyết vấn đề gì?

Nó version hóa schema, ghi lịch sử migration và giúp các môi trường đi cùng thứ tự thay đổi. Hibernate `ddl-auto: validate` chỉ kiểm tra mapping, không quản lý lịch sử schema.

#### Vì sao không sửa migration đã chạy?

Flyway lưu checksum. Sửa file làm lịch sử source khác database đã triển khai và môi trường mới/cũ có thể có schema khác nhau. Tạo migration mới để forward-fix.

#### Project có những migration nào?

- V1: schema ban đầu.
- V2: role, user, category, product và customer mẫu.
- V3: Permission, bảng Role–Permission, ownership constraint và unique order item.
- V4: cho phép phone của customer mới đăng ký chưa có ngay.
- V5: siết cờ boolean `NOT NULL` và thêm check constraint cho tiền, tồn kho, số lượng, đơn giá và trạng thái đơn hàng.

Migration tiếp theo phải là V6 hoặc version cao hơn chưa dùng.

#### `baseline-on-migrate` dùng khi nào?

Khi đưa Flyway vào quản lý một database đã có schema và xác định baseline tương thích. Project sở hữu schema từ V1 nên mặc định false. Không bật chỉ để bỏ qua lỗi migrate.

### 21.8 Câu hỏi RESTful API

#### Vì sao dùng DTO thay Entity?

Để kiểm soát input/output, tránh lộ field, tránh vòng lặp relation, tách API contract khỏi schema và đặt validation phù hợp từng use case.

#### 401 và 403 khác nhau thế nào?

401: chưa có Authentication hợp lệ. 403: đã xác thực nhưng không có authority/ownership cần thiết. Không dùng 404/500 thay tùy tiện vì frontend và monitoring cần contract rõ.

#### PUT và PATCH khác nhau thế nào?

PUT thường thay biểu diễn đầy đủ và có tính idempotent; PATCH mô tả cập nhật một phần. Project dùng PATCH cho trạng thái Order. Dù method đúng, Service vẫn phải kiểm tra transition hợp lệ.

#### Làm sao chống client truyền sort field nguy hiểm?

Không truyền chuỗi tùy ý. Validate page/size, allowlist sort field và quy định sort direction. Với query native càng phải dùng bind parameter cho value và không nối SQL từ input.

#### Swagger có thay test không?

Không. Swagger mô tả/thử contract thủ công. Test tự động kiểm chứng status, body, security, migration và regression.

### 21.9 Câu hỏi Spring Security và JWT

#### Authentication, Authorization và Ownership khác nhau thế nào?

- Authentication: danh tính người gọi.
- Authorization/Permission: loại hành động được phép.
- Ownership: bản ghi cụ thể có thuộc phạm vi người gọi không.

#### JWT có mã hóa payload không?

Không trong dạng signed JWT project đang dùng. Payload Base64URL có thể đọc. Signature đảm bảo integrity/authenticity nếu secret an toàn.

#### Tại sao token chỉ chứa userId rồi query database mỗi request?

Để nhận account active và permission mới nhất, tránh quyền cũ sống đến hết token. Trade-off là thêm database query; `@EntityGraph` tải role/permission có chủ đích. Hệ thống khác có thể nhét authority vào token để giảm query nhưng phải chấp nhận độ trễ cập nhật quyền/revocation.

#### Access token và refresh token khác nhau thế nào?

Access token ngắn hạn gửi ở API request. Refresh token dài hạn chỉ dùng xin cặp token mới, được lưu server-side dưới dạng hash và có thể revoke/rotate.

#### Refresh-token rotation chống gì?

Token cũ bị vô hiệu ngay sau khi dùng. Nếu token cũ được dùng lại, request bị từ chối. Lock database ngăn hai refresh đồng thời cùng thành công.

#### Logout có vô hiệu access token ngay không?

Không trong implementation hiện tại. Logout revoke refresh token; access token còn hiệu lực tối đa tới khi hết hạn. Đây là trade-off cần nói rõ.

#### Vì sao password dùng Argon2 còn refresh token dùng SHA-256?

Password có entropy thấp do con người chọn nên cần KDF chậm, memory-hard và salt như Argon2. Refresh token được sinh ngẫu nhiên 256-bit, entropy cao, nên hash SHA-256 để lookup là phù hợp và nhanh. Hai dữ liệu có threat model khác nhau.

#### JWT stateless có nghĩa server không lưu gì không?

Không. Access-token authentication không cần HTTP session, nhưng server vẫn lưu user, role, permission và refresh token. “Stateless” ở đây nói về cách xác thực từng request bằng access token.

#### Vì sao tắt CSRF?

Vì access token hiện gửi qua Authorization header do JavaScript chủ động gắn, không phải credential trình duyệt tự gửi như cookie. Nếu chuyển token sang cookie, phải đánh giá lại CSRF; không áp dụng quy tắc “JWT là tắt CSRF”.

### 21.10 Câu hỏi về lựa chọn và hạn chế của project

#### Vì sao dùng H2 trong integration test?

Nhanh và đơn giản cho feedback vòng lặp học tập. Hạn chế là không tương đương PostgreSQL hoàn toàn; bước tiếp theo là Testcontainers cho migration, lock và concurrency thật.

#### Vì sao dùng soft delete?

Giữ lịch sử tham chiếu của đơn hàng. Nhưng soft delete làm mọi query phải nhất quán lọc active, unique constraint có thể cần thiết kế lại và dữ liệu vẫn tồn tại theo chính sách retention.

#### Điểm yếu hiện tại là gì?

Một câu trả lời trung thực:

- Chưa có Testcontainers/concurrency integration test PostgreSQL thật.
- Refresh token cho frontend học tập còn trả trong body/localStorage.
- Chưa có access-token revocation tức thời.
- Chưa có metrics Prometheus và structured JSON logging hoàn chỉnh.
- Chưa có retry deadlock có kiểm soát.
- Chưa có cache/queue vì quy mô project chưa cần.

Nói hạn chế kèm hướng khắc phục thể hiện hiểu hệ thống hơn việc tuyên bố project “production-ready 100%”.

### 21.11 Checklist trước khi ghi công nghệ vào CV

Với mỗi công nghệ, bạn phải làm được ít nhất bốn việc:

1. Định nghĩa bằng lời đơn giản.
2. Chỉ đúng file/class trong project đang dùng.
3. Giải thích vì sao chọn và trade-off.
4. Mô tả test hoặc cách chứng minh nó hoạt động.

| Công nghệ | File nên chỉ được | Câu chuyện phải giải thích được |
|---|---|---|
| Java 21 | `pom.xml`, Service/Entity | BigDecimal, collection, exception, concurrency |
| Spring Boot | main class, `application.yml` | starter, auto-config, DI, profile |
| Spring Security | `SecurityConfig`, controllers | filter chain, permission, ownership, 401/403 |
| Spring Data JPA | repositories, entities | query, fetch, transaction, lock, N+1 |
| PostgreSQL | V1–V5 migrations | constraint, index, lock, transaction |
| Flyway | migration folder | history, checksum, forward-fix |
| REST API | controllers, DTO, handler | method/status/validation/error contract |
| JWT | provider, filter, AuthService | sign/validate/refresh/rotate/revoke |

### 21.12 Bài diễn tập cuối

Không nhìn tài liệu, hãy thực hiện:

1. Vẽ request login và request tạo order.
2. Giải thích object tại mỗi tầng.
3. Chỉ ra ba vị trí có validation/authorization.
4. Giải thích hai transaction có thể tranh chấp stock thế nào.
5. Viết SQL JOIN xem một order.
6. Nói cách V1–V5 tạo schema hiện tại.
7. Mô tả test chứng minh refresh token cũ không dùng lại.
8. Nêu ba giới hạn và hướng nâng cấp.

Nếu làm được mạch lạc trong 10–15 phút và trả lời được câu hỏi “tại sao?”, dòng công nghệ trong CV mới thực sự thuộc về bạn.

---

## 22. Phần bổ sung Java Core, OOP, SOLID và Maven

Phần này hoàn thiện các kiến thức nền thường xuất hiện trong phỏng vấn nhưng trước đây sách mới chỉ đề cập ngắn.

### 22.1 Primitive, wrapper và autoboxing

Java có tám kiểu primitive: `byte`, `short`, `int`, `long`, `float`, `double`, `char`, `boolean`. Primitive giữ giá trị trực tiếp và không thể là `null`. Wrapper tương ứng là `Byte`, `Short`, `Integer`, `Long`, `Float`, `Double`, `Character`, `Boolean`.

```java
int quantity = 10;             // primitive
Integer optionalQuantity = 10; // wrapper; có thể null

Integer boxed = quantity;      // autoboxing
int unboxed = boxed;           // unboxing
```

Không unbox một wrapper có thể `null`:

```java
Integer stock = null;
// int value = stock; // NullPointerException
int value = stock == null ? 0 : stock;
```

Wrapper cần cho generic như `List<Integer>` vì generic không nhận primitive. Với tiền, vẫn dùng `BigDecimal`; wrapper không giải quyết sai số của `double`.

### 22.2 Java luôn truyền tham số theo giá trị

Java là pass-by-value. Với primitive, bản sao của giá trị được truyền vào. Với object, bản sao của reference được truyền vào; hai reference vẫn có thể trỏ tới cùng object.

```java
static void changeNumber(int number) {
    number = 99; // chỉ đổi bản sao
}

static void rename(Product product) {
    product.setName("Tên mới"); // sửa object mà hai reference cùng trỏ tới
    product = new Product();    // chỉ đổi bản sao reference trong method
}
```

Vì vậy method có thể làm thay đổi trạng thái object nhận vào, nhưng không thể thay reference của biến ở phía gọi.

### 22.3 String, StringBuilder và tính bất biến

`String` bất biến. Mỗi lần nối trong vòng lặp có thể tạo nhiều object trung gian:

```java
StringBuilder builder = new StringBuilder();
for (String name : names) {
    builder.append(name).append(',');
}
String result = builder.toString();
```

Nối vài đoạn bằng `+` vẫn rõ ràng và compiler thường tối ưu được. Dùng `StringBuilder` khi lặp/nối nhiều lần. So sánh nội dung bằng `equals`, không dùng `==`; `==` so sánh reference.

### 22.4 Array và collection

Array có kích thước cố định và truy cập theo index rất nhanh:

```java
int[] quantities = {2, 4, 6};
int first = quantities[0];
```

`List` phù hợp khi kích thước thay đổi và cần API thêm/xóa/tìm kiếm. Chỉ dùng array khi kích thước cố định, tương tác API yêu cầu array hoặc xử lý mức thấp cần nó.

### 22.5 Abstract class, interface, overload và override

Abstract class có thể giữ state, constructor và method đã cài đặt. Interface chủ yếu mô tả hợp đồng và hỗ trợ một class thực thi nhiều interface.

```java
abstract class Payment {
    protected final BigDecimal amount;

    protected Payment(BigDecimal amount) {
        this.amount = amount; // this: object hiện tại
    }

    abstract void process();
}

interface Refundable {
    void refund();
}

class BankTransfer extends Payment {
    BankTransfer(BigDecimal amount) {
        super(amount); // gọi constructor của class cha
    }

    @Override
    void process() {
        System.out.println("Transfer " + this.amount);
    }
}
```

`this` tham chiếu object hiện tại và thường phân biệt field với parameter cùng tên. `super` truy cập constructor/member của class cha. Lệnh gọi `super(...)` phải là statement đầu tiên của constructor class con; nếu không ghi, compiler chỉ tự chèn `super()` khi class cha có constructor không tham số phù hợp.

- Overload: cùng tên method, khác danh sách tham số; được chọn lúc compile.
- Override: class con thay implementation của method cha/interface; được chọn lúc runtime theo object thật.

```java
BigDecimal total(BigDecimal price) { return price; }
BigDecimal total(BigDecimal price, int quantity) { return price.multiply(BigDecimal.valueOf(quantity)); }

@Override
public String toString() { return name; }
```

### 22.6 Composition thường linh hoạt hơn inheritance

Inheritance diễn tả “A là B”. Composition diễn tả “A có B”. Service của Spring là ví dụ composition:

```java
@Service
class OrderService {
    private final OrderRepository orderRepository;
    private final ProductRepository productRepository;

    OrderService(OrderRepository orderRepository, ProductRepository productRepository) {
        this.orderRepository = orderRepository;
        this.productRepository = productRepository;
    }
}
```

Composition giúp thay dependency bằng mock/fake và tránh cây kế thừa cứng. Không phải inheritance luôn xấu; `BaseAuditEntity` là trường hợp dùng chung cấu trúc entity có chủ đích.

### 22.7 SOLID bằng ví dụ backend

**S — Single Responsibility:** một class có một lý do chính để thay đổi. Controller nhận HTTP, Service giữ nghiệp vụ, Repository truy cập dữ liệu. Không nhét gửi email, tính tiền và tạo SQL vào Controller.

**O — Open/Closed:** mở cho mở rộng, đóng cho sửa phá vỡ code cũ. Có thể thêm `PaymentStrategy` mới mà không viết chuỗi `if` ngày càng dài.

```java
interface DiscountPolicy {
    BigDecimal apply(BigDecimal subtotal);
}
```

**L — Liskov Substitution:** implementation phải dùng thay interface/cha mà không phá cam kết. Nếu `PaymentService.pay` hứa từ chối số âm, mọi implementation phải giữ invariant đó.

**I — Interface Segregation:** interface nhỏ theo nhu cầu. Không ép class chỉ đọc phải implement cả `create`, `update`, `delete`.

**D — Dependency Inversion:** nghiệp vụ cấp cao phụ thuộc abstraction. Constructor injection làm dependency rõ và test được. Tuy nhiên không tạo interface cho mọi class chỉ để “đủ SOLID”; abstraction nên phục vụ một ranh giới hoặc nhiều implementation có ý nghĩa.

### 22.8 Maven đầy đủ vừa đủ dùng

Trong tọa độ Maven, `groupId` định danh tổ chức/namespace, `artifactId` là tên gói, `version` là phiên bản. Dependency scope thường gặp:

| Scope | Có khi compile | Có khi chạy | Ví dụ |
|---|---:|---:|---|
| `compile` | Có | Có | Spring Web |
| `runtime` | Không trong compile classpath chính | Có | PostgreSQL driver, JJWT impl |
| `test` | Chỉ test | Chỉ test | H2, starter-test |
| `provided` | Có | Do môi trường cung cấp | Một số servlet container cũ |

Lifecycle chính:

```text
validate → compile → test → package → verify → install → deploy
```

```powershell
.\mvnw.cmd clean test
.\mvnw.cmd verify
.\mvnw.cmd package
.\mvnw.cmd dependency:tree
```

`package` tạo JAR; `verify` chạy các kiểm tra đến phase verify; `install` đưa artifact vào local Maven repository. Plugin thực thi công việc build, dependency là thư viện code sử dụng. Maven Wrapper giúp CI và máy thành viên dùng cùng dòng Maven đã cấu hình.

---

## 23. Collections, Generic, Lambda, Stream và Exception nâng cao

### 23.1 Chọn collection theo nhu cầu

| Cấu trúc | Đặc điểm | Dùng khi |
|---|---|---|
| `ArrayList` | đọc theo index nhanh; chèn giữa tốn dịch phần tử | lựa chọn List mặc định |
| `LinkedList` | node liên kết; truy cập index chậm | hiếm dùng; thường `ArrayDeque` tốt hơn cho queue |
| `HashSet` | không trùng, không đảm bảo thứ tự | kiểm tra membership nhanh |
| `LinkedHashSet` | giữ thứ tự chèn | vừa unique vừa cần thứ tự |
| `TreeSet` | sắp xếp, thao tác thường O(log n) | cần dữ liệu unique có thứ tự |
| `HashMap` | key-value, trung bình O(1) | map mặc định |
| `LinkedHashMap` | giữ thứ tự chèn/truy cập | kết quả ổn định, LRU đơn giản |
| `TreeMap` | key được sắp xếp | range query trên key trong bộ nhớ |
| `ArrayDeque` | queue/stack hai đầu | thay `Stack` và đa số trường hợp `LinkedList` queue |
| `PriorityQueue` | xem đầu bằng peek O(1); thêm/lấy ra bằng offer/poll O(log n) | scheduler, top-k, heap |

Big-O là mô hình tăng trưởng, không phải thời gian tuyệt đối. Dữ liệu nhỏ, cache CPU và cách dùng thực tế vẫn quan trọng.

### 23.2 HashMap hoạt động thế nào?

`HashMap` dùng `hashCode` để chọn bucket, sau đó dùng `equals` để tìm đúng key trong bucket. Collision xảy ra khi nhiều key vào cùng bucket. Vì vậy:

- hai object `equals` phải có cùng `hashCode`;
- không thay đổi field tham gia `equals/hashCode` khi object đang làm key;
- key tốt nên bất biến;
- không suy luận rằng HashMap luôn O(1) trong mọi trường hợp.

```java
record ProductKey(Long id, String tenant) {}

Map<ProductKey, BigDecimal> prices = new HashMap<>();
prices.put(new ProductKey(1L, "shop-a"), new BigDecimal("100"));
```

### 23.3 Wildcard và PECS

Generic bất biến: `List<Integer>` không phải `List<Number>`. Wildcard diễn tả quan hệ linh hoạt:

```java
static double sum(List<? extends Number> values) {
    return values.stream()
            .mapToDouble(Number::doubleValue)
            .sum();
}

static void addDefaults(List<? super Integer> target) {
    target.add(0);
}
```

PECS: Producer Extends, Consumer Super. Nguồn tạo ra `T` dùng `? extends T`; nơi nhận `T` dùng `? super T`. Nếu vừa đọc vừa ghi chính xác `T`, thường dùng `List<T>`.

Ví dụ trên minh họa wildcard bằng số nói chung nên trả `double`; không dùng cách chuyển qua `double` cho phép tính tiền. Với tiền, nhận `List<BigDecimal>` và cộng trực tiếp bằng `BigDecimal::add` để không đưa sai số nhị phân vào phép tính.

### 23.4 Functional interface và lambda

| Interface | Nhận | Trả về | Ví dụ |
|---|---|---|---|
| `Predicate<T>` | `T` | `boolean` | kiểm tra active |
| `Function<T,R>` | `T` | `R` | Entity → DTO |
| `Consumer<T>` | `T` | `void` | log/gửi dữ liệu |
| `Supplier<T>` | không | `T` | tạo mặc định/lazy |

```java
Predicate<Product> sellable = p -> p.isActive() && p.getStockQuantity() > 0;
Function<Product, String> toName = Product::getName;
Supplier<List<Product>> emptyProducts = ArrayList::new;
```

Lambda có thể capture biến local chỉ khi biến đó final hoặc effectively final. Tránh side effect trong stream vì khiến code khó suy luận, đặc biệt khi chạy song song.

### 23.5 Stream đủ cho phỏng vấn

```java
Map<Long, BigDecimal> totalsByCustomer = orders.stream()
        .filter(order -> order.getStatus() != OrderStatus.CANCELLED)
        .collect(Collectors.groupingBy(
                order -> order.getCustomer().getId(),
                Collectors.reducing(
                        BigDecimal.ZERO,
                        Order::getTotalAmount,
                        BigDecimal::add
                )
        ));
```

- `map`: một phần tử thành một giá trị.
- `flatMap`: nhiều collection lồng nhau thành một stream phẳng.
- `distinct`, `sorted`, `limit`: loại trùng, sắp xếp, giới hạn.
- `anyMatch`, `allMatch`: kiểm tra điều kiện.
- `findFirst`: trả `Optional`.
- `reduce`: gộp thành một giá trị.
- `groupingBy`: nhóm thành Map.

Stream là lazy cho đến terminal operation. Không dùng stream chỉ để làm một vòng lặp khó đọc hơn. Không gọi `parallelStream()` trong request backend nếu chưa đo và hiểu thread pool, transaction context và tác vụ blocking.

### 23.6 Optional đúng chỗ

```java
String categoryName = productRepository.findById(id)
        .map(Product::getCategory)
        .map(Category::getName)
        .filter(name -> !name.isBlank())
        .orElseGet(() -> "Chưa phân loại");
```

`orElse` luôn tính đối số; `orElseGet` chỉ gọi supplier khi rỗng. Optional phù hợp cho return type có thể thiếu; thường không dùng làm Entity field, request field hay method parameter.

### 23.7 Exception đầy đủ

Hệ thống phân cấp chính:

```text
Throwable
├── Error                 # lỗi JVM/môi trường nghiêm trọng
└── Exception
    ├── checked exception # ví dụ IOException
    └── RuntimeException  # lỗi unchecked/nghiệp vụ/lập trình
```

Thông thường business code không bắt `Error` để tiếp tục như chưa có chuyện gì. Checked exception phải được bắt hoặc khai báo; unchecked exception không bị compiler bắt buộc nhưng vẫn phải có contract/error handling rõ.

`throw` ném một exception cụ thể; `throws` khai báo method có thể truyền exception ra ngoài. `finally` chạy để dọn dẹp, nhưng tài nguyên `AutoCloseable` nên dùng try-with-resources:

```java
try (InputStream input = Files.newInputStream(path)) {
    return input.readAllBytes();
} catch (IOException exception) {
    throw new FileStorageException("Không đọc được file", exception);
}
```

Giữ nguyên `cause` để không mất stack trace gốc. Chỉ bắt lỗi khi có thể xử lý, thêm context hoặc chuyển sang lỗi ở ranh giới phù hợp.

---

## 24. SQL và thiết kế PostgreSQL đầy đủ

### 24.1 CRUD, lọc, sắp xếp và phân trang

```sql
INSERT INTO categories(name, active) VALUES ('Laptop', TRUE);

SELECT id, name
FROM products
WHERE active = TRUE
  AND category_id IN (1, 2, 3)
  AND price BETWEEN 100000 AND 5000000
  AND name ILIKE '%keyboard%'
ORDER BY price DESC, id ASC
LIMIT 20 OFFSET 0;

SELECT DISTINCT category_id FROM products WHERE active = TRUE;

UPDATE products SET stock_quantity = stock_quantity - 1 WHERE id = 10;
DELETE FROM refresh_tokens WHERE expiry_date < CURRENT_TIMESTAMP;
```

`OFFSET` đơn giản nhưng trang sâu có thể chậm và dễ lệch khi dữ liệu thay đổi. Hệ thống lớn cân nhắc keyset/cursor pagination.

### 24.2 Aggregate, GROUP BY và HAVING

```sql
SELECT o.customer_id,
       COUNT(*) AS order_count,
       SUM(o.total_amount) AS total_spent,
       AVG(o.total_amount) AS average_order
FROM orders o
WHERE o.status <> 'CANCELLED'
GROUP BY o.customer_id
HAVING COUNT(*) >= 3
ORDER BY total_spent DESC;
```

`WHERE` lọc hàng trước khi nhóm; `HAVING` lọc nhóm sau aggregate. Các aggregate thường gặp: `COUNT`, `SUM`, `AVG`, `MIN`, `MAX`.

### 24.3 Các loại JOIN

- `INNER JOIN`: chỉ hàng khớp hai bên.
- `LEFT JOIN`: giữ toàn bộ bên trái, bên phải có thể `NULL`.
- `RIGHT JOIN`: tương tự nhưng giữ bên phải; thường viết lại bằng LEFT JOIN để dễ đọc.
- `SELF JOIN`: một bảng nối với chính nó, ví dụ nhân viên–quản lý hoặc category cha–con.

```sql
SELECT c.name, COUNT(p.id) AS product_count
FROM categories c
LEFT JOIN products p ON p.category_id = c.id AND p.active = TRUE
GROUP BY c.id, c.name;
```

### 24.4 Quan hệ và chuẩn hóa

- One-to-one: `customers.user_id` unique, mỗi user tối đa một hồ sơ customer.
- One-to-many: một order có nhiều order detail.
- Many-to-many: `users_roles` là bảng nối giữa user và role.

1NF yêu cầu giá trị nguyên tử, không nhét danh sách product ID vào một cột text. 2NF loại phụ thuộc vào một phần của khóa ghép. 3NF loại phụ thuộc bắc cầu giữa các cột không khóa. Chuẩn hóa giảm trùng lặp và anomaly; denormalization chỉ nên làm có đo lường cho nhu cầu đọc cụ thể.

ERD tối giản của project:

```text
users 1──0..1 customers
users N──N roles N──N permissions
categories 1──N products
customers 1──N orders 1──N order_details N──1 products
users 1──N refresh_tokens
```

### 24.5 B-Tree, planner và index

PostgreSQL mặc định thường dùng B-tree cho equality, range và sort phù hợp. Seq Scan không luôn xấu: đọc phần lớn bảng nhỏ có thể rẻ hơn đi qua index. `EXPLAIN (ANALYZE, BUFFERS)` cho biết kế hoạch thực tế và I/O; đo trên dữ liệu gần production.

Composite index tuân theo thứ tự cột. Index `(customer_id, created_at DESC)` hỗ trợ lọc customer rồi sắp theo thời gian, nhưng không nhất thiết tối ưu query chỉ lọc `created_at`.

### 24.6 ACID và anomaly

- Atomicity: transaction thành công toàn bộ hoặc rollback toàn bộ.
- Consistency: constraint/invariant hợp lệ trước và sau transaction.
- Isolation: transaction đồng thời ít can thiệp nhau theo isolation level.
- Durability: commit đã xác nhận được lưu bền theo cơ chế database.

Các anomaly cần nhận biết:

- Dirty read: đọc dữ liệu chưa commit.
- Non-repeatable read: cùng một hàng đọc hai lần ra giá trị khác.
- Phantom read: cùng điều kiện query thấy tập hàng thay đổi.
- Lost update: hai luồng ghi đè kết quả của nhau.

PostgreSQL không cho dirty read ngay cả khi yêu cầu `READ UNCOMMITTED` vì xử lý như `READ COMMITTED`. `REPEATABLE READ` giữ snapshot ổn định hơn; `SERIALIZABLE` có thể hủy một transaction và yêu cầu retry. Isolation cao không thay thế constraint, lock có mục tiêu và thiết kế invariant.

SQL transaction tường minh:

```sql
BEGIN;
UPDATE products SET stock_quantity = stock_quantity - 1
WHERE id = 10 AND stock_quantity >= 1;
-- kiểm tra số dòng bị cập nhật và thực hiện các bước liên quan
COMMIT;   -- hoặc ROLLBACK nếu có lỗi/điều kiện không đạt
```

Trong Spring, transaction manager phát sinh `BEGIN/COMMIT/ROLLBACK` tương ứng quanh method qua proxy; không cần tự viết các lệnh trên trong repository thông thường.

---

## 25. Network, HTTP và REST từ dây mạng đến Controller

### 25.1 IP, port, DNS, TCP và TLS

IP xác định máy/interface trên mạng; port xác định process/service. DNS đổi tên như `api.example.com` thành địa chỉ IP. Một request HTTPS đi theo bức tranh đơn giản:

```text
URL → DNS → IP → mở kết nối TCP → TLS handshake → gửi HTTP → nhận response
```

TCP cung cấp luồng byte tin cậy, có thứ tự. TLS mã hóa và xác thực server qua certificate; HTTPS là HTTP chạy trên TLS. TLS không sửa lỗi phân quyền hay SQL injection, nhưng ngăn người trung gian đọc/sửa traffic khi cấu hình đúng.

### 25.2 Cấu tạo request và response

Request có method, URL/path, query, header và có thể có body. Response có status, header và body. Cookie là dữ liệu trình duyệt lưu và có thể tự gửi theo domain/path; `HttpOnly`, `Secure`, `SameSite` là thuộc tính bảo vệ quan trọng.

```http
GET /api/v1/products?page=1&size=20 HTTP/1.1
Host: localhost:8080
Authorization: Bearer eyJ...
Accept: application/json
```

### 25.3 Status code cần thuộc

| Code | Ý nghĩa điển hình |
|---:|---|
| 200 | thành công có body |
| 201 | tạo mới thành công |
| 204 | thành công không có body |
| 400 | request sai cú pháp/đầu vào |
| 401 | chưa xác thực hoặc credential không hợp lệ |
| 403 | đã xác thực nhưng không có quyền |
| 404 | resource không tồn tại |
| 409 | xung đột trạng thái/unique/concurrency |
| 422 | cú pháp hợp lệ nhưng không xử lý được về nghiệp vụ; cần quy ước nhất quán |
| 500 | lỗi không dự kiến phía server |
| 503 | service tạm không sẵn sàng |

### 25.4 REST thực dụng

Resource dùng danh từ, method diễn tả hành động. GET phải safe; PUT/DELETE nên idempotent; POST thường không. Pagination, filter và sort phải có contract ổn định, giới hạn `size`, whitelist field sort và encode query parameter. Version `/api/v1` giúp tiến hóa contract nhưng vẫn cần chính sách tương thích rõ ràng.

---

## 26. Checklist hoàn tất Spring, JPA và Security

Phần này chốt những mục của ngày 6–10 để tránh “dùng được nhưng không giải thích được”.

### Spring và REST

- `ApplicationContext` giữ và kết nối bean; component scan tìm stereotype trong package phù hợp.
- Constructor injection làm dependency bắt buộc và dễ test.
- Entity không trả thẳng ra API; Request/Response DTO bảo vệ contract và tránh lazy relation/field nhạy cảm.
- `@Valid` kích hoạt Bean Validation; `@RestControllerAdvice` chuẩn hóa lỗi.
- Swagger/OpenAPI mô tả contract nhưng không thay test.

### JPA

- Project có đủ One-to-One (`Customer`–`User`), One-to-Many/Many-to-One (`Order`–`OrderDetail`) và Many-to-Many (`User`–`Role`). Ví dụ One-to-One:

```java
@OneToOne(fetch = FetchType.LAZY)
@JoinColumn(name = "user_id", unique = true)
private User user;
```

`unique = true`/unique constraint làm mỗi User chỉ gắn tối đa một Customer. Quan hệ Java phải đi cùng constraint database; annotation một mình không bảo vệ dữ liệu từ mọi đường ghi.
- `mappedBy` chỉ phía không sở hữu; foreign key nằm phía owning side.
- `cascade` truyền thao tác EntityManager, không phải mặc định mọi nghiệp vụ; `orphanRemoval` xóa child bị tách khỏi collection.
- `LAZY` là mặc định an toàn hơn cho collection nhưng phải fetch có chủ đích.
- `@Transactional(readOnly = true)` là hint/tối ưu ý định, không phải hàng rào bảo mật chống mọi thao tác ghi.
- `Propagation.REQUIRED` dùng transaction hiện có hoặc tạo mới. `REQUIRES_NEW` tạm dừng transaction ngoài và tạo transaction riêng; transaction ngoài vẫn giữ resource trong khi transaction trong thường cần một connection khác. Dùng thiếu tính toán có thể làm cạn connection pool hoặc deadlock chờ connection, nên chỉ dùng khi semantics độc lập thật sự cần và pool đã được sizing/monitor phù hợp.

### Security

- Authentication xác minh danh tính; Authorization quyết định quyền.
- `SecurityFilterChain` xử lý request trước Controller; JWT filter tạo `Authentication` trong `SecurityContext` sau khi token hợp lệ.
- Khi đăng nhập username/password, `AuthenticationManager` chuyển yêu cầu cho `AuthenticationProvider` phù hợp. Provider thường gọi `UserDetailsService` để tải user và dùng `PasswordEncoder.matches` để so mật khẩu thô với hash. Nếu thành công, nó trả `Authentication` đã authenticated cùng authorities; JWT chỉ được cấp sau bước này.
- Password phải hash bằng Argon2/BCrypt/PBKDF2/scrypt với cost phù hợp, không mã hóa hai chiều và không plaintext.
- JWT gồm header, payload, signature; payload không được coi là bí mật. Server phải kiểm tra chữ ký, expiration và claim cần thiết.
- Access token ngắn hạn; refresh token rotation/revocation giới hạn thiệt hại.
- CORS là chính sách trình duyệt, không phải authorization. CSRF quan trọng khi credential tự được trình duyệt gửi. XSS có thể đánh cắp dữ liệu mà JavaScript đọc được. SQL injection được giảm bằng parameter binding, không nối input vào SQL.
- HTTPS bắt buộc trên đường truyền production; secret JWT phải nằm ngoài source và đủ entropy.

### Bài kiểm tra kết thúc phần xanh/vàng

1. Giải thích một request từ DNS đến Security filter, Controller, Service, JPA và PostgreSQL.
2. Viết một query aggregate có JOIN, GROUP BY và HAVING.
3. Chọn isolation/lock cho hai request cùng mua sản phẩm cuối.
4. Nêu khác biệt One-to-One, One-to-Many và Many-to-Many trong chính source.
5. Giải thích 401/403, CORS/CSRF/XSS và access/refresh token mà không đọc tài liệu.
