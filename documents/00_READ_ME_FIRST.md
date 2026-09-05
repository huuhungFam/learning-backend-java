# Bắt đầu đọc project từ đây

Project có nhiều tài liệu vì mỗi file giải quyết một nhóm câu hỏi khác nhau. Không cần đọc tất cả trong một ngày. Hãy đi theo thứ tự số ở đầu tên file.

## Cấu trúc và quy ước đường dẫn

Repository có ba phần: `backend/`, `frontend/` và `documents/`. Tất cả đường dẫn backend viết ngắn trong giáo trình như `pom.xml`, `src/...`, `mvnw.cmd`, `Dockerfile` hoặc `docker-compose.yml` đều được hiểu là nằm trong `backend/`. Trước khi chạy lệnh Maven hoặc Docker của backend trên Windows, dùng:

```powershell
cd backend
```

Bạn có thể đọc Markdown ngay trong `documents/`; không cần chạy lệnh từ thư mục tài liệu.

## Lộ trình bắt buộc cho Backend

1. `01_JAVA_SPRING_BEGINNER_BOOK.md`: Java và Spring từ nền tảng, dành cho lúc một khái niệm trong code vẫn còn lạ.
2. `02_PROJECT_BUILD_ORDER.md`: đi từ ý tưởng, yêu cầu, thiết kế database đến thứ tự code từng class.
3. `03_LEARNING_GUIDE.md`: tuyến đọc source hiện tại theo module từ dễ đến khó.
4. `04_DATABASE_GUIDE.md`: Entity, quan hệ, auditing, Flyway và cách giữ schema đồng bộ.
5. `05_API_GUIDE.md`: REST, HTTP method, response, validation và Swagger.
6. `06_LIBRARY_USAGE_GUIDE.md`: các annotation/method phổ biến của Lombok, Validation, JPA, MapStruct, Security, JJWT và test.
7. `07_SECURITY_GUIDE.md`: authentication, JWT, refresh-token rotation, Role, Permission và ownership.
8. `08_TESTING_GUIDE.md`: unit test, integration test và các test case cần có.
9. `14_BACKEND_DEVELOPER_PRACTICAL_TESTING_BOOK.md`: cách Backend Developer đọc một function, viết hai file Excel Test Scenario/Test Case và chuyển case quan trọng thành automated test khi cần.
10. `09_JOB_READY_ROADMAP.md`: project đã đạt mức nào và nên nâng cấp gì để đi phỏng vấn.

## Nhánh Frontend tùy chọn

Chỉ đọc sau khi đã hiểu API và Security:

- `10_TYPESCRIPT_FRONTEND_BEGINNER_BOOK.md`: JavaScript/TypeScript/React từ nền tảng.
- `11_FRONTEND_LEARNING_GUIDE.md`: cách đọc frontend đang gọi backend của project.

## Nhánh Docker và vận hành tùy chọn

Đọc sau khi đã chạy backend trực tiếp thành công:

- `12_DOCKER_BEGINNER_BOOK.md`: Docker từ số 0, image, container, volume, network và cách đóng gói project hiện tại.

## Nhánh kiến thức Backend bổ sung

Đọc sau khi đã nắm cuốn Java–Spring chính. Đây là phần kiến thức phỏng vấn/mở rộng, không đồng nghĩa source hiện tại đã triển khai Redis hoặc Kafka:

- `13_JAVA_BACKEND_ADVANCED_AND_DSA_BOOK.md`: JVM, memory, concurrency, Virtual Threads, Redis/cache/rate limit, Kafka/distributed systems và lộ trình DSA 16 ngày.

## Sổ tay tra cứu

- `NOTE.md`: câu trả lời ngắn cho các thắc mắc từng phát sinh khi đọc project. Dùng để tra cứu, không thay thế lộ trình chính và không phải bằng chứng rằng một công nghệ đã được triển khai.

## Bản đồ đối chiếu lộ trình Backend 16 ngày

