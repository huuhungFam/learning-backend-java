# Kỹ năng và tiêu chí sẵn sàng ứng tuyển

## Mức và phạm vi

Chưa đánh giá khác 0. Mức 0: chưa nhận biết; 1: biết tên/vai trò; 2: theo được ví dụ; 3: làm có gợi ý; 4: tự làm, giải thích và kiểm chứng một tình huống mới trong phạm vi; 5: dạy lại và xử lý phản ví dụ.

Nâng mức cần hai kiểm tra độc lập, có một lần tự nhớ sau quãng khác. Tra cú pháp/API trong bài code khác nhận gợi ý logic. Đừng gán mức cả framework từ một CRUD. Khi ôn sai, kiểm lại tình huống tương đương trước khi đổi mức.

| ID | Phạm vi đợt này | Mục tiêu |
| --- | --- | --- |
| JAVA | OOP, Collections, exception, equals/hashCode trong bài thật | 4 |
| DSA | Chuỗi/List/Map/Set, chọn cấu trúc, Big O cơ bản | 3 |
| SQL | JOIN, NULL, GROUP BY/HAVING, filter/COUNT/page | 4 |
| DB | PK/FK/UNIQUE/CHECK, quan hệ, migration, index/EXPLAIN | 3 |
| NET | URL, DNS, TCP/TLS, port, HTTP, timeout, CORS | 3 |
| SPRING | DI, controller/service, DTO, validation và lỗi | 4 |
| MYBATIS | Mapper/XML/bind/resultMap/generated key | 4 |
| AUTH | Login/JWT/refresh, permission và ownership | 4 |
| TX | Rollback, lock, isolation cơ bản, trạng thái đơn | 3 |
| JPA | CRUD/entity/repository/transaction/fetch đã học | 3 |
| TEST | Tự viết assertion, unit/integration, debug failure | 4 |
| DELIVERY | Git, README, cấu hình, Docker và demo phần tự làm | 3 |

TX ở mức 3 là mục tiêu tối thiểu của tháng, không được báo kiểm chứng lock PostgreSQL nếu chỉ chạy H2.

## Ngày 7

Không mở mẫu: viết một bài Java xử lý danh sách và hai query JOIN/GROUP BY trên fixture. Giải thích PK/FK và một request HTTP. Nếu phải chép logic, dùng phần mở rộng ngày 8–10 bù nền trước khi thêm yêu cầu.

## Ngày 14

Tự thực hiện ticket catalog nhỏ khác ví dụ vừa học, với validation, SQL bind và test thành công/thất bại. Giải thích COUNT/content và một lỗi HTTP. Thiếu nền thì giảm bài mở rộng, không lùi mọi kiểm tra đến cuối tháng.

## Ngày 21

Giải thích auth/ownership và rollback; theo một CRUD JPA tương ứng. Làm một tình huống DB và một lỗi mạng không nhìn lời giải. Ghi riêng PostgreSQL đã chạy hoặc chưa chạy.

## Cách dùng kết quả mốc

Ghi rõ một việc đã tự làm và một việc còn cần gợi ý, không chỉ một con số. Dành thời gian còn lại của buổi để làm lại một biến thể nhỏ. Nếu chưa đạt phần lõi, bàn phân bổ 30–45 phút ở buổi kế tiếp để bù và giảm khối lượng mới tương ứng. Không biến mốc thành lý do tự tăng giờ hoặc tự bỏ cả phần Java/SQL.

## Ngày 30

Dùng [bài thi](06_FINAL_EXAM.md) và [rubric 100 điểm](07_EXAM_RUBRIC.md). Điểm tổng không được che phần backend/SQL/test bị hụt hoặc lỗ hổng quyền nghiêm trọng. Kết luận là mức sẵn sàng ứng tuyển theo phạm vi đã kiểm, không phải chứng chỉ hoặc cam kết tuyển dụng.
