import { FormEvent, useEffect, useState } from "react";
import {
  CheckCircle2,
  ClipboardList,
  Layers3,
  LogIn,
  LogOut,
  Package,
  RefreshCw,
  Save,
  ShoppingCart,
  Trash2,
  Users
} from "lucide-react";
import { ApiError, authApi, categoryApi, customerApi, orderApi, productApi } from "./lib/api";
import { getErrorMessage, getFieldErrors } from "./lib/errors";
import { toMoney } from "./lib/format";
import { clearTokens, getAccessToken, saveTokens } from "./lib/storage";
import {
  Category,
  CategoryRequest,
  Customer,
  CustomerRequest,
  FieldErrors,
  Order,
  OrderRequest,
  OrderStatus,
  Product,
  ProductRequest
} from "./lib/types";

type TabKey = "products" | "categories" | "customers" | "orders" | "lesson";
type AccessMode = "unknown" | "manager" | "customer";
type ActionRunner = (
  actionName: string,
  action: () => Promise<void>,
  onError?: (error: unknown) => void
) => Promise<void>;

// Danh sách tab không phụ thuộc state/props nên đặt ngoài component.
// Nhờ vậy React không phải tạo lại array này ở mỗi lần render và người mới chưa cần học useMemo quá sớm.
const TABS = [
  { key: "products" as const, label: "Sản phẩm", icon: Package },
  { key: "categories" as const, label: "Danh mục", icon: Layers3 },
  { key: "customers" as const, label: "Khách hàng", icon: Users },
  { key: "orders" as const, label: "Đơn hàng", icon: ShoppingCart },
  { key: "lesson" as const, label: "Bài học", icon: ClipboardList }
];

const emptyCategory: CategoryRequest = { name: "", description: "" };
const emptyProduct: ProductRequest = { name: "", description: "", price: 0, stockQuantity: 0, categoryId: 1 };
const emptyCustomer: CustomerRequest = { fullName: "", email: "", phone: "", address: "" };
const emptyOrder: OrderRequest = {
  shippingAddress: "",
  note: "",
  items: [{ productId: 1, quantity: 1 }]
};

// Chỉ ẩn lựa chọn chắc chắn sai để UX dễ dùng; backend vẫn là nơi bảo vệ state machine cuối cùng.
const ORDER_STATUS_TRANSITIONS: Record<OrderStatus, OrderStatus[]> = {
  PENDING: ["PROCESSING", "CANCELLED"],
  PROCESSING: ["SHIPPED", "CANCELLED"],
  SHIPPED: ["DELIVERED"],
  DELIVERED: [],
  CANCELLED: ["PENDING"]
};

