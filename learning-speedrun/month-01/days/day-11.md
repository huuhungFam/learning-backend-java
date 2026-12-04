# Ngày 11 Product JOIN filter và phân trang

Phiên bản đề: workbook-1. Mã câu giữ nguyên khi chuyển AI. Bạn có thể làm từng phần rồi nộp chấm; phần trống chưa phải câu sai.

Điền [file trả lời ngày 11](../answers/day-11.txt). Khi cần AI, dùng [PROMPT](../PROMPT.md); khi cần giảng trực tiếp, yêu cầu hỏi một câu mỗi lượt.

## Mục tiêu

Tự thêm một filter mà content và COUNT luôn cùng bộ điều kiện.

## Chuẩn bị để hiểu bài

Một trang chỉ chứa một phần của tập kết quả; COUNT đếm toàn bộ tập đã lọc. Bộ lọc mới phải đi vào cả query content và COUNT. Boolean có thể null thể hiện ba trạng thái thiếu/true/false, còn primitive false làm mất trạng thái thiếu. Sắp xếp cần thứ tự ổn định khi nhiều dòng bằng giá trị sort.

Tên kỹ thuật chưa rõ có thể tra [từ và ví dụ](../_support/08_MEMORY_AND_REVIEW.md). Ví dụ mở để học khác phần tự nhớ/kiểm độc lập; ghi hỗ trợ đã dùng.

## Tài liệu và source cần mở

- [ProductController.java](../../../02-springboot-mybatis/backend/src/main/java/com/learning/mybatis/product/ProductController.java)

- [ProductMapper.java](../../../02-springboot-mybatis/backend/src/main/java/com/learning/mybatis/product/ProductMapper.java)

- [ProductMapper.xml](../../../02-springboot-mybatis/backend/src/main/resources/mapper/ProductMapper.xml)

- [DB01 bài 2](../_support/03_DATABASE_LABS.md#bài-db01-query-có-ý-nghĩa)

## Câu hỏi tự trả lời

### D11-Q01

Với bảy kết quả và size=3, hãy tính offset của từng trang hợp lệ và giải thích totalElements có đổi theo trang không.

### D11-Q02

Filter inStock không được truyền khác inStock=false theo đặc tả bên dưới thế nào?

### D11-Q03

Content lọc Product active nhưng COUNT quên lọc Category active sẽ gây lỗi quan sát nào?

### D11-Q04

Hai Product cùng giá và kho: vì sao cần thêm ID vào quy tắc sort đã cho phép?

### D11-Q05

Có 7 kết quả phù hợp, size=3 và page=3; hãy dự đoán số dòng tối đa trong content và totalElements.

## D11-LAB01 — Thực hành

Tự triển khai inStock đúng đặc tả đã có trong bài này, sau khi chốt file được sửa. Dùng fixture riêng còn/hết hàng, Product inactive, Category inactive; kiểm thiếu/true/false/abc và size=1. Tự viết test Product để bắt content/COUNT lệch nhau. Nộp diff, source test, lệnh và output; không cần migration.

## Đặc tả inStock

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

## Bằng chứng cần nộp

Diff filter và test bắt được lỗi content/count lệch nhau.

Nộp code/query ở file thật, lệnh và thư mục chạy, Expected viết trước, Actual sau khi chạy. Trong file TXT ghi đường dẫn tương đối và đoạn output ngắn đã bỏ secret; chưa chạy thì ghi rõ. Chỉ sửa source/ghi DB sau khi phạm vi được đồng ý. [Nơi đặt file code và cách chạy](../_support/PRACTICE_FILES.md).

## Cách dùng thời gian và ôn lại

Dùng 5–7 giờ theo [setup](../00_SETUP.md), gồm đọc/giải thích, tự làm, test/debug và nghỉ. Ngày kiểm mốc dùng phần thực hành cho bài kiểm, không cộng thêm một buổi. Q05 dùng ở cuối buổi hoặc lượt ôn; đóng ví dụ trước khi trả lời. Sau khi đọc phản hồi, tự sửa và ghi lần sửa ở đúng mã câu, giữ lại lần trả lời trước.

AI chấm theo [hướng dẫn chung](../_support/GRADING_GUIDE.md) và [tiêu chí theo mã câu](../_support/QUESTION_CRITERIA.md). Câu tương tác bổ sung chỉ hỏi khi cần kiểm chỗ còn mơ hồ; không thay đề chính giữa lần chấm. Ghi mốc học khi bạn yêu cầu lưu; không tự đánh dấu qua ngày vì đã mở file.

[Danh sách ngày](README.md) · [Kế hoạch](../_support/01_PLAN_30_DAYS.md) · [Hướng dẫn sử dụng](../README.md)
