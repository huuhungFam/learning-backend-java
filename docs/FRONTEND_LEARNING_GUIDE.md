# Lộ trình học Frontend đủ dùng với Backend Spring Boot

Mục tiêu của phần này không phải học thật nhiều thư viện, mà là học đúng những kỹ năng Fresher thường phải dùng khi nối Frontend với Backend.

## 1. Bạn đang xây cái gì?

Backend trong repo này là hệ thống quản lý đơn hàng nhỏ:

- Đăng nhập và đăng ký qua JWT.
- Quản lý danh mục.
- Quản lý sản phẩm.
- Quản lý khách hàng.
- Quản lý đơn hàng và trạng thái đơn.

Frontend trong thư mục `frontend/` là giao diện đơn giản để gọi các API đó. Nó cố tình không làm màu quá nhiều để bạn tập trung vào luồng thật: nhập form, gọi API, nhận JSON, cập nhật giao diện.

Điểm quan trọng: trong `SecurityConfig`, backend chỉ mở tự do `/api/v1/auth/**` và Swagger. Các API còn lại đều cần token. Một vài controller không ghi `@PreAuthorize` ở hàm GET, nhưng vẫn cần đăng nhập vì luật tổng ở SecurityConfig chặn trước.

## 2. Vì sao dùng React + TypeScript + Vite?

- React: phổ biến trong tuyển Fresher Frontend.
- TypeScript: giúp nhìn sai dữ liệu sớm, ví dụ Backend trả `stockQuantity` nhưng bạn gõ nhầm `stock`.
- Vite: chạy nhanh, cấu hình ít, phù hợp học dự án nhỏ.

## 3. Luồng chạy cần nhớ

```text
Người dùng nhập form
  -> React lưu vào state
  -> submit form
  -> api.ts gọi fetch
  -> Vite proxy chuyển request sang Spring Boot
  -> Backend trả ApiResponse<T>
  -> Frontend lấy data
  -> setState để vẽ lại bảng
```

Nếu nhớ được luồng này, bạn sẽ không còn cảm giác Frontend là một đống code rời rạc.

Móc nhớ ngắn:

- `state đổi` -> React vẽ lại màn hình.
- `submit form` -> gọi hàm xử lý.
- `api.ts` -> gửi HTTP request.
- `ApiResponse.data` -> dữ liệu thật để đưa vào bảng.

## 4. Cách đọc code

### Bước 1: Đọc `src/lib/types.ts`

File này giống bản hợp đồng. Backend nói trả về sản phẩm có `id`, `name`, `price`, `stockQuantity`, `categoryName`; Frontend ghi lại đúng như vậy bằng TypeScript.

Khi đi làm, đừng đoán field. Hãy đọc Swagger, DTO hoặc tài liệu API.

### Bước 2: Đọc `src/lib/api.ts`

Đây là nơi quan trọng nhất khi nối Frontend với Backend.

Bạn cần hiểu 4 ý:

- `fetch()` là hàm trình duyệt dùng để gọi API.
- `method` quyết định hành động: `GET`, `POST`, `PUT`, `PATCH`, `DELETE`.
- `body` là dữ liệu gửi lên Backend, thường là JSON.
- `Authorization: Bearer <token>` chứng minh người dùng đã đăng nhập.

Hãy nhớ `api.ts` như một người giao thư:

- `path` là địa chỉ nhà người nhận.
- `method` là loại việc cần làm.
- `body` là món đồ bỏ trong thùng thư.
- `headers.Authorization` là thẻ nhân viên để qua cổng bảo vệ.
- `response.data` là món đồ Backend gửi ngược lại.

### Bước 3: Đọc `src/App.tsx`

Đọc theo từng màn hình:

- `AuthPanel`: đăng nhập, đăng ký, lưu token.
- `ProductsSection`: thêm, sửa, xóa, hiển thị sản phẩm.
- `CategoriesSection`: CRUD danh mục.
- `CustomersSection`: API cần quyền ADMIN hoặc STAFF.
- `OrdersSection`: tạo đơn và đổi trạng thái.

Mẹo học: tìm một dòng chữ đang thấy trên màn hình, ví dụ "Tạo sản phẩm", rồi tìm dòng đó trong code. Từ đó lần ngược ra state, form và hàm submit.

## 5. Những bài học đi làm nằm trong project này

### Bài học 1: UI không thay Backend phân quyền

Bạn có thể ẩn nút "Xóa" trên UI, nhưng người dùng vẫn có thể tự gọi API bằng DevTools hoặc Postman. Vì vậy Backend vẫn phải có `@PreAuthorize`.

### Bài học 2: Token là vé vào cổng

Đăng nhập thành công chưa có nghĩa Backend nhớ bạn bằng session. Dự án này dùng JWT stateless, nên mỗi request cần quyền đều phải gửi token.

### Bài học 3: State là ảnh chụp hiện tại của màn hình

Khi gọi API tạo sản phẩm xong, Backend đã có dữ liệu mới. Nhưng giao diện chỉ đổi khi React state đổi. Vì vậy code gọi lại `onReload()` để tải dữ liệu mới rồi `setProducts(...)`.

### Bài học 4: TypeScript giúp bạn sai sớm

Sai sớm trong lúc code tốt hơn sai muộn khi demo. Nếu type viết đúng theo DTO, nhiều lỗi sẽ hiện ngay trong editor.

### Bài học 5: 401 khác 403

- `401 Unauthorized`: chưa đăng nhập, token sai, hoặc token hết hạn.
- `403 Forbidden`: đã đăng nhập rồi, nhưng role không đủ quyền.

Ví dụ dễ nhớ:

- Chưa có vé vào rạp: `401`.
- Có vé thường nhưng đòi vào phòng VIP: `403`.

## 6. Checklist đọc code trong 30 phút

1. Mở giao diện, đăng nhập bằng `admin@example.com / Admin@123`.
2. Mở DevTools tab Network, bấm "Làm mới", quan sát request có header `Authorization`.
3. Mở `src/lib/api.ts`, tìm đúng API vừa gọi.
4. Mở `src/App.tsx`, tìm nút hoặc tiêu đề vừa bấm trên màn hình.
5. Lần theo luồng: input -> state -> submit -> api -> setState -> bảng đổi dữ liệu.

## 7. Bài tập tự luyện

1. Thêm tìm kiếm sản phẩm theo tên ở phía frontend.
2. Thêm nút tăng/giảm số lượng khi tạo đơn hàng.
3. Hiển thị chi tiết các sản phẩm trong từng đơn hàng.
4. Khi nhận lỗi validation từ Backend, hiển thị lỗi ngay dưới input tương ứng.
5. Tự thêm màn hình profile nếu Backend sau này có API `/me`.
