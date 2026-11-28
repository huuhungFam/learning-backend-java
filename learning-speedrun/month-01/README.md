# Học backend Java để ứng tuyển fresher trong 30 ngày

**Lộ trình đang dùng: 30 ngày, 5–7 giờ/ngày, MyBatis Java 17 trước rồi JPA Java 21.** Ngày cuối có bài thi sáu giờ. Quỹ buổi học khoảng 150–210 giờ, đã gồm nghỉ; không coi là toàn bộ độ sâu của hai tháng.

Nền người học tự báo: **đã học nhưng còn cần nhìn ví dụ**. Chưa chẩn đoán hoặc chấm điểm. Mục tiêu là tự xử lý một task backend nhỏ dưới review, có project để giải thích và chuẩn bị ứng tuyển; kết quả thi nội bộ không bảo đảm được tuyển.

## Bắt đầu

1. Đọc [setup](00_SETUP_AND_DAILY_WORKFLOW.md), xác nhận branch/JDK; chưa đọc lời giải trước chẩn đoán.
2. Gửi yêu cầu dưới đây trong chat mở tại gốc repository.
3. Gia sư hỏi từng câu. Sau chẩn đoán mới điều chỉnh độ khó, không gán mức từ lời tự báo.

```text
Dùng $java-backend-socratic theo bộ 30 ngày tại learning-speedrun/month-01.
Đọc STATE.md ở đó và bắt đầu ngày 1, mỗi lượt một câu.
Tôi đã học Java/SQL nhưng còn cần nhìn ví dụ.
Bàn phạm vi trước khi sửa code, ghi DB hoặc commit/push.
```

Nếu skill chưa được nạp, yêu cầu đọc trực tiếp `.agents/skills/java-backend-socratic/SKILL.md`. Không cần thay cấu hình toàn máy.

## Một bài học diễn ra thế nào

Mỗi file ngày là hướng dẫn buổi học; gia sư chọn đúng đoạn giáo trình/source cần mở. Sau chẩn đoán, kiến thức mới được giải thích bằng tiếng Việt và một ví dụ nhỏ có dữ liệu trước/sau. Bạn tự làm bài khác, kiểm kết quả rồi nói lại cơ chế bằng lời của mình.

Cuối buổi chốt một câu nhớ kèm điều kiện dễ nhầm; các buổi sau ôn lại bằng tình huống mới trong thời gian đã có. [Ví dụ và cách ôn](08_MEMORY_AND_REVIEW.md) có từ cần tra và liên kết tới thư viện ví dụ theo chủ đề của bộ học. Khả năng áp dụng được kiểm bằng bài làm, không suy ra từ cảm giác đọc thấy quen.

## Mở đúng tài liệu

| Tài liệu | Dùng để làm gì |
| --- | --- |
| [Setup và một ngày học](00_SETUP_AND_DAILY_WORKFLOW.md) | Java 17/21, Maven, Docker và 5–7 giờ |
| [Kế hoạch 30 ngày](01_PLAN_30_DAYS.md) | Chọn bài, mốc ngày 7/14/21/30 |
| [Kỹ năng và các mốc đạt](02_SKILL_MAP_AND_GATES.md) | Chấm theo bằng chứng, không chấm theo giờ ngồi |
| [Database](03_DATABASE_LABS.md) | SQL, schema, index, EXPLAIN và transaction |
| [HTTP và mạng](04_NETWORK_LABS.md) | DNS, TCP/TLS, port, timeout và CORS |
| [Project tự làm](05_PROJECT_AND_PORTFOLIO.md) | Task, test, README và demo |
| [Đề thi cuối](06_FINAL_EXAM.md) | Đề sáu giờ, không kèm lời giải |
| [Rubric thi](07_EXAM_RUBRIC.md) | Điểm, điều kiện tối thiểu và cách kết luận |
| [Ví dụ và ôn](08_MEMORY_AND_REVIEW.md) | Dễ hiểu, nhớ lại và tránh áp sai ví dụ |
| [Phỏng vấn và ứng tuyển](09_INTERVIEW_AND_APPLICATION.md) | JD, CV, demo và bài hỏi thử |
| [Bài theo ngày](days/README.md) | Mỗi ngày đọc file nào, làm gì, kiểm gì |
| [STATE](STATE.md) và [nhật ký](SESSION_LOG.md) | Tiếp tục đúng câu/bài đang dở |
| [Đối chiếu MyBatis và JPA](references/MYBATIS_JPA_COMPARISON.md) | Dùng ở ngày 20–22, kiểm contract và cơ chế ghi DB |
| [Git và phạm vi thay đổi](references/GIT_WORKFLOW.md) | Nhánh học, checkpoint và commit/push |
| [Nơi nộp bài](work/README.md) | Bài làm và bằng chứng, không lưu token |
| [Dữ liệu SQL lab](assets/sql-lab-fixture.sql) | Fixture bảng tạm, đọc hướng dẫn DB trước khi chạy |

## Phạm vi

Database và mạng là phần lõi, không đợi học xong Spring mới bổ sung. DSA ở mức xử lý chuỗi, List/Map/Set và độ phức tạp cơ bản; có bài nhớ lại hàng ngày. Chưa đưa Kafka, Kubernetes hoặc microservices vào phần bắt buộc của tháng này.

Hai backend và giáo trình gốc được giữ nguyên. Bài code tương lai chỉ sửa trong phạm vi người học đã chốt. Mọi tài liệu, bài theo ngày và trạng thái của lộ trình đều nằm trong `learning-speedrun/month-01/`.

Chưa gắn ngày lịch vì chưa bắt đầu buổi 1. Nếu cần giữ một hạn ứng tuyển cố định, bàn cách điều chỉnh phạm vi khi nghỉ hoặc hụt nền thay vì tự báo đã đạt.
