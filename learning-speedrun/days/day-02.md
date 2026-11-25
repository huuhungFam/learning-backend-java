# Ngày 02 Java cần thiết để đọc backend

## Mục tiêu

Đọc và tự viết được một object Java nhỏ. Phân biệt dữ liệu đang giữ trong RAM, phiếu gửi vào API và dữ liệu đã lưu ở DB.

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

Chốt với gia sư phạm vi sửa trước khi làm; ghi dự đoán và kết quả theo [mẫu nộp bài](../04_EXERCISES.md). Đây là yêu cầu thực hành, chưa phải kết quả đã đạt.

## Tình huống cần giải thích hoặc kiểm thử

- Hai biến tham chiếu cùng một object thì setter tác động thế nào?
- Long null và long khác nhau ở điểm nào trong tình huống đọc ID?
- Gọi setter có tự phát SQL UPDATE trong MyBatis không?

Gia sư chọn một tình huống mỗi lượt. Khi kiểm tra tự nhớ, trả lời trước khi xem lời giải.

## Điều kiện qua bài

- [ ] Tự viết được method/DTO nhỏ có ý nghĩa, không chỉ chép.
- [ ] Giải thích được constructor injection đang cấp object nào.
- [ ] Phân biệt thay đổi object với thay đổi DB bằng một ví dụ.

Chỉ đánh dấu khi có bằng chứng. Nếu thiếu, ghi blocker hoặc phần bù; không tự nâng điểm theo số ngày.

## Điểm nhớ sau khi đã tự thử

**Tờ nháp đã sửa chưa phải sổ kho đã lưu.**

Xem [ví dụ của ngày 02](../08_EXAMPLES_AND_MEMORY.md#ngày-02-object-giống-tờ-nháp-trong-ram) khi cần một cách giải thích khác. Gặp từ lạ thì tra [bảng từ ngắn](../08_EXAMPLES_AND_MEMORY.md#từ-hay-gặp-trong-bài), không cần học thuộc cả bảng.

**Đóng ví dụ rồi tự trả lời:** Trong MyBatis, vì sao gọi setName trên object chưa đủ để kết luận DB đã đổi?

Gia sư hỏi câu trên hoặc một biến thể, mỗi lượt một câu. Vừa đọc ví dụ xong chỉ tính là luyện có hỗ trợ; kiểm tra tự nhớ bằng tình huống khác sau quãng học tiếp.

## Hai giờ bổ sung nếu còn thời gian

Giải thích List<CategoryResponse>, generic và vòng lặp bằng ví dụ mapping danh sách. Chưa cần stream phức tạp.

## Ôn và checkpoint

Ôn HTTP/SPRING ngày 1; hôm sau đổi tên object và tình huống để kiểm tự nhớ.

Cuối buổi, thống nhất kết quả và việc tiếp theo. Khi bạn yêu cầu lưu, cập nhật [STATE](../STATE.md) và [nhật ký](../SESSION_LOG.md); commit/push theo phạm vi đã đồng ý.

[Danh sách ngày học](README.md) · [Kế hoạch 14 ngày](../01_PLAN_14_DAYS.md)
