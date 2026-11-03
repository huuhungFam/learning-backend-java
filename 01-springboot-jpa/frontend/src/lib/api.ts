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

// Mặc định dùng cùng origin: dev server chuyển /api qua Vite proxy; production
// nên cấu hình reverse proxy. Nếu frontend/backend khác origin, đặt URL công khai
// qua VITE_API_BASE_URL lúc build, ví dụ https://api.example.com/api/v1.
// Không bao giờ đặt secret vào biến VITE_* vì giá trị sẽ nằm trong bundle trình duyệt.
const API_PREFIX = (import.meta.env.VITE_API_BASE_URL || "/api/v1").replace(/\/+$/, "");

type RequestOptions = {
  method?: "GET" | "POST" | "PUT" | "PATCH" | "DELETE";
  body?: unknown;
  token?: string | null;
};

export class ApiError extends Error {
  status?: number;
  code?: string;
  requestId?: string;
  fieldErrors?: ApiResponse<unknown>["fieldErrors"];

  constructor(response: ApiResponse<unknown>, requestId?: string) {
    super(response.message || response.error || "Có lỗi khi gọi API");
    this.name = "ApiError";
    this.status = response.status;
    this.code = response.code;
    this.requestId = requestId;
    this.fieldErrors = response.fieldErrors;
  }
}

let refreshInFlight: Promise<boolean> | null = null;

async function readApiResponse<T>(response: Response): Promise<ApiResponse<T>> {
  try {
    const parsed = (await response.json()) as Partial<ApiResponse<T>>;
    return {
      ...parsed,
      status: typeof parsed.status === "number" ? parsed.status : response.status,
      message:
        typeof parsed.message === "string" && parsed.message
          ? parsed.message
          : response.statusText || `HTTP ${response.status}`
    };
  } catch {
    // Proxy, gateway hoặc web server có thể trả HTML/text thay vì JSON.
    // Vẫn giữ HTTP status để UI báo lỗi có ích thay vì ném SyntaxError khó hiểu.
    return {
      status: response.status,
      message: response.statusText || `HTTP ${response.status}`
    };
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
  const headers: Record<string, string> = { Accept: "application/json" };

  const body = options.body === undefined ? undefined : JSON.stringify(options.body);
  if (body !== undefined) {
    // Không gắn Content-Type cho GET/DELETE không có body để tránh preflight CORS không cần thiết.
    headers["Content-Type"] = "application/json";
  }

  if (token) {
    headers.Authorization = `Bearer ${token}`;
  }

  const response = await fetch(`${API_PREFIX}${path}`, {
    method: options.method ?? "GET",
    headers,
    body
  });

  // Backend nghiệp vụ chuẩn hóa response theo ApiResponse<T>. Helper vẫn có fallback
  // vì proxy/gateway có thể trả HTML hoặc text khi hạ tầng gặp lỗi.
  const responseJson = await readApiResponse<T>(response);

  // Access token của project chỉ sống trong thời gian ngắn. Khi nó hết hạn, Backend trả 401.
  // Frontend dùng refresh token đổi cặp token mới rồi gọi lại request cũ đúng MỘT lần.
  // Biến canRetry chặn vòng lặp vô hạn nếu refresh xong mà request vẫn tiếp tục lỗi 401.
  const isRefreshableRequest = !["/auth/login", "/auth/register", "/auth/refresh"].includes(path);
  if (response.status === 401 && canRetry && isRefreshableRequest) {
    const refreshed = await refreshSessionOnce();
    if (refreshed) {
      // Luôn dùng access token vừa lưu; không tái sử dụng options.token cũ nếu caller truyền tường minh.
      return request<T>(path, { ...options, token: undefined }, false);
    }
  }

  if (!response.ok) {
    // 401 thường nghĩa là chưa đăng nhập/token sai/token hết hạn.
    // 403 thường nghĩa là đã đăng nhập nhưng thiếu permission hoặc vi phạm ownership.
    throw new ApiError(responseJson, response.headers.get("X-Request-Id") ?? undefined);
  }

  return responseJson.data as T;
}

function refreshSessionOnce(): Promise<boolean> {
  if (!refreshInFlight) {
    refreshInFlight = refreshSession().finally(() => {
      refreshInFlight = null;
    });
  }
  return refreshInFlight;
}

async function refreshSession(): Promise<boolean> {
  const refreshToken = getRefreshToken();
  if (!refreshToken) {
    clearTokens();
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

  const responseJson = await readApiResponse<TokenResponse>(response);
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
