# REST API, Validation và Swagger

Đọc sau chương 6 của sách `01`. API là cách client (trình duyệt hoặc chương trình khác) gọi chức năng backend. Contract là thỏa thuận gồm URL, method, dữ liệu gửi, kết quả và lỗi có thể nhận.

## 1. Đọc một request

```http
GET /api/v1/products?page=1&size=10
Authorization: Bearer <access-token>
Accept: application/json
```

- `GET` là HTTP method: yêu cầu đọc.
- `/api/v1/products` là đường dẫn tới danh sách sản phẩm.
- `page=1&size=10` là query parameter: trang đầu, tối đa 10 phần tử.
- Header là thông tin đi kèm: `Authorization` gửi token, `Accept` nói client muốn nhận JSON.
- Body là dữ liệu gửi lên, thường có khi tạo/sửa. Request GET trên không có body.

JSON là văn bản biểu diễn dữ liệu, ví dụ `{"name":"Bàn phím","price":100}`. Tên field và chuỗi dùng dấu nháy kép; số không cần nháy kép.

REST tổ chức API quanh tài nguyên như sản phẩm/đơn hàng, kết hợp HTTP method và ý nghĩa response; không chỉ là đặt tên URL. Project dùng các convention sau:

| Method | Dùng trong project | Ví dụ |
|---|---|---|
| GET | Đọc, không chủ ý sửa dữ liệu nghiệp vụ | /products/1 |
| POST | Tạo resource hoặc thực hiện hành động | /products, /auth/login |
| PUT | Cập nhật đầy đủ các field có trong Request DTO | /products/1 |
| PATCH | Cập nhật một phần theo luật nghiệp vụ | /orders/1/status?status=SHIPPED |
| DELETE | Vô hiệu hóa resource bằng active=false | /products/1 |

Các URL trên có prefix `/api/v1`. `GET /products/1` lấy một sản phẩm; `GET /products?page=1&size=10` lấy danh sách. Thay method không tự cấp quyền: endpoint vẫn kiểm tra token và permission.

## 2. Đọc một response

HTTP status là mã kết quả thật của request. Body JSON của API nghiệp vụ được bọc trong `ApiResponse<T>`: `T` là kiểu dữ liệu bên trong `data`.

Ví dụ response thành công được rút gọn:

```json
{
  "status": 200,
  "message": "Lấy thành công",
  "data": {"id": 1, "name": "Bàn phím"}
}
```

Khi validation thất bại:

```json
{
  "status": 400,
  "code": "SYS_4000",
  "message": "Dữ liệu đầu vào không hợp lệ",
  "fieldErrors": {"name": "Tên sản phẩm không được để trống"}
}
```

`status` trong body nhắc lại HTTP status; `code` là mã lỗi riêng của project; `fieldErrors` chỉ ra input nào sai. Không nhầm `AUTH_1010` với HTTP status 401. Code/message/timestamp không phải dữ liệu sản phẩm.

Mã thường gặp: 200 đọc/sửa thành công, 201 tạo thành công, 400 input sai, 401 chưa xác thực, 403 thiếu quyền, 404 không tìm thấy, 409 xung đột nghiệp vụ/dữ liệu, 500 lỗi hệ thống ngoài dự kiến. Client dựa vào HTTP status và code, không so nguyên câu message để quyết định nghiệp vụ.

## 3. Validation kiểm tra gì?

Validation là kiểm tra dữ liệu đầu vào. Controller dùng `@Valid` để kích hoạt các rule của Request DTO, chẳng hạn `@NotBlank` không cho tên rỗng.

- `@Valid` kiểm tra field của object con; phần tử null cần rule riêng. Order dùng `@NotEmpty`, `@Valid` và `List<@NotNull OrderDetailRequest>` để chặn cả `[]` và `[null]`.
- `@Validated` trên Controller cho phép kiểm tra tham số như `page >= 1`, `1 <= size <= 100`.
- Product.price không null/âm, tối đa 13 chữ số nguyên và 2 chữ số thập phân. Giá `0` hợp lệ; `0.001` không hợp lệ.
- Category có tồn tại/active không là kiểm tra nghiệp vụ trong Service; annotation kiểu dữ liệu chưa trả lời được việc đó.

Project trả 400 cho JSON/parameter sai, 405 khi sai HTTP method, 415 khi sai Content-Type; unique/foreign-key conflict được handler chuyển thành 409.

## 4. Thử một API bằng Swagger

Swagger UI là trang đọc mô tả và gửi thử API; bản thân trang này không phải backend hay database.

1. Chạy backend theo chương 2 sách `01`; mở `http://localhost:8080/swagger-ui/index.html`.
2. Mở `POST /api/v1/auth/login` → Try it out, dùng body:
   `{"email":"admin@example.com","password":"Admin@123"}`.
3. Execute → cần thấy HTTP 200 và `data.accessToken`.
4. Bấm Authorize, dán riêng access token vào ô Bearer rồi xác nhận.
5. Gọi `GET /api/v1/categories` → cần thấy HTTP 200 và `data` là danh sách. Nếu chưa có token, API protected trả 401.

Không thêm chữ `Bearer` hai lần: Swagger tự thêm tiền tố cho scheme Bearer của project. Dùng tài khoản mẫu cho môi trường học. Bấm được API không thay test tự động; JUnit/MockMvc giúp kiểm tra lại khi code đổi.

## 5. Quy tắc riêng của project cần nhớ

- API dùng page 1-based; Service đổi sang 0-based của Spring Data. Sort field phải nằm trong danh sách server cho phép; `sortDir` nhận `asc/desc`.
- USER tạo Order có thể bỏ customerId; backend suy ra Customer gắn với tài khoản. Nếu gửi ID thì phải là của mình. ADMIN/STAFF tạo hộ cần truyền customerId.
- Tổng tiền vượt `9999999999999.99` trả `409/ORD_5006`; hoàn kho vượt `2147483647` trả `409/ORD_5007`, giữ nguyên dữ liệu.
- `/v1` là cách project version contract. Khi đổi API không tương thích, team cần chính sách version/hỗ trợ; sửa bug không mặc định cần tạo v2.

Các quy tắc trên mô tả project hiện tại. Khi làm API khác, đọc contract của API đó thay vì mặc định mọi hệ thống giống nhau.