| Ngày | Nội dung | Nơi học trong folder |
|---:|---|---|
| 1 | Java Core, OOP, SOLID, Maven, Git | `01` chương 3–4, 22; `12` chương 22 |
| 2 | Collections, Generic, Stream, Optional, Exception | `01` chương 5 và 23 |
| 3 | JVM, Memory, Concurrency, Java hiện đại | `13` chương 1–5 |
| 4 | SQL, PostgreSQL, thiết kế database | `01` chương 10 và 24; `04` |
| 5 | Index, Transaction, Isolation, Lock | `01` mục 10.8–10.9, 24.5–24.6; `04` |
| 6 | Network, HTTP, REST, Spring Core | `01` chương 6–7 và 25 |
| 7 | REST API sạch, DTO, Validation, Exception, Swagger | `01` chương 8–9, 11, 13; `05` |
| 8 | JPA, Hibernate, relationship, repository | `01` chương 10 và 26; `06` |
| 9 | Persistence Context, N+1, Transaction, Flyway | `01` mục 10.5–10.10 và 26; `04` |
| 10 | Spring Security, JWT, Refresh Token | `01` chương 14 và 26; `07` |
| 11 | Test Scenario, Test Case, JUnit, Mockito, MockMvc, Testcontainers | `14` để học quy trình thực tế; `01` chương 15 và `08` để học automation |
| 12 | Docker, Linux, Git workflow | `12` chương 1–22 |
| 13 | Redis, cache, rate limiting | `13` chương 6–7 |
| 14 | Kafka, microservices, distributed systems | `13` chương 8–10 |
| 15 | CI/CD, observability, system design, Kubernetes/cloud | `12` chương 23–25 |
| 16 | Phỏng vấn, portfolio và tổng ôn | `01` chương 21; `13` chương 15 |
| Xuyên suốt | DSA 60–80 bài | `13` chương 11–14 |

“Có nơi học” nghĩa folder đã có lý thuyết, code mẫu, trade-off và checklist. Nó không tự động nghĩa source đã tích hợp Testcontainers, Redis, Kafka, Kubernetes hoặc cloud; `09_JOB_READY_ROADMAP.md` ghi rõ phần triển khai thực tế còn thiếu.

### Ghi chú phiên bản sau kiểm duyệt ngày 05/09/2026

- File lộ trình Word nhắc Spring Boot 4.1.0 là bản stable, nhưng thông tin “bản mới nhất” thay đổi theo thời gian; tại ngày kiểm duyệt, tài liệu Spring đã liệt kê 4.1.1 và 3.5.16 đều là các dòng stable.
- Project và CV đang dùng Spring Boot 3, nên toàn bộ code/tài liệu trong folder bám chính xác `pom.xml`: Spring Boot 3.5.16. Kiến thức IoC, MVC, JPA, Security, REST và testing vẫn chuyển giao được, nhưng không được nói project đã chạy Spring Boot 4/Spring Framework 7.
- Java 25 hiện là LTS mới hơn, nhưng Java 21 vẫn là một bản LTS và là toolchain thật của project. Không cần đổi phiên bản chỉ để chạy theo chữ “mới nhất”; muốn nâng cấp phải kiểm tra compatibility, test và dependency.
- Khi phỏng vấn, phiên bản trong `pom.xml`, image Docker và source đang chạy có giá trị hơn con số “mới nhất” ghi trong một tài liệu tĩnh.

### Nguồn chính thức dùng để kiểm duyệt

