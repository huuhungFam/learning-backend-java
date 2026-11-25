# Ngày 02 Java cần thiết để đọc backend

## Mục tiêu

Phân biệt class/object, field/parameter, constructor, DTO/model, null và exception trên code thật.

## Tài liệu và source cần mở

- [Nơi viết và chạy bài Java](../work/README.md)
- [Sách Java nhập môn](../../01-springboot-jpa/documents/01_JAVA_SPRING_BEGINNER_BOOK.md)
- [Category model](../../02-springboot-mybatis/backend/src/main/java/com/learning/mybatis/category/Category.java)
- [CategoryRequest](../../02-springboot-mybatis/backend/src/main/java/com/learning/mybatis/category/CategoryRequest.java)
- [CategoryResponse](../../02-springboot-mybatis/backend/src/main/java/com/learning/mybatis/category/CategoryResponse.java)
- [CategoryService](../../02-springboot-mybatis/backend/src/main/java/com/learning/mybatis/category/CategoryService.java)

Tra [sách MyBatis](../../02-springboot-mybatis/documents/04_JAVA17_MYBATIS_BACKEND_BOOK.md): Chương 3–4; nếu thiếu cú pháp cơ bản, đọc đúng tiểu mục rồi làm ví dụ nhỏ.

Chỉ mở file được nêu khi cần theo luồng; không cần đọc hết sách trước bài.

## Trình tự bốn giờ lõi

1. Ôn lại GET bằng lời, không nhìn sơ đồ hôm trước. Gia sư kiểm phần JAVA chưa rõ từ chẩn đoán.
2. Theo request -> model -> response trong create. Chỉ ra lúc new object, gán field và gọi dependency.
3. Tự viết DTO và main trong bài Java độc lập theo hướng dẫn work; biên dịch/chạy bằng JDK 17. Dùng if, vòng lặp và List để xử lý vài input, không cần Spring.
4. Thử input null, chuỗi rỗng và chuỗi có khoảng trắng; dự đoán chỗ có thể lỗi, không tự đồng nhất trim với validation.
5. Giải thích exception dừng luồng ở đâu; đọc Optional trong findById và phân biệt có object với có dòng DB. Trước khi sang ngày 3, phải theo được điều kiện if và một vòng lặp; nếu chưa, dành phần mở rộng bù cú pháp, chưa học thêm stream.

Dùng phân bổ thời gian trong [workflow](../00_SETUP_AND_WORKFLOW.md). Gia sư chọn một câu đang kiểm tra và chờ trả lời, không hỏi toàn bộ các bước trong một lượt.

## Bài thực hành

E02: dựng và giải thích DTO đơn giản; sau đó dự đoán trạng thái object trước/sau setter trong Category.

Trước thay đổi, chốt yêu cầu, file/DB được tác động và cách kiểm. Ghi dự đoán trước khi chạy; dùng [mẫu nộp bài](../04_EXERCISES.md). Các hành động mô tả ở đây là bài cần làm trong buổi học, không phải kết quả đã thực hiện khi tạo tài liệu.

## Tình huống cần giải thích hoặc kiểm thử

- Hai biến tham chiếu cùng một object thì setter tác động thế nào?
- Long null và long khác nhau ở điểm nào trong tình huống đọc ID?
- Gọi setter có tự phát SQL UPDATE trong MyBatis không?

Đây là danh sách kiểm cho buổi; AI chọn biến thể và hỏi từng câu. Đọc đáp án có sẵn trong tài liệu không tính là tự nhớ lại.

## Điều kiện qua bài

- [ ] Tự viết được method/DTO nhỏ có ý nghĩa, không chỉ chép.
- [ ] Giải thích được constructor injection đang cấp object nào.
- [ ] Phân biệt thay đổi object với thay đổi DB bằng một ví dụ.

Chỉ đánh dấu khi có bằng chứng. Nếu thiếu, ghi blocker hoặc phần bù; không tự nâng điểm theo số ngày.

## Hai giờ bổ sung nếu còn thời gian

Giải thích List<CategoryResponse>, generic và vòng lặp bằng ví dụ mapping danh sách. Chưa cần stream phức tạp.

## Ôn và checkpoint

Ôn HTTP/SPRING ngày 1; hôm sau đổi tên object và tình huống để kiểm tự nhớ.

Cuối buổi, bàn điểm đã thể hiện, hỗ trợ đã dùng và việc tiếp theo; người học yêu cầu lưu hoặc đồng ý nội dung rồi cập nhật [STATE](../STATE.md) và nối [SESSION_LOG](../SESSION_LOG.md). Lưu tiến độ không tự bao gồm commit/push.

[Danh sách ngày học](README.md) · [Kế hoạch 14 ngày](../01_PLAN_14_DAYS.md)
