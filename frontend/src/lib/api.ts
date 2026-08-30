import {
  ApiResponse,
  Category,
  CategoryRequest,
  Customer,
  CustomerRequest,
  LoginRequest,
  Order,
  OrderRequest,
  OrderStatus,
  PageResponse,
  Product,
  ProductRequest,
  RegisterRequest,
  TokenResponse
} from "./types";
import { clearTokens, getAccessToken, getRefreshToken, saveTokens } from "./storage";

// Backend Spring Boot đang chạy ở cổng 8080.
// Nhưng trong môi trường dev, ta gọi đường dẫn tương đối "/api/v1".
// Vite proxy trong vite.config.ts sẽ chuyển tiếp request sang http://localhost:8080.
const API_PREFIX = "/api/v1";

type RequestOptions = {
  method?: "GET" | "POST" | "PUT" | "PATCH" | "DELETE";
  body?: unknown;
  token?: string | null;
};

export class ApiError extends Error {
  status?: number;
  fieldErrors?: ApiResponse<unknown>["fieldErrors"];

  constructor(response: ApiResponse<unknown>) {
    super(response.message || response.error || "Có lỗi khi gọi API");
    this.status = response.status;
    this.fieldErrors = response.fieldErrors;
  }
}

async function request<T>(path: string, options: RequestOptions = {}, canRetry = true): Promise<T> {
  // options.token có 3 trạng thái cần phân biệt:
  // - undefined: tự lấy token đã lưu trong localStorage, dùng cho hầu hết API sau đăng nhập.
  // - null: cố tình không gửi token, dùng cho login/register.
  // - string: gửi một token cụ thể nếu sau này cần test thủ công.
  const token = options.token === undefined ? getAccessToken() : options.token;

  // Headers là phần "ghi chú ngoài phong bì" của HTTP request.
  // Content-Type nói với Backend rằng body đang là JSON.
  // Authorization là nơi gửi JWT theo chuẩn: Bearer <accessToken>.
  const headers: Record<string, string> = {
    "Content-Type": "application/json"
  };

  if (token) {
    headers.Authorization = `Bearer ${token}`;
  }

  const response = await fetch(`${API_PREFIX}${path}`, {
    method: options.method ?? "GET",
    headers,
    body: options.body ? JSON.stringify(options.body) : undefined
  });

  // Backend của dự án luôn trả ApiResponse<T>. Vì vậy Frontend chỉ cần mở lớp vỏ
  // responseJson.data là lấy được dữ liệu chính. Đây là lý do Backend chuẩn hóa DTO.
  const responseJson = (await response.json()) as ApiResponse<T>;

  // Access token của project chỉ sống trong thời gian ngắn. Khi nó hết hạn, Backend trả 401.
  // Frontend dùng refresh token đổi cặp token mới rồi gọi lại request cũ đúng MỘT lần.
  // Biến canRetry chặn vòng lặp vô hạn nếu refresh xong mà request vẫn tiếp tục lỗi 401.
  const isRefreshableRequest = !["/auth/login", "/auth/register", "/auth/refresh"].includes(path);
  if (response.status === 401 && canRetry && isRefreshableRequest) {
    const refreshed = await refreshSession();
    if (refreshed) {
      return request<T>(path, options, false);
    }
  }

  if (!response.ok) {
    // 401 thường nghĩa là chưa đăng nhập/token sai/token hết hạn.
    // 403 thường nghĩa là đã đăng nhập nhưng thiếu permission hoặc vi phạm ownership.
    throw new ApiError(responseJson);
  }

  return responseJson.data as T;
}

async function refreshSession(): Promise<boolean> {
  const refreshToken = getRefreshToken();
  if (!refreshToken) {
    return false;
  }

  const response = await fetch(`${API_PREFIX}/auth/refresh`, {
    method: "POST",
    headers: { "Content-Type": "application/json" },
    body: JSON.stringify({ refreshToken })
  });

  if (!response.ok) {
    clearTokens();
    return false;
  }

  const responseJson = (await response.json()) as ApiResponse<TokenResponse>;
  if (!responseJson.data) {
    clearTokens();
    return false;
  }

  saveTokens(responseJson.data.accessToken, responseJson.data.refreshToken);
  return true;
}

export const authApi = {
  login(payload: LoginRequest) {
    return request<TokenResponse>("/auth/login", {
      method: "POST",
      body: payload,
      token: null
    });
  },
  register(payload: RegisterRequest) {
    return request<void>("/auth/register", {
      method: "POST",
      body: payload,
      token: null
    });
  },
  logout() {
    // Logout cần access token để Backend biết phải thu hồi refresh token của user nào.
    return request<void>("/auth/logout", { method: "POST" });
  }
};

export const categoryApi = {
  list() {
    return request<Category[]>("/categories");
  },
  create(payload: CategoryRequest) {
    return request<Category>("/categories", { method: "POST", body: payload });
  },
  update(id: number, payload: CategoryRequest) {
    return request<Category>(`/categories/${id}`, { method: "PUT", body: payload });
  },
  remove(id: number) {
    return request<void>(`/categories/${id}`, { method: "DELETE" });
  }
};

export const productApi = {
  list(page = 1, size = 10) {
    return request<PageResponse<Product>>(`/products?page=${page}&size=${size}&sortField=id&sortDir=desc`);
  },
  create(payload: ProductRequest) {
    return request<Product>("/products", { method: "POST", body: payload });
  },
  update(id: number, payload: ProductRequest) {
    return request<Product>(`/products/${id}`, { method: "PUT", body: payload });
  },
  remove(id: number) {
    return request<void>(`/products/${id}`, { method: "DELETE" });
  }
};

export const customerApi = {
  list() {
    return request<Customer[]>("/customers");
  },
  create(payload: CustomerRequest) {
    return request<Customer>("/customers", { method: "POST", body: payload });
  },
  update(id: number, payload: CustomerRequest) {
    return request<Customer>(`/customers/${id}`, { method: "PUT", body: payload });
  },
  remove(id: number) {
    return request<void>(`/customers/${id}`, { method: "DELETE" });
  }
};

export const orderApi = {
  list(page = 1, size = 10) {
    return request<PageResponse<Order>>(`/orders?page=${page}&size=${size}&sortField=createdAt&sortDir=desc`);
  },
  listMine(page = 1, size = 10) {
    return request<PageResponse<Order>>(`/orders/me?page=${page}&size=${size}`);
  },
  create(payload: OrderRequest) {
    return request<Order>("/orders", { method: "POST", body: payload });
  },
  updateStatus(id: number, status: OrderStatus) {
    return request<Order>(`/orders/${id}/status?status=${status}`, { method: "PATCH" });
  }
};
