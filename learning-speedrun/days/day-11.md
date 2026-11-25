# Ngày 11 JPA qua CRUD đã quen

## Mục tiêu

Chạy JPA Java 21 và đối chiếu cùng nghiệp vụ với MyBatis, không học lại từ đầu theo tên annotation.

## Tài liệu và source cần mở

- [README JPA](../../01-springboot-jpa/README.md)
- [CategoryController JPA](../../01-springboot-jpa/backend/src/main/java/com/learning/category/CategoryController.java)
- [Bảng đối chiếu contract](../05_JPA_COMPARISON.md)
- [CategoryMapper JPA](../../01-springboot-jpa/backend/src/main/java/com/learning/category/CategoryMapper.java)
- [CategoryService JPA](../../01-springboot-jpa/backend/src/main/java/com/learning/category/CategoryService.java)
- [CategoryRepository](../../01-springboot-jpa/backend/src/main/java/com/learning/category/CategoryRepository.java)
- [Category entity](../../01-springboot-jpa/backend/src/main/java/com/learning/category/Category.java)
- [IntegrationTest JPA](../../01-springboot-jpa/backend/src/test/java/com/learning/IntegrationTest.java)

Dùng hướng dẫn đọc source JPA và bảng đối chiếu; sách MyBatis là phần ôn, không đổi toolchain project cũ.

Chỉ mở file được nêu khi cần theo luồng; không cần đọc hết sách trước bài.

## Trình tự bốn giờ lõi

1. Ôn một CRUD MyBatis trước khi mở JPA.
2. Mở terminal JDK 21, kiểm Maven version và chạy test JPA theo setup.
3. Theo Category create/update trong service, entity, repository, mapper và migration.
4. Tự điền bảng so sánh: SQL do đâu quyết định, id khi nào có, field thay đổi khi nào có thể được ghi, DTO tạo ở đâu.
5. Chọn một thao tác tương ứng trong integration test; giải thích điều gì giữ nguyên về nghiệp vụ và điều gì khác về persistence.

Dùng phân bổ thời gian trong [workflow](../00_SETUP_AND_WORKFLOW.md). Gia sư chọn một câu đang kiểm tra và chờ trả lời, không hỏi toàn bộ các bước trong một lượt.

## Bài thực hành

E11: một bảng so sánh có ví dụ thật; nêu rõ điều kiện entity được quản lý và transaction khi bàn dirty checking.

Trước thay đổi, chốt yêu cầu, file/DB được tác động và cách kiểm. Ghi dự đoán trước khi chạy; dùng [mẫu nộp bài](../04_EXERCISES.md). Các hành động mô tả ở đây là bài cần làm trong buổi học, không phải kết quả đã thực hiện khi tạo tài liệu.

## Tình huống cần giải thích hoặc kiểm thử

- Entity detached khác managed thế nào trong câu chuyện lưu field?
- Setter đơn lẻ có đủ để kết luận DB đã commit không?
- Hai project cùng module nhưng có thể khác JSON hoặc query parameter.

Đây là danh sách kiểm cho buổi; AI chọn biến thể và hỏi từng câu. Đọc đáp án có sẵn trong tài liệu không tính là tự nhớ lại.

## Điều kiện qua bài

- [ ] Có test JPA thành công với JDK 21. Nếu bị chặn môi trường, ghi blocker; chưa đánh dấu phần chạy test đạt.
- [ ] Tự lần được CRUD JPA và so với mapper/XML.
- [ ] Không mang quy tắc MyBatis UPDATE tường minh áp máy móc sang JPA hoặc ngược lại.

Chỉ đánh dấu khi có bằng chứng. Nếu thiếu, ghi blocker hoặc phần bù; không tự nâng điểm theo số ngày.

## Hai giờ bổ sung nếu còn thời gian

Theo code MapStruct và Lombok để phân biệt code viết tay với code được sinh; chưa cần thêm thư viện.

## Ôn và checkpoint

Ôn SQL/MyBatis bằng cùng ví dụ CRUD để kiểm khả năng phân biệt cơ chế.

Cuối buổi, bàn điểm đã thể hiện, hỗ trợ đã dùng và việc tiếp theo; người học yêu cầu lưu hoặc đồng ý nội dung rồi cập nhật [STATE](../STATE.md) và nối [SESSION_LOG](../SESSION_LOG.md). Lưu tiến độ không tự bao gồm commit/push.

[Danh sách ngày học](README.md) · [Kế hoạch 14 ngày](../01_PLAN_14_DAYS.md)
