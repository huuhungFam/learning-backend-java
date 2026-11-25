# Kế hoạch 14 ngày với 4 đến 6 giờ mỗi ngày

Ngày học là mốc tương đối. Thời gian lõi bốn giờ theo [workflow](00_SETUP_AND_WORKFLOW.md); hai giờ còn lại dành cho bài mở rộng và ôn. Chẩn đoán ngày 1 có thể đổi nhịp độ, nhưng mọi thay đổi mục tiêu phải bàn với người học.

| Ngày | Trọng tâm | Đầu ra bắt buộc | Bài |
| --- | --- | --- | --- |
| 1 | Đầu vào, môi trường, luồng HTTP | Chẩn đoán và chạy test MyBatis, vẽ một request | [Ngày 01](days/day-01.md) |
| 2 | Java trong code thật | Giải thích object/DTO/constructor/exception | [Ngày 02](days/day-02.md) |
| 3 | SQL và MyBatis XML | Ghép method với SQL và kiểm chứng dữ liệu | [Ngày 03](days/day-03.md) |
| 4 | CRUD Category | Tự trace create/update/delete và kiểm lỗi | [Ngày 04](days/day-04.md) |
| 5 | Product, JOIN, filter và page | Kiểm COUNT/content bằng cùng bộ lọc | [Ngày 05](days/day-05.md) |
| 6 | Validation, lỗi và debug | Phân biệt 400/401/403/404/409 bằng thực nghiệm | [Ngày 06](days/day-06.md) |
| 7 | Customer và kiểm tra giữa chặng | Đọc ownership; tự làm một ticket catalog nhỏ | [Ngày 07](days/day-07.md) |
| 8 | Auth, quyền và refresh | Vẽ hai luồng xác thực; kiểm quyền/rotation | [Ngày 08](days/day-08.md) |
| 9 | Order, transaction, cạnh tranh | Kiểm rollback và giới hạn bằng chứng H2 | [Ngày 09](days/day-09.md) |
| 10 | Trạng thái, report và tổng hợp MyBatis | Hủy idempotent; hiểu tổng giá trị đơn DELIVERED đang tính | [Ngày 10](days/day-10.md) |
| 11 | JPA qua Category/Product | Chạy JDK 21; so sánh repository/entity với mapper | [Ngày 11](days/day-11.md) |
| 12 | JPA transaction, fetch và test | Tự viết test round trip Category; so query và Order | [Ngày 12](days/day-12.md) |
| 13 | Ticket tổng hợp | Tự thiết kế, code và test yêu cầu mới đã chốt | [Ngày 13](days/day-13.md) |
| 14 | Bài đánh giá cuối | Tự làm biến thể mới và bảo vệ cách làm | [Ngày 14](days/day-14.md) |

## Mốc tiến bộ

- Cuối ngày 4: theo được một CRUD; nếu vẫn chưa phân biệt object và DB, dùng bài Java/SQL nhỏ trước khi học nhiều module.
- Cuối ngày 7: tự sửa một luồng nhỏ với test; điểm chưa đạt được ghi rõ để ôn ngày 8–10.
- Cuối ngày 10: mục tiêu MyBatis cốt lõi mức 4. Nếu chưa đạt, ưu tiên bù phần yếu; có thể giảm độ rộng JPA sau khi bàn.
- Cuối ngày 12: JPA mức 3 ở phạm vi đã học; có thể đạt 4 ở CRUD nếu tự làm được. Không gán mức toàn bộ JPA từ hai ngày đọc.
- Cuối ngày 14: đánh giá từng kỹ năng, kết luận đạt/chưa đạt theo bằng chứng. Không tự đánh dấu hoàn thành theo lịch.

## Khi chỉ có bốn giờ hoặc nghỉ một ngày

Bỏ phần mở rộng trước. Ngày sau mở checkpoint gần nhất, ôn ngắn rồi tiếp tục; không ép hai ngày thành một buổi bằng cách đưa hết đáp án. Nếu cần giữ đúng hạn 14 ngày lịch, thống nhất giảm phạm vi, ghi phần dời lại và tiêu chí chưa đạt.