export default function App() {
  // useState là "sổ tay hiện tại" của màn hình.
  // Mỗi lần setToken/setProducts/setMessage chạy, React sẽ vẽ lại giao diện theo dữ liệu mới.
  const [token, setToken] = useState<string | null>(() => getAccessToken());
  const [activeTab, setActiveTab] = useState<TabKey>("products");
  const [message, setMessage] = useState("Sẵn sàng gọi API.");
  const [loading, setLoading] = useState(false);
  // accessMode không đọc từ email và cũng không đoán role ở Frontend.
  // Nó được xác định bằng kết quả thật của Backend: gọi được API quản lý là manager,
  // bị 403 thì chuyển sang luồng customer và chỉ tải đơn hàng của chính tài khoản.
  const [accessMode, setAccessMode] = useState<AccessMode>("unknown");

  const [categories, setCategories] = useState<Category[]>([]);
  const [products, setProducts] = useState<Product[]>([]);
  const [customers, setCustomers] = useState<Customer[]>([]);
  const [orders, setOrders] = useState<Order[]>([]);

  const isLoggedIn = Boolean(token);

  const runAction: ActionRunner = async (actionName, action, onError) => {
    // Hàm này là "một cái khay" bọc mọi thao tác gọi API:
    // bắt đầu thì hiện đang làm gì, lỗi thì hiện lỗi, xong thì tắt loading.
    // Nhờ vậy các màn hình con không cần lặp lại try/catch quá nhiều lần.
    try {
      setLoading(true);
      setMessage(`Đang ${actionName}...`);
      await action();
      setMessage(`${actionName} thành công.`);
    } catch (error) {
      setMessage(getErrorMessage(error));
      if (error instanceof ApiError && error.status === 401) {
        // api.ts đã thử refresh đúng một lần. Nếu vẫn 401, phiên cục bộ không còn dùng được.
        clearTokens();
        setToken(null);
        setAccessMode("unknown");
        setCategories([]);
        setProducts([]);
        setCustomers([]);
        setOrders([]);
      }
      onError?.(error);
    } finally {
      setLoading(false);
    }
  };

  async function loadCatalogData() {
    // Product/Category GET yêu cầu PRODUCT_READ/CATEGORY_READ.
    // Cả ba role seed đều có hai permission này, nhưng request vẫn phải gửi access token.
    const [categoryData, productPage] = await Promise.all([categoryApi.list(), productApi.list(1, 10)]);
    setCategories(categoryData);
    setProducts(productPage.content);
  }

  async function refreshAll() {
    if (!isLoggedIn) {
      setCategories([]);
      setProducts([]);
      setCustomers([]);
      setOrders([]);
      setAccessMode("unknown");
      throw new Error("Hãy đăng nhập trước. Backend chỉ mở tự do register, login, refresh, Swagger và health check.");
    }

    await loadCatalogData();

    // Thử luồng quản lý trước. ADMIN/STAFF có CUSTOMER_MANAGE và ORDER_VIEW_ALL.
    // USER nhận 403, lúc đó ta gọi /orders/me bằng ORDER_VIEW_OWN.
    try {
      const [customerData, orderPage] = await Promise.all([customerApi.list(), orderApi.list(1, 10)]);
      setCustomers(customerData);
      setOrders(orderPage.content);
      setAccessMode("manager");
    } catch (error) {
      setCustomers([]);
      if (error instanceof ApiError && error.status === 403) {
        const ownOrderPage = await orderApi.listMine(1, 10);
        setOrders(ownOrderPage.content);
        setAccessMode("customer");
        return;
      }

      setOrders([]);
      setAccessMode("unknown");
      throw error;
    }
  }

  useEffect(() => {
    if (isLoggedIn) {
      void runAction("tải dữ liệu ban đầu", refreshAll);
    }
  }, [token]);

  async function logout() {
    // Gọi Backend trước để thu hồi refresh token. Dù mạng lỗi, finally vẫn xóa token
    // cục bộ để người dùng chắc chắn rời khỏi phiên trên trình duyệt này.
    try {
      setLoading(true);
      await authApi.logout();
      setMessage("Đã đăng xuất và thu hồi refresh token ở Backend.");
    } catch (error) {
      setMessage(`Đã xóa phiên trên trình duyệt. Backend logout báo: ${getErrorMessage(error)}`);
    } finally {
      clearTokens();
      setToken(null);
      setCategories([]);
      setProducts([]);
      setCustomers([]);
      setOrders([]);
      setAccessMode("unknown");
      setLoading(false);
    }
  }

  return (
    <main className="app-shell">
      <header className="topbar">
        <div>
          <p className="eyebrow">Mini Order Management</p>
          <h1>Frontend học đi làm Fresher</h1>
        </div>

        <div className="topbar-actions">
          <button className="icon-button" onClick={() => runAction("làm mới dữ liệu", refreshAll)} disabled={loading}>
            <RefreshCw size={18} />
            Làm mới
          </button>
          {isLoggedIn ? (
            <button className="icon-button danger" onClick={logout} disabled={loading}>
              <LogOut size={18} />
              Đăng xuất
            </button>
          ) : null}
        </div>
      </header>

      <section className="status-line" role="status" aria-live="polite">
        <CheckCircle2 size={18} />
        <span>{message}</span>
      </section>

      <AuthPanel
        isLoggedIn={isLoggedIn}
        onLogin={(accessToken, refreshToken) => {
          saveTokens(accessToken, refreshToken);
          setToken(accessToken);
        }}
        onMessage={setMessage}
      />

      <nav className="tabbar" aria-label="Các khu vực chức năng">
        {TABS.map((tab) => {
          const Icon = tab.icon;
          return (
            <button
              key={tab.key}
              className={activeTab === tab.key ? "tab active" : "tab"}
              aria-current={activeTab === tab.key ? "page" : undefined}
              onClick={() => setActiveTab(tab.key)}
            >
              <Icon size={18} />
              {tab.label}
            </button>
          );
        })}
      </nav>

      {activeTab === "products" ? (
        isLoggedIn ? (
          <ProductsSection
            accessMode={accessMode}
            busy={loading}
            categories={categories}
            products={products}
            onAction={runAction}
            onReload={refreshAll}
          />
        ) : (
          <LockedNotice title="Sản phẩm cần đăng nhập" />
        )
      ) : null}

      {activeTab === "categories" ? (
        isLoggedIn ? (
          <CategoriesSection
            accessMode={accessMode}
            busy={loading}
            categories={categories}
            onAction={runAction}
            onReload={refreshAll}
          />
        ) : (
          <LockedNotice title="Danh mục cần đăng nhập" />
        )
      ) : null}

      {activeTab === "customers" ? (
        isLoggedIn ? (
          <CustomersSection
            accessMode={accessMode}
            busy={loading}
            customers={customers}
            onAction={runAction}
            onReload={refreshAll}
          />
        ) : (
          <LockedNotice title="Khách hàng cần đăng nhập" />
        )
      ) : null}

      {activeTab === "orders" ? (
        isLoggedIn ? (
          <OrdersSection
            accessMode={accessMode}
            busy={loading}
            customers={customers}
            products={products}
            orders={orders}
            onAction={runAction}
            onReload={refreshAll}
          />
        ) : (
          <LockedNotice title="Đơn hàng cần đăng nhập" />
        )
      ) : null}

      {activeTab === "lesson" ? <LessonSection /> : null}
    </main>
  );
}

