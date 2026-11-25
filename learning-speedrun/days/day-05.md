# Ngày 05 Product JOIN filter và phân trang

## Mục tiêu

Hiểu query Product; tự làm một filter nhỏ với content và COUNT đồng nhất.

## Tài liệu và source cần mở

- [ProductController](../../02-springboot-mybatis/backend/src/main/java/com/learning/mybatis/product/ProductController.java)
- [ProductService](../../02-springboot-mybatis/backend/src/main/java/com/learning/mybatis/product/ProductService.java)
- [ProductMapper](../../02-springboot-mybatis/backend/src/main/java/com/learning/mybatis/product/ProductMapper.java)
- [Product XML](../../02-springboot-mybatis/backend/src/main/resources/mapper/ProductMapper.xml)
- [Test filter Product hiện có trong OrderIntegrationTest](../../02-springboot-mybatis/backend/src/test/java/com/learning/mybatis/OrderIntegrationTest.java)
- [Helper tạo fixture SalesTestSupport](../../02-springboot-mybatis/backend/src/test/java/com/learning/mybatis/SalesTestSupport.java)

Tra [sách MyBatis](../../02-springboot-mybatis/documents/04_JAVA17_MYBATIS_BACKEND_BOOK.md): Chương 9 và bài filter inStock ở chương 23. Chưa đọc hướng giải trước khi tự thiết kế.

Chỉ mở file được nêu khi cần theo luồng; không cần đọc hết sách trước bài.

## Trình tự bốn giờ lõi

1. Ôn offset và COUNT với một bộ dữ liệu ba sản phẩm.
2. Theo categoryId, categoryName, JOIN và bộ lọc active trong SQL Product.
3. Bàn ticket E05: bổ sung inStock tùy chọn, true chỉ còn hàng, false hết hàng, bỏ qua thì giữ hành vi hiện tại. Kiểm source xác nhận chưa có filter này.
4. Người học tự thiết kế thay đổi từ controller -> service -> mapper -> XML; chọn test file phù hợp hoặc tạo test riêng trong phạm vi đã chốt.
5. Tạo dữ liệu gồm sản phẩm còn/hết hàng và category inactive; kiểm content, totalElements và trang cuối cho từng filter.

Dùng phân bổ thời gian trong [workflow](../00_SETUP_AND_WORKFLOW.md). Gia sư chọn một câu đang kiểm tra và chờ trả lời, không hỏi toàn bộ các bước trong một lượt.

## Bài thực hành

E05: theo [contract và fixture cụ thể](../04_EXERCISES.md#contract-của-e05), thêm filter inStock sau khi chốt phạm vi. README bài nêu thiếu/true/false và input sai; test có thể dùng lớp mới ProductFilterIntegrationTest đã chốt, không sửa test Category.

Trước thay đổi, chốt yêu cầu, file/DB được tác động và cách kiểm. Ghi dự đoán trước khi chạy; dùng [mẫu nộp bài](../04_EXERCISES.md). Các hành động mô tả ở đây là bài cần làm trong buổi học, không phải kết quả đã thực hiện khi tạo tài liệu.

## Tình huống cần giải thích hoặc kiểm thử

- Bỏ filter phải giữ kết quả cũ.
- COUNT không áp dụng cùng filter sẽ sai metadata thế nào?
- Sort field ngoài allowlist và size/page sai.

Đây là danh sách kiểm cho buổi; AI chọn biến thể và hỏi từng câu. Đọc đáp án có sẵn trong tài liệu không tính là tự nhớ lại.

## Điều kiện qua bài

- [ ] Diff có đủ các lớp thực sự cần thay đổi, không thêm kiến trúc không dùng.
- [ ] Test bắt được lỗi COUNT/content không đồng nhất.
- [ ] Người học tự giải thích JOIN và giá trị bind trong SQL.

Chỉ đánh dấu khi có bằng chứng. Nếu thiếu, ghi blocker hoặc phần bù; không tự nâng điểm theo số ngày.

## Hai giờ bổ sung nếu còn thời gian

Kiểm hai filter kết hợp với nhau và trang vượt số kết quả. Không tự thay sort contract.

## Ôn và checkpoint

Ôn SQL ngày 3 và soft delete ngày 4 bằng tình huống Product/Category kết hợp.

Cuối buổi, bàn điểm đã thể hiện, hỗ trợ đã dùng và việc tiếp theo; người học yêu cầu lưu hoặc đồng ý nội dung rồi cập nhật [STATE](../STATE.md) và nối [SESSION_LOG](../SESSION_LOG.md). Lưu tiến độ không tự bao gồm commit/push.

[Danh sách ngày học](README.md) · [Kế hoạch 14 ngày](../01_PLAN_14_DAYS.md)
