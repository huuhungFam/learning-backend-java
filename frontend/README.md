# Frontend học đủ dùng cho Fresher

Frontend này được viết để khớp với backend Spring Boot trong repo hiện tại: auth JWT, danh mục, sản phẩm, khách hàng và đơn hàng.

## Cách chạy

```bash
cd frontend
npm install
npm run dev
```

Mở trình duyệt tại `http://127.0.0.1:5173`.

Backend cần chạy trước:

```bash
cd ..
docker compose up -d
.\mvnw.cmd spring-boot:run
```

## Tài khoản mẫu

| Email | Password | Quyền |
| --- | --- | --- |
| admin@example.com | Admin@123 | ADMIN |
| staff@example.com | Staff@123 | STAFF |
| user@example.com | User@123 | USER |

## Học theo thứ tự

1. `src/lib/types.ts`: học cách Frontend mô tả dữ liệu Backend trả về. Đây là "bản hợp đồng".
2. `src/lib/storage.ts`: học cách lưu token trong trình duyệt. Đây là "cất vé vào cổng".
3. `src/lib/api.ts`: học cách dùng `fetch`, `Authorization: Bearer ...`, wrapper `ApiResponse<T>`. Đây là "người giao thư".
4. `src/App.tsx`: học state, form, submit, render bảng, chia màn hình. Đây là "bộ não của màn hình".
5. `src/styles.css`: học layout dashboard đơn giản, dễ đọc, không phụ thuộc thư viện CSS. Đây là "cách sắp xếp bàn làm việc".

## Điểm cần nhớ lâu

- Frontend không đoán dữ liệu. Nó đọc hợp đồng API qua DTO/Swagger/type.
- Login trả token. Token được gửi lại ở header `Authorization`.
- Backend trả `ApiResponse<T>`, nên frontend mở `data` để lấy dữ liệu chính.
- `401` là chưa có vé hoặc vé hỏng. `403` là có vé nhưng không đủ quyền.
- Role không nên chỉ chặn bằng UI. Backend vẫn là nơi quyết định cuối cùng.
- Vite proxy giúp học trước luồng gọi API mà chưa cần xử lý CORS.

## Bài test nhớ lâu

1. Chưa đăng nhập, bấm "Làm mới": bạn sẽ thấy Backend yêu cầu token.
2. Đăng nhập `user@example.com`, xem sản phẩm/danh mục: token hợp lệ nên gọi được.
3. Dùng tài khoản USER tạo sản phẩm: Backend trả `403` vì thiếu role ADMIN/STAFF.
4. Đăng nhập `admin@example.com`, tạo sản phẩm: request có token và có đúng role nên thành công.
