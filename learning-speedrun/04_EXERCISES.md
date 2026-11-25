# Bài tập và cách nộp bằng chứng

Đây là yêu cầu thực hành, không phải chức năng mới đã được triển khai trong đợt setup. Bàn rõ phạm vi trước khi thay đổi source hoặc dữ liệu.

## Ba cách luyện

1. **Đọc và dự đoán:** mở một method, tự ghi input/output, DB đổi gì và lỗi nào có thể xảy ra; sau đó mới chạy.
2. **Sửa một lát cắt nhỏ:** từ contract đến SQL và test, tránh cùng lúc học quá nhiều module.
3. **Tự dựng lại:** sau khi đã hiểu, làm một biến thể mà không sao chép lời giải cũ. AI kiểm diff và hỏi lý do.

## Danh sách bài theo thứ tự

| Mã | Yêu cầu | Bằng chứng tối thiểu |
| --- | --- | --- |
| E01 | Vẽ GET categories từ HTTP tới DB | Luồng đúng file, tự giải thích |
| E02 | Dựng DTO Java nhỏ cho input hợp lệ/sai | Java biên dịch và ví dụ null/blank |
| E03 | Theo insert/generated key và update XML | Giải thích id trước/sau SQL, GET kiểm lại |
| E04 | Kiểm CRUD Category và lỗi | Thành công, trùng tên, sai input, soft delete |
| E05 | Ticket thêm filter inStock cho Product | Content và COUNT cùng điều kiện, test true/false/bỏ filter |
| E06 | Tạo ma trận lỗi API | Request, quyền, expected/actual và nơi xử lý |
| E07 | Kiểm Customer /me và ownership | USER không tự chọn hồ sơ người khác |
| E08 | Kiểm refresh rotation và permission | Token cũ bị từ chối; thiếu quyền bị chặn |
| E09 | Chứng minh rollback Order | Bước sau lỗi, tồn kho/đơn/detail không thay đổi một phần |
| E10 | Kiểm hủy idempotent và report | Hủy lặp không hoàn thêm; mô tả đúng mốc thời gian |
| E11 | Theo CRUD tương ứng trong JPA | Bảng so mapper với repository/entity |
| E12 | Tự viết test JPA round trip Category và phân tích fetch | PUT rồi GET mới kiểm dữ liệu, case input sai; giải thích giới hạn test |
| E13 | Ticket tổng hợp tự chọn trong phạm vi | Contract, diff, test lỗi/thành công, README thao tác |

E05 là chức năng đề xuất để tập viết, không phải tính năng có sẵn. Trước khi làm, kiểm source để xác nhận chưa có cùng filter. E13 phải là biến thể mới hoặc yêu cầu khác bài đã được hướng dẫn, tránh tính việc chép lại E05 là kiểm tra độc lập.

## Contract của E05

Behavior mục tiêu cho **GET /api/v1/products** sau khi bạn đồng ý sửa, chưa phải API hiện có:

| Input | Hành vi cần triển khai |
| --- | --- |
| Không có `inStock` | Giữ bộ lọc cũ, không thêm điều kiện tồn kho |
| `inStock=true` | Chỉ `stock_quantity > 0` |
| `inStock=false` | Chỉ `stock_quantity = 0` |
| `inStock=abc` | 400 do không chuyển được sang boolean |

Cần trạng thái thiếu/true/false, chẳng hạn nullable Boolean; primitive mặc định false làm mất ý nghĩa “không lọc”. Không đổi quy tắc active, keyword, categoryId, giá, sort hoặc page. Content và COUNT phải cùng điều kiện; bài này không cần migration.

Fixture: hai sản phẩm active còn hàng, một active hết hàng, một product inactive và một product thuộc category inactive. Trong tập này, bỏ filter trả 3, true trả 2, false trả 1; hai bản ghi inactive luôn bị loại. Dùng size=1 kiểm trang cuối/COUNT. DB local có dữ liệu cũ thì khoanh bằng keyword/category riêng, không so tổng cả DB với số fixture.

Đọc [OrderIntegrationTest](../02-springboot-mybatis/backend/src/test/java/com/learning/mybatis/OrderIntegrationTest.java), method `productFiltersAndSortAreControlled`, và helper [SalesTestSupport](../02-springboot-mybatis/backend/src/test/java/com/learning/mybatis/SalesTestSupport.java). Không sửa test Category chỉ vì đó là ví dụ phân trang. Tạo test Product riêng sau khi chốt tên/file.

## Cách nộp một bài

```text
Mã bài:
Yêu cầu đã chốt:
Dự đoán trước khi chạy:
File đã thay đổi:
Lệnh và thư mục chạy:
Expected:
Actual:
Bằng chứng (test/log/response/diff đã bỏ secret):
Giải thích cơ chế:
Chỗ còn cần gợi ý:
Loại hỗ trợ (tra API / gợi ý logic / lời giải):
Kỹ năng và phạm vi đã kiểm:
```

Ghi Expected trước Actual giúp phát hiện hiểu lầm. Với lỗi cần giữ status và body có ý nghĩa, không chỉ chụp một dòng “failed”.

## Ticket gợi ý ngày 13

Chọn một ticket sau khi xem trình độ: thêm một filter catalog khác có COUNT đồng nhất; thêm field nghiệp vụ nhỏ với migration mới; hoặc một API đọc có permission/ownership. Viết rõ bảng/field/endpoint trước khi code.

Tiêu chí chung: input được kiểm tra; response có contract; quyền đúng; SQL/mapping đúng; có test thành công và thất bại; giải thích được lựa chọn; tài liệu chạy được. Không dùng payment hoặc tích hợp ngoài làm bài mặc định vì vượt thời gian và phạm vi backend hiện tại.

## Hướng dẫn không làm lộ lời giải

Bài từng ngày có câu hỏi mẫu để biết mục tiêu. AI không gửi toàn bộ ngân hàng câu hỏi kèm đáp án. Nếu người học đã đọc lời giải trong sách, dùng dữ liệu/tình huống mới trước khi chấm tự làm.
