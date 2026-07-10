# 🌐 Hướng Dẫn Tiêu Chuẩn RESTful API & Swagger

Tài liệu này giải thích cách giao tiếp giữa Frontend (Web/Mobile) và Backend (Spring Boot Java) sao cho đúng chuẩn quốc tế.

---

## 1. RESTful API là gì?
RESTful API là một tập hợp các quy tắc thiết kế đường dẫn (URL) để Frontend và Backend "nói chuyện" mượt mà. 

**Quy tắc đặt tên đường dẫn trong dự án:**
- Bắt buộc phải có chữ `/api/v1/` để phân biệt version. Nếu tương lai code đổi mới cấu trúc, ta xây `/api/v2/`. Các ứng dụng cũ gọi `/v1` vẫn chạy bình thường, không bị sập.
- Tên tài nguyên **luôn là danh từ SỐ NHIỀU** (Ví dụ: `/categories`, `/products`, `/orders`). Không dùng động từ (không viết `/get-all-product`).

**Quy tắc dùng HTTP Method:**
Thay vì dùng chung 1 chữ `POST` cho mọi thứ, ta dùng HTTP Method để thể hiện "Hành động":
- **`GET`**: Chỉ để XEM, LẤY dữ liệu (Ví dụ: `GET /api/v1/products` - Lấy DS sản phẩm).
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

**Giải pháp của dự án:** Dùng class `ApiResponse<T>`. 100% mọi API trả về cho Frontend BẮT BUỘC phải nằm gọn trong một cái khuôn thống nhất có 3 thông tin:
```json
{
  "status": 200,                  // Mã code HTTP (200 là xanh, 400 là vàng, 500 là đỏ)
  "message": "Lấy thành công",    // Chữ tiếng Việt báo cáo tình hình
  "data": { ... }                 // Dữ liệu chính nằm gọn trong lõi này
}
```
Nhờ vậy, Frontend chỉ việc viết 1 đoạn code dùng chung cho toàn bộ dự án: `if (res.status == 200) { alert(res.message); vẽ(res.data); }`.

---

## 3. Swagger UI - Không cần Postman nữa!

Việc mở phần mềm Postman lên, gõ URL, gõ Body JSON rất mất thời gian.
Dự án đã tích hợp công cụ **OpenAPI (Swagger)**.
- Khi chạy Spring Boot, bạn chỉ cần mở trình duyệt vào link: `http://localhost:8080/swagger-ui/index.html`
- Nó sẽ ngầm tự quét toàn bộ `@RestController` của bạn và vẽ ra một trang Web siêu xịn sò liệt kê sạch sẽ mọi API hiện có.
- Có sẵn nút "Try it out" để bạn bấm test API trực tiếp ngay trên web.
- Chỗ nào cần Token (Bảo mật), bạn cứ Login lấy cái chuỗi, rồi ấn vào nút ổ khóa 🔒 góc trên cùng của Swagger dán vào là xong!
