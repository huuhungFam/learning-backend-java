# Roadmap không hạn thời gian

[Kế hoạch đã chốt](PLAN.md) là lý do thiết kế; [catalog](CATALOG.md) là đường tới từng bài. Chặng không phải tuần; một bài/cổng có thể chia nhiều buổi. Không có lịch học bù.

## Đường chính và đường mở rộng

- **A:** S00–S13 cho nền Java/Spring/PostgreSQL/Angular, quyền tài nguyên, test và chạy lại.
- **B:** MySQL/hiệu năng/Redis ở S14, IAM ở S15, JVM/đồng thời nâng sâu S12-L06/L07. Hoàn thành từng cụm bằng bằng chứng riêng.
- **C:** S16 cùng chuyên đề Oracle/legacy; chọn một nhu cầu, không nợ toàn bộ danh sách.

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

<a id="chon"></a>
## Chọn phần củng cố

Sau [S12-L05](lessons/S12-L05.md), tuyến A đi thẳng đến [S13-L01](lessons/S13-L01.md). Hai bài [khóa DB](lessons/S12-L06.md) và [timeout](lessons/S12-L07.md) thuộc B.

- S14 có ba lựa chọn độc lập gồm [MySQL](lessons/S14-L01.md), [đo hiệu năng](lessons/S14-L02.md) và [Redis](lessons/S14-L03.md). Sau một hay nhiều cụm, [tổng kết phần đã chọn](lessons/S14-L04.md).
- Có thể học [IAM](lessons/S15-L01.md) khi đủ tiên quyết ghi trong bài, kể cả khi bỏ qua S14.
- [Chuyên đề C](lessons/S16-L01.md) bắt đầu sau S13, tùy mục tiêu.

## Cách chuyển tiếp

Đọc prerequisite trực tiếp trong catalog và bài liên quan; gate áp dụng cụm đã học, không thêm bài thi nhiều giờ. Review chỉ phần đã nộp; nếu một quy tắc dữ liệu/quyền chưa đúng thì ôn phần đó, không bù bằng giao diện hoặc tiếng Anh. Xác nhận độc lập bằng biến thể sau nghỉ theo GRADING_GUIDE.

Khi nghỉ lâu: mở STATE, giữ điểm đang dở, thử một thao tác quen thuộc rồi ôn đúng phần quên. Không tự mở chẩn đoán hoặc đặt lại tiến độ. Tạo/mở tài liệu không phải tiến độ học.

Các bài chuyển bối cảnh mặc định xuất hiện trong mục RECALL và các cổng: sách, hàng hóa, đặt chỗ, ghi chú riêng. Chúng kiểm cơ chế đã học, không tạo thêm dự án lớn.
