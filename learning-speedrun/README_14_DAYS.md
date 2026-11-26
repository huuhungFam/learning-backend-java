# Học backend Java trong 14 ngày

Lộ trình đã thống nhất: **4–6 giờ/ngày, 14 ngày, MyBatis Java 17 trước rồi đối chiếu JPA Java 21**. Tổng quỹ thời gian dự kiến 56–84 giờ. Ngày 1 là ngày thực sự bắt đầu học, không tự gắn với ngày tạo tài liệu.

Mục tiêu chính là tự làm và giải thích được API đi từ HTTP đến database, kiểm tra lỗi, phân quyền, transaction và test. MyBatis là tuyến triển khai chính. JPA được học qua cùng nghiệp vụ để thấy cơ chế khác nhau; hai ngày đối chiếu chưa bao phủ toàn bộ JPA.

## Bắt đầu trong ba bước

1. Đọc [setup và cách làm việc](00_SETUP_AND_WORKFLOW.md), xác nhận branch và JDK. Chưa mở source/lời giải trước chẩn đoán nếu muốn kiểm tra nền chưa bị ảnh hưởng bởi ví dụ.
2. Mở chat Codex với repository này làm workspace. Gửi lời nhắn bên dưới.
3. Trả lời câu hỏi đầu tiên. Sau chẩn đoán, AI mới điều chỉnh độ khó và ghi điểm có bằng chứng.

```text
Dùng $java-backend-socratic trong repository này.
Đọc learning-speedrun/STATE.md và bài ngày hiện tại.
Bắt đầu ngày 1 bằng kiểm tra đầu vào, một câu mỗi lượt.
Bàn với tôi trước khi sửa file, chạy thao tác ghi DB hoặc commit/push.
```

Nếu chat chưa nhận ra tên skill, yêu cầu đọc trực tiếp `.agents/skills/java-backend-socratic/SKILL.md` rồi làm theo. Có thể mở chat mới tại gốc repo để nạp lại skill; không cần cài thêm package hoặc thay cấu hình toàn máy. Bộ file đã có trong repo không có nghĩa mọi chat đang mở đã tự nạp skill.

## Bản đồ tài liệu

| File | Mở khi nào |
| --- | --- |
| [Setup và workflow](00_SETUP_AND_WORKFLOW.md) | Lần đầu; đổi máy/JDK; gặp lỗi chạy |
| [Kế hoạch 14 ngày](01_PLAN_14_DAYS.md) | Chọn bài và cân đối 4–6 giờ |
| [Quy tắc gia sư](02_TUTOR_RULES.md) | Hiểu cách hỏi, gợi ý và chấm |
| [Bản đồ kỹ năng](03_SKILL_MAP.md) | Hiểu từng mức và tiêu chí đạt |
| [Bài tập và bằng chứng](04_EXERCISES.md) | Trước khi tự sửa code |
| [Đối chiếu JPA](05_JPA_COMPARISON.md) | Ngày 11–12 |
| [Đánh giá cuối](06_FINAL_ASSESSMENT.md) | Ngày 14 |
| [Git và quyền thực hiện](07_GIT_AND_APPROVAL.md) | Trước thay đổi, commit hoặc push |
| [Trạng thái hiện tại](STATE.md) | Đầu/cuối mỗi buổi |
| [Nhật ký buổi học](SESSION_LOG.md) | Lưu bằng chứng và các lần ôn |
| [Bài từng ngày](days/README.md) | Chỉ mở ngày đang học |
| [Nơi lưu bài thực hành](work/README.md) | Tạo file bài làm và bằng chứng từng ngày |
| [Ví dụ và điểm nhớ](08_EXAMPLES_AND_MEMORY.md) | Sau lần tự thử: mở đúng ví dụ của ngày, tra từ lạ và ôn ngắn |

## Nội dung cũ vẫn là tài liệu tham chiếu

- [Bắt đầu MyBatis](../02-springboot-mybatis/documents/00_READ_ME_FIRST.md) và [sách 24 chương](../02-springboot-mybatis/documents/04_JAVA17_MYBATIS_BACKEND_BOOK.md).
- [Thực hành API MyBatis](../02-springboot-mybatis/documents/05_API_PRACTICE_AND_TESTING.md).
- [Bắt đầu JPA](../01-springboot-jpa/documents/00_READ_ME_FIRST.md) và [luồng đọc JPA](../01-springboot-jpa/documents/03_LEARNING_GUIDE.md).

Không cần đọc hết sách trước khi thực hành. Mở đúng chương khi gặp chỗ chưa hiểu; mỗi ngày đều có file nguồn và đầu ra cụ thể. Bài tập có thể sửa source ở những buổi sau khi bạn chốt phạm vi; đợt setup này chỉ bổ sung bộ học.

## Nguồn phương pháp

[Reel Mint Tech 55 giây](https://www.facebook.com/watch/?ref=saved&v=1146533457963327) giới thiệu cách học Socratic. [Hướng dẫn gốc Jane Street](https://github.com/janestreet/agent_skills/blob/master/socratic-tutor/SKILL.md) cho phép giải thích ngắn khi cần rồi kiểm tra lại. Gia sư áp dụng cách đó vào code thật, kết hợp ôn cách quãng và kiểm chứng khả năng tự làm.
