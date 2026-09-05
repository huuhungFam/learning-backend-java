# Frontend học từ số 0 đến mức Fresher

Ứng dụng React + TypeScript này nối trực tiếp với backend Spring Boot trong repo: JWT, refresh token, permission, ownership, danh mục, sản phẩm, khách hàng và đơn hàng.

## 1. Chuẩn bị lần đầu

Cài Node.js 24 LTS, sau đó kiểm tra trong PowerShell. Không nên bắt đầu project mới bằng Node.js 20 vì nhánh này đã hết vòng đời hỗ trợ:

```powershell
node --version
npm --version
```

Nếu hai lệnh đều in ra phiên bản, chạy:

```powershell
cd frontend
npm install
npm run dev
```

Mở `http://127.0.0.1:5173`. Backend cần chạy ở terminal khác:

```powershell
cd backend
docker compose up -d
.\mvnw.cmd spring-boot:run
```

Dev dùng Vite proxy nên mặc định `/api/v1` hoạt động ngay. Khi build production, nên reverse-proxy `/api` cùng origin. Nếu frontend và backend ở hai origin khác nhau, sao chép `.env.example` thành file môi trường phù hợp và đặt `VITE_API_BASE_URL` thành URL public của backend trước khi build. Không đặt JWT secret, database password hoặc bí mật nào trong biến `VITE_*` vì chúng xuất hiện trong bundle trình duyệt.

## 2. Tài khoản mẫu và hành vi đúng

| Tài khoản           | Mật khẩu    | Frontend sẽ cho làm gì?                    |
| ------------------- | ----------- | ------------------------------------------ |
| `admin@example.com` | `Admin@123` | Quản lý catalog, khách hàng, mọi đơn hàng  |
| `staff@example.com` | `Staff@123` | Quản lý catalog, khách hàng, mọi đơn hàng  |
| `user@example.com`  | `User@123`  | Xem catalog, tạo và xem đơn của chính mình |

Frontend không đoán quyền từ email. Nó thử API quản lý; nếu Backend trả `403`, ứng dụng chuyển sang `/orders/me`. Backend là nơi quyết định permission và ownership.

## 3. Học theo thứ tự

1. Đọc `documents/10_TYPESCRIPT_FRONTEND_BEGINNER_BOOK.md` từ chương 1 đến chương 4.
2. Đọc `src/lib/types.ts`: hợp đồng dữ liệu giữa DTO Java và TypeScript.
3. Đọc `src/lib/storage.ts`: lưu access/refresh token.
4. Đọc `src/lib/api.ts`: `fetch`, header JWT, single-flight refresh token, request ID và `ApiResponse<T>`.
5. Đọc `src/main.tsx`: React được gắn vào `index.html` ở đâu.
6. Trong `src/App.tsx`, đọc `App` trước rồi từng Section. Tìm chữ trên UI để lần ngược về code.
7. Đọc `src/styles.css`: box model, Flexbox, Grid và responsive.
8. Chạy test; đọc test hàm thuần trước, sau đó đọc `src/lib/api.test.ts` để hiểu cách giả lập HTTP.

## 4. Các lệnh phải biết

```powershell
npm run dev        # Chạy dev server
npm run test       # Chạy unit test một lần
npm run test:watch # Tự chạy lại test khi sửa file
npm run build      # Type-check và build production
npm audit          # Kiểm tra dependency có cảnh báo bảo mật không
```

## 5. Bài thực hành nhớ lâu

1. Chưa đăng nhập, bấm “Làm mới” và giải thích vì sao frontend chặn trước khi gọi API; sau đó dùng Network/Postman gọi một API protected để quan sát `401/AUTH_1008`.
2. Đăng nhập USER, quan sát Network: catalog gọi API chung, đơn hàng gọi `/orders/me`.
3. USER chỉ thấy catalog ở chế độ đọc; tạo đơn không gửi `customerId` vì Backend lấy chủ sở hữu từ token.
4. Đăng nhập ADMIN, tạo/sửa/xóa sản phẩm và quan sát `POST`, `PUT`, `DELETE`.
5. Nhập form sai để so sánh validation của trình duyệt và `fieldErrors` từ Backend.
6. Mở `src/lib/format.test.ts`, cố tình đổi kết quả mong đợi rồi chạy `npm test` để nhìn một test thất bại. Sau đó đọc `api.test.ts` để thấy test hai request 401 nhưng chỉ refresh một lần.

## 6. Công thức cần thuộc

```text
input -> onChange -> state -> submit -> api.ts -> Spring Boot
Spring Boot -> ApiResponse.data -> setState -> React render lại
```

- `401`: chưa xác thực, token sai hoặc hết hạn và refresh thất bại.
- `403`: đã xác thực nhưng thiếu permission hoặc vi phạm ownership.
- Ẩn nút chỉ cải thiện trải nghiệm; Backend vẫn là lớp bảo mật cuối cùng.
- TypeScript kiểm tra lúc phát triển, không tự xác thực JSON lúc runtime.