function AuthPanel({
  isLoggedIn,
  onLogin,
  onMessage
}: {
  isLoggedIn: boolean;
  onLogin: (accessToken: string, refreshToken: string) => void;
  onMessage: (message: string) => void;
}) {
  const [email, setEmail] = useState("admin@example.com");
  const [password, setPassword] = useState("Admin@123");
  const [fullName, setFullName] = useState("Frontend Learner");
  const [submitting, setSubmitting] = useState(false);

  async function submitLogin() {
    try {
      setSubmitting(true);
      const tokenResponse = await authApi.login({ email, password });
      onLogin(tokenResponse.accessToken, tokenResponse.refreshToken);
      onMessage("Đăng nhập thành công. Từ giờ request sẽ tự gắn Authorization header.");
    } catch (error) {
      onMessage(getErrorMessage(error));
    } finally {
      setSubmitting(false);
    }
  }

  async function submitRegister() {
    try {
      setSubmitting(true);
      await authApi.register({ email, password, fullName });
      onMessage("Đăng ký thành công. Hãy đăng nhập bằng tài khoản vừa tạo.");
    } catch (error) {
      onMessage(getErrorMessage(error));
    } finally {
      setSubmitting(false);
    }
  }

  async function submitAuth(event: FormEvent<HTMLFormElement>) {
    event.preventDefault();
    const submitter = (event.nativeEvent as SubmitEvent).submitter as HTMLButtonElement | null;
    if (submitter?.value === "register") {
      await submitRegister();
      return;
    }
    await submitLogin();
  }

  return (
    <section className="auth-panel">
      <div>
        <h2>Xác thực JWT</h2>
        <p>
          Đăng nhập để lấy access token. Sau đó file <code>src/lib/api.ts</code> sẽ tự gắn token vào mọi request cần
          quyền.
        </p>
      </div>

      <form className="inline-form" onSubmit={submitAuth}>
        <label>
          Email
          <input
            required
            type="email"
            maxLength={100}
            autoComplete="email"
            value={email}
            onChange={(event) => setEmail(event.target.value)}
          />
        </label>
        <label>
          Mật khẩu
          <input
            required
            minLength={8}
            maxLength={128}
            type="password"
            autoComplete="current-password"
            value={password}
            onChange={(event) => setPassword(event.target.value)}
          />
        </label>
        <label>
          Họ tên khi đăng ký
          <input
            required
            maxLength={100}
            autoComplete="name"
            value={fullName}
            onChange={(event) => setFullName(event.target.value)}
          />
        </label>
        <button type="submit" value="login" className="primary" disabled={submitting}>
          <LogIn size={18} />
          {isLoggedIn ? "Đăng nhập lại" : "Đăng nhập"}
        </button>
        <button type="submit" value="register" disabled={submitting}>
          Tạo tài khoản USER
        </button>
      </form>
    </section>
  );
}

