# Setup và cách dùng 5 đến 7 giờ mỗi ngày

## Mở đúng branch và project

Từ gốc repo kiểm tra:

```powershell
git status --short --branch
git branch --show-current
```

Branch bộ học là `codex/java-backend-socratic-speedrun`. Nếu đang ở main và working tree sạch, chuyển bằng `git switch codex/java-backend-socratic-speedrun`. Nếu chỉ có branch remote, xem [quy trình Git](_support/references/GIT_WORKFLOW.md). Không chuyển khi còn thay đổi chưa được giữ lại.

STS import từng `backend/pom.xml`; SourceTree mở gốc repo. Không tạo repository Git lồng trong backend.

## MyBatis dùng Java 17

Từ gốc repo trong PowerShell, đổi đường dẫn JDK nếu máy khác:

```powershell
$env:JAVA_HOME = 'C:\Program Files\Java\jdk-17'
$env:Path = "$env:JAVA_HOME\bin;$env:Path"
Set-Location '02-springboot-mybatis/backend'
.\mvnw.cmd --version
.\mvnw.cmd test
```

Phải thấy Java 17. Test mặc định dùng H2, không cần Docker và không giữ server HTTP để gọi API. Build/test/đóng gói bằng `.\mvnw.cmd verify`.

Khi đã chốt chạy app và tạo dữ liệu học:

```powershell
docker compose up -d --wait
if ($LASTEXITCODE -ne 0) { throw 'DB chưa sẵn sàng: kiểm Docker Desktop/Engine trước khi chạy app.' }
.\mvnw.cmd spring-boot:run
```

Giữ terminal chạy app, mở terminal khác để gọi API. [Swagger MyBatis](http://localhost:8081/swagger-ui/index.html), [health](http://localhost:8081/actuator/health). DB host 5433. Lệnh login và JSON thật xem [thực hành API gốc](../../02-springboot-mybatis/documents/05_API_PRACTICE_AND_TESTING.md); không lưu token vào bài nộp.

## JPA dùng Java 21 từ ngày 20

Mở terminal mới ở gốc repo:

```powershell
$env:JAVA_HOME = 'C:\Program Files\Java\jdk-21'
$env:Path = "$env:JAVA_HOME\bin;$env:Path"
Set-Location '01-springboot-jpa/backend'
.\mvnw.cmd --version
.\mvnw.cmd test
```

API JPA dùng 8080, DB host 5432. Đọc [README JPA](../../01-springboot-jpa/README.md) trước khi chạy app. Hai project không dùng chung token hoặc giả định cùng JSON.

## Chạy đúng vòng kiểm tra

| Nơi chạy | Lệnh | Bằng chứng |
| --- | --- | --- |
| Backend MyBatis | `.\mvnw.cmd "-Dtest=CategoryIntegrationTest" test` | CRUD/mapping H2 |
| Backend MyBatis | `.\mvnw.cmd "-Dtest=AuthIntegrationTest,OrderIntegrationTest" test` | Auth/Order H2 |
| Backend JPA | `.\mvnw.cmd "-Dtest=IntegrationTest" test` | HTTP -> DB H2 |
| Backend MyBatis, có Docker | `.\mvnw.cmd verify -Ppostgres-it` | Thêm PostgreSQL tạm và concurrency |
| Backend mỗi project | `.\mvnw.cmd verify` | Test mặc định và đóng gói |

Nếu chưa có Docker, bài SQL đầu tuần có [cách chạy H2 shell riêng](_support/03_DATABASE_LABS.md#cách-a-h2-khi-chưa-có-docker), không cần chạy server hay dùng DB ứng dụng.

Surefire ghi ở `target/surefire-reports`; PostgreSQL IT ở `target/failsafe-reports`. Nếu Docker chưa hoạt động, ghi phần PostgreSQL chưa xác minh; không xóa volume hoặc báo H2 chứng minh lock PostgreSQL.

## Năm giờ lõi đã gồm nghỉ

| Phút | Hoạt động | Đầu ra |
| --- | --- | --- |
| 20 | Tự nhớ lại bài trước | Trả lời trước khi mở ví dụ |
| 50 | Kiến thức mới + đọc source | Một sơ đồ hoặc dự đoán |
| 130 | Tự code/query/lab đã chốt | File, query hoặc request thực tế |
| 50 | Test, debug, kiểm kết quả | Expected so với Actual |
| 20 | Giải thích lại và bàn checkpoint | Cơ chế và chỗ còn yếu |
| 30 | Nghỉ xen kẽ | Đã nằm trong 300 phút |

Expected là kết quả mong đợi được viết trước khi chạy; Actual là kết quả thực tế sau khi chạy. Ví dụ bài lọc còn hàng: dự đoán ID nào sẽ xuất hiện rồi so với response, thay vì chỉ nhìn status 200.

Nếu học bảy giờ, thêm 60 phút bài biến thể, 30 phút Java/SQL phỏng vấn, 15 phút đọc README tiếng Anh hoặc demo và 15 phút nghỉ. Không tự tăng số chủ đề khi phần lõi còn chưa làm được.

Nếu học sáu giờ, chọn khoảng một giờ từ phần bổ sung trên, có nghỉ; ưu tiên điểm còn yếu. Trong 20 phút nhớ lại, luân phiên bài Java nhỏ, query SQL hoặc tình huống HTTP đã học theo [nhịp ôn](_support/08_MEMORY_AND_REVIEW.md#ôn-trong-phần-thời-gian-đã-có). Ngày 1 dùng phần này cho chẩn đoán vì chưa có bài cũ. Chủ đề mới cần được giải thích trước khi giao bài áp dụng.

Ngày 7/14/21 dùng phần thực hành để kiểm mốc; ngày 30 dùng [khung thi sáu giờ](_support/06_FINAL_EXAM.md), không cộng hai lịch vào nhau. Một ngày không đủ thì ghi phần dở và bàn nhịp độ, không chấm đạt vì hết lịch.

## Khi bị kẹt

Báo lệnh, thư mục chạy, Java version và phần lỗi liên quan đã bỏ secret. Kiểm mạng theo [lab mạng](_support/04_NETWORK_LABS.md), DB theo [lab DB](_support/03_DATABASE_LABS.md). Bàn trước khi dừng tiến trình, đổi config hoặc chạy thao tác ghi.

Để học qua file, mở [đề ngày hiện tại](days/README.md) và [TXT cùng ngày](answers/README.md). Khi app cần PostgreSQL, kiểm Docker Engine đang chạy và service postgres healthy trước; test H2 xanh không tự bật server/API hoặc PostgreSQL.
