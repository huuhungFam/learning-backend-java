# Lộ trình Java Fullstack mới — VNPT 2026

Nhánh `vnpt-fullstack-2026` có một lộ trình độc lập từ nền: Java21 → SQL/PostgreSQL và HTTP/JDBC → Spring Boot/JPA → web/TypeScript/Angular → Security, test và vận hành nhỏ. Học nhẹ nhàng, không hạn thời gian.

**Bắt đầu tại [bộ học mới](vnpt-fullstack-2026/README.md)**, đọc [cách học](vnpt-fullstack-2026/STUDY_GUIDE.md) rồi mở [S00-L01](vnpt-fullstack-2026/lessons/S00-L01.md). Chỉ cần JDK/editor ở buổi đầu; môi trường khác được chuẩn bị khi tới chặng tương ứng.

Xem [Support Desk qua năm bước](vnpt-fullstack-2026/project/ARCHITECTURE.md) để hình dung đích đến. [Các bài nâng cao](vnpt-fullstack-2026/ROADMAP.md#mo-rong) hoàn toàn tự chọn.

## Cấu trúc nhánh học

```text
vnpt-fullstack-2026/    Kiến thức, walkthrough, đề, TXT, review và tiến độ mới
01-springboot-jpa/     Source tham chiếu JPA, giữ nguyên
02-springboot-mybatis/ Source tham chiếu MyBatis, giữ nguyên
.agents/               Skill hướng dẫn AI cho đúng course
.github/               CI của hai project tham chiếu
AGENTS.md              Quy ước làm việc trong repository
```

## Hai project tham chiếu

| Project | Dùng khi cần tra cứu |
| --- | --- |
| [01-springboot-jpa](01-springboot-jpa/README.md) | Java21/JPA, ví dụ triển khai backend và tài liệu của project. |
| [02-springboot-mybatis](02-springboot-mybatis/README.md) | Java17/MyBatis để đối chiếu cách viết SQL; không là prerequisite của lộ trình mới. |

Đề học, bài làm, review và checkpoint đều thuộc `vnpt-fullstack-2026/`. Không tự sửa source/DB của hai project để làm bài; tạo lab riêng theo hướng dẫn. Cách chạy hai project được giữ trong README của từng project.

## Lưu trữ nhánh gốc

Các bộ học cũ đã được bỏ khỏi cây file của nhánh học mới. Toàn bộ dữ liệu và bài làm cũ vẫn ở nhánh gốc `codex/java-backend-security-iam-cloud-roadmap`, snapshot `607e68a`:

- [Bộ Java Backend/Security](https://github.com/huuhungFam/learning-backend-java/tree/607e68abaf95a905c0823989bdcafa085be98909/learning-path)
- [Bộ 30 ngày MyBatis](https://github.com/huuhungFam/learning-backend-java/tree/607e68abaf95a905c0823989bdcafa085be98909/learning-speedrun/month-01)
- [Vùng practice trước đây](https://github.com/huuhungFam/learning-backend-java/tree/607e68abaf95a905c0823989bdcafa085be98909/practice)

Liên kết lưu trữ dành cho tra lại lịch sử. Bộ mới dùng course ID `vnpt-fullstack-2026-v1`, không phụ thuộc nội dung, điểm hoặc tiến độ của các bộ đó. Xem [biên bản dọn nhánh](vnpt-fullstack-2026/_support/verification/BRANCH_CLEANUP.md).
