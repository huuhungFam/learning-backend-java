# Lộ trình học Frontend từ số 0 đến mức Fresher

Mục tiêu không phải thuộc thật nhiều thư viện. Mục tiêu là tự giải thích và tự làm được luồng: nhập form, quản lý state, gọi API, xử lý JWT, hiển thị dữ liệu, lỗi và quyền truy cập.

## 1. Trước khi đọc React

Người bắt đầu từ số 0 cần biết bốn thao tác trước:

1. Mở PowerShell tại thư mục project và dùng `cd`, `dir`.
2. Kiểm tra `node --version` và `npm --version`.
3. Mở DevTools bằng `F12`, tìm tab Console và Network.
4. Phân biệt: terminal chạy Vite, terminal chạy Spring Boot và trình duyệt là ba nơi khác nhau.

Nếu chưa hiểu HTML/CSS/JavaScript, đọc các chương 1-7 trong `10_TYPESCRIPT_FRONTEND_BEGINNER_BOOK.md` trước khi cố đọc toàn bộ `App.tsx`.

## 2. Hệ thống đang xây

- Đăng ký, đăng nhập, logout và tự refresh access token.
- Xem danh mục, sản phẩm.
- ADMIN/STAFF quản lý catalog, khách hàng và mọi đơn hàng.
- USER tạo và xem đơn thuộc chính tài khoản.
- Hiển thị loading, empty state, validation và lỗi API.

Backend chỉ mở tự do `POST /api/v1/auth/register`, `/login`, `/refresh`, Swagger và health check. Các API nghiệp vụ đều cần token, sau đó `@PreAuthorize` tiếp tục kiểm tra permission.

## 3. Role, permission và ownership

| Role | Permission quan trọng | Hành vi Frontend |
| --- | --- | --- |
| ADMIN | Tất cả permission | Màn hình quản lý đầy đủ |
| STAFF | Catalog, customer, toàn bộ order | Màn hình vận hành đầy đủ |
| USER | `CATEGORY_READ`, `PRODUCT_READ`, `ORDER_CREATE`, `ORDER_VIEW_OWN` | Catalog chỉ xem, đơn hàng của tôi |

Ba khái niệm không được trộn lẫn:

- Authentication: “Bạn là ai?” Access token trả lời câu này.
- Permission: “Bạn được thực hiện hành động nào?” `PRODUCT_WRITE` là một ví dụ.
- Ownership: “Bản ghi này có thuộc về bạn không?” USER tạo/xem Order thông qua Customer gắn với tài khoản đó; USER không có permission quản trị Customer.

Frontend không đọc email để đoán role. Nó thử API quản lý; nếu nhận `403`, nó gọi `/orders/me`. Đây là capability detection đơn giản cho project hiện tại. Dự án lớn thường có endpoint `/me` trả profile và permission để UI dựng menu chính xác hơn.

## 4. Luồng dữ liệu cần thuộc

```text
Người dùng nhập
  -> onChange nhận event.target.value
  -> setState lưu ảnh chụp mới của form
  -> submit chặn reload bằng preventDefault
  -> api.ts gọi fetch và gắn Bearer token
  -> Spring Security kiểm tra token + permission + ownership
  -> Backend trả ApiResponse<T>
  -> Frontend lấy data hoặc fieldErrors
  -> setState làm React render lại
```

Móc nhớ: **input -> state -> API -> state -> UI**.

## 5. Thứ tự đọc source

1. `src/lib/types.ts`: hợp đồng DTO, generic và optional field.
2. `src/lib/format.ts`: hàm thuần dễ hiểu và dễ test.
3. `src/lib/errors.ts`: thu hẹp `unknown`, lỗi chung và lỗi từng field.
4. `src/lib/storage.ts`: access token, refresh token và rủi ro localStorage.
5. `src/lib/api.ts`: wrapper fetch, URL môi trường, 401, single-flight refresh một lần, request ID, lỗi non-JSON và 403.
6. `src/main.tsx`: điểm React gắn vào `<div id="root">`.
7. `App` trong `src/App.tsx`: state dùng chung và tải dữ liệu.
8. `ProductsSection`: đọc mẫu CRUD hoàn chỉnh đầu tiên.
9. Các Section còn lại: nhận ra mẫu lặp thay vì học lại từ đầu.
10. `styles.css`: selector, box model, Flexbox, Grid, responsive.

