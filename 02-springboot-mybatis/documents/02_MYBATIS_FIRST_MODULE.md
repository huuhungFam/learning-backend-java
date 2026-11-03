# Đọc module Category từ đầu

Catalog GET công khai; API ghi cần token có CATALOG_WRITE. Dùng admin local theo README hoặc [bài thực hành API](05_API_PRACTICE_AND_TESTING.md) trước khi thử POST/PUT/DELETE. Source và test đều có comment tiếng Việt từng dòng có ý nghĩa; [sách 24 chương](04_JAVA17_MYBATIS_BACKEND_BOOK.md) giải thích thêm cú pháp Java và toàn bộ backend.

Kết quả cần đạt ở bài này: gửi `{"name":"Books"}`, nhận ID danh mục mới rồi dùng ID đó gọi GET để đọc lại. CRUD nghĩa là thêm, đọc, sửa, xóa; ở đây “xóa” là đặt active=false để ẩn, không xóa dòng thật.

201 là HTTP status báo tạo thành công; 200 báo đọc/cập nhật thành công trong các endpoint này. ID trong JSON định danh danh mục và không liên quan tới số status. Ví dụ DB sinh id=7 thì GET /api/v1/categories/7 đọc danh mục đó; không mặc định ID luôn bắt đầu từ 1 hoặc liên tục.

## 1. Luồng tạo danh mục

```text
POST JSON
  -> CategoryController.create(): đọc body và @Valid
  -> CategoryService.create(): trim dữ liệu, đặt active=true
  -> CategoryMapper.insert(): interface do MyBatis tạo implementation lúc chạy
  -> resources/mapper/CategoryMapper.xml: INSERT
  -> database: tạo dòng mới và sinh id
  -> MyBatis: ghi id vào object Category
  -> service: tạo CategoryResponse bằng constructor
  -> controller: trả 201, Location và JSON
```

Mở song song `src/main/java/com/learning/mybatis/category/` và `src/main/resources/mapper/CategoryMapper.xml` khi đọc.

| Thời điểm | Object / DB đang có gì? |
|---|---|
| Sau đọc JSON | CategoryRequest có name=Books; chưa có dòng DB mới |
| Sau `new Category()` | Model có id=null, chưa INSERT |
| Sau `applyRequest()` | Model có tên; DB vẫn chưa có danh mục mới |
| Sau `categoryMapper.insert(category)` | SQL đã chạy, DB sinh ID và gán vào model; transaction chưa nhất thiết commit |
| Service hoàn tất và commit thành công | Dòng mới được lưu; controller trả response 201 |

Request DTO mang input, model chuẩn bị dữ liệu cho SQL, response DTO chọn dữ liệu được trả. Ba object có thể có field giống nhau nhưng vai trò khác nhau.

## 2. Ghép interface với XML

`@Mapper` đánh dấu interface để MyBatis đăng ký bean. `namespace` trong XML phải khớp tên đầy đủ của interface. `id="findById"` phải khớp tên method Java. Không tự viết class `CategoryMapperImpl` cho MyBatis.

`@Param("id")` đặt tên tham số để XML dùng `#{id}`. Với method nhận nhiều tham số, đặt `@Param` rõ ràng giúp tránh nhầm tên.

Trong XML có nhiều chỗ dùng từ id nhưng chúng không cùng nghĩa: `<select id="findById">` đặt tên câu SQL để ghép method; `WHERE id=#{id}` so cột ID của dòng với tham số; `keyProperty="id"` chọn property Java nhận khóa vừa sinh.

`#{keyword}` tạo tham số bind của PreparedStatement: dữ liệu được truyền riêng với cấu trúc SQL. `${keyword}` thay trực tiếp text vào SQL và không nên dùng cho input người dùng. Nếu sau này thêm sort theo field, chọn field từ allowlist do backend kiểm soát.

## 3. Mapping kết quả SQL

`resultMap` mô tả cột DB đi vào property Java nào. `<id column="id" property="id"/>` xác định cột định danh trong kết quả mapping; primary key thật vẫn do migration SQL khai báo.

Property `name` được truy cập theo getter/setter `getName()`/`setName(...)`. SQL đọc ra cột và giá trị; MyBatis dựng object rồi gán property theo mapping. `setName()` chỉ sửa object Java, không phải câu lệnh UPDATE.

Ví dụ cột `created_at` có thể map sang `createdAt` bằng `<result column="created_at" property="createdAt"/>`. V2 hiện đã thêm timestamp cho Category tại DB; DTO Category hiện chưa xuất timestamp. Order đã map created_at thành createdAt để đọc và thống kê. Việc cột tồn tại không buộc mọi response phải trả cột đó.

`findById()` trả `Optional<Category>` để biểu diễn có/không có dòng. Service tiếp tục kiểm tra active; một dòng vẫn nằm trong DB sau soft delete nhưng API sẽ trả 404.

## 4. INSERT, UPDATE và số dòng ảnh hưởng

`useGeneratedKeys="true" keyProperty="id"` yêu cầu lấy khóa do DB sinh và gán lại vào model. Do đó sau `insert(category)`, service có thể dùng `category.getId()`.

`insert()`, `update()` và `deactivate()` trả số dòng ảnh hưởng. Với update/delete theo một ID, service kiểm tra có đúng một dòng được cập nhật; 0 dòng nghĩa là không có bản ghi active phù hợp. Object đã đổi field không chứng minh rằng DB đã đổi: phải có câu SQL ghi dữ liệu.

## 5. Tìm kiếm và phân trang

`<if>` chỉ thêm điều kiện tên khi keyword không rỗng. `LIMIT` giới hạn số dòng, `OFFSET` bỏ qua số dòng phía trước. Với page=2, size=20, offset=(2-1)*20=20. `ORDER BY id` tạo thứ tự ổn định khi phân trang.

API hiện trả PageResponse với content, page, size, totalElements và totalPages. COUNT dùng cùng fragment filter với query content; test kiểm hai kết quả khớp nhau. `%`/`_` trong keyword mang nghĩa wildcard của LIKE.

## 6. Transaction vẫn thuộc Spring

`@Transactional` ở service bao các mapper call trong cùng giao dịch khi dùng datasource do starter cấu hình. Không tự mở SqlSession/commit trong service này.

Category chủ yếu ghi một bảng. Module Order hiện đã triển khai rollback nhiều thao tác: trừ kho, insert order, insert details; nếu bước sau fail thì toàn bộ rollback. Hãy học Category trước rồi đọc OrderService và test rollback.

## 7. Tự kiểm chứng

Chạy `mvnw.cmd test`. Đọc `CategoryIntegrationTest`: request tạo/cập nhật được kiểm tra bằng request GET mới; soft delete được kiểm tra thêm trực tiếp tại DB; tên trùng trả 409; input sai trả 400; ID thiếu trả 404.

H2 ở đây giúp kiểm tra mapping và logic nhanh. Cần test PostgreSQL riêng cho SQL đặc thù, lock và concurrency.

Tự kiểm tra trước khi sang Product: ID được tạo ở đâu? Vì sao đổi name trong object chưa đủ để lưu DB? Vì sao danh mục đã ẩn vẫn làm tên trùng? Hướng trả lời lần lượt là generated key, SQL UPDATE tường minh và UNIQUE vẫn áp dụng với dòng soft delete.

Nguồn: [MyBatis XML mapper](https://mybatis.org/mybatis-3/sqlmap-xml.html), [dynamic SQL](https://mybatis.org/mybatis-3/dynamic-sql.html), [MyBatis-Spring transactions](https://mybatis.org/spring/transactions.html).
