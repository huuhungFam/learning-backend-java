import { FormEvent, useEffect, useMemo, useState } from "react";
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
import { clearTokens, getAccessToken, saveTokens } from "./lib/storage";
import {
  Category,
  CategoryRequest,
  Customer,
  CustomerRequest,
  Order,
  OrderRequest,
  OrderStatus,
  Product,
  ProductRequest
} from "./lib/types";

type TabKey = "products" | "categories" | "customers" | "orders" | "lesson";

const emptyCategory: CategoryRequest = { name: "", description: "" };
const emptyProduct: ProductRequest = { name: "", description: "", price: 0, stockQuantity: 0, categoryId: 1 };
const emptyCustomer: CustomerRequest = { fullName: "", email: "", phone: "", address: "" };
const emptyOrder: OrderRequest = {
  customerId: 1,
  shippingAddress: "",
  note: "",
  items: [{ productId: 1, quantity: 1 }]
};

function toMoney(value?: number) {
  return new Intl.NumberFormat("vi-VN", { style: "currency", currency: "USD" }).format(value ?? 0);
}

function getErrorMessage(error: unknown) {
  if (error instanceof ApiError) {
    return error.fieldErrors ? `${error.message} - ${JSON.stringify(error.fieldErrors)}` : error.message;
  }

  if (error instanceof Error) {
    return error.message;
  }

  return "Có lỗi không xác định";
}

