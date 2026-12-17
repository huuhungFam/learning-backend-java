# Java Fullstack hướng VNPT — bắt đầu lại từ nền

Bộ học mới dùng Java 21, Spring Boot/JPA, PostgreSQL và Angular/TypeScript, sau đó củng cố MySQL, Redis và IAM. Không hạn thời gian, không yêu cầu nhớ lại mọi kiến thức cũ trước khi bắt đầu. Mỗi bài có thể chia nhiều buổi.

**Bắt đầu tại [S00-L01 — Chạy chương trình đầu tiên](lessons/S00-L01.md)** sau khi đọc [cách học](STUDY_GUIDE.md). Đây là đường dẫn tới bài, không tự mở bài kiểm tra hay ghi hoàn thành.

## Buổi đầu chỉ cần những gì?

1. Mở đúng nhánh `vnpt-fullstack-2026` trên GitHub hoặc bản tải về từ nhánh đó. Nếu đã có checkout, `git branch --show-current` cho biết nhánh hiện tại; chưa biết Git có thể đọc/tải ZIP qua giao diện GitHub, không phải học Git trước Java.
2. Đọc [cách học](STUDY_GUIDE.md), rồi mở đề S00-L01 và đúng phần walkthrough được dẫn tới. Chưa cần đọc PLAN, catalog cả bộ hoặc cài PostgreSQL/Node/Docker.
3. Chuẩn bị JDK21 và một editor theo [môi trường](_support/ENVIRONMENT.md#cài-công-cụ-khi-cần). Tự chọn thư mục lab mới để lưu source; ví dụ dùng `C:\CODING\vnpt-study-lab\java-console`. Tên thư mục có thể khác nếu ghi đúng đường dẫn thật.
4. Dự đoán output, chạy ví dụ, sau đó thay dữ liệu theo **đề bài riêng**. Mở [TXT S00-L01](answers/S00-L01.txt) bằng editor để ghi phần đã làm; code `.java` nằm trong lab, TXT ghi đường dẫn/lệnh/output và giải thích. Xem [mẫu trình bày](STUDY_GUIDE.md#mẫu-trình-bày-một-bài-đã-chạy).
5. Nếu vướng, mở một mức gợi ý hoặc hỏi đúng thông báo lỗi. Có thể dừng giữa bài; tự so CHECK1, sau nghỉ mới làm RECALL. Khi muốn nhận review, gửi TXT và nội dung source liên quan; không cần đợi AI giao từng câu để tự đọc/làm bài.

Nếu bộ công cụ chưa chạy, việc đầu tiên là giải quyết bước môi trường đang vướng. Đừng tự đánh dấu bài sai hoặc bỏ qua để chạy sang Spring. Khi nhờ AI thao tác thay mình, nêu thư mục/DB lab một lần cho cả đợt; các thao tác trong phạm vi đó không cần xin lại từng bước.

## Bạn có gì trong bộ này?

- [Kiến thức bắt đầu từ đâu](knowledge/00-start-here.md): cách dùng bài, chương tham khảo và trợ giúp.
- [Roadmap](ROADMAP.md) và [catalog từng bài](CATALOG.md): 17 chặng, các bài nhỏ, điều kiện tiên quyết và mức đích.
- `knowledge/`: diễn giải tiếng Việt, ví dụ, lỗi thường gặp và nguồn ngoài theo chủ đề. Chỉ đọc đoạn bài đang dẫn tới.
- [17 walkthrough theo chặng](walkthroughs/README.md): file cần tạo, cách chạy, kết quả, giải thích cơ chế và chẩn đoán lỗi. Ví dụ để học có hỗ trợ; đề/RECALL dùng dữ liệu hoặc yêu cầu khác.
- `lessons/` và `answers/`: đề riêng, TXT trống riêng. `reviews/` dùng cho nhận xét, không sửa bài gốc khi chấm.
- [Dự án mô phỏng](project/SPEC.md), [hợp đồng API](project/API_CONTRACT.md), [mốc sản phẩm](project/MILESTONES.md): xây dần một hệ thống hỗ trợ nhỏ; chưa có lời giải source cho bài tập.
- [Quy ước mọi AI](PROMPT.md), [trạng thái mới](_support/STATE.md), [cách đánh giá](_support/GRADING_GUIDE.md).
- [Môi trường](_support/ENVIRONMENT.md), [phiên bản](_support/STACK_VERSIONS.md), [nguồn](_support/SOURCES.md) và [bằng chứng kiểm chứng tài liệu](_support/verification/README.md).

## Ba tầng, một tuyến chính

| Tầng | Bạn học gì? | Khi nào dừng/đi tiếp? |
| --- | --- | --- |
| A — S00–S13 | Java, SQL/web, Spring/JPA, frontend, quyền tài nguyên, test và chạy lại | Có bằng chứng tự làm theo cụm, cùng biến thể sau nghỉ. S12-L06/L07 là B, không chặn A. |
| B — củng cố | MySQL/hiệu năng/Redis ở S14, IAM ở S15, đồng thời/JVM nâng sâu | Chọn cụm để tiếp tục stack; ghi riêng bằng chứng từng cụm. |
| C — chọn theo hướng | Messaging, cloud, Oracle/legacy, Kubernetes | Học khi có bài toán/nhu cầu rõ; không phải phần nợ để công nhận nền Fullstack. |

G/H/T trong catalog là đích giải thích/thực hành có hướng dẫn/tự làm, chưa phải mức của bạn. Tạo bộ tài liệu không có nghĩa bạn đã được chấm hoặc đạt một chặng.

## Phạm vi và tình trạng kiểm chứng

Nội dung, bài và tiến độ của bộ này được viết mới, không kế thừa bài làm/điểm của `learning-path/` hoặc bộ 30 ngày. Hai project tham chiếu giữ nguyên trên nhánh này. Các bộ học cũ nằm ở [nhánh gốc trên GitHub](https://github.com/huuhungFam/learning-backend-java/tree/607e68abaf95a905c0823989bdcafa085be98909), đã bỏ khỏi cây file nhánh mới. Các bài SQL/code được thực hành ở vùng riêng đã thống nhất khi đến buổi; không chạy vào DB/source cũ.

Chương có đoạn code đầy đủ và đoạn minh họa cần project/ngữ cảnh; chúng được ghi rõ. Kiểm chứng mẫu của người soạn không phải lời khẳng định toàn bộ bài tập hoặc mọi lab mở rộng đã chạy. Xem báo cáo riêng để biết chính xác phạm vi đã chạy và phần chưa chạy.

Bản nội dung **1.1** đã bổ sung đề cụ thể cho 115 bài, ba mức gợi ý mỗi bài, ví dụ JPA/Flyway/Testcontainers và hướng dẫn môi trường theo bước. Xem [rà soát bản 1.1](_support/verification/REVISION_REVIEW.md) để đối chiếu các điểm đã sửa và giới hạn kiểm chứng. Số lượng file/kiểm tra tự động chưa thay quan sát việc học thực tế của người mới.

[Rà cuối để bắt đầu học và xuất bản](_support/verification/BEGINNER_READINESS.md) ghi kết luận hiện hành, các lỗi nhỏ được sửa thêm và phạm vi lab còn cần kiểm khi học tới.

## Lần sau yêu cầu thế nào?

```text
Đọc PROMPT và STATE của vnpt-fullstack-2026. Giúp tôi học bài hiện tại, từng bước.
Chấm S01-L03, chỉ phần tôi đã nộp. Không sửa đáp án.
Chấm và lưu tiến độ S01-L03, ghi rõ phần chưa chạy và trợ giúp đã dùng.
Giải thích một đoạn trong knowledge, chưa mở quiz.
Xuất gói bàn giao cho bài hiện tại.
```

Khi bàn giao AI ngoài máy, gửi nội dung thật hoặc [gói xuất](_support/HANDOFF.md); đường dẫn máy không tự cho AI khác quyền đọc file. [Kế hoạch và lịch sử quyết định](PLAN.md) được giữ để đối chiếu, không phải tài liệu phải đọc hết trước buổi đầu.
