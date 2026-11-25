# Ngày 04 CRUD Category từ contract tới kiểm thử

## Mục tiêu

Tự thêm, đọc, sửa và ẩn một danh mục qua API. Kiểm được cả lần thành công và các lỗi như tên trùng hoặc input sai.

## Tài liệu và source cần mở

- [CategoryController](../../02-springboot-mybatis/backend/src/main/java/com/learning/mybatis/category/CategoryController.java)
- [CategoryService](../../02-springboot-mybatis/backend/src/main/java/com/learning/mybatis/category/CategoryService.java)
- [Category XML](../../02-springboot-mybatis/backend/src/main/resources/mapper/CategoryMapper.xml)
- [CategoryIntegrationTest](../../02-springboot-mybatis/backend/src/test/java/com/learning/mybatis/CategoryIntegrationTest.java)
- [Hướng dẫn API](../../02-springboot-mybatis/documents/05_API_PRACTICE_AND_TESTING.md)

Tra [sách MyBatis](../../02-springboot-mybatis/documents/04_JAVA17_MYBATIS_BACKEND_BOOK.md): Chương 7–8 và 18–19; tra đúng đoạn đang thực hành.

Chỉ mở file được nêu khi cần theo luồng; không cần đọc hết sách trước bài.

## Trình tự bốn giờ lõi

1. Ôn mapper/XML bằng câu hỏi mới về update.
2. Viết contract Category: URL, method, input, response, status, quyền. Lấy từ controller thay vì đoán.
3. Sau khi chốt thao tác tạo dữ liệu local, login theo tài liệu API rồi tự tạo category với tên riêng. Lấy ID thật từ response.
4. GET lại sau update; sau delete kiểm API và DB để phân biệt mất hiển thị với xóa vật lý.
5. Chạy CategoryIntegrationTest, đọc từng assertion và giải thích kiểm chứng nào nằm sau thao tác ghi.

Dùng phân bổ thời gian trong [workflow](../00_SETUP_AND_WORKFLOW.md). Gia sư chọn một câu đang kiểm tra và chờ trả lời, không hỏi toàn bộ các bước trong một lượt.

## Bài thực hành

E04: thực hiện bảng CRUD và lỗi; dùng một bản ghi riêng cho bài học, không sửa dữ liệu cũ không liên quan.

Chốt với gia sư phạm vi sửa trước khi làm; ghi dự đoán và kết quả theo [mẫu nộp bài](../04_EXERCISES.md). Đây là yêu cầu thực hành, chưa phải kết quả đã đạt.

## Tình huống cần giải thích hoặc kiểm thử

- Body name trắng khi request đủ quyền.
- Tên trùng, ID thiếu và xóa mềm.
- POST catalog không token và bằng USER thiếu quyền; tách khỏi lỗi body.

Gia sư chọn một tình huống mỗi lượt. Khi kiểm tra tự nhớ, trả lời trước khi xem lời giải.

## Điều kiện qua bài

- [ ] Có bảng Expected/Actual và bằng chứng CRUD.
- [ ] Giải thích 201/204 và response tương ứng.
- [ ] Tự chỉ ra test nào chứng minh DB đã thay đổi, test nào chứng minh soft delete.

Chỉ đánh dấu khi có bằng chứng. Nếu thiếu, ghi blocker hoặc phần bù; không tự nâng điểm theo số ngày.

## Điểm nhớ sau khi đã tự thử

**Khỏi kệ chưa phải khỏi kho dữ liệu.**

Xem [ví dụ của ngày 04](../08_EXAMPLES_AND_MEMORY.md#ngày-04-xóa-mềm-là-cất-khỏi-kệ) khi cần một cách giải thích khác. Gặp từ lạ thì tra [bảng từ ngắn](../08_EXAMPLES_AND_MEMORY.md#từ-hay-gặp-trong-bài), không cần học thuộc cả bảng.

**Đóng ví dụ rồi tự trả lời:** Vì sao một tên Category đã bị ẩn vẫn có thể bị báo trùng khi tạo lại?

Gia sư hỏi câu trên hoặc một biến thể, mỗi lượt một câu. Vừa đọc ví dụ xong chỉ tính là luyện có hỗ trợ; kiểm tra tự nhớ bằng tình huống khác sau quãng học tiếp.

## Hai giờ bổ sung nếu còn thời gian

Tự phác một test trường hợp lỗi chưa đọc trước; gia sư chỉ nhận xét contract và bằng chứng.

## Ôn và checkpoint

Ôn JAVA và HTTP ngày 1–2. Cuối ngày kiểm một câu độc lập về object/DB trước khi nâng mức.

Cuối buổi, thống nhất kết quả và việc tiếp theo. Khi bạn yêu cầu lưu, cập nhật [STATE](../STATE.md) và [nhật ký](../SESSION_LOG.md); commit/push theo phạm vi đã đồng ý.

[Danh sách ngày học](README.md) · [Kế hoạch 14 ngày](../01_PLAN_14_DAYS.md)
