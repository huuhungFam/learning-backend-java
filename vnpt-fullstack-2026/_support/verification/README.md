# Bằng chứng kiểm chứng của người soạn

<a id="chot-hoc"></a>
## Kiểm tra trước khi học · 17/12/2026

So với `33c2e58`, giữ 135 bài và các điều kiện tiên quyết. Tầng A có 101 bài, kết thúc tại S13-L07. Các lần chạy dưới đây dùng dữ liệu giả và bản sao tạm của người soạn.

| Phần | Đã kiểm |
| --- | --- |
| S04–S05 | PostgreSQL 19.0 trả Chi cho truy vấn tìm tác giả chưa có sách. Hạng 1, 2, 3 thành 1, 2, 2 khi lọc. Sau ROLLBACK, cả hai dòng trở về giá trị ban đầu. JDBC với UTC đọc được `Java notes`. |
| S06 | Kiểm `openapi.yaml` bằng Swagger Parser. Chạy Boot với profile lab trên cổng 18082. Tên hợp lệ trả 201 và Blue, tên trắng trả 400. Hai dòng log khớp phương thức, đường dẫn, mã và có thời gian tính bằng ms. |
| S09–S10 | Tạo ứng dụng bằng Angular CLI 22.3.1, dùng lockfile mẫu. Build và test giao diện Color đạt 2/2. Thêm Compare, HTTP và interceptor, build và test đạt 4/4. Chạy riêng file HTTP đạt 2/2. |
| S07 và S13 | Cả 7 test JPA/JDBC gốc đạt. Trong bản sao ContainerJdbcTest, kiểm cổng động và thêm hai test cho SQLSTATE 23505 và dùng lại mã. Cả 4 test của lớp đã sửa đạt. |
| S15 | Trên Edge với Angular, Keycloak 26.8.3, keycloak-js 26.2.5 và API Boot 4.2.0, cả kiểm phiên và đăng nhập đều dùng `/callback`. Đọc API bằng reader trả 200, visitor trả 403. Cả hai đăng xuất được. |

Tạo realm bằng cấu hình thử nghiệm tương đương. Chưa kiểm từng thao tác trong giao diện quản trị, toàn bộ biến thể token hoặc dự án Tickets hoàn chỉnh. Các mục bên dưới ghi kết quả tại thời điểm kiểm tương ứng.

## Mở rộng tự chọn · 17/12/2026

Đối chiếu với `1535403`. Giữ nguyên 115 đề, TXT và mục catalog tương ứng, STATE và SESSION_LOG. Thêm 20 bài, tổng cộng 135 bài, 405 gợi ý, 23 chương kiến thức và 20 hướng dẫn theo chặng. Kiểm cấu trúc với `validate_course.py --initial` và kiểm mã băm, phạm vi TXT, tệp cấu hình của gói S19-L07. Đây là kiểm thử của người soạn.

| Mẫu cục bộ | Quan sát |
| --- | --- |
| S13-L08 | Đã thử cả hai thứ tự phát hành. Bản bad bị từ chối và quay về phiên bản trước. Bản v2 chứa nội dung v1 cũng bị từ chối. Dùng bản sao script với tên project Compose riêng. |
| S16-L05 | RabbitMQ với N7 N7 N8 cho notice 4 lượt giao, audit 3. Khi tắt giao lại, mỗi hàng có 3 lượt. Cả hai lần đều có 2 tác dụng mỗi hàng. |
| S17 | Maven verify qua một unit test. HTTP 200, 503, 200 cho ok=2, error=1. Đối chiếu trace cha/con, Prometheus và truy vấn qua nguồn Grafana. Khi API dừng, up về 0. Tạo bảng hai ô và đọc lại sau stop/start qua API Grafana. Hai bộ đếm tăng 3 và 2. Chưa thử thao tác bằng chuột trong giao diện. |
| S18 | Biên dịch, đọc bytecode và thấy HeapLab.allocate trong mẫu JFR. Chạy thử mỗi cấu hình rồi đo ba cặp với 16 20. Trung vị tổng thời gian Pause trên máy thử là 6,331 ms ở 32 MiB và 4,261 ms ở 64 MiB. Đây là số đo mẫu. Lần kiểm tra sau dùng jdb xác nhận hai khung có cùng đối tượng live. Đối chiếu tổng PowerShell bằng cách đọc riêng sáu log mới, thử cả tệp hợp lệ không có Pause. |
| S19 | Nginx chia 10 GET thành 5/5. Đã thử dừng từng backend, dừng proxy và phục hồi. Khi dừng cả hai backend, proxy còn chạy trả 504 trong lần thử, sau đó phục hồi được. Redis 8 Alpine tạm trả v6 với TTL còn 29 giây, sau đó khóa hết hạn. |

