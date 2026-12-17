# Java Fullstack hướng VNPT — bắt đầu lại từ nền

Bộ học mới dùng Java 21, Spring Boot/JPA, PostgreSQL và Angular/TypeScript, sau đó củng cố MySQL, Redis và IAM. Không hạn thời gian, không yêu cầu nhớ lại mọi kiến thức cũ trước khi bắt đầu. Mỗi bài có thể chia nhiều buổi.

## Buổi đầu

1. Đọc [cách học](STUDY_GUIDE.md) và mở [S00-L01 — Chạy chương trình đầu tiên](lessons/S00-L01.md).
2. Chuẩn bị [JDK 21, editor và PowerShell](_support/ENVIRONMENT.md#cài-công-cụ-khi-cần). Làm theo [ví dụ Hello](walkthroughs/S00.md#part-1) trong thư mục thực hành riêng. Các công cụ khác để sau.
3. Đổi thông điệp theo đề và ghi kết quả vào [TXT S00-L01](answers/S00-L01.txt). Xem [mẫu ghi bài](STUDY_GUIDE.md#mẫu-trình-bày-một-bài-đã-chạy) nếu cần. Để phần ôn sau nghỉ cho lượt sau.

Bạn có thể tự làm theo từng chặng rồi gửi nhiều bài để chấm. Khi quay lại, mở [mục lục](CATALOG.md) hoặc [tiến độ đã lưu](_support/STATE.md).

## Bạn có gì trong bộ này?

- [Kiến thức bắt đầu từ đâu](knowledge/00-start-here.md): cách dùng bài, chương tham khảo và trợ giúp.
- [Roadmap](ROADMAP.md) và [catalog từng bài](CATALOG.md): 20 chặng, 135 bài, điều kiện tiên quyết và mức đích.
- `knowledge/`: diễn giải tiếng Việt, ví dụ, lỗi thường gặp và nguồn ngoài theo chủ đề. Chỉ đọc đoạn bài đang dẫn tới.
- [Hướng dẫn thực hành cho 20 chặng](walkthroughs/README.md): file cần tạo, cách chạy, kết quả, giải thích cơ chế và chẩn đoán lỗi. Ví dụ để học có hỗ trợ; đề/RECALL dùng dữ liệu hoặc yêu cầu khác.
- `lessons/` và `answers/`: đề riêng, TXT trống riêng. `reviews/` dùng cho nhận xét, không sửa bài gốc khi chấm.
- [Dự án mô phỏng](project/SPEC.md), [hợp đồng API](project/API_CONTRACT.md), [mốc sản phẩm](project/MILESTONES.md): xây dần một hệ thống hỗ trợ nhỏ; chưa có lời giải source cho bài tập.
- [Quy ước mọi AI](PROMPT.md), [trạng thái mới](_support/STATE.md), [cách đánh giá](_support/GRADING_GUIDE.md).
- [Môi trường](_support/ENVIRONMENT.md), [phiên bản](_support/STACK_VERSIONS.md), [nguồn](_support/SOURCES.md) và [bằng chứng kiểm chứng tài liệu](_support/verification/README.md).

## Bốn tầng, một tuyến chính

| Tầng | Bạn học gì? | Khi nào dừng/đi tiếp? |
| --- | --- | --- |
| A — S00–S13 | Java, SQL/web, Spring/JPA, frontend, quyền tài nguyên, test và chạy lại | Có bằng chứng tự làm theo cụm, cùng biến thể sau nghỉ. Dừng ở S13-L07. S12-L06/L07 và S13-L08 là B. |
| B — củng cố | MySQL/hiệu năng/Redis ở S14, IAM ở S15, khóa, timeout và phát hành cục bộ | Chọn cụm để tiếp tục stack; ghi riêng bằng chứng từng cụm. |
| C — chọn theo hướng | Messaging và RabbitMQ, cloud, Oracle/legacy, Kubernetes | Học khi có bài toán/nhu cầu rõ; không phải phần nợ để công nhận nền Fullstack. |
| D — nâng cao tự chọn | Giám sát (S17), JVM (S18), thiết kế hệ thống (S19) | Chọn từng chặng theo nhu cầu. Có thể bỏ qua toàn bộ tầng D. |

[Support Desk qua năm bước](project/ARCHITECTURE.md) · [Chọn bài mở rộng](ROADMAP.md#mo-rong)

G/H/T trong catalog là đích giải thích/thực hành có hướng dẫn/tự làm, chưa phải mức của bạn. Tạo bộ tài liệu không có nghĩa bạn đã được chấm hoặc đạt một chặng.

## Phạm vi và tình trạng kiểm chứng

Nội dung, bài và tiến độ của bộ này được viết mới, không kế thừa bài làm/điểm của `learning-path/` hoặc bộ 30 ngày. Hai project tham chiếu giữ nguyên trên nhánh này. Các bộ học cũ nằm ở [nhánh gốc trên GitHub](https://github.com/huuhungFam/learning-backend-java/tree/607e68abaf95a905c0823989bdcafa085be98909), đã bỏ khỏi cây file nhánh mới. Các bài SQL/code được thực hành ở vùng riêng đã thống nhất khi đến buổi; không chạy vào DB/source cũ.

Xem [phạm vi ví dụ đã chạy](_support/verification/BEGINNER_READINESS.md) và [các lần kiểm chứng](_support/verification/README.md) khi cần đối chiếu. Kết quả của người soạn tách riêng với bài làm của bạn.

## Lần sau yêu cầu thế nào?

```text
Đọc PROMPT và STATE của vnpt-fullstack-2026. Giúp tôi học bài hiện tại, từng bước.
Chấm S01-L03, chỉ phần tôi đã nộp. Không sửa đáp án.
Chấm và lưu tiến độ S01-L03, ghi rõ phần chưa chạy và trợ giúp đã dùng.
Giải thích một đoạn trong knowledge, chưa mở quiz.
Xuất gói bàn giao cho bài hiện tại.
```

Khi bàn giao AI ngoài máy, gửi nội dung thật hoặc [gói xuất](_support/HANDOFF.md); đường dẫn máy không tự cho AI khác quyền đọc file. [Kế hoạch và lịch sử quyết định](PLAN.md) được giữ để đối chiếu, không phải tài liệu phải đọc hết trước buổi đầu.