function ProductsSection({
  accessMode,
  busy,
  categories,
  products,
  onAction,
  onReload
}: {
  accessMode: AccessMode;
  busy: boolean;
  categories: Category[];
  products: Product[];
  onAction: ActionRunner;
  onReload: () => Promise<void>;
}) {
  const [form, setForm] = useState<ProductRequest>(emptyProduct);
  const [editingId, setEditingId] = useState<number | null>(null);
  const [fieldErrors, setFieldErrors] = useState<FieldErrors>({});

  useEffect(() => {
    // Không nên cố định categoryId = 1 mãi mãi.
    // Seed data hôm nay có thể bắt đầu từ 1, nhưng đi làm thật dữ liệu có thể bị xóa,
    // import lại hoặc chạy ở môi trường khác. Vì vậy form lấy ID đầu tiên từ API.
    if (!categories.some((category) => category.id === form.categoryId) && categories[0]) {
      setForm((currentForm) => ({ ...currentForm, categoryId: categories[0].id }));
    }
  }, [categories, form.categoryId]);

  async function submit(event: FormEvent) {
    event.preventDefault();

    setFieldErrors({});
    await onAction(
      editingId ? "cập nhật sản phẩm" : "tạo sản phẩm",
      async () => {
        if (editingId !== null) {
          await productApi.update(editingId, form);
        } else {
          await productApi.create(form);
        }

        setForm(emptyProduct);
        setEditingId(null);
        await onReload();
      },
      (error) => setFieldErrors(getFieldErrors(error))
    );
  }

  return (
    <section className="workspace">
      {accessMode === "manager" ? (
        <form className="editor" onSubmit={submit}>
          <h2>{editingId ? "Sửa sản phẩm" : "Thêm sản phẩm"}</h2>
          <label>
            Tên sản phẩm
            <input
              required
              maxLength={200}
              aria-invalid={Boolean(fieldErrors.name)}
              value={form.name}
              onChange={(event) => {
                setForm({ ...form, name: event.target.value });
                setFieldErrors((current) => ({ ...current, name: "" }));
              }}
            />
            <FieldError message={fieldErrors.name} />
          </label>
          <label>
            Mô tả
            <textarea
              value={form.description}
              maxLength={1000}
              aria-invalid={Boolean(fieldErrors.description)}
              onChange={(event) => setForm({ ...form, description: event.target.value })}
            />
            <FieldError message={fieldErrors.description} />
          </label>
          <div className="form-grid">
            <label>
              Giá
              <input
                type="number"
                required
                min={0}
                step="0.01"
                aria-invalid={Boolean(fieldErrors.price)}
                value={form.price}
                onChange={(event) => setForm({ ...form, price: Number(event.target.value) })}
              />
              <FieldError message={fieldErrors.price} />
            </label>
            <label>
              Tồn kho
              <input
                type="number"
                required
                min={0}
                aria-invalid={Boolean(fieldErrors.stockQuantity)}
                value={form.stockQuantity}
                onChange={(event) => setForm({ ...form, stockQuantity: Number(event.target.value) })}
              />
              <FieldError message={fieldErrors.stockQuantity} />
            </label>
          </div>
          <label>
            Danh mục
            <select
              value={form.categoryId}
              required
              aria-invalid={Boolean(fieldErrors.categoryId)}
              onChange={(event) => setForm({ ...form, categoryId: Number(event.target.value) })}
            >
              {categories.map((category) => (
                <option key={category.id} value={category.id}>
                  {category.name}
                </option>
              ))}
            </select>
            <FieldError message={fieldErrors.categoryId} />
          </label>
          <button type="submit" className="primary" disabled={busy || categories.length === 0}>
            <Save size={18} />
            {editingId ? "Lưu sản phẩm" : "Tạo sản phẩm"}
          </button>
        </form>
      ) : (
        <ReadOnlyNotice text="Tài khoản USER có quyền xem catalog nhưng không có PRODUCT_WRITE." />
      )}

      <div className="table-panel">
        <h2>Danh sách sản phẩm</h2>
        <table>
          <thead>
            <tr>
              <th>ID</th>
              <th>Tên</th>
              <th>Danh mục</th>
              <th>Giá</th>
              <th>Tồn</th>
              <th>Thao tác</th>
            </tr>
          </thead>
          <tbody>
            {products.length === 0 ? (
              <EmptyRow colSpan={6} text="Chưa có sản phẩm để hiển thị." />
            ) : (
              products.map((product) => (
                <tr key={product.id}>
                  <td>{product.id}</td>
                  <td>{product.name}</td>
                  <td>{product.categoryName ?? product.categoryId}</td>
                  <td>{toMoney(product.price)}</td>
                  <td>{product.stockQuantity}</td>
                  <td className="actions">
                    {accessMode === "manager" ? (
                      <>
                        <button
                          onClick={() => {
                            setEditingId(product.id);
                            setForm({
                              name: product.name,
                              description: product.description ?? "",
                              price: product.price,
                              stockQuantity: product.stockQuantity,
                              categoryId: product.categoryId
                            });
                          }}
                        >
                          Sửa
                        </button>
                        <button
                          className="danger"
                          aria-label={`Xóa sản phẩm ${product.name}`}
                          title="Xóa sản phẩm"
                          onClick={() => {
                            if (!window.confirm(`Xóa sản phẩm "${product.name}"?`)) return;
                            onAction("xóa sản phẩm", async () => {
                              await productApi.remove(product.id);
                              await onReload();
                            });
                          }}
                          disabled={busy}
                        >
                          <Trash2 size={16} />
                        </button>
                      </>
                    ) : (
                      <span className="muted">Chỉ xem</span>
                    )}
                  </td>
                </tr>
              ))
            )}
          </tbody>
        </table>
      </div>
    </section>
  );
}