Chỉ chạy trên một máy với dữ liệu giả. Phiên nhiều API, độ trễ sao chép DB và tải Tickets là tình huống mô phỏng. Chưa triển khai cloud, cụm Redis hay hệ thống có tính sẵn sàng cao thực tế. [Chọn bài](../../ROADMAP.md#mo-rong).

## Lần rà soát nội dung tự học sau khi dọn nhánh

Đối chiếu với `37c3602` trên nhánh vnpt-fullstack-2026. Giữ 115 bài, 345 gợi ý, 20 chương và 17 hướng dẫn theo chặng. Theo số cụm ký tự tách bởi khoảng trắng trong Markdown, phần đề ngắn hơn khoảng 43%, phần kiến thức ngắn hơn khoảng 7%. Hướng dẫn thực hành dài hơn do thêm các bước còn thiếu. Các số này đo độ dài văn bản, không đo mức hiểu của người học.

- Kiểm tra tự động bằng `python vnpt-fullstack-2026/_support/tools/validate_course.py --initial` từ gốc kho khi mẫu nộp còn trống. Sau khi đã làm bài, bỏ `--initial`. Đã đối chiếu điều kiện tiên quyết, liên kết nội bộ, đích học, nội dung đề, đúng thứ tự ba gợi ý và các ID trong TXT.
- Chạy 13 ví dụ Java trong thư mục tạm, có đoạn cần thêm lớp hoặc main bao ngoài. Đã thử ví dụ kiểu Color của S09 và ví dụ RxJS Subject của S10. Kiểm các số đếm JOIN của S04-L05 trên SQLite, chưa chạy lại trên PostgreSQL trong lần rà này.
- Kiểm checksum và phạm vi TXT trong bốn gói thử gồm S00-L01, S15-L03 và hai cách chọn ở S14-L04. Đối chiếu 115 TXT, STATE và SESSION_LOG với bản trước, cùng nội dung.
- Chưa chạy lại toàn bộ lab tích hợp hoặc đánh giá trên người mới thực tế. Kết quả dưới đây được ghi tại thời điểm kiểm chứng từng mẫu.

## Lịch sử kiểm chứng

[Cây thư mục sau dọn nhánh](BRANCH_CLEANUP.md) · [Rà trước xuất bản](BEGINNER_READINESS.md) · [Kiểm tra lúc xuất bản](PUBLISH_CHECKS.json). Các báo cáo bảo toàn 560 file ghi thời điểm trước dọn nhánh.

Để chạy lại 2 test Angular: thực hiện các file Color/input/output/router trong walkthrough S09 tại workspace lab, copy [walkthrough-ui.spec.ts](walkthrough-ui.spec.ts) vào `src/app/`, chạy `npm.cmd test -- --watch=false`. Các import của spec dùng đúng tên file đã hướng dẫn; đây là test của tác giả, không là bài làm của người học. Mẫu JPA hiện hành có 7 test chạy bằng Wrapper trong examples/jpa-basics; báo cáo 6 test ở vòng trước là mốc lịch sử.

Ngày 17/12/2026 · Course `vnpt-fullstack-2026-v1`. Đây là fixture reading/notes nhỏ, không phải source lời giải dự án Tickets hoặc bài làm của người học. STATE/SESSION_LOG không nhận tiến độ từ các lần chạy này.

Phần bên dưới ghi snapshot1.0. Bản nội dung1.1 thêm walkthrough,bài cụ thể và mẫu JPA/Flyway/Testcontainers; xem [REVISION_REVIEW](REVISION_REVIEW.md) và [REVISION_CHECKS](REVISION_CHECKS.json). Không thay REPORT/SOURCE_HASHES cũ bằng kết quả mới để giữ lịch sử bằng chứng.

## Đã kiểm tra gì?

| Phạm vi | Kết quả |
| --- | --- |
| Project JUnit tối thiểu | 3 test hàm cộng số dương pass; không cần Spring runtime hoặc DB. |
| Backend mẫu Boot 4.2.0 | Maven verify pass, 3 test JUnit pass, application khởi động với PostgreSQL thật. |
| Angular 22 | Build production pass, 2 test TestBed/HTTP giả lập pass. |
| HTTP qua dev proxy | 17 assertion của runner gồm CSRF, login sai/đúng, đọc user, ghi/đọc DB, hai chủ sở hữu, logout/GET sau logout và kiểm hành trình browser. Một số assertion là helper lặp, không phải 17 tính năng độc lập. |
| Browser thật | Playwright headless Edge: chưa login → login bằng Angular HttpClient → reload vẫn có phiên → ghi note → logout → 401; các mutation có XSRF header, cookie phiên HttpOnly. |
| Code trong chương | 16 kiểm tra: Java/JS/TS, SQL reading_items, rollback có lỗi constraint và hai kết nối PostgreSQL cập nhật có điều kiện chỉ một bên thắng. |

Chi tiết có cấu trúc: [REPORT.json](REPORT.json). [SOURCE_HASHES.json](SOURCE_HASHES.json) ghi file snapshot backend/frontend. Không lưu raw token/cookie hay dữ liệu thật.

[Rà cuối](FINAL_REVIEW.md) và [kiểm checksum/phạm vi bàn giao](FINAL_CHECKS.json) ghi việc chốt bản tài liệu, không phải đánh giá người học.

## Chưa chứng minh điều gì?

Chưa có full source dự án Tickets, chưa chạy mọi bài của người học, chưa có bộ runtime kiểm mapping/fetch JPA đầy đủ, chưa triển khai MySQL/Redis/Keycloak/broker/Oracle/Kubernetes. Chương tương ứng phân biệt cơ chế/đoạn minh họa với project chạy độc lập; trước khi công bố một cấu hình runtime mới phải kiểm đúng mẫu/phiên bản của nó.

Mẫu backend dùng JDBC và schema.sql để kiểm HTTP/auth/DB trong phạm vi nhỏ, không phải chỉ dẫn thay migration Flyway của dự án JPA. Notes chỉ có owner read, không giả làm toàn bộ role/state machine của SPEC. Test browser trên headless Edge không chứng minh mọi browser hoặc production TLS.

## Vì sao có các lựa chọn cấu hình này?

- JVM mẫu chạy UTC để tránh lỗi tên zone bị DB image từ chối, không đổi timezone máy.
- Password mẫu được tạo bằng encoder có metadata `{bcrypt}` tương thích cơ chế xác thực đã chọn; không dùng hash thiếu metadata rồi tắt bảo vệ để login được.
- API entry point/access denied handler trả status trực tiếp để kiểm rõ 401/403; không biến lỗi filter thành redirect HTML khó đọc. Format Problem Details đầy đủ của Tickets là hợp đồng riêng.
- Lấy CSRF token lại sau login; cookie phiên và CSRF cookie có nhiệm vụ khác nhau. Playwright kiểm header tự thêm bởi Angular, không chỉ cookie jar của Python.
- Database trong container có nhãn/tên ngẫu nhiên của người soạn, dữ liệu giả và tự dọn đúng container sau test; không tác động database/project tham chiếu.

## Chạy lại snapshot khi đã thống nhất phạm vi

Cần JDK 21, Node/npm tương thích, Docker server, trình duyệt Edge cài sẵn cho kiểm browser và mạng để tải dependency/image lần đầu. Không tự cài trình duyệt hay đổi system setting. Port mẫu 18181/18182/55439 cần trống. Không chạy runner khi các port này thuộc dịch vụ khác.

Từ gốc repo, build backend bằng Wrapper, rồi cài frontend và chạy runner:

```powershell
Set-Location vnpt-fullstack-2026/_support/verification/smoke-backend
.\mvnw.cmd verify
Set-Location ../author-frontend
npm.cmd ci
Set-Location ..
python run_author_checks.py
```

Runner khởi động process/container riêng, kiểm, dừng đúng tài nguyên của nó và ghi kết quả local; không cập nhật REPORT đã đóng băng hoặc STATE. Đọc code trước khi chạy nếu đang dùng môi trường khác. Kết quả mới không tự thay thế snapshot cũ: ghi ngày, version và chênh lệch.
