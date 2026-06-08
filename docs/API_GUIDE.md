# Hướng Dẫn Sử Dụng API

API được định dạng RESTful, prefix là `/api/v1`.
Cấu trúc response chung (ApiResponse):
```json
{
  "timestamp": "2023-10-01T12:00:00",
  "status": 200,
  "message": "Success",
  "data": { ... }
}
```

## 1. Authentication
- `POST /api/v1/auth/login`: Nhận `email`, `password`. Trả về `accessToken` và `refreshToken`.
- `POST /api/v1/auth/register`: Nhận `email`, `password`, `fullName`. Tạo user mới.
- `POST /api/v1/auth/refresh`: Gửi lên `refreshToken` để lấy `accessToken` mới.
- `POST /api/v1/auth/logout`: Vô hiệu hóa `refreshToken`.

## 2. Truy cập API yêu cầu xác thực
Mọi API (ngoại trừ Auth) đều yêu cầu token ở Header:
`Authorization: Bearer <access_token>`

## 3. Product API
- `GET /api/v1/products`: Trả về danh sách phân trang. Param: `page`, `size`, `sort`, `direction`, `keyword`.
- `POST /api/v1/products`: Tạo sản phẩm (Cần quyền STAFF/ADMIN).
- Tương tự với PUT, DELETE.

## 4. Order API
- `POST /api/v1/orders`: Tạo đơn hàng. Data mẫu:
```json
{
  "customerId": 1,
  "notes": "Giao nhanh",
  "items": [
    {
      "productId": 1,
      "quantity": 2
    }
  ]
}
```
API này sẽ tự kiểm tra xem Product số 1 có đủ 2 cái trong tồn kho không, nếu đủ thì trừ tồn kho và tạo đơn.
- `PATCH /api/v1/orders/{id}/status?status=CANCELLED`: Chuyển trạng thái đơn, tự động cộng lại tồn kho.