function CategoriesSection({
  accessMode,
  busy,
  categories,
  onAction,
  onReload
}: {
  accessMode: AccessMode;
  busy: boolean;
  categories: Category[];
  onAction: ActionRunner;
  onReload: () => Promise<void>;
}) {
  const [form, setForm] = useState<CategoryRequest>(emptyCategory);
  const [editingId, setEditingId] = useState<number | null>(null);
  const [fieldErrors, setFieldErrors] = useState<FieldErrors>({});

  async function submit(event: FormEvent) {
    event.preventDefault();

    setFieldErrors({});
    await onAction(
      editingId ? "cập nhật danh mục" : "tạo danh mục",
      async () => {
        editingId !== null ? await categoryApi.update(editingId, form) : await categoryApi.create(form);
        setForm(emptyCategory);
        setEditingId(null);
        await onReload();
      },
      (error) => setFieldErrors(getFieldErrors(error))
    );
  }

  return (
    <section className="workspace">
      {accessMode === "manager" ? (
        <form className="editor" onSubmit={submit}>
          <h2>{editingId ? "Sửa danh mục" : "Thêm danh mục"}</h2>
          <label>
            Tên danh mục
            <input
              required
              maxLength={100}
              aria-invalid={Boolean(fieldErrors.name)}
              value={form.name}
              onChange={(event) => setForm({ ...form, name: event.target.value })}
            />
            <FieldError message={fieldErrors.name} />
          </label>
          <label>
            Mô tả
            <textarea
              value={form.description}
              maxLength={500}
              aria-invalid={Boolean(fieldErrors.description)}
              onChange={(event) => setForm({ ...form, description: event.target.value })}
            />
            <FieldError message={fieldErrors.description} />
          </label>
          <button type="submit" className="primary" disabled={busy}>
            <Save size={18} />
            Lưu danh mục
          </button>
        </form>
      ) : (
        <ReadOnlyNotice text="Tài khoản USER có quyền xem danh mục nhưng không có CATEGORY_WRITE." />
      )}

      <div className="table-panel">
        <h2>Danh sách danh mục</h2>
        <table>
          <thead>
            <tr>
              <th>ID</th>
              <th>Tên</th>
              <th>Mô tả</th>
              <th>Thao tác</th>
            </tr>
          </thead>
          <tbody>
            {categories.length === 0 ? (
              <EmptyRow colSpan={4} text="Chưa có danh mục để hiển thị." />
            ) : (
              categories.map((category) => (
                <tr key={category.id}>
                  <td>{category.id}</td>
                  <td>{category.name}</td>
                  <td>{category.description}</td>
                  <td className="actions">
                    {accessMode === "manager" ? (
                      <>
                        <button
                          onClick={() => {
                            setEditingId(category.id);
                            setForm({ name: category.name, description: category.description ?? "" });
                          }}
                        >
                          Sửa
                        </button>
                        <button
                          className="danger"
                          aria-label={`Xóa danh mục ${category.name}`}
                          title="Xóa danh mục"
                          onClick={() => {
                            if (!window.confirm(`Xóa danh mục "${category.name}"?`)) return;
                            onAction("xóa danh mục", async () => {
                              await categoryApi.remove(category.id);
                              await onReload();
                            });
                          }}
                          disabled={busy}
                        >
                          <Trash2 size={16} />
                        </button>
                      </>
                    ) : (
                      <span className="muted">Chỉ xem</span>
                    )}
                  </td>
                </tr>
              ))
            )}
          </tbody>
        </table>
      </div>
    </section>
  );
}

