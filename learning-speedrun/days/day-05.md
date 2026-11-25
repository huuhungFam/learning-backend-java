# Ngày 05 Product JOIN filter và phân trang

## Mục tiêu

Hiểu cách ghép dữ liệu sản phẩm với danh mục bằng JOIN. Tự thêm bộ lọc nhỏ mà danh sách trang và tổng số kết quả vẫn khớp.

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

Chốt với gia sư phạm vi sửa trước khi làm; ghi dự đoán và kết quả theo [mẫu nộp bài](../04_EXERCISES.md). Đây là yêu cầu thực hành, chưa phải kết quả đã đạt.

## Tình huống cần giải thích hoặc kiểm thử

- Bỏ filter phải giữ kết quả cũ.
- COUNT không áp dụng cùng filter sẽ sai metadata thế nào?
- Sort field ngoài allowlist và size/page sai.

Gia sư chọn một tình huống mỗi lượt. Khi kiểm tra tự nhớ, trả lời trước khi xem lời giải.

## Điều kiện qua bài

- [ ] Diff có đủ các lớp thực sự cần thay đổi, không thêm kiến trúc không dùng.
- [ ] Test bắt được lỗi COUNT/content không đồng nhất.
- [ ] Người học tự giải thích JOIN và giá trị bind trong SQL.

Chỉ đánh dấu khi có bằng chứng. Nếu thiếu, ghi blocker hoặc phần bù; không tự nâng điểm theo số ngày.

## Điểm nhớ sau khi đã tự thử

**content là giỏ đang xem, COUNT là cả tập đã lọc.**

Xem [ví dụ của ngày 05](../08_EXAMPLES_AND_MEMORY.md#ngày-05-trang-hiện-tại-khác-tổng-kết-quả) khi cần một cách giải thích khác. Gặp từ lạ thì tra [bảng từ ngắn](../08_EXAMPLES_AND_MEMORY.md#từ-hay-gặp-trong-bài), không cần học thuộc cả bảng.

**Đóng ví dụ rồi tự trả lời:** Có 5 sản phẩm phù hợp, size=2: trang 3 có tối đa bao nhiêu sản phẩm?

Gia sư hỏi câu trên hoặc một biến thể, mỗi lượt một câu. Vừa đọc ví dụ xong chỉ tính là luyện có hỗ trợ; kiểm tra tự nhớ bằng tình huống khác sau quãng học tiếp.

## Hai giờ bổ sung nếu còn thời gian

Kiểm hai filter kết hợp với nhau và trang vượt số kết quả. Không tự thay sort contract.

## Ôn và checkpoint

Ôn SQL ngày 3 và soft delete ngày 4 bằng tình huống Product/Category kết hợp.

Cuối buổi, thống nhất kết quả và việc tiếp theo. Khi bạn yêu cầu lưu, cập nhật [STATE](../STATE.md) và [nhật ký](../SESSION_LOG.md); commit/push theo phạm vi đã đồng ý.

[Danh sách ngày học](README.md) · [Kế hoạch 14 ngày](../01_PLAN_14_DAYS.md)
