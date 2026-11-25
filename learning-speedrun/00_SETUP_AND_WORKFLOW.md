# Setup và quy trình một buổi học

## 1. Chọn đúng repository và branch

Mở terminal PowerShell ở gốc repository. Lệnh kiểm tra không thay đổi file:

```powershell
Get-Location
git status --short --branch
git branch --show-current
```

Branch học ban đầu: `codex/java-backend-socratic-speedrun`. Nếu đang ở main, kiểm working tree sạch rồi chuyển sang branch đã có:

```powershell
git switch codex/java-backend-socratic-speedrun
```

Nếu máy mới chỉ có branch remote, sau khi thống nhất cập nhật repository:

```powershell
git fetch origin
git switch --track origin/codex/java-backend-socratic-speedrun
```

Chọn đúng trường hợp; không chạy cả hai cách liên tiếp. Nếu còn thay đổi chưa lưu, bàn cách giữ chúng theo [quy trình Git](07_GIT_AND_APPROVAL.md) trước khi chuyển. Trong STS, import từng `backend/pom.xml` dưới dạng Maven project; SourceTree mở gốc repository chung.

## 2. MyBatis dùng JDK 17

Từ gốc repo, chọn Java cho terminal hiện tại. Đổi đường dẫn nếu máy khác:

```powershell
$env:JAVA_HOME = 'C:\Program Files\Java\jdk-17'
$env:Path = "$env:JAVA_HOME\bin;$env:Path"
Set-Location '02-springboot-mybatis/backend'
.\mvnw.cmd --version
.\mvnw.cmd test
```

Maven phải báo Java 17; test H2 không cần Docker và không mở HTTP server. Bằng chứng cần lưu là phiên bản Java, kết quả test cuối và lỗi nếu có. Không coi việc đọc hướng dẫn là đã chạy thành công.

## 3. Mở API khi đến bài thực hành

Trong terminal backend MyBatis, sau khi đã bàn việc tạo dữ liệu local:

```powershell
docker compose up -d --wait
.\mvnw.cmd spring-boot:run
```

Giữ terminal này chạy; mở terminal khác để gọi API. Swagger: [localhost 8081](http://localhost:8081/swagger-ui/index.html). Health: [health](http://localhost:8081/actuator/health). PostgreSQL của MyBatis dùng cổng host 5433. Các lệnh login/tạo dữ liệu có sẵn trong [hướng dẫn API gốc](../02-springboot-mybatis/documents/05_API_PRACTICE_AND_TESTING.md); lấy ID thật từ response, không mặc định bằng 1.

Có thể kiểm tra GET public:

```powershell
Invoke-RestMethod -Uri 'http://localhost:8081/api/v1/categories?page=1&size=20'
```

Tạo/sửa/xóa catalog cần quyền CATALOG_WRITE. Nếu nhận 401/403, đọc token/quyền trước khi kết luận body sai. Không đưa token hoặc password vào checkpoint.

## 4. Khi sang JPA ngày 11

Mở terminal mới ở gốc repo để không lẫn JDK:

```powershell
$env:JAVA_HOME = 'C:\Program Files\Java\jdk-21'
$env:Path = "$env:JAVA_HOME\bin;$env:Path"
Set-Location '01-springboot-jpa/backend'
.\mvnw.cmd --version
.\mvnw.cmd test
```

JPA dùng API 8080 và PostgreSQL host 5432; xem [README JPA](../01-springboot-jpa/README.md) để chạy app. H2 test của hai project đều không cần DB Compose. Khi cần kiểm tra lock PostgreSQL của MyBatis, dùng JDK 17 và `.\mvnw.cmd verify -Ppostgres-it` trong backend MyBatis, với Docker đang chạy.

## 5. Chạy test đúng bài

Chạy trong backend tương ứng với JDK đã chọn. PowerShell truyền thuộc tính Maven trong dấu nháy:

| Backend | Bài | Lệnh |
| --- | --- | --- |
| MyBatis | CRUD Category | `.\mvnw.cmd "-Dtest=CategoryIntegrationTest" test` |
| MyBatis | Customer | `.\mvnw.cmd "-Dtest=CustomerIntegrationTest" test` |
| MyBatis | Auth | `.\mvnw.cmd "-Dtest=AuthIntegrationTest" test` |
| MyBatis | Order và filter Product có sẵn | `.\mvnw.cmd "-Dtest=OrderIntegrationTest" test` |
| JPA | Service Product/Order | `.\mvnw.cmd "-Dtest=ProductServiceTest,OrderServiceTest" test` |
| JPA | Integration hiện tại | `.\mvnw.cmd "-Dtest=IntegrationTest" test` |

Test filter Product MyBatis hiện nằm trong `OrderIntegrationTest.productFiltersAndSortAreControlled`; tên lớp không có nghĩa mọi test trong đó chỉ kiểm Order. Bài filter mới có thể tạo `ProductFilterIntegrationTest` riêng sau khi chốt phạm vi, chưa có file đó trong setup.

`test` chạy bộ mặc định H2. `verify -Ppostgres-it` của MyBatis chạy thêm Failsafe/PostgresSalesIT bằng PostgreSQL tạm qua Testcontainers; gồm các test Order kế thừa và ba test đồng thời, không phải mọi lượt đều là tình huống mới. Kết quả ở `target/surefire-reports` và `target/failsafe-reports` tương ứng. Không dùng `-DskipTests` làm bằng chứng bài học.

## 6. Một buổi bốn giờ lõi

| Thời lượng | Việc làm | Bằng chứng |
| --- | --- | --- |
| 20 phút | Nhớ lại buổi trước, không nhìn đáp án | Câu trả lời và chỗ quên |
| 40 phút | Theo request trong source, hỏi đáp từng câu | Luồng input/output tự viết |
| 70 phút | Tự làm bài nhỏ đã thống nhất | Code/diff hoặc request thực tế |
| 15 phút | Nghỉ | Không tính thêm nội dung |
| 60 phút | Kiểm thử, debug và sửa hiểu lầm | Test/API và trạng thái DB liên quan |
| 20 phút | Giải thích lại bằng lời của mình | Lập luận, trường hợp lỗi |
| 15 phút | Bàn và lưu checkpoint | Điểm có bằng chứng; việc tiếp theo |

Tổng 240 phút đã gồm nghỉ. Nếu học sáu giờ, thêm tối đa 120 phút: 15 phút nghỉ, 60 phút bài biến thể, 30 phút ôn và 15 phút ghi lại điều rút ra. Không lấy bài mở rộng để bù một kỹ năng lõi chưa hiểu.

## 7. Khi bị kẹt

- Sai Java: kiểm `mvnw --version`; mỗi terminal có JAVA_HOME riêng.
- Test xanh nhưng API không kết nối: test không khởi chạy server lâu dài; kiểm terminal chạy app.
- Cổng đã dùng: kiểm app nào đang chạy, chọn đúng 8081/8080; bàn trước khi dừng tiến trình.
- DB chưa sẵn sàng: xem trạng thái/log Compose; không xóa volume để chữa lỗi.
- Sai mapping: đối chiếu namespace, method id, @Param và resultMap.
- H2 xanh chưa chứng minh lock PostgreSQL: dùng đúng bài PostgreSQL ở ngày 9.

Mỗi lần báo lỗi, gửi lệnh, thư mục chạy, Java version và phần lỗi liên quan đã bỏ secret. AI phải đọc nguyên nhân trước khi đề xuất sửa.