function CustomersSection({
  accessMode,
  busy,
  customers,
  onAction,
  onReload
}: {
  accessMode: AccessMode;
  busy: boolean;
  customers: Customer[];
  onAction: ActionRunner;
  onReload: () => Promise<void>;
}) {
  const [form, setForm] = useState<CustomerRequest>(emptyCustomer);
  const [editingId, setEditingId] = useState<number | null>(null);
  const [fieldErrors, setFieldErrors] = useState<FieldErrors>({});

  async function submit(event: FormEvent) {
    event.preventDefault();

    setFieldErrors({});
    await onAction(
      editingId !== null ? "cập nhật khách hàng" : "tạo khách hàng",
      async () => {
        editingId !== null ? await customerApi.update(editingId, form) : await customerApi.create(form);
        setForm(emptyCustomer);
        setEditingId(null);
        await onReload();
      },
      (error) => setFieldErrors(getFieldErrors(error))
    );
  }

  if (accessMode !== "manager") {
    return (
      <LockedNotice
        title="Cần permission CUSTOMER_MANAGE"
        description="ADMIN/STAFF quản lý được hồ sơ khách hàng; USER chỉ thao tác đơn hàng của chính mình."
      />
    );
  }

  return (
    <section className="workspace">
      <form className="editor" onSubmit={submit}>
        <h2>{editingId !== null ? "Sửa khách hàng" : "Thêm khách hàng"}</h2>
        <label>
          Họ tên
          <input
            required
            maxLength={100}
            aria-invalid={Boolean(fieldErrors.fullName)}
            value={form.fullName}
            onChange={(event) => setForm({ ...form, fullName: event.target.value })}
          />
          <FieldError message={fieldErrors.fullName} />
        </label>
        <label>
          Email
          <input
            required
            type="email"
            maxLength={100}
            aria-invalid={Boolean(fieldErrors.email)}
            value={form.email}
            onChange={(event) => setForm({ ...form, email: event.target.value })}
          />
          <FieldError message={fieldErrors.email} />
        </label>
        <label>
          Số điện thoại
          <input
            required
            minLength={8}
            maxLength={20}
            pattern="[0-9+() .-]{8,20}"
            aria-invalid={Boolean(fieldErrors.phone)}
            value={form.phone}
            onChange={(event) => setForm({ ...form, phone: event.target.value })}
          />
          <FieldError message={fieldErrors.phone} />
        </label>
        <label>
          Địa chỉ
          <textarea
            maxLength={500}
            aria-invalid={Boolean(fieldErrors.address)}
            value={form.address}
            onChange={(event) => setForm({ ...form, address: event.target.value })}
          />
          <FieldError message={fieldErrors.address} />
        </label>
        <button type="submit" className="primary" disabled={busy}>
          <Save size={18} />
          {editingId !== null ? "Lưu khách hàng" : "Tạo khách hàng"}
        </button>
      </form>

      <div className="table-panel">
        <h2>Danh sách khách hàng</h2>
        <table>
          <thead>
            <tr>
              <th>ID</th>
              <th>Họ tên</th>
              <th>Phone</th>
              <th>Địa chỉ</th>
              <th>Thao tác</th>
            </tr>
          </thead>
          <tbody>
            {customers.length === 0 ? (
              <EmptyRow colSpan={5} text="Chưa có khách hàng để hiển thị." />
            ) : (
              customers.map((customer) => (
                <tr key={customer.id}>
                  <td>{customer.id}</td>
                  <td>{customer.fullName}</td>
                  <td>{customer.phone ?? "—"}</td>
                  <td>{customer.address}</td>
                  <td className="actions">
                    <button
                      onClick={() => {
                        setEditingId(customer.id);
                        setForm({
                          fullName: customer.fullName,
                          email: customer.email ?? "",
                          phone: customer.phone ?? "",
                          address: customer.address ?? "",
                          userId: customer.userId
                        });
                      }}
                    >
                      Sửa
                    </button>
                    <button
                      className="danger"
                      aria-label={`Xóa khách hàng ${customer.fullName}`}
                      title="Xóa khách hàng"
                      disabled={busy}
                      onClick={() => {
                        if (!window.confirm(`Xóa khách hàng "${customer.fullName}"?`)) return;
                        onAction("xóa khách hàng", async () => {
                          await customerApi.remove(customer.id);
                          await onReload();
                        });
                      }}
                    >
                      <Trash2 size={16} />
                    </button>
                  </td>
                </tr>
              ))
            )}
          </tbody>
        </table>
      </div>
    </section>
  );
}

