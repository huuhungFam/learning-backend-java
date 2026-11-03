// File này gom toàn bộ "hợp đồng dữ liệu" giữa Frontend và Backend.
// Đi làm thật nên tách type ra riêng: khi Backend đổi field, ta sửa ở một chỗ
// rồi TypeScript sẽ chỉ ra các màn hình nào đang dùng dữ liệu cũ.

export type FieldErrors = Record<string, string>;

export type ApiResponse<T> = {
  timestamp?: string;
  status: number;
  code?: string;
  error?: string;
  message: string;
  path?: string;
  data?: T;
  // GlobalExceptionHandler hiện trả lỗi validation theo dạng { tenField: "thông báo" }.
  // Giữ một type rõ ràng giúp form gắn đúng lỗi ngay dưới input tương ứng.
  fieldErrors?: FieldErrors;
};

export type PageResponse<T> = {
  content: T[];
  page: number;
  size: number;
  totalElements: number;
  totalPages: number;
  last: boolean;
};

export type TokenResponse = {
  accessToken: string;
  refreshToken: string;
  tokenType: "Bearer";
};

export type LoginRequest = {
  email: string;
  password: string;
};

export type RegisterRequest = LoginRequest & {
  fullName: string;
};

export type Category = {
  id: number;
  name: string;
  description?: string;
  active: boolean;
  createdAt?: string;
  updatedAt?: string;
};

export type CategoryRequest = {
  name: string;
  description: string;
};

export type Product = {
  id: number;
  name: string;
  description?: string;
  price: number;
  stockQuantity: number;
  categoryId: number;
  categoryName?: string;
  active: boolean;
  createdAt?: string;
  updatedAt?: string;
};

export type ProductRequest = {
  name: string;
  description: string;
  price: number;
  stockQuantity: number;
  categoryId: number;
};

export type Customer = {
  id: number;
  fullName: string;
  email?: string;
  // Customer tạo khi self-register chưa bắt buộc có phone; API quản trị sẽ bổ sung sau.
  phone?: string | null;
  address?: string;
  userId?: number;
  createdAt?: string;
  updatedAt?: string;
};

export type CustomerRequest = {
  fullName: string;
  email: string;
  phone: string;
  address: string;
  userId?: number;
};

export type OrderStatus = "PENDING" | "PROCESSING" | "SHIPPED" | "DELIVERED" | "CANCELLED";

export type OrderDetailRequest = {
  productId: number;
  quantity: number;
};

export type OrderRequest = {
  // USER được phép bỏ customerId để Backend tự tìm Customer từ access token.
  // ADMIN/STAFF tạo đơn hộ người khác thì phải gửi customerId.
  customerId?: number;
  shippingAddress: string;
  note: string;
  items: OrderDetailRequest[];
};

export type OrderDetail = {
  id: number;
  productId: number;
  productName: string;
  quantity: number;
  unitPrice: number;
  subTotal?: number;
};

export type Order = {
  id: number;
  status: OrderStatus;
  totalAmount: number;
  shippingAddress: string;
  note?: string;
  customerId: number;
  customerName?: string;
  items: OrderDetail[];
  createdAt?: string;
  updatedAt?: string;
};
