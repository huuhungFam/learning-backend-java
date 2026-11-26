# Ví dụ để hiểu và cách ôn

Dùng cùng cửa hàng bán sách, mỗi lần đổi một điều kiện rồi dự đoán. Gia sư chỉ mở ví dụ sau chẩn đoán hoặc lần tự thử, không gửi đáp án trước câu kiểm tra nhớ lại.

## Mở theo chủ đề chứ không theo ngày cũ

[Ví dụ 14 ngày](../08_EXAMPLES_AND_MEMORY.md) là thư viện theo chủ đề. Nhãn ngày ở đó thuộc lịch cũ; tiến độ hiện tại xem [lịch 30 ngày](01_PLAN_30_DAYS.md). Ví dụ object/SQL/HTTP/MyBatis/Auth/Order/JPA vẫn dùng được khi tới đúng chủ đề.

## Các cặp cần phân biệt

| Cặp | Câu gợi nhớ | Tình huống tự thử |
| --- | --- | --- |
| Object / DB | Tờ nháp khác sổ kho đã lưu | Chỉ setter có làm MyBatis UPDATE không? |
| Generated key / affected rows | ID mới khác số dòng vừa ghi | Insert một dòng ID 42 trả gì? |
| Validation / constraint | Soát phiếu khác ràng buộc sổ kho | Request hợp lệ nhưng mã trùng xử lý ở đâu? |
| Content / COUNT | Trang đang xem khác cả tập lọc | size=2 có 5 kết quả thì trang 3 thế nào? |
| Transaction / lock | Chốt một lượt ghi khác phối hợp nhiều người ghi | Có transaction đã đủ ngăn bán vượt kho chưa? |
| Access / refresh | Gọi việc khác xin thẻ mới | Token cũ sau rotation dùng ở đâu? |
| User / Customer | Danh tính đăng nhập khác hồ sơ mua hàng | Biết ID có phải là chủ không? |
| TCP / HTTP | Mở được cửa khác làm đúng việc | Port mở nhưng API 404 thì kiểm gì? |
| Host / container localhost | Đứng ở đâu thì localhost ở đó | App trong container dùng localhost:5433 có đúng không? |
| CORS / authorization | Browser đọc response khác quyền nghiệp vụ | Postman được có chứng minh browser được không? |
| H2 / PostgreSQL | Logic nhanh khác bằng chứng DB thật | Test H2 có chứng minh plan PostgreSQL không? |
| JPA managed / detached | Có theo dõi thay đổi phải đúng trạng thái | Setter trên detached entity đã commit chưa? |

Mỗi câu nhớ cần điều kiện trong source; không dùng khẩu quyết thay cơ chế. Snapshot giữ giá lúc mua; rollback DB không tự hoàn tác email đã gửi; LAZY không tự chữa N+1.

## Ôn trong phần thời gian đã có

Cuối buổi: đóng ví dụ, kể lại 2–3 câu, nêu một cặp dễ nhầm và dự đoán với dữ liệu mới. Đầu buổi sau: trả lời một tình huống trước khi xem ghi chú. Các mốc 7/14/21/30 dùng bài mới, không chỉ hỏi lại đúng câu vừa học.

Lần vừa đọc ví dụ là có hỗ trợ. Câu nhớ người học tự diễn đạt và lỗi thực tế chỉ được ghi khi có thật; không tự chấm “nhớ lâu” từ việc gật đầu.