function OrdersSection({
  accessMode,
  busy,
  customers,
  products,
  orders,
  onAction,
  onReload
}: {
  accessMode: AccessMode;
  busy: boolean;
  customers: Customer[];
  products: Product[];
  orders: Order[];
  onAction: ActionRunner;
  onReload: () => Promise<void>;
}) {
  const [form, setForm] = useState<OrderRequest>(emptyOrder);
  const [fieldErrors, setFieldErrors] = useState<FieldErrors>({});
  useEffect(() => {
    // ADMIN/STAFF phải chọn customerId thật. USER để undefined để Backend suy ra
    // Customer sở hữu từ access token; đây là ownership, không phải tin ID từ giao diện.
    setForm((currentForm) => ({
      ...currentForm,
      customerId:
        accessMode === "manager"
          ? customers.some((customer) => customer.id === currentForm.customerId)
            ? currentForm.customerId
            : customers[0]?.id
          : undefined,
      items: [
        {
          ...currentForm.items[0],
          productId: products.some((product) => product.id === currentForm.items[0].productId)
            ? currentForm.items[0].productId
            : (products[0]?.id ?? currentForm.items[0].productId)
        }
      ]
    }));
  }, [accessMode, customers, products]);

  async function submit(event: FormEvent) {
    event.preventDefault();

    setFieldErrors({});
    await onAction(
      "tạo đơn hàng",
      async () => {
        await orderApi.create(form);
        setForm(emptyOrder);
        await onReload();
      },
      (error) => setFieldErrors(getFieldErrors(error))
    );
  }

  if (accessMode === "unknown") {
    return (
      <LockedNotice
        title="Chưa xác định được quyền đơn hàng"
        description="Hãy làm mới dữ liệu hoặc đăng nhập lại để Frontend kiểm tra permission từ Backend."
      />
    );
  }

  return (
    <section className="workspace">
      <form className="editor" onSubmit={submit}>
        <h2>Tạo đơn hàng</h2>
        {accessMode === "manager" ? (
          <label>
            Khách hàng
            <select
              required
              value={form.customerId ?? ""}
              aria-invalid={Boolean(fieldErrors.customerId)}
              onChange={(event) => setForm({ ...form, customerId: Number(event.target.value) })}
            >
              {customers.map((customer) => (
                <option key={customer.id} value={customer.id}>
                  {customer.fullName}
                </option>
              ))}
            </select>
            <FieldError message={fieldErrors.customerId} />
          </label>
        ) : (
          <p className="ownership-note">Đơn sẽ tự gắn với hồ sơ khách hàng của tài khoản đang đăng nhập.</p>
        )}
        <label>
          Sản phẩm
          <select
            value={form.items[0].productId}
            required
            aria-invalid={Boolean(fieldErrors["items[0].productId"])}
            onChange={(event) =>
              setForm({ ...form, items: [{ ...form.items[0], productId: Number(event.target.value) }] })
            }
          >
            {products.map((product) => (
              <option key={product.id} value={product.id}>
                {product.name}
              </option>
            ))}
          </select>
          <FieldError message={fieldErrors["items[0].productId"]} />
        </label>
        <label>
          Số lượng
          <input
            type="number"
            min={1}
            required
            aria-invalid={Boolean(fieldErrors["items[0].quantity"])}
            value={form.items[0].quantity}
            onChange={(event) =>
              setForm({ ...form, items: [{ ...form.items[0], quantity: Number(event.target.value) }] })
            }
          />
          <FieldError message={fieldErrors["items[0].quantity"]} />
        </label>
        <label>
          Địa chỉ giao hàng
          <textarea
            value={form.shippingAddress}
            required
            maxLength={500}
            aria-invalid={Boolean(fieldErrors.shippingAddress)}
            onChange={(event) => setForm({ ...form, shippingAddress: event.target.value })}
          />
          <FieldError message={fieldErrors.shippingAddress} />
        </label>
        <label>
          Ghi chú
          <input
            maxLength={500}
            value={form.note}
            aria-invalid={Boolean(fieldErrors.note)}
            onChange={(event) => setForm({ ...form, note: event.target.value })}
          />
          <FieldError message={fieldErrors.note} />
        </label>
        <button
          type="submit"
          className="primary"
          disabled={busy || products.length === 0 || (accessMode === "manager" && customers.length === 0)}
        >
          <Save size={18} />
          Tạo đơn
        </button>
      </form>

      <div className="table-panel">
        <h2>Danh sách đơn hàng</h2>
        <table>
          <thead>
            <tr>
              <th>ID</th>
              <th>Khách</th>
              <th>Tổng</th>
              <th>Trạng thái</th>
              <th>Đổi trạng thái</th>
            </tr>
          </thead>
          <tbody>
            {orders.length === 0 ? (
              <EmptyRow colSpan={5} text="Chưa có đơn hàng để hiển thị." />
            ) : (
              orders.map((order) => (
                <tr key={order.id}>
                  <td>{order.id}</td>
                  <td>{order.customerName ?? order.customerId}</td>
                  <td>{toMoney(order.totalAmount)}</td>
                  <td>{order.status}</td>
                  <td>
                    {accessMode === "manager" ? (
                      <select
                        value={order.status}
                        disabled={busy}
                        onChange={async (event) =>
                          onAction("cập nhật trạng thái đơn hàng", async () => {
                            await orderApi.updateStatus(order.id, event.target.value as OrderStatus);
                            await onReload();
                          })
                        }
                      >
                        {[order.status, ...ORDER_STATUS_TRANSITIONS[order.status]].map((status) => (
                          <option key={status} value={status}>
                            {status}
                          </option>
                        ))}
                      </select>
                    ) : (
                      <span className="muted">Đơn của tôi</span>
                    )}
                  </td>
                </tr>
              ))
            )}
          </tbody>
        </table>
      </div>
    </section>
  );
}

