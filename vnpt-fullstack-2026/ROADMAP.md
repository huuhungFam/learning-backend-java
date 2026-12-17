# Roadmap không hạn thời gian

[Kế hoạch đã chốt](PLAN.md) là lý do thiết kế; [catalog](CATALOG.md) là đường tới từng bài. Chặng không phải tuần; một bài/cổng có thể chia nhiều buổi. Không có lịch học bù.

## Đường chính và đường mở rộng

- **A:** S00–S13 cho nền Java/Spring/PostgreSQL/Angular, quyền tài nguyên, test và chạy lại.
- **B:** MySQL/hiệu năng/Redis ở S14, IAM ở S15, khóa và timeout S12-L06/L07, phát hành cục bộ S13-L08. Hoàn thành từng cụm bằng bằng chứng riêng.
- **C:** S16 cùng chuyên đề Oracle/legacy; chọn một nhu cầu, không nợ toàn bộ danh sách.
- **D** gồm ba chặng nâng cao tự chọn, độc lập với C. Chỉ mở khi có câu hỏi muốn giải quyết.

## Các chặng

| Chặng | Trọng tâm | Cổng/đích |
| --- | --- | --- |
| S00 | Làm quen với chương trình | [S00-L04](lessons/S00-L04.md), tầng A |
| S01 | Java cơ bản | [S01-L08](lessons/S01-L08.md), tầng A |
| S02 | OOP và quy tắc object | [S02-L09](lessons/S02-L09.md), tầng A |
| S03 | Collection, API và DSA | [S03-L10](lessons/S03-L10.md), tầng A |
| S04 | SQL và PostgreSQL | [S04-L09](lessons/S04-L09.md), tầng A |
| S05 | HTTP và JDBC | [S05-L06](lessons/S05-L06.md), tầng A |
| S06 | Spring và REST | [S06-L08](lessons/S06-L08.md), tầng A |
| S07 | JPA và transaction | [S07-L07](lessons/S07-L07.md), tầng A |
| S08 | Web nền tảng | [S08-L08](lessons/S08-L08.md), tầng A |
| S09 | TypeScript và Angular nền | [S09-L08](lessons/S09-L08.md), tầng A |
| S10 | Angular tích hợp | [S10-L06](lessons/S10-L06.md), tầng A |
| S11 | Security nền tảng | [S11-L06](lessons/S11-L06.md), tầng A |
| S12 | Thiết kế và đồng thời | [S12-L05](lessons/S12-L05.md), tầng A |
| S13 | Đóng gói và vận hành | [S13-L07](lessons/S13-L07.md), tầng A |
| S14 | Củng cố DB và cache | [S14-L04](lessons/S14-L04.md), tầng B |
| S15 | Token và IAM | [S15-L04](lessons/S15-L04.md), tầng B |
| S16 | Chuyên đề theo hướng | [S16-L04](lessons/S16-L04.md), tầng C |
| S17 | Giám sát và truy vết | [S17-L05](lessons/S17-L05.md), tầng D |
| S18 | JVM và hiệu năng | [S18-L06](lessons/S18-L06.md), tầng D |
| S19 | Mở rộng và thiết kế hệ thống | [S19-L07](lessons/S19-L07.md), tầng D |

<a id="chon"></a>
## Chọn phần củng cố

Sau [S12-L05](lessons/S12-L05.md), tuyến A đi thẳng đến [S13-L01](lessons/S13-L01.md). Hai bài [khóa DB](lessons/S12-L06.md) và [timeout](lessons/S12-L07.md) thuộc B.

- S14 có ba lựa chọn độc lập gồm [MySQL](lessons/S14-L01.md), [đo hiệu năng](lessons/S14-L02.md) và [Redis](lessons/S14-L03.md). Sau một hay nhiều cụm, [tổng kết phần đã chọn](lessons/S14-L04.md).
- Có thể học [IAM](lessons/S15-L01.md) khi đủ tiên quyết ghi trong bài, kể cả khi bỏ qua S14.
- [Chuyên đề C](lessons/S16-L01.md) bắt đầu sau S13, tùy mục tiêu.

<a id="mo-rong"></a>
## Chọn bài mở rộng khi cần

**Bạn có thể dừng ở S13-L07.** Các bài dưới đây không thay đổi tiêu chí của tầng A. Nếu muốn học thêm, chọn một dòng, đọc ví dụ rồi thử trên bản sao riêng. Mỗi buổi tập trung một câu hỏi. [Sơ đồ Support Desk](project/ARCHITECTURE.md) cho thấy mỗi phần giải quyết vấn đề gì.

| Câu hỏi | Bắt đầu khi nào? | Kết quả có thể tự kiểm |
| --- | --- | --- |
| Bản mới hỏng, làm sao quay lại? | Sau S13-L07 → [S13-L08](lessons/S13-L08.md) · B | Trang cũ hoạt động và lần phát hành lỗi vẫn được báo |
| Tin đến hai lần có gây tác dụng hai lần? | Sau S16-L02 → [S16-L05](lessons/S16-L05.md) · C | Đếm lượt giao và tác dụng trên hai hàng đợi RabbitMQ |
| API còn chạy nhưng trả lỗi ở đâu? | Sau S13-L07 → [S17-L01](lessons/S17-L01.md) · D, 5 bài | Đối chiếu log, số đo và dấu vết của một yêu cầu |
| Java giữ bộ nhớ ở đâu, nên chỉnh gì? | Sau S12-L03 → [S18-L01](lessons/S18-L01.md) · D, 6 bài | Đọc GC log, JFR và so hai cấu hình bằng JDK 21 |
| Nếu một máy dừng thì sao? | Sau S13-L07 → [S19-L01](lessons/S19-L01.md) · D, 7 bài | Tính tải, thử Nginx, giải thích thiết kế khi có lỗi |

**S19 có hai nhánh sau L01.** Học nhánh nào trước cũng được.

- Cân tải và phiên đi theo [L02](lessons/S19-L02.md) → [L03](lessons/S19-L03.md) → [L04](lessons/S19-L04.md). L04 cần S11-L06.
- Bản sao dữ liệu bắt đầu ở [L05](lessons/S19-L05.md) khi đã học S12-L04. Chỉ chọn thêm [L06 về cache](lessons/S19-L06.md) nếu đã học S14-L03.

Xong L04 và L05 là đủ để làm [L07](lessons/S19-L07.md). Có thể chia bài thiết kế thành ba buổi theo ba phần trong đề.

## Cách chuyển tiếp

Đọc prerequisite trực tiếp trong catalog và bài liên quan; gate áp dụng cụm đã học, không thêm bài thi nhiều giờ. Review chỉ phần đã nộp; nếu một quy tắc dữ liệu/quyền chưa đúng thì ôn phần đó, không bù bằng giao diện hoặc tiếng Anh. Xác nhận độc lập bằng biến thể sau nghỉ theo GRADING_GUIDE.

Khi nghỉ lâu: mở STATE, giữ điểm đang dở, thử một thao tác quen thuộc rồi ôn đúng phần quên. Không tự mở chẩn đoán hoặc đặt lại tiến độ. Tạo/mở tài liệu không phải tiến độ học.

Các bài chuyển bối cảnh mặc định xuất hiện trong mục RECALL và các cổng: sách, hàng hóa, đặt chỗ, ghi chú riêng. Chúng kiểm cơ chế đã học, không tạo thêm dự án lớn.