- [Danh sách các dòng Spring Boot stable](https://docs.spring.io/spring-boot/)
- [Yêu cầu hệ thống Spring Boot 3.5.16](https://docs.spring.io/spring-boot/3.5/system-requirements.html)
- [Các bản Java SE LTS](https://www.oracle.com/java/technologies/)
- [Java SE 21 language changes](https://docs.oracle.com/en/java/javase/21/language/java-language-changes-summary.html)
- [Java SE 21 Virtual Threads](https://docs.oracle.com/en/java/javase/21/core/virtual-threads.html)
- [Spring Boot 3.5 testing](https://docs.spring.io/spring-boot/3.5/reference/testing/spring-boot-applications.html)
- [Spring Boot 3.5 Testcontainers](https://docs.spring.io/spring-boot/3.5/reference/testing/testcontainers.html)
- [Mockito 5.17: cấu hình instrumentation rõ ràng cho Java 21+](https://javadoc.io/static/org.mockito/mockito-core/5.17.0/org.mockito/org/mockito/Mockito.html#0.3)
- [PostgreSQL transaction isolation](https://www.postgresql.org/docs/15/transaction-iso.html)
- [Spring Data Redis drivers](https://docs.spring.io/spring-data/redis/reference/redis/drivers.html)
- [Apache Kafka design and delivery semantics](https://kafka.apache.org/41/design/design/)
- [Kubernetes liveness/readiness/startup probes](https://kubernetes.io/docs/concepts/workloads/pods/probes/)

## Cách học để không bị ngợp

Kết quả kiểm duyệt bổ sung ngày 05/09/2026:

- `backend/mvnw.cmd clean verify`: 40 test đạt, gồm unit, MVC slice và integration test trên H2; tạo JAR thành công.
- Chạy riêng 19 test của `IntegrationTest` với datasource trỏ tới PostgreSQL 15 tạm: tất cả đạt, Flyway V1–V5 chạy thành công.
- Chạy JAR với PostgreSQL thật và thử request HTTP đồng thời: hai lượt mua hàng tồn kho 1 cho kết quả 201/409 và kho còn 0; hai lượt hủy cùng đơn chỉ hoàn kho một lần; 5 lượt refresh cùng logout không để lại refresh token còn dùng được sau logout.
- Những kiểm tra PostgreSQL trên là kiểm chứng riêng cho lần review này, chưa phải Testcontainers/concurrency suite tự chạy trong CI. `09_JOB_READY_ROADMAP.md` vẫn giữ đúng phần cần nâng cấp.
- Các lỗi đã sửa gồm phần tử null trong Order.items, giới hạn giá theo schema, thứ tự khóa phiên/tồn kho, log validation lộ giá trị nhập và ví dụ MVC test thiếu cấu hình. Sách `14` có bộ 23 test case khởi đầu đã đồng bộ với validation mới.

Bạn có thể bắt đầu học theo lộ trình ở đầu file. Kết quả test xác nhận các trường hợp đã kiểm chứng, không có nghĩa hệ thống không thể còn lỗi hoặc đã đủ mọi yêu cầu production.

- Đọc một mục, sau đó mở đúng file Java được nhắc đến.
- Tự nói lại luồng bằng lời của mình trước khi xem tiếp.
- Với comment dài, đọc theo bốn câu hỏi: nó là gì, vì sao cần, chạy lúc nào, sai thì hậu quả gì.
- Khi gặp annotation lạ, tra `06_LIBRARY_USAGE_GUIDE.md` trước.
- Sau mỗi module, tự viết lại một chức năng tương tự và thêm ít nhất một test thành công, một test thất bại.
- Các ví dụ Redis/Kafka/Kubernetes trong sách bổ sung là kiến thức học; chỉ ghi “đã dùng trong project” sau khi bạn tự triển khai, chạy và test được.

## Quy ước của project

- Comment trong source ưu tiên giải thích quyết định nằm sát code.
- Tài liệu Markdown giữ phần lý thuyết dài, bảng so sánh và bài tập.
- `Role` là nhóm trách nhiệm; `Permission` là hành động cụ thể.
- `@Transactional` đảm bảo rollback, nhưng không tự giải quyết tranh chấp đồng thời.
- `LAZY` trì hoãn tải quan hệ, nhưng không tự động giải quyết N+1.