function FieldError({ message }: { message?: string }) {
  return message ? <small className="field-error">{message}</small> : null;
}

function EmptyRow({ colSpan, text }: { colSpan: number; text: string }) {
  return (
    <tr>
      <td className="empty-cell" colSpan={colSpan}>
        {text}
      </td>
    </tr>
  );
}

function ReadOnlyNotice({ text }: { text: string }) {
  return (
    <aside className="readonly-notice">
      <strong>Chế độ chỉ xem</strong>
      <span>{text}</span>
    </aside>
  );
}

function LockedNotice({
  title,
  description = "Hãy đăng nhập trước. Backend chỉ mở tự do register, login, refresh, Swagger và health check."
}: {
  title: string;
  description?: string;
}) {
  return (
    <section className="locked">
      <h2>{title}</h2>
      <p>{description}</p>
    </section>
  );
}

function LessonSection() {
  return (
    <section className="lesson">
      <h2>Cách đọc frontend này để nhớ lâu</h2>
      <ol>
        <li>
          Mở <code>src/lib/types.ts</code> trước để nhìn hợp đồng dữ liệu giữa Backend và Frontend.
        </li>
        <li>
          Mở <code>src/lib/api.ts</code> để hiểu một request đi từ form tới Spring Boot như thế nào.
        </li>
        <li>
          Mở <code>src/App.tsx</code> và tìm từng chữ trên giao diện. Cứ thấy UI nào thì lần theo state và hàm submit
          của UI đó.
        </li>
        <li>
          Đăng nhập USER để thấy catalog chuyển sang chỉ xem và đơn hàng dùng <code>/orders/me</code>. Nếu cố gọi API
          tạo sản phẩm bằng DevTools/Postman, Backend vẫn trả 403 vì thiếu <code>PRODUCT_WRITE</code>.
        </li>
        <li>
          Nhớ công thức: <code>state đổi -&gt; React vẽ lại</code>, <code>form submit -&gt; api.ts gọi fetch</code>,
          <code>Backend trả data -&gt; setState cập nhật bảng</code>.
        </li>
        <li>
          Chạy <code>npm test</code>, mở <code>src/lib/format.test.ts</code> và đọc một test theo ba phần: dữ liệu vào,
          hành động, kết quả mong đợi.
        </li>
      </ol>
    </section>
  );
}