`App.tsx` cố tình để các màn hình cạnh nhau trong giai đoạn đầu để dễ tìm bằng chữ trên UI. Sau khi hiểu luồng, bài refactor bắt buộc là tách mỗi Section thành một file component.

## 6. Vì sao một số đoạn code trông dài?

Một controlled input thường có đủ bốn phần:

```tsx
<input
  required
  value={form.name}
  onChange={(event) => setForm({ ...form, name: event.target.value })}
  aria-invalid={Boolean(fieldErrors.name)}
/>
```

- `required`: phản hồi nhanh từ trình duyệt.
- `value`: UI lấy dữ liệu từ React state.
- `onChange`: người dùng nhập thì tạo state mới.
- `aria-invalid`: báo trạng thái lỗi cho công cụ hỗ trợ.

Backend vẫn validate lần cuối. Không được xem validation frontend là bảo mật.

## 7. Các trạng thái một màn hình phải có

- Initial: chưa tải.
- Loading: đang gọi API, khóa thao tác có thể gửi lặp.
- Success: hiển thị dữ liệu/thông báo.
- Empty: request thành công nhưng danh sách rỗng.
- Validation error: gắn lỗi đúng input.
- API error: 401, 403, 404, 409 hoặc 500.

Nhìn một bảng trống mà không có lời giải thích là UX chưa hoàn chỉnh. Nhìn nút vẫn bấm được liên tục khi đang tạo đơn cũng là dấu hiệu cần sửa.

## 8. Bài thực hành theo tầng

### Tầng 1: quan sát, chưa sửa code

1. Login ADMIN và USER, ghi lại endpoint khác nhau trong Network.
2. Tìm `Authorization` trong request headers.
3. Nhập form sai và so sánh lỗi trình duyệt với response Backend.

### Tầng 2: sửa một dòng

1. Đổi câu empty state.
2. Thêm một cột vào bảng sản phẩm.
3. Sửa test trong `format.test.ts`, chạy `npm test` và đọc lỗi.

### Tầng 3: thêm state và hành vi

1. Tìm kiếm sản phẩm phía client.
2. Phân trang thật bằng `page`, `totalPages`, nút Trước/Sau.
3. Cho đơn hàng có nhiều dòng sản phẩm và không chọn trùng.

### Tầng 4: refactor như lúc đi làm

1. Tách từng Section khỏi `App.tsx`.
2. Tạo component dùng lại cho `FieldError`, empty state và confirm dialog.
3. Thêm React Testing Library cho login và form sản phẩm.
4. Thêm Playwright cho luồng login -> tạo sản phẩm -> logout.

## 9. Checklist tự đánh giá

- [ ] Tự giải thích props khác state.
- [ ] Biết vì sao không sửa state trực tiếp.
- [ ] Biết controlled input hoạt động thế nào.
- [ ] Đọc được `ApiResponse<PageResponse<Product>>`.
- [ ] Biết `fetch` không tự throw khi HTTP 400/500.
- [ ] Phân biệt 401 và 403.
- [ ] Giải thích USER vì sao không cần gửi `customerId` khi tạo đơn.
- [ ] Biết request gốc chỉ được retry hữu hạn và vì sao nhiều lỗi 401 đồng thời phải dùng một refresh Promise chung.
- [ ] Hiển thị được loading, empty và field error.
- [ ] Dùng Network tab tìm nguyên nhân request lỗi.
- [ ] Chạy được `npm test`, `npm run build`, `npm audit`.
- [ ] Tự thêm được một CRUD mới dựa trên mẫu hiện tại.

Khi chưa tick được mục nào, quay lại đúng file chịu trách nhiệm cho mục đó. Đừng đọc lại toàn bộ project từ đầu.
