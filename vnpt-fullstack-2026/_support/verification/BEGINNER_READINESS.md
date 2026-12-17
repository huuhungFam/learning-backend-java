# Rà cuối: đủ điều kiện bắt đầu tự học

Ngày 17/12/2026 · Course `vnpt-fullstack-2026-v1` · Rà nội dung, không đánh giá năng lực người học.

**Quyết định: chốt để bắt đầu học từ S00-L01 và xuất bản nhánh `vnpt-fullstack-2026` theo yêu cầu người học.** Người gần như bắt đầu lại đã có đường đọc, setup theo thời điểm, ví dụ có thể chạy, đề riêng và cách đối chiếu kết quả. Có thể làm từng phần qua file; khi cần review gửi bài thật. Không cần đợi AI giao từng câu để tự học.

## Cơ sở của quyết định

| Điều cần có cho tự học | Nội dung đã có và đã đối chiếu |
| --- | --- |
| Biết bắt đầu ở đâu, đặt source và nộp gì | [README](../../README.md) có5 bước đầu; [STUDY_GUIDE](../../STUDY_GUIDE.md) có mẫu ghi nhận, quy tắc fixture/ID thật và cách dùng TXT. |
| Ví dụ đầu không đòi biết phần sau | S00 giải thích compiler/JVM; S01 có ValuesDemo chỉ main/biến; array được giới thiệu tối thiểu trước vòng lặp; wrapper types/var được giải nghĩa trước các ví dụ dùng chúng. |
| Nối được lời giải thích với thực hành framework | [S07](../../walkthroughs/S07.md) dẫn entity/repository/transaction/migration và JPQL projection; [S09](../../walkthroughs/S09.md) có file hoàn chỉnh cho input/output/computed/router; [S10](../../walkthroughs/S10.md) có nguồn RxJS giả điều khiển response trước khi học HTTP testing. |
| Đề không thiếu đầu vào hoặc quy tắc chấm |115 bài có fixture, câu hỏi, bước làm, expected và biến thể sau nghỉ;345 mức gợi ý. Đối chiếu metadata/Markdown/catalog bằng validator, đọc lại các cổng và contract. |
| Hợp đồng không bắt người học đoán | [API](../../project/API_CONTRACT.md) quy định PATCH/null/no-op, Page/history, DTO auth, mốc version và404/409 theo scope; notes/booking/Color tách contract với Tickets. |
| Biết làm gì khi quên hoặc thiếu môi trường | Có hướng dẫn lỗi, gợi ý mở dần, chia bài nhiều buổi; chưa chạy khác sai. T chỉ xác nhận qua phần tự làm/recall sau nghỉ, không lấy mẫu tác giả làm tiến độ cá nhân. |

## Các lỗi và khoảng thiếu được sửa thêm trong lần rà này

- S00-L01 chỉ rõ thay thông điệp walkthrough trước lần chạy đầu; S01-L01 phân biệt output ban đầu và sau khi đổi count.
- S07-L03 dùng đúng file `V1__create_entries.sql`; S07-L04 ghi rõ method/flag nào người học cần tự viết, method nào có sẵn ở mẫu.
- S08-L07 dùng JSON hợp lệ nháy kép. S06-L05 công bố đầy đủ contract notes nhỏ thay vì để đoán endpoint/body/duplicate rule.
- Thêm ví dụ JPA projection hoàn chỉnh, dữ liệu giữ nguyên và query được đo bằng test; bổ sung ví dụ Angular input/output/router đầy đủ để không chỉ giao mục tiêu.
- S10-L04 mô phỏng response bằng Subject có hướng dẫn trước khi yêu cầu HttpTestingController ở L05, bỏ tiên quyết ngầm.
- Bổ sung DTO me/csrf và body login của Tickets; phân biệt response notes demo.

## Bằng chứng kiểm tra

[PUBLISH_CHECKS.json](PUBLISH_CHECKS.json) ghi kết quả cuối và hash source được kiểm. Tại lần rà này:

- JPA/Flyway/PostgreSQL Testcontainers: **7 test pass**, không failure/error/skipped, gồm projection so dữ liệu và số query;6 test ban đầu vẫn pass.
- Angular: ví dụ input/output/computed/router build production thành công; **2 test mới pass**, gồm đổi param khi tái dùng detail component và hai loại not-found. Các test form/HTTP mẫu đã có bằng chứng riêng ở lần rà1.1.
- ValuesDemo và demo RxJS được trích từ Markdown, compile/run và so output thật.
- Validator kiểm toàn bộ liên kết/anchor,115 brief,345 mức gợi ý,prerequisite/ID,metadata và mức đích catalog. Gói handoff được kiểm checksum,source và phạm vi bài làm.
- TXT/STATE/SESSION_LOG và560 file tham chiếu/bộ cũ giữ nguyên theo hash. Không tự giao bài, đánh giá hoặc ghi hoàn thành chặng.

## Giới hạn còn áp dụng

Chưa có một người mới học xuyên suốt toàn bộ bộ tài liệu để quan sát mọi chỗ có thể vướng. Đây là quyết định đủ điều kiện **bắt đầu học và tiếp tục theo từng chặng**, không phải chứng nhận mọi người sẽ tự hoàn thành mọi lab mà không cần hỏi thêm.

Full source Tickets là bài thực hành của người học, không được viết thay. Keycloak end-to-end,MySQL/Redis,Material,Compose/CI/restore và chuyên đề B/C chưa có đầy đủ bằng chứng runtime trong đợt này. Khi tới lab phải kiểm đúng phiên bản/môi trường và ghi kết quả thật; chúng không chặn buổi Java nền tảng. Không yêu cầu môi trường production,cloud trả phí hoặc mọi chuyên đề để công nhận tầng A.

Không cần mở thêm vòng chốt chỉ để bắt đầu S00. Nếu phát hiện thiếu quy tắc trong lúc học, làm rõ trước khi chấm và ôn đúng phần liên quan, không gán lỗi tài liệu thành lỗi của người học. Quyền commit/push lần này phục vụ xuất bản bộ tài liệu đã được yêu cầu, không tự mở quyền Git cho các buổi học sau.
