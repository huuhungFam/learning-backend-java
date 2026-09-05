# Hướng dẫn REST API, Validation và Swagger

Tài liệu này giải thích các convention phổ biến để Frontend và Backend giao tiếp nhất quán. REST không phải một bộ luật duy nhất cho mọi công ty; team vẫn cần thống nhất contract cụ thể.

---

## 1. RESTful API là gì?
RESTful API là một tập hợp các quy tắc thiết kế đường dẫn (URL) để Frontend và Backend "nói chuyện" mượt mà.

**Convention đặt đường dẫn trong dự án:**
- Project dùng prefix `/api/v1/` để version contract. `/v2` chỉ cần khi có thay đổi không tương thích; API cũ tiếp tục chạy hay không còn phụ thuộc chính sách hỗ trợ của team.
- Tài nguyên dùng danh từ số nhiều như `/categories`, `/products`, `/orders`. Đây là convention nhất quán của project, không phải yêu cầu bắt buộc của HTTP.

**Quy tắc dùng HTTP Method:**
Thay vì dùng chung 1 chữ `POST` cho mọi thứ, ta dùng HTTP Method để thể hiện "Hành động":
- **`GET`**: Lấy dữ liệu và phải có safe semantics; không dùng để tạo, cập nhật hoặc xóa resource nghiệp vụ.
- **`POST`**: Để TẠO MỚI (Ví dụ: `POST /api/v1/orders` - Đặt 1 đơn hàng mới).
- **`PUT`**: Để CẬP NHẬT TOÀN BỘ (Ví dụ: `PUT /api/v1/products/5` - Đè thông tin mới lên sản phẩm số 5).
- **`PATCH`**: Để CẬP NHẬT MỘT PHẦN nhỏ (Ví dụ: `PATCH /api/v1/orders/1/status` - Chỉ sửa trạng thái đơn).
- **`DELETE`**: Để XÓA (Ví dụ: `DELETE /api/v1/categories/2`).

---

## 2. Chuẩn hóa Định dạng Phản hồi (ApiResponse)

Hãy tưởng tượng bạn làm Frontend, khi gọi API:
- Chỗ thì Backend trả về: `"Tạo thành công"` (kiểu String).
- Chỗ thì trả về: `{ "id": 1, "name": "Bánh" }` (kiểu Object).
- Chỗ bị lỗi thì trả về cái mặt mếu `{"error": "Lỗi rồi"}`.
Frontend sẽ phải viết hàng tá lệnh `if/else` để dò xem Backend trả về cái kiểu gì. Cực kỳ thảm họa!

**Giải pháp của dự án:** Dùng class `ApiResponse<T>` để API nghiệp vụ có cùng một contract. Response hiện có thêm `timestamp`, `code`, `path` và `fieldErrors` khi cần:
```json
{
  "timestamp": "2026-08-28T10:00:00",
  "status": 200,
  "message": "Lấy thành công",
  "data": { "id": 1, "name": "Sản phẩm mẫu" }
}
```
Frontend vẫn phải dựa trước hết vào HTTP status thực tế. Trường `code` như `AUTH_1010` giúp xử lý/i18n ổn định hơn việc so sánh nguyên câu message.

---

## 3. Swagger UI là tài liệu sống và công cụ thử nhanh

Dự án đã tích hợp công cụ **OpenAPI (Swagger)**.
- Khi chạy Spring Boot, bạn chỉ cần mở trình duyệt vào link: `http://localhost:8080/swagger-ui/index.html`
- Springdoc quét metadata của Controller để tạo OpenAPI document và giao diện thử API.
- Có sẵn nút "Try it out" để bạn bấm test API trực tiếp ngay trên web.
- Chỗ cần Token, login lấy access token rồi dùng nút **Authorize**.

Swagger không thay hoàn toàn Postman/Bruno/cURL. Swagger phù hợp đọc contract và thử nhanh; API client phù hợp lưu collection, environment, script và chuỗi request phức tạp.

## 4. Validation và lỗi đầu vào

- `@Valid` kiểm tra JSON body dựa trên annotation trong Request DTO.
- `@Validated` cho phép kiểm tra `@RequestParam` như page và size.
- JSON sai cú pháp, enum không tồn tại hoặc tham số sai kiểu phải trả `400`, không phải `500`.
- Vi phạm unique/foreign key được chuyển thành `409 Conflict` trong project.

`@Valid` kiểm tra field trong object con nhưng bỏ qua phần tử null. Vì thế `OrderRequest.items` dùng `List<@NotNull OrderDetailRequest>` cùng `@Valid` và `@NotEmpty`: cả `items: []` lẫn `items: [null]` đều bị từ chối với HTTP 400. Giá Product được giới hạn bởi `@Digits(integer = 13, fraction = 2)` theo cột `DECIMAL(15,2)`; `0.001` và `10000000000000` không hợp lệ.

Ví dụ lỗi field:

```json
{
  "status": 400,
  "code": "SYS_4000",
  "message": "Dữ liệu đầu vào không hợp lệ",
  "path": "/api/v1/products",
  "fieldErrors": {
    "name": "Tên sản phẩm không được để trống"
  }
}
```

## 5. Pagination và Sort

Project nhận page theo kiểu 1-based cho người dùng, rồi đổi thành 0-based cho Spring Data. `size` bị giới hạn từ 1 đến 100. `sortField` phải thuộc allowlist và `sortDir` chỉ nhận `asc`/`desc`; không truyền tùy ý vào `Sort.by()` vì field sai sẽ gây lỗi runtime và làm lộ cấu trúc Entity.

## 6. Contract tạo Order theo loại người gọi

- USER có thể bỏ `customerId` trong `POST /api/v1/orders`; backend lấy userId từ access token rồi tìm Customer liên kết.
- Nếu USER vẫn gửi `customerId`, ID đó phải đúng hồ sơ của chính họ.
- ADMIN/STAFF tạo đơn hộ khách hàng phải gửi `customerId`.

Backend không tin một `customerId` chỉ vì client gửi lên. Permission trả lời “được dùng chức năng nào”, còn ownership trả lời “được thao tác dữ liệu của ai”.

Handler hiện chuẩn hóa thêm: thiếu request parameter/JSON sai trả `400`, đường dẫn không tồn tại trả `404`, sai HTTP method trả `405`, sai `Content-Type` trả `415`.
