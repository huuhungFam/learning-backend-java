# Ngày 11 Product JOIN filter và phân trang

## Mục tiêu

Tự thêm một filter mà content và COUNT luôn cùng bộ điều kiện.

## Mở đúng tài liệu hoặc source

- [ProductController.java](../../../02-springboot-mybatis/backend/src/main/java/com/learning/mybatis/product/ProductController.java)
- [ProductMapper.java](../../../02-springboot-mybatis/backend/src/main/java/com/learning/mybatis/product/ProductMapper.java)
- [ProductMapper.xml](../../../02-springboot-mybatis/backend/src/main/resources/mapper/ProductMapper.xml)
- [DB01 bài 2](../03_DATABASE_LABS.md#bài-db01-query-có-ý-nghĩa)

## Thực hiện

1. Tính trước trang size=2 ở DB01 bài 2 để ôn SQL, rồi đọc JOIN Category, bộ lọc active và danh sách cột được phép sắp xếp hiện có.
2. Chốt và làm bài inStock theo đặc tả ngay dưới đây; dùng true/false/thiếu và input sai.
3. Tự tạo test Product phù hợp với fixture còn/hết hàng và category inactive; kiểm COUNT/trang cuối.

Dùng năm giờ lõi trong [workflow](../00_SETUP_AND_DAILY_WORKFLOW.md); phần hai giờ thêm dành cho biến thể và ôn, không bắt buộc mở chủ đề mới.
Gia sư hỏi từng câu và chờ. Bài sửa file/DB chỉ thực hiện khi phạm vi đã được chốt.

## Đặc tả bài thực hành inStock

Đây là feature để người học tự triển khai sau khi chốt phạm vi, chưa được thêm vào source khi chuẩn bị tài liệu. Kiểm source trước khi bắt đầu để xác nhận chưa có filter tương đương.

Thêm tham số tùy chọn `inStock` cho **GET /api/v1/products**:

| Input | Hành vi cần triển khai |
| --- | --- |
| Không có `inStock` | Giữ bộ lọc hiện có, không thêm điều kiện tồn kho |
| `inStock=true` | Chỉ lấy `stock_quantity > 0` |
| `inStock=false` | Chỉ lấy `stock_quantity = 0` |
| `inStock=abc` | Trả 400 vì không chuyển được sang boolean |

Cần phân biệt thiếu/true/false, chẳng hạn dùng Boolean có thể null. Primitive mặc định false làm mất ý nghĩa “không lọc”. Giữ nguyên quy tắc active, keyword, categoryId, giá, sort và page. Content và COUNT phải cùng điều kiện; bài này không cần migration.

Fixture kiểm riêng gồm hai Product active còn hàng, một active hết hàng, một Product inactive và một Product thuộc Category inactive. Bỏ filter có ba kết quả, true có hai, false có một; hai bản ghi inactive luôn bị loại. Dùng size=1 kiểm trang cuối/COUNT. Nếu DB local có dữ liệu khác, khoanh tập bài bằng keyword/category riêng để so đúng số dòng.

Đọc [OrderIntegrationTest](../../../02-springboot-mybatis/backend/src/test/java/com/learning/mybatis/OrderIntegrationTest.java), method `productFiltersAndSortAreControlled`, và helper [SalesTestSupport](../../../02-springboot-mybatis/backend/src/test/java/com/learning/mybatis/SalesTestSupport.java). Chốt tên/file rồi tự viết test Product phù hợp.

## Bằng chứng để qua bài

Diff filter và test bắt được lỗi content/count lệch nhau.

Trước khi chạy, viết kết quả mong đợi (Expected). Sau khi chạy, ghi kết quả thực tế (Actual) rồi so sánh. Ghi rõ ai đã kiểm, hỗ trợ đã dùng và phần chưa xác minh. Chỉ đánh dấu đạt khi có bằng chứng làm được.

## Điểm nhớ sau lần tự thử

**Trang đang xem khác cả tập đã lọc.**

Đóng ví dụ rồi tự trả lời: Có 7 kết quả phù hợp, size=3 và page=3; hãy dự đoán số dòng tối đa trong content và totalElements.

Nếu vừa được gợi ý, dùng tình huống khác sau quãng học để kiểm tự nhớ. Tra [ví dụ và cách ôn](../08_MEMORY_AND_REVIEW.md) khi cần, không đọc cả thư viện trước chẩn đoán.

## Kết thúc buổi

Thống nhất phần đã thể hiện, hỗ trợ đã dùng, chỗ còn yếu và bước tiếp. Khi yêu cầu lưu, cập nhật [STATE](../STATE.md) và nối [nhật ký](../SESSION_LOG.md). Không tự tạo điểm hoặc commit/push từ lệnh “tiếp tục”.

[Danh sách ngày](README.md) · [Kế hoạch](../01_PLAN_30_DAYS.md)