export default function App() {
  // useState là "sổ tay hiện tại" của màn hình.
  // Mỗi lần setToken/setProducts/setMessage chạy, React sẽ vẽ lại giao diện theo dữ liệu mới.
  const [token, setToken] = useState<string | null>(() => getAccessToken());
  const [activeTab, setActiveTab] = useState<TabKey>("products");
  const [message, setMessage] = useState("Sẵn sàng gọi API.");
  const [loading, setLoading] = useState(false);

  const [categories, setCategories] = useState<Category[]>([]);
  const [products, setProducts] = useState<Product[]>([]);
  const [customers, setCustomers] = useState<Customer[]>([]);
  const [orders, setOrders] = useState<Order[]>([]);

  const isLoggedIn = Boolean(token);

  async function runAction(actionName: string, action: () => Promise<void>) {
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
    } finally {
      setLoading(false);
    }
  }

  async function loadPublicData() {
    // Hai controller Product/Category không gắn @PreAuthorize trên hàm GET.
    // Tuy nhiên SecurityConfig của backend vẫn yêu cầu "mọi API ngoài /auth/** phải có token".
    // Vì vậy đây là dữ liệu "đã đăng nhập là xem được", không phải public hoàn toàn.
    const [categoryData, productPage] = await Promise.all([categoryApi.list(), productApi.list(1, 10)]);
    setCategories(categoryData);
    setProducts(productPage.content);
  }

  async function loadPrivateData() {
    const [customerData, orderPage] = await Promise.all([customerApi.list(), orderApi.list(1, 10)]);
    setCustomers(customerData);
    setOrders(orderPage.content);
  }

  async function refreshAll() {
    if (!isLoggedIn) {
      setCategories([]);
      setProducts([]);
      setCustomers([]);
      setOrders([]);
      throw new Error("Hãy đăng nhập trước. Backend chỉ mở tự do các API /auth/** và Swagger.");
    }

    await loadPublicData();

    // Admin/Staff xem được khách hàng và đơn hàng. Nếu đăng nhập USER,
    // Backend sẽ trả 403 ở nhóm API này. Sản phẩm/danh mục vẫn đã được tải ở trên.
    try {
      await loadPrivateData();
    } catch (error) {
      setCustomers([]);
      setOrders([]);
      throw new Error(`Đã tải sản phẩm/danh mục. Phần khách hàng/đơn hàng bị chặn: ${getErrorMessage(error)}`);
    }
  }

  useEffect(() => {
    runAction("tải dữ liệu ban đầu", refreshAll);
    // eslint-disable-next-line react-hooks/exhaustive-deps
  }, [isLoggedIn]);

  function logout() {
    clearTokens();
    setToken(null);
    setCustomers([]);
    setOrders([]);
    setMessage("Đã đăng xuất. Token đã được xóa khỏi trình duyệt.");
  }

  const tabs = useMemo(
    () => [
      { key: "products" as const, label: "Sản phẩm", icon: Package },
      { key: "categories" as const, label: "Danh mục", icon: Layers3 },
      { key: "customers" as const, label: "Khách hàng", icon: Users },
      { key: "orders" as const, label: "Đơn hàng", icon: ShoppingCart },
      { key: "lesson" as const, label: "Bài học", icon: ClipboardList }
    ],
    []
  );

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
            <button className="icon-button danger" onClick={logout}>
              <LogOut size={18} />
              Đăng xuất
            </button>
          ) : null}
        </div>
      </header>

      <section className="status-line">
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

      <nav className="tabbar">
        {tabs.map((tab) => {
          const Icon = tab.icon;
          return (
            <button
              key={tab.key}
              className={activeTab === tab.key ? "tab active" : "tab"}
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
          <ProductsSection categories={categories} products={products} onAction={runAction} onReload={refreshAll} />
        ) : (
          <LockedNotice title="Sản phẩm cần đăng nhập" />
        )
      ) : null}

      {activeTab === "categories" ? (
        isLoggedIn ? (
          <CategoriesSection categories={categories} onAction={runAction} onReload={refreshAll} />
        ) : (
          <LockedNotice title="Danh mục cần đăng nhập" />
        )
      ) : null}

      {activeTab === "customers" ? (
        <CustomersSection
          isLoggedIn={isLoggedIn}
          customers={customers}
          onAction={runAction}
          onReload={refreshAll}
        />
      ) : null}

      {activeTab === "orders" ? (
        <OrdersSection
          isLoggedIn={isLoggedIn}
          customers={customers}
          products={products}
          orders={orders}
          onAction={runAction}
          onReload={refreshAll}
        />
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

  async function submitLogin(event: FormEvent) {
    event.preventDefault();

    try {
      const tokenResponse = await authApi.login({ email, password });
      onLogin(tokenResponse.accessToken, tokenResponse.refreshToken);
      onMessage("Đăng nhập thành công. Từ giờ request sẽ tự gắn Authorization header.");
    } catch (error) {
      onMessage(getErrorMessage(error));
    }
  }

  async function submitRegister(event: FormEvent) {
    event.preventDefault();

    try {
      await authApi.register({ email, password, fullName });
      onMessage("Đăng ký thành công. Hãy đăng nhập bằng tài khoản vừa tạo.");
    } catch (error) {
      onMessage(getErrorMessage(error));
    }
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

      <form className="inline-form" onSubmit={submitLogin}>
        <label>
          Email
          <input value={email} onChange={(event) => setEmail(event.target.value)} />
        </label>
        <label>
          Mật khẩu
          <input type="password" value={password} onChange={(event) => setPassword(event.target.value)} />
        </label>
        <label>
          Họ tên khi đăng ký
          <input value={fullName} onChange={(event) => setFullName(event.target.value)} />
        </label>
        <button type="submit" className="primary">
          <LogIn size={18} />
          {isLoggedIn ? "Đăng nhập lại" : "Đăng nhập"}
        </button>
        <button type="button" onClick={submitRegister}>
          Tạo tài khoản USER
        </button>
      </form>
    </section>
  );
}

function ProductsSection({
  categories,
  products,
  onAction,
  onReload
}: {
  categories: Category[];
  products: Product[];
  onAction: (actionName: string, action: () => Promise<void>) => Promise<void>;
  onReload: () => Promise<void>;
}) {
  const [form, setForm] = useState<ProductRequest>(emptyProduct);
  const [editingId, setEditingId] = useState<number | null>(null);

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

    await onAction(editingId ? "cập nhật sản phẩm" : "tạo sản phẩm", async () => {
      if (editingId) {
        await productApi.update(editingId, form);
      } else {
        await productApi.create(form);
      }

      setForm(emptyProduct);
      setEditingId(null);
      await onReload();
    });
  }

  return (
    <section className="workspace">
      <form className="editor" onSubmit={submit}>
        <h2>{editingId ? "Sửa sản phẩm" : "Thêm sản phẩm"}</h2>
        <label>
          Tên sản phẩm
          <input value={form.name} onChange={(event) => setForm({ ...form, name: event.target.value })} />
        </label>
        <label>
          Mô tả
          <textarea
            value={form.description}
            onChange={(event) => setForm({ ...form, description: event.target.value })}
          />
        </label>
        <div className="form-grid">
          <label>
            Giá
            <input
              type="number"
              value={form.price}
              onChange={(event) => setForm({ ...form, price: Number(event.target.value) })}
            />
          </label>
          <label>
            Tồn kho
            <input
              type="number"
              value={form.stockQuantity}
              onChange={(event) => setForm({ ...form, stockQuantity: Number(event.target.value) })}
            />
          </label>
        </div>
        <label>
          Danh mục
          <select
            value={form.categoryId}
            onChange={(event) => setForm({ ...form, categoryId: Number(event.target.value) })}
          >
            {categories.map((category) => (
              <option key={category.id} value={category.id}>
                {category.name}
              </option>
            ))}
          </select>
        </label>
        <button type="submit" className="primary">
          <Save size={18} />
          {editingId ? "Lưu sản phẩm" : "Tạo sản phẩm"}
        </button>
      </form>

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
            {products.map((product) => (
              <tr key={product.id}>
                <td>{product.id}</td>
                <td>{product.name}</td>
                <td>{product.categoryName ?? product.categoryId}</td>
                <td>{toMoney(product.price)}</td>
                <td>{product.stockQuantity}</td>
                <td className="actions">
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
                    onClick={() =>
                      onAction("xóa sản phẩm", async () => {
                        await productApi.remove(product.id);
                        await onReload();
                      })
                    }
                  >
                    <Trash2 size={16} />
                  </button>
                </td>
              </tr>
            ))}
          </tbody>
        </table>
      </div>
    </section>
  );
}

function CategoriesSection({
  categories,
  onAction,
  onReload
}: {
  categories: Category[];
  onAction: (actionName: string, action: () => Promise<void>) => Promise<void>;
  onReload: () => Promise<void>;
}) {
  const [form, setForm] = useState<CategoryRequest>(emptyCategory);
  const [editingId, setEditingId] = useState<number | null>(null);

  async function submit(event: FormEvent) {
    event.preventDefault();

    await onAction(editingId ? "cập nhật danh mục" : "tạo danh mục", async () => {
      editingId ? await categoryApi.update(editingId, form) : await categoryApi.create(form);
      setForm(emptyCategory);
      setEditingId(null);
      await onReload();
    });
  }

  return (
    <section className="workspace">
      <form className="editor" onSubmit={submit}>
        <h2>{editingId ? "Sửa danh mục" : "Thêm danh mục"}</h2>
        <label>
          Tên danh mục
          <input value={form.name} onChange={(event) => setForm({ ...form, name: event.target.value })} />
        </label>
        <label>
          Mô tả
          <textarea
            value={form.description}
            onChange={(event) => setForm({ ...form, description: event.target.value })}
          />
        </label>
        <button type="submit" className="primary">
          <Save size={18} />
          Lưu danh mục
        </button>
      </form>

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
            {categories.map((category) => (
              <tr key={category.id}>
                <td>{category.id}</td>
                <td>{category.name}</td>
                <td>{category.description}</td>
                <td className="actions">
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
                    onClick={() =>
                      onAction("xóa danh mục", async () => {
                        await categoryApi.remove(category.id);
                        await onReload();
                      })
                    }
                  >
                    <Trash2 size={16} />
                  </button>
                </td>
              </tr>
            ))}
          </tbody>
        </table>
      </div>
    </section>
  );
}

function CustomersSection({
  isLoggedIn,
  customers,
  onAction,
  onReload
}: {
  isLoggedIn: boolean;
  customers: Customer[];
  onAction: (actionName: string, action: () => Promise<void>) => Promise<void>;
  onReload: () => Promise<void>;
}) {
  const [form, setForm] = useState<CustomerRequest>(emptyCustomer);

  async function submit(event: FormEvent) {
    event.preventDefault();

    await onAction("tạo khách hàng", async () => {
      await customerApi.create(form);
      setForm(emptyCustomer);
      await onReload();
    });
  }

  if (!isLoggedIn) {
    return (
      <LockedNotice
        title="Khách hàng cần quyền ADMIN hoặc STAFF"
        description="Hãy đăng nhập bằng admin@example.com / Admin@123 hoặc staff@example.com / Staff@123."
      />
    );
  }

  return (
    <section className="workspace">
      <form className="editor" onSubmit={submit}>
        <h2>Thêm khách hàng</h2>
        <label>
          Họ tên
          <input value={form.fullName} onChange={(event) => setForm({ ...form, fullName: event.target.value })} />
        </label>
        <label>
          Email
          <input value={form.email} onChange={(event) => setForm({ ...form, email: event.target.value })} />
        </label>
        <label>
          Số điện thoại
          <input value={form.phone} onChange={(event) => setForm({ ...form, phone: event.target.value })} />
        </label>
        <label>
          Địa chỉ
          <textarea value={form.address} onChange={(event) => setForm({ ...form, address: event.target.value })} />
        </label>
        <button type="submit" className="primary">
          <Save size={18} />
          Tạo khách hàng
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
            </tr>
          </thead>
          <tbody>
            {customers.map((customer) => (
              <tr key={customer.id}>
                <td>{customer.id}</td>
                <td>{customer.fullName}</td>
                <td>{customer.phone}</td>
                <td>{customer.address}</td>
              </tr>
            ))}
          </tbody>
        </table>
      </div>
    </section>
  );
}

function OrdersSection({
  isLoggedIn,
  customers,
  products,
  orders,
  onAction,
  onReload
}: {
  isLoggedIn: boolean;
  customers: Customer[];
  products: Product[];
  orders: Order[];
  onAction: (actionName: string, action: () => Promise<void>) => Promise<void>;
  onReload: () => Promise<void>;
}) {
  const [form, setForm] = useState<OrderRequest>(emptyOrder);
  const statuses: OrderStatus[] = ["PENDING", "PROCESSING", "SHIPPED", "DELIVERED", "CANCELLED"];

  useEffect(() => {
    // Đơn hàng cần customerId và productId thật từ Backend.
    // Cập nhật ngầm như này giúp người học không bị lỗi khó hiểu vì ID mặc định không tồn tại.
    setForm((currentForm) => ({
      ...currentForm,
      customerId: customers.some((customer) => customer.id === currentForm.customerId)
        ? currentForm.customerId
        : customers[0]?.id ?? currentForm.customerId,
      items: [
        {
          ...currentForm.items[0],
          productId: products.some((product) => product.id === currentForm.items[0].productId)
            ? currentForm.items[0].productId
            : products[0]?.id ?? currentForm.items[0].productId
        }
      ]
    }));
  }, [customers, products]);

  async function submit(event: FormEvent) {
    event.preventDefault();

    await onAction("tạo đơn hàng", async () => {
      await orderApi.create(form);
      setForm(emptyOrder);
      await onReload();
    });
  }

  if (!isLoggedIn) {
    return (
      <LockedNotice
        title="Đơn hàng cần quyền ADMIN hoặc STAFF"
        description="Hãy đăng nhập bằng admin@example.com / Admin@123 hoặc staff@example.com / Staff@123."
      />
    );
  }

  return (
    <section className="workspace">
      <form className="editor" onSubmit={submit}>
        <h2>Tạo đơn hàng</h2>
        <label>
          Khách hàng
          <select
            value={form.customerId}
            onChange={(event) => setForm({ ...form, customerId: Number(event.target.value) })}
          >
            {customers.map((customer) => (
              <option key={customer.id} value={customer.id}>
                {customer.fullName}
              </option>
            ))}
          </select>
        </label>
        <label>
          Sản phẩm
          <select
            value={form.items[0].productId}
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
        </label>
        <label>
          Số lượng
          <input
            type="number"
            min={1}
            value={form.items[0].quantity}
            onChange={(event) =>
              setForm({ ...form, items: [{ ...form.items[0], quantity: Number(event.target.value) }] })
            }
          />
        </label>
        <label>
          Địa chỉ giao hàng
          <textarea
            value={form.shippingAddress}
            onChange={(event) => setForm({ ...form, shippingAddress: event.target.value })}
          />
        </label>
        <label>
          Ghi chú
          <input value={form.note} onChange={(event) => setForm({ ...form, note: event.target.value })} />
        </label>
        <button type="submit" className="primary">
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
            {orders.map((order) => (
              <tr key={order.id}>
                <td>{order.id}</td>
                <td>{order.customerName ?? order.customerId}</td>
                <td>{toMoney(order.totalAmount)}</td>
                <td>{order.status}</td>
                <td>
                  <select
                    value={order.status}
                    onChange={async (event) =>
                      onAction("cập nhật trạng thái đơn hàng", async () => {
                        await orderApi.updateStatus(order.id, event.target.value as OrderStatus);
                        await onReload();
                      })
                    }
                  >
                    {statuses.map((status) => (
                      <option key={status} value={status}>
                        {status}
                      </option>
                    ))}
                  </select>
                </td>
              </tr>
            ))}
          </tbody>
        </table>
      </div>
    </section>
  );
}

function LockedNotice({
  title,
  description = "Hãy đăng nhập trước. Backend chỉ mở tự do nhóm API xác thực và Swagger."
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
          Thử đăng nhập USER rồi bấm tạo sản phẩm để thấy Backend trả 403. Đây là bài học role-based access control
          ngoài đời thật.
        </li>
        <li>
          Nhớ công thức: <code>state đổi -&gt; React vẽ lại</code>, <code>form submit -&gt; api.ts gọi fetch</code>,
          <code>Backend trả data -&gt; setState cập nhật bảng</code>.
        </li>
      </ol>
    </section>
  );
}
