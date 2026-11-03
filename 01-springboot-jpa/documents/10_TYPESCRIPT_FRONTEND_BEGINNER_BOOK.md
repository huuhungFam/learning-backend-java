# TypeScript đủ dùng để làm Frontend

> Giáo trình thực hành cho người mới, bám sát frontend React của project **Mini Order Management**
> Công nghệ: TypeScript 5, React 18, Vite 6, Fetch API và CSS thuần
> Mục tiêu: hiểu và tự viết được giao diện CRUD kết nối với Spring Boot

---

## Cách học

Cuốn này không cố dạy toàn bộ TypeScript hay React. Ta chỉ học những phần thường dùng để:

- Nhận dữ liệu từ Spring Boot.
- Hiển thị danh sách.
- Nhập và gửi form.
- Đăng nhập bằng JWT.
- Xử lý loading và lỗi.
- Chia giao diện thành component.
- Viết CSS responsive đủ dùng.

Mỗi chương hãy làm bốn việc: đọc ví dụ, tự gõ lại, tìm đoạn tương ứng trong `frontend/src`, rồi quan sát bằng DevTools.

Nếu mới hoàn toàn, đọc chương 1–7 trước khi theo sơ đồ bên dưới. Component là phần giao diện, state là dữ liệu hiện tại của nó, render là tính giao diện từ dữ liệu; DevTools là bộ công cụ trình duyệt mở bằng F12. Chưa cần hiểu React/JWT để chạy các ví dụ JavaScript đầu tiên.

### Bản đồ frontend hiện tại

```text
frontend/
├── index.html             # Trang HTML gốc có thẻ <div id="root">
├── package.json           # Thư viện và npm scripts
├── tsconfig.json          # Luật kiểm tra TypeScript
├── vite.config.ts         # Dev server và proxy sang Spring Boot
└── src/
    ├── main.tsx           # Gắn React vào trang HTML
    ├── App.tsx            # Component và các màn hình chính
    ├── styles.css         # Giao diện và responsive
    └── lib/
        ├── types.ts       # Hợp đồng dữ liệu với backend
        ├── api.ts         # Hàm gọi HTTP API
        └── storage.ts     # Lưu và đọc JWT
```

### Luồng dữ liệu cần thuộc

```text
Người dùng nhập form
        ↓ onChange
React state thay đổi
        ↓ submit
api.ts gọi fetch
        ↓ Vite proxy
Spring Boot xử lý và trả ApiResponse<T>
        ↓
Frontend lấy data và setState
        ↓
React render lại giao diện
```

---

## Mục lục

1. [Frontend là gì?](#1-frontend-là-gì)
2. [Chạy frontend và hiểu công cụ](#2-chạy-frontend-và-hiểu-công-cụ)
3. [JavaScript nền tảng cần cho TypeScript](#3-javascript-nền-tảng-cần-cho-typescript)
4. [TypeScript căn bản](#4-typescript-căn-bản)
5. [Object, array và các thao tác thường dùng](#5-object-array-và-các-thao-tác-thường-dùng)
6. [Union, Generic, Utility Type và thu hẹp kiểu](#6-union-generic-utility-type-và-thu-hẹp-kiểu)
7. [Async, Promise và xử lý lỗi](#7-async-promise-và-xử-lý-lỗi)
8. [DOM, JSX và component React](#8-dom-jsx-và-component-react)
9. [Props, State và render có điều kiện](#9-props-state-và-render-có-điều-kiện)
10. [Sự kiện và form có kiểm soát](#10-sự-kiện-và-form-có-kiểm-soát)
11. [useEffect và vòng đời dữ liệu](#11-useeffect-và-vòng-đời-dữ-liệu)
12. [Gọi Spring Boot API bằng fetch](#12-gọi-spring-boot-api-bằng-fetch)
13. [JWT, localStorage và phân quyền giao diện](#13-jwt-localstorage-và-phân-quyền-giao-diện)
14. [Loading, lỗi và trải nghiệm người dùng](#14-loading-lỗi-và-trải-nghiệm-người-dùng)
15. [CSS đủ dùng và responsive](#15-css-đủ-dùng-và-responsive)
16. [Tổ chức code khi ứng dụng lớn dần](#16-tổ-chức-code-khi-ứng-dụng-lớn-dần)
17. [Debug frontend](#17-debug-frontend)
18. [Testing frontend nên học gì tiếp?](#18-testing-frontend-nên-học-gì-tiếp)
19. [Bài thực hành nâng cấp project](#19-bài-thực-hành-nâng-cấp-project)
20. [Lộ trình 4 tuần và phiếu tự kiểm tra](#20-lộ-trình-4-tuần-và-phiếu-tự-kiểm-tra)

---

## 1. Frontend là gì?

Frontend là phần chạy trong trình duyệt mà người dùng nhìn thấy và tương tác. Nó có ba nền tảng:

- **HTML** mô tả nội dung.
- **CSS** định hình cách hiển thị.
- **JavaScript/TypeScript** xử lý hành vi và dữ liệu.

React không thay thế cả ba. React giúp ta tổ chức giao diện thành component và cập nhật DOM theo state.

### Trình duyệt làm gì?

Khi mở `http://127.0.0.1:5173`, trình duyệt:

1. Tải `index.html`.
2. Gặp `<div id="root"></div>`.
3. Tải `/src/main.tsx`.
4. React gắn component `App` vào `root`.
5. CSS quyết định giao diện của các element.
6. JavaScript lắng nghe click, nhập form và gọi API.

### Frontend không phải nơi bảo mật cuối cùng

Ẩn nút “Xóa” không ngăn người dùng tự gọi API bằng Postman. Frontend giúp trải nghiệm rõ ràng; backend vẫn phải xác thực, phân quyền và validate.

---

## 2. Chạy frontend và hiểu công cụ

### Chạy toàn bộ hệ thống

Trước lần chạy đầu, kiểm tra công cụ. Nếu lệnh `node` hoặc `npm` không tồn tại, hãy cài Node.js 24 LTS rồi mở terminal mới. Node.js 20 đã hết vòng đời hỗ trợ nên không phù hợp để bắt đầu môi trường học mới:

```powershell
node --version
npm --version
```

Terminal 1, tại thư mục gốc:

```powershell
docker compose up -d
.\mvnw.cmd spring-boot:run
```

Terminal 2:

```powershell
cd frontend
npm install
npm run dev
```

Mở `http://127.0.0.1:5173`.

### Node.js, npm và Vite

- **Node.js** chạy công cụ JavaScript ngoài trình duyệt.
- **npm** cài và quản lý package.
- **Vite** chạy dev server, chuyển đổi TSX và build bản production.
- **React** là thư viện xây giao diện.
- **TypeScript compiler** kiểm tra kiểu dữ liệu.

Các script trong `package.json`:

```powershell
npm run dev       # Chạy dev server có hot reload
npm run build     # Type-check và tạo bản production
npm run preview   # Xem thử bản đã build
npm run test      # Chạy unit test một lần
npm run test:watch # Chạy lại test khi source thay đổi
```

### `package.json` và `package-lock.json`

- `package.json` ghi các dependency và script mong muốn.
- `package-lock.json` khóa phiên bản cụ thể để các máy cài gần như giống nhau.
- Không sửa trực tiếp thư mục `node_modules`.
- Không commit `node_modules` lên Git.

### Vite proxy

Frontend gọi đường dẫn tương đối:

```ts
fetch("/api/v1/products");
```

Vite nhận request ở port 5173 rồi chuyển sang Spring Boot port 8080 theo `vite.config.ts`:

```ts
proxy: {
  "/api": {
    target: "http://localhost:8080",
    changeOrigin: true
  }
}
```

Proxy tiện cho môi trường phát triển. Khi deploy thật, cần cấu hình URL API, reverse proxy hoặc CORS phù hợp.

### Bài khởi động HTML/CSS cho người chưa từng làm Frontend

HTML tạo **cấu trúc**, CSS chọn cấu trúc đó và đổi **cách trình bày**:

```html
<section class="product-card">
  <h2>Bàn phím cơ</h2>
  <p>Giá: 1.200.000</p>
  <button type="button">Thêm vào giỏ</button>
</section>
```

- `section`, `h2`, `p`, `button` là element.
- `class` và `type` là attribute.
- Thẻ mở, nội dung và thẻ đóng tạo thành một node trong cây DOM.
- Chọn element đúng ý nghĩa giúp trình đọc màn hình và bàn phím hoạt động tốt hơn. Đừng dùng `<div>` cho mọi thứ.

CSS dùng selector để chọn element:

```css
.product-card {
  border: 1px solid #cbd5e1;
  padding: 16px;
}

.product-card h2 {
  margin-top: 0;
}
```

- `.product-card` chọn element có class đó.
- `.product-card h2` chọn `h2` nằm bên trong.
- Rule viết sau có thể ghi đè rule trước nếu độ ưu tiên tương đương; đó là cascade.
- DevTools tab Elements/Styles cho biết rule nào đang thắng, rất hữu ích khi CSS “không chạy”.

Form cơ bản phải ghép label với control. Trong project, `<input>` nằm bên trong `<label>` nên bấm vào chữ cũng focus đúng input:

```html
<label>
  Tên sản phẩm
  <input name="name" required maxlength="200" />
</label>
```

**Bài tập 10 phút:** tạo một file HTML tĩnh có tiêu đề, một form gồm label/input/button và một danh sách ba sản phẩm. Chưa dùng React. Nếu chưa tự làm được, hãy luyện HTML/CSS trước khi sang chương 3.

---

## 3. JavaScript nền tảng cần cho TypeScript

TypeScript là JavaScript có thêm hệ thống kiểu. Trước hết cần hiểu cách JavaScript chạy.

### 3.1 `const` và `let`

```ts
const apiPrefix = "/api/v1"; // Không gán lại biến
let page = 1;                // Có thể gán lại
page = 2;
```

Ưu tiên `const`. Chỉ dùng `let` khi biến thực sự cần nhận giá trị mới. Tránh `var` trong code hiện đại.

`const` không làm object bất biến:

```ts
const product = { name: "Chuột", stock: 10 };
product.stock = 9; // Hợp lệ
// product = {};   // Không hợp lệ vì gán lại biến
```

Trong React, không sửa state object trực tiếp; hãy tạo object mới để React nhận ra thay đổi.

### 3.2 Function

```ts
function add(a: number, b: number): number {
  return a + b;
}

const multiply = (a: number, b: number): number => a * b;
```

Arrow function rất thường gặp trong callback:

```ts
products.map((product) => product.name);
```

### 3.3 Template string

```ts
const id = 5;
const path = `/products/${id}`;
const message = `Đang tải sản phẩm ${id}`;
```

### 3.4 Destructuring

```ts
const product = { id: 1, name: "Laptop", price: 2000 };
const { id, name } = product;

const numbers = [10, 20];
const [first, second] = numbers;
```

React component thường destructure props ngay ở tham số:

```tsx
function ProductRow({ product, onDelete }: ProductRowProps) {
  return <div>{product.name}</div>;
}
```

### 3.5 Spread syntax

Tạo object mới và thay một field:

```ts
const oldForm = { name: "Chuột", price: 100 };
const newForm = { ...oldForm, price: 120 };
```

Thêm phần tử vào array mới:

```ts
const newProducts = [...products, createdProduct];
```

Spread là thao tác sao chép nông. Object lồng sâu vẫn dùng chung reference nếu không sao chép tiếp.

### 3.6 Truthy, falsy và toán tử tiện dụng

Các giá trị falsy quan trọng: `false`, `0`, `""`, `null`, `undefined`, `NaN`.

```ts
const isLoggedIn = Boolean(token);
const displayName = user.name || "Khách";
const stock = product.stockQuantity ?? 0;
const categoryName = product.category?.name;
```

- `||` dùng giá trị phải nếu bên trái falsy, kể cả `0` và chuỗi rỗng.
- `??` chỉ dùng giá trị phải khi bên trái là `null` hoặc `undefined`.
- `?.` dừng an toàn nếu phần trước không tồn tại.

---

## 4. TypeScript căn bản

### 4.1 Kiểu nguyên thủy

```ts
const name: string = "Bàn phím";
const price: number = 990000;
const active: boolean = true;
const nothing: null = null;
let notLoaded: undefined = undefined;
```

TypeScript thường tự suy luận kiểu:

```ts
const name = "Bàn phím"; // TypeScript biết là string
```

Chỉ ghi kiểu khi nó giúp code rõ hơn hoặc compiler không đủ thông tin.

### 4.2 Array và object type

```ts
const names: string[] = ["Chuột", "Bàn phím"];

type Product = {
  id: number;
  name: string;
  description?: string;
  price: number;
  active: boolean;
};
```

Dấu `?` nghĩa là field có thể không tồn tại:

```ts
const product: Product = {
  id: 1,
  name: "Chuột",
  price: 250000,
  active: true
};
```

### 4.3 `type` và `interface`

Cả hai mô tả hình dạng object:

```ts
type ProductType = {
  id: number;
  name: string;
};

interface ProductInterface {
  id: number;
  name: string;
}
```

Trong frontend này, `type` được dùng nhất quán. Không cần tranh luận kiểu nào “tốt tuyệt đối”; hãy nhất quán với codebase.

### 4.4 TypeScript chỉ kiểm tra lúc phát triển

Type sẽ bị xóa khi build. Dữ liệu API lúc runtime vẫn có thể sai.

```ts
const responseJson = (await response.json()) as ApiResponse<Product>;
```

`as` chỉ nói với compiler “hãy tin tôi”, không validate JSON. Hệ thống quan trọng nên dùng runtime schema validation như Zod hoặc tự kiểm tra dữ liệu.

### 4.5 Tránh `any`

```ts
function bad(data: any) {
  return data.whatever.deep.value; // Compiler gần như không bảo vệ
}
```

Dùng `unknown` khi chưa biết kiểu:

```ts
function getErrorMessage(error: unknown): string {
  if (error instanceof Error) {
    return error.message;
  }
  return "Có lỗi không xác định";
}
```

`unknown` buộc ta kiểm tra trước khi dùng nên an toàn hơn `any`.

### 4.6 Strict mode

`tsconfig.json` của project bật `"strict": true`. Đây là lựa chọn tốt vì lỗi null, props và return type được phát hiện sớm.

### Bài tập chương 4

Viết type cho dữ liệu sau:

```json
{
  "id": 12,
  "customerName": "An",
  "status": "PENDING",
  "note": null,
  "items": [
    { "productId": 1, "quantity": 2, "unitPrice": 50000 }
  ]
}
```

<details>
<summary>Gợi ý đáp án</summary>

```ts
type OrderItem = {
  productId: number;
  quantity: number;
  unitPrice: number;
};

type Order = {
  id: number;
  customerName: string;
  status: "PENDING" | "PROCESSING" | "SHIPPED" | "DELIVERED" | "CANCELLED";
  note: string | null;
  items: OrderItem[];
};
```

</details>

---

## 5. Object, array và các thao tác thường dùng

Frontend xử lý danh sách liên tục. Cần thành thạo `map`, `filter`, `find`, `some`, `reduce` và `sort`.

### `map`: biến mỗi phần tử thành giá trị mới

```ts
const names = products.map((product) => product.name);
```

Trong JSX:

```tsx
<tbody>
  {products.map((product) => (
    <tr key={product.id}>
      <td>{product.name}</td>
      <td>{product.price}</td>
    </tr>
  ))}
</tbody>
```

`key` giúp React nhận diện item giữa các lần render. Dùng ID ổn định, không ưu tiên index nếu danh sách có thêm/xóa/sắp xếp.

### `filter`: giữ phần tử thỏa điều kiện

```ts
const activeProducts = products.filter((product) => product.active);
```

### `find`: tìm phần tử đầu tiên

```ts
const selected = products.find((product) => product.id === selectedId);
// Kiểu là Product | undefined
```

### `some`: có ít nhất một phần tử đúng không?

```ts
const hasOutOfStock = products.some(
  (product) => product.stockQuantity === 0
);
```

### `reduce`: gộp danh sách thành một giá trị

```ts
const total = items.reduce(
  (sum, item) => sum + item.unitPrice * item.quantity,
  0
);
```

### `sort` làm thay đổi array gốc

```ts
const sorted = [...products].sort((a, b) => a.price - b.price);
```

Trong React, sao chép trước khi sort để không mutate state.

### Cập nhật một item bất biến

```ts
setProducts((current) =>
  current.map((product) =>
    product.id === updated.id ? updated : product
  )
);
```

Xóa một item khỏi state:

```ts
setProducts((current) =>
  current.filter((product) => product.id !== deletedId)
);
```

---

## 6. Union, Generic, Utility Type và thu hẹp kiểu

### 6.1 Union type

Project giới hạn tab bằng union:

```ts
type TabKey =
  | "products"
  | "categories"
  | "customers"
  | "orders"
  | "lesson";
```

Và trạng thái đơn:

```ts
type OrderStatus =
  | "PENDING"
  | "PROCESSING"
  | "SHIPPED"
  | "DELIVERED"
  | "CANCELLED";
```

Compiler sẽ chặn lỗi chính tả như `"PENDDING"`.

### 6.2 Generic

Backend bọc mọi response trong `ApiResponse<T>`:

```ts
type ApiResponse<T> = {
  status: number;
  message: string;
  data?: T;
};
```

`T` được thay bằng kiểu thật:

```ts
ApiResponse<Product>
ApiResponse<Product[]>
ApiResponse<PageResponse<Order>>
```

Hàm request generic:

```ts
async function request<T>(path: string): Promise<T> {
  const response = await fetch(path);
  const json = (await response.json()) as ApiResponse<T>;
  return json.data as T;
}
```

Khi gọi `request<Product[]>`, TypeScript biết kết quả là danh sách sản phẩm.

### 6.3 Utility Types

Các utility type hữu ích:

```ts
type ProductPatch = Partial<ProductRequest>; // Mọi field thành optional
type ProductForm = Pick<Product, "name" | "price" | "stockQuantity">;
type PublicUser = Omit<User, "passwordHash">;
type ProductMap = Record<number, Product>;
```

Không lạm dụng utility type nếu một type riêng giúp hợp đồng API rõ ràng hơn.

### 6.4 Narrowing

```ts
function getErrorMessage(error: unknown): string {
  if (error instanceof ApiError) {
    return error.message;
  }
  if (error instanceof Error) {
    return error.message;
  }
  if (typeof error === "string") {
    return error;
  }
  return "Có lỗi không xác định";
}
```

Mỗi điều kiện thu hẹp kiểu để TypeScript cho phép truy cập thuộc tính an toàn.

---

## 7. Async, Promise và xử lý lỗi

Gọi mạng không có kết quả ngay. JavaScript biểu diễn kết quả tương lai bằng `Promise`.

### 7.1 `async` và `await`

```ts
async function loadProducts(): Promise<Product[]> {
  const response = await fetch("/api/v1/products");
  const json = await response.json();
  return json.data.content;
}
```

Hàm `async` luôn trả Promise. `await` tạm dừng riêng hàm đó, không khóa toàn bộ trình duyệt.

### 7.2 `try/catch/finally`

```ts
try {
  setLoading(true);
  const products = await productApi.list();
  setProducts(products.content);
} catch (error) {
  setMessage(getErrorMessage(error));
} finally {
  setLoading(false);
}
```

`finally` chạy cả khi thành công và thất bại, phù hợp để tắt loading.

### 7.3 Chạy tuần tự hay song song

Tuần tự khi bước sau phụ thuộc bước trước:

```ts
const order = await orderApi.create(payload);
await orderApi.updateStatus(order.id, "PROCESSING");
```

Song song khi hai request độc lập:

```ts
const [categories, productPage] = await Promise.all([
  categoryApi.list(),
  productApi.list(1, 10)
]);
```

`Promise.all` thất bại ngay nếu một Promise reject. Dùng `Promise.allSettled` nếu cần thu kết quả của mọi tác vụ dù có lỗi.

### 7.4 Race condition trên giao diện

Người dùng gõ từ khóa nhanh có thể tạo nhiều request. Request cũ đôi khi về sau request mới và ghi đè kết quả. Có thể xử lý bằng debounce, request ID hoặc `AbortController`.

```ts
useEffect(() => {
  const controller = new AbortController();

  fetch(`/api/v1/products?keyword=${encodeURIComponent(keyword)}`, {
    signal: controller.signal
  });

  return () => controller.abort();
}, [keyword]);
```

---

## 8. DOM, JSX và component React

### 8.1 DOM

DOM là cây object đại diện HTML. Không dùng React, ta có thể sửa bằng:

```ts
document.querySelector("#message")!.textContent = "Đã lưu";
```

Với React, ta mô tả giao diện theo state và để React cập nhật DOM.

### 8.2 JSX/TSX

```tsx
const title = "Danh sách sản phẩm";

return (
  <section className="table-panel">
    <h2>{title}</h2>
    <p>Có {products.length} sản phẩm</p>
  </section>
);
```

- Biểu thức JavaScript đặt trong `{}`.
- Dùng `className`, không dùng `class`.
- Component phải trả một root element hoặc fragment `<>...</>`.
- Tên component viết hoa.

### 8.3 Component

```tsx
type ProductCardProps = {
  product: Product;
};

function ProductCard({ product }: ProductCardProps) {
  return (
    <article>
      <h3>{product.name}</h3>
      <p>{product.price}</p>
    </article>
  );
}
```

Component nên có một trách nhiệm dễ gọi tên. Tách component khi đoạn UI được tái sử dụng, có logic riêng hoặc file cha trở nên khó đọc.

### 8.4 React component phải thuần khi render

Không gọi API, ghi localStorage hay sửa biến bên ngoài ngay trong thân render. Side effect đặt trong event handler hoặc `useEffect`.

Không tốt:

```tsx
function Products() {
  fetch("/api/v1/products"); // Mỗi render lại gọi
  return <div />;
}
```

---

## 9. Props, State và render có điều kiện

### 9.1 Props

Props là dữ liệu component cha truyền xuống con:

```tsx
type LockedNoticeProps = {
  title: string;
  description?: string;
};

function LockedNotice({ title, description }: LockedNoticeProps) {
  return (
    <section className="locked">
      <h2>{title}</h2>
      {description ? <p>{description}</p> : null}
    </section>
  );
}
```

Props được xem là chỉ đọc. Component con yêu cầu cha thay đổi state bằng callback.

### 9.2 State

```tsx
const [products, setProducts] = useState<Product[]>([]);
const [loading, setLoading] = useState(false);
const [editingId, setEditingId] = useState<number | null>(null);
```

Mỗi lần setter nhận state mới, React lên lịch render lại.

Không sửa trực tiếp:

```ts
products.push(newProduct); // Sai tư duy React
setProducts([...products, newProduct]); // Tạo array mới
```

Khi state mới phụ thuộc state cũ, dùng functional update:

```ts
setCount((current) => current + 1);
```

### 9.3 Render có điều kiện

```tsx
{loading ? <p>Đang tải...</p> : <ProductTable products={products} />}

{isLoggedIn && <button onClick={logout}>Đăng xuất</button>}

{activeTab === "products" ? <ProductsSection /> : null}
```

### 9.4 State tối thiểu

Không lưu thứ có thể tính từ state khác:

```ts
const isLoggedIn = Boolean(token);
const visibleProducts = products.filter((p) => p.active);
```

State trùng lặp dễ lệch nhau. Nếu tính toán nặng mới cân nhắc `useMemo`.

---

## 10. Sự kiện và form có kiểm soát

### 10.1 Event handler

```tsx
function handleClick() {
  setMessage("Đã bấm nút");
}

<button onClick={handleClick}>Bấm</button>
```

Truyền function, không gọi ngay:

```tsx
<button onClick={handleClick}>Đúng</button>
// <button onClick={handleClick()}>Sai</button>
```

### 10.2 Controlled form

Giá trị input lấy từ state; `onChange` cập nhật state:

```tsx
const [form, setForm] = useState<ProductRequest>({
  name: "",
  description: "",
  price: 0,
  stockQuantity: 0,
  categoryId: 1
});

<input
  value={form.name}
  onChange={(event) =>
    setForm({ ...form, name: event.target.value })
  }
/>
```

### 10.3 Submit

```tsx
async function submit(event: FormEvent<HTMLFormElement>) {
  event.preventDefault();
  await productApi.create(form);
}

<form onSubmit={submit}>
  {/* fields */}
  <button type="submit">Lưu</button>
</form>
```

`preventDefault` chặn trình duyệt reload trang theo hành vi form HTML mặc định.

### 10.4 Input number vẫn trả string

```tsx
<input
  type="number"
  value={form.price}
  onChange={(event) =>
    setForm({ ...form, price: Number(event.target.value) })
  }
/>
```

Kiểm tra `Number.isFinite` và giới hạn hợp lệ nếu dữ liệu quan trọng. Backend vẫn phải validate lần cuối.

### 10.5 Form động cho chi tiết đơn hàng

```ts
function updateQuantity(index: number, quantity: number) {
  setForm((current) => ({
    ...current,
    items: current.items.map((item, itemIndex) =>
      itemIndex === index ? { ...item, quantity } : item
    )
  }));
}
```

Đây là ví dụ object chứa array: phải sao chép cả object ngoài, array và item cần sửa.

---

## 11. useEffect và vòng đời dữ liệu

`useEffect` đồng bộ component với hệ thống bên ngoài: API, timer, event listener, browser storage.

```tsx
useEffect(() => {
  loadProducts();
}, []);
```

Array dependency quyết định khi effect chạy:

```tsx
useEffect(() => {
  refreshAll();
}, [isLoggedIn]);
```

Effect chạy sau render đầu và khi `isLoggedIn` đổi.

### Cleanup

```tsx
useEffect(() => {
  const timerId = window.setInterval(refreshAll, 30_000);
  return () => window.clearInterval(timerId);
}, []);
```

Cleanup tránh timer hoặc listener tiếp tục sống sau khi component biến mất.

### Vòng lặp effect vô hạn

```tsx
useEffect(() => {
  setProducts([...products]);
}, [products]);
```

Effect đổi `products`, dependency nhận thay đổi, effect chạy lại mãi. Hãy xác định rõ nguồn dữ liệu và điều kiện đồng bộ.

### React StrictMode

Trong môi trường dev, StrictMode có thể chạy thêm một chu kỳ setup/cleanup để phát hiện side effect không an toàn. Đừng chữa bằng cách tắt StrictMode ngay; trước hết kiểm tra effect có cleanup và có tính lặp an toàn không.

---

## 12. Gọi Spring Boot API bằng fetch

### 12.1 Request cơ bản

```ts
const response = await fetch("/api/v1/products?page=1&size=10", {
  method: "GET",
  headers: {
    Authorization: `Bearer ${token}`
  }
});
```

`fetch` không tự ném lỗi với HTTP 400/500. Phải kiểm tra `response.ok`.

### 12.2 Wrapper generic của project

Source thật dùng helper đọc JSON có fallback để proxy/gateway trả HTML không làm mất HTTP status:

```ts
async function readApiResponse<T>(
  response: Response
): Promise<ApiResponse<T>> {
  try {
    const parsed = await response.json() as Partial<ApiResponse<T>>;
    return {
      ...parsed,
      status: typeof parsed.status === "number"
        ? parsed.status
        : response.status,
      message: parsed.message
        || response.statusText
        || `HTTP ${response.status}`
    };
  } catch {
    return {
      status: response.status,
      message: response.statusText || `HTTP ${response.status}`
    };
  }
}
```

```ts
type RequestOptions = {
  method?: "GET" | "POST" | "PUT" | "PATCH" | "DELETE";
  body?: unknown;
  token?: string | null;
};

async function request<T>(
  path: string,
  options: RequestOptions = {}
): Promise<T> {
  const token = options.token === undefined
    ? getAccessToken()
    : options.token;

  const headers: Record<string, string> = {
    Accept: "application/json"
  };

  const body = options.body === undefined
    ? undefined
    : JSON.stringify(options.body);

  if (body !== undefined) {
    headers["Content-Type"] = "application/json";
  }

  if (token) {
    headers.Authorization = `Bearer ${token}`;
  }

  const response = await fetch(`/api/v1${path}`, {
    method: options.method ?? "GET",
    headers,
    body
  });

  const json = await readApiResponse<T>(response);

  if (!response.ok) {
    throw new ApiError(
      json,
      response.headers.get("X-Request-Id") ?? undefined
    );
  }

  return json.data as T;
}
```

Wrapper gom các việc lặp lại: URL prefix, JSON, token, mở `data`, giữ request ID và chuyển lỗi. Chỉ gắn `Content-Type: application/json` khi thật sự có body; GET/DELETE không body không cần header này và tránh được preflight CORS thừa trong một số cách triển khai.

`as ApiResponse<T>` chỉ hướng dẫn TypeScript lúc compile, không kiểm tra cấu trúc JSON lúc chạy. Fallback trong helper xử lý parse lỗi, không thay runtime schema validation. Khi tích hợp API bên ngoài hoặc contract hay đổi, cần kiểm tra shape/schema trước khi tin `data`.

Source lấy prefix từ `import.meta.env.VITE_API_BASE_URL`, mặc định `/api/v1`. Dev dùng Vite proxy; production nên reverse-proxy `/api` cùng origin hoặc đặt URL public của backend khi build. Mọi biến `VITE_*` đều có thể đọc trong bundle phía trình duyệt, vì vậy không được đặt JWT secret, database password hay API key bí mật vào đó.

### 12.3 Module API theo tài nguyên

```ts
export const productApi = {
  list(page = 1, size = 10) {
    return request<PageResponse<Product>>(
      `/products?page=${page}&size=${size}&sortField=id&sortDir=desc`
    );
  },
  create(payload: ProductRequest) {
    return request<Product>("/products", {
      method: "POST",
      body: payload
    });
  },
  update(id: number, payload: ProductRequest) {
    return request<Product>(`/products/${id}`, {
      method: "PUT",
      body: payload
    });
  },
  remove(id: number) {
    return request<void>(`/products/${id}`, {
      method: "DELETE"
    });
  }
};
```

Component không cần biết cách gắn token hoặc parse response; nó chỉ gọi `productApi.create(form)`.

### 12.4 Query parameter an toàn

Khi giá trị đến từ người dùng, dùng `URLSearchParams`:

```ts
const params = new URLSearchParams({
  keyword,
  page: String(page),
  size: String(size)
});

return request<PageResponse<Product>>(`/products/search?${params}`);
```

### 12.5 Các trường hợp response đặc biệt

`readApiResponse()` của project bắt lỗi parse JSON. Nếu proxy/gateway trả HTML hoặc text, frontend vẫn giữ HTTP status và `X-Request-Id` để báo lỗi hữu ích. Với endpoint trả file/stream thì vẫn phải có wrapper riêng; không nên ép mọi response qua JSON.

---

## 13. JWT, localStorage và phân quyền giao diện

### 13.1 Lưu token

```ts
const ACCESS_TOKEN_KEY = "mini-order.accessToken";

export function saveAccessToken(token: string) {
  localStorage.setItem(ACCESS_TOKEN_KEY, token);
}

export function getAccessToken(): string | null {
  return localStorage.getItem(ACCESS_TOKEN_KEY);
}
```

`localStorage` giữ dữ liệu qua lần F5 và chỉ lưu string.

### 13.2 Login

```ts
const tokenResponse = await authApi.login({ email, password });
saveTokens(tokenResponse.accessToken, tokenResponse.refreshToken);
setToken(tokenResponse.accessToken);
```

Sau đó `api.ts` tự thêm:

```text
Authorization: Bearer <access-token>
```

### 13.3 Logout

```ts
async function logout() {
  try {
    await authApi.logout(); // Thu hồi refresh token ở Backend
  } finally {
    clearTokens();          // Luôn xóa phiên trên trình duyệt
    setToken(null);
    setProducts([]);
    setOrders([]);
  }
}
```

Chỉ xóa `localStorage` là logout phía giao diện. Project còn gọi `/auth/logout` để Backend thu hồi refresh token. Khối `finally` bảo đảm người dùng vẫn thoát cục bộ khi mạng lỗi.

### 13.4 Access token hết hạn và refresh token

`api.ts` hiện thử refresh khi API nghiệp vụ trả `401`, lưu cặp token mới rồi gọi lại request cũ đúng một lần. Cờ retry chặn vòng lặp vô hạn. Biến Promise dùng chung tạo cơ chế **single-flight**: nếu nhiều request cùng nhận 401, tất cả chờ một refresh request thay vì đồng thời dùng cùng refresh token. Điều này đặc biệt quan trọng vì backend dùng token rotation; refresh token cũ bị thu hồi ngay sau lần đổi đầu tiên.

### 13.5 Rủi ro localStorage

JavaScript trên cùng origin có thể đọc localStorage. Nếu ứng dụng có lỗ hổng XSS, token có thể bị đánh cắp. Project dùng localStorage vì đơn giản cho học tập. Production cần đánh giá mô hình đe dọa, CSP, chống XSS, thời hạn token và phương án cookie `HttpOnly`, `Secure`, `SameSite`.

### 13.6 UI permission không phải security

```tsx
{canManageProducts ? (
  <button onClick={removeProduct}>Xóa</button>
) : null}
```

Đoạn này chỉ cải thiện UX. Spring Security vẫn phải chặn request thiếu permission hoặc vi phạm ownership. Project hiện ưu tiên `hasAuthority('PRODUCT_WRITE')` thay vì chỉ kiểm tra tên role.

---

## 14. Loading, lỗi và trải nghiệm người dùng

### 14.1 Một action wrapper

Project gom loading và lỗi bằng:

```ts
async function runAction(
  actionName: string,
  action: () => Promise<void>
) {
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
```

### 14.2 Empty, loading, error và success

Một màn hình dữ liệu nên nghĩ tới ít nhất bốn trạng thái:

```tsx
if (loading) return <p>Đang tải...</p>;
if (error) return <p role="alert">{error}</p>;
if (products.length === 0) return <p>Chưa có sản phẩm.</p>;
return <ProductTable products={products} />;
```

### 14.3 Field error từ backend

```ts
type FieldErrors = Record<string, string>;
const [fieldErrors, setFieldErrors] = useState<FieldErrors>({});
```

```tsx
<input
  aria-invalid={Boolean(fieldErrors.name)}
  value={form.name}
  onChange={...}
/>
{fieldErrors.name ? (
  <small className="field-error">{fieldErrors.name}</small>
) : null}
```

Client validation giúp phản hồi nhanh; server validation là nguồn quyết định cuối cùng.

### 14.4 Tránh submit lặp

```tsx
<button type="submit" disabled={loading}>
  {loading ? "Đang lưu..." : "Lưu"}
</button>
```

Với nghiệp vụ thanh toán hoặc tạo đơn, backend cũng cần idempotency/chống lặp; disable nút không đủ chống request cố ý.

### 14.5 Accessibility tối thiểu

- Input có `<label>`.
- Button dùng `<button>`, không dùng `<div onClick>`.
- Lỗi quan trọng có `role="alert"`.
- Có thể dùng bàn phím.
- Màu chữ đủ tương phản.
- Icon-only button có `aria-label`.

---

## 15. CSS đủ dùng và responsive

### 15.1 Box model

Một element gồm content, padding, border và margin. Project đặt:

```css
* {
  box-sizing: border-box;
}
```

Nhờ đó width bao gồm cả padding và border, dễ tính layout hơn.

### 15.2 Flexbox

Phù hợp sắp xếp một chiều:

```css
.actions {
  display: flex;
  align-items: center;
  gap: 10px;
}
```

### 15.3 Grid

Phù hợp bố cục hai chiều:

```css
.workspace {
  display: grid;
  grid-template-columns: minmax(280px, 360px) minmax(0, 1fr);
  gap: 18px;
}
```

### 15.4 Responsive

```css
@media (max-width: 900px) {
  .workspace {
    grid-template-columns: 1fr;
  }
}
```

Khi màn hình nhỏ, form và bảng xếp thành một cột.

### 15.5 Bảng trên mobile

```css
.table-panel {
  overflow-x: auto;
}

table {
  min-width: 680px;
  width: 100%;
}
```

Không ép bảng nhiều cột co đến mức không đọc được; cho phép cuộn ngang.

### 15.6 Quy tắc CSS dễ bảo trì

- Dùng class có ý nghĩa, tránh selector quá sâu.
- Định nghĩa màu và spacing dùng chung bằng CSS variable khi app lớn hơn.
- Kiểm tra hover, focus, disabled và error.
- Test ít nhất desktop hẹp và mobile bằng DevTools.
- Đừng dùng `!important` để che vấn đề specificity nếu chưa hiểu nguyên nhân.

---

## 16. Tổ chức code khi ứng dụng lớn dần

`App.tsx` hiện gom nhiều màn hình để người mới dễ đọc trong một nơi. Khi mở rộng, có thể tách:

```text
src/
├── app/
│   └── App.tsx
├── components/
│   ├── StatusMessage.tsx
│   └── LockedNotice.tsx
├── features/
│   ├── auth/
│   │   ├── AuthPanel.tsx
│   │   └── authApi.ts
│   ├── products/
│   │   ├── ProductForm.tsx
│   │   ├── ProductTable.tsx
│   │   ├── productApi.ts
│   │   └── productTypes.ts
│   └── orders/
├── lib/
│   ├── http.ts
│   └── storage.ts
└── styles/
```

### Nguyên tắc tách

- Code liên quan một feature để gần nhau.
- Component UI không cần biết chi tiết HTTP.
- API client không gọi `setState`.
- Type dùng chung đặt ở nơi có chủ sở hữu rõ ràng.
- Không tạo “utils” khổng lồ chứa mọi thứ.

### Khi nào học thêm thư viện?

Sau khi hiểu state và fetch thuần:

- React Router: nhiều URL/màn hình.
- TanStack Query: cache và đồng bộ server state.
- React Hook Form: form lớn.
- Zod: validate runtime.
- Vitest + Testing Library: test frontend.

Thư viện giải quyết sự phức tạp đã hiểu, không thay thế kiến thức nền.

---

## 17. Debug frontend

### 17.1 Đọc lỗi TypeScript

Chạy:

```powershell
cd frontend
npm run build
```

Ví dụ:

```text
Property 'stock' does not exist on type 'Product'
```

Hãy đọc type `Product`; backend dùng `stockQuantity`, không phải `stock`.

### 17.2 Browser DevTools

Các tab cần biết:

- **Console**: lỗi runtime và log.
- **Network**: request, response, status, header, payload.
- **Elements**: DOM và CSS thực tế.
- **Application**: localStorage, cookie.
- **Sources**: breakpoint và step debug.

### 17.3 Debug API theo checklist

1. Request có được gửi không?
2. URL và method đúng không?
3. Payload có đúng JSON backend mong đợi không?
4. Có header `Authorization: Bearer ...` không?
5. Status là 400, 401, 403, 404 hay 500?
6. Response body báo field/code nào?
7. Frontend có lấy đúng `response.data` không?
8. Sau response có gọi setter không?

### 17.4 Các lỗi thường gặp

#### `Failed to fetch`

Backend chưa chạy, proxy sai, mạng lỗi hoặc CORS. Xem Network và terminal Vite/Spring.

#### Giao diện không đổi sau khi tạo

Backend có dữ liệu mới nhưng frontend chưa cập nhật state. Thêm item vào state hoặc gọi lại API.

#### Input number thành chuỗi

DOM input trả string; chuyển bằng `Number(event.target.value)`.

#### `Cannot read properties of undefined`

Kiểm tra dữ liệu chưa tải hoặc field optional. Dùng loading state, conditional render và type đúng, không chỉ thêm `?.` khắp nơi.

#### Effect gọi API liên tục

Kiểm tra dependency và setter được gọi trong effect.

#### 401 sau khi F5

Kiểm tra token trong Application → Local Storage, hạn token và code khởi tạo state từ storage.

#### 403 dù đã đăng nhập

Token hợp lệ nhưng thiếu permission hoặc request vi phạm ownership. Xem authority trong backend `@PreAuthorize` và đối chiếu tài khoản đang đăng nhập.

---

## 18. Testing frontend nên học gì tiếp?

Project đã cấu hình Vitest và có test cho format, error helper và API wrapper trong `src/lib/*.test.ts`. `api.test.ts` chứng minh refresh single-flight và fallback khi upstream không trả JSON. Các bước tiếp theo phù hợp:

- **Vitest**: test runner tích hợp tốt với Vite.
- **React Testing Library**: test theo cách người dùng tương tác.
- **MSW**: giả lập HTTP ở mức network.
- **Playwright**: end-to-end test trên trình duyệt thật.

### Chạy test hiện có

```powershell
cd frontend
npm test
```

### Test function thuần

```ts
describe("toMoney", () => {
  it("formats zero when value is undefined", () => {
    expect(toMoney(undefined)).toContain("0");
  });
});
```

### Test component theo hành vi

```tsx
render(<ProductTable products={[product]} />);
expect(screen.getByText("Bàn phím cơ")).toBeInTheDocument();
```

Ưu tiên test điều người dùng thấy và làm, tránh test state nội bộ hoặc implementation detail.

### Kim tự tháp gợi ý

- Nhiều unit/component test nhanh.
- Một số integration test form + API giả.
- Ít end-to-end test cho luồng quan trọng: login, tạo sản phẩm, tạo đơn.

---

## 19. Bài thực hành nâng cấp project

### Bài 1: Tìm kiếm sản phẩm phía client

Yêu cầu:

- Thêm input `keyword`.
- Lọc theo tên không phân biệt hoa thường.
- Có empty state khi không tìm thấy.
- Không sửa array `products` gốc.

Gợi ý:

```ts
const visibleProducts = products.filter((product) =>
  product.name.toLowerCase().includes(keyword.trim().toLowerCase())
);
```

Sau đó nâng cấp thành search phía backend có debounce.

### Bài 2: Hiển thị lỗi dưới từng input

Khi backend trả `fieldErrors`, gắn lỗi đúng field. Xóa lỗi của field khi người dùng sửa. Giữ thông báo chung cho lỗi không thuộc field.

### Bài 3: Phân trang thật

Thêm state:

```ts
const [page, setPage] = useState(1);
const [totalPages, setTotalPages] = useState(0);
```

Tạo nút Trước/Sau, disable đúng biên, gọi lại API khi page đổi và cuộn về đầu bảng.

### Bài 4: Tách `App.tsx`

Tách `ProductsSection`, `CategoriesSection`, `AuthPanel`, `LockedNotice` thành file riêng. Không thay đổi hành vi. Chạy `npm run build` sau từng bước nhỏ.

### Bài 5: Thêm confirm trước khi xóa

Bản cơ bản dùng `window.confirm`. Bản tốt hơn tạo modal có focus management, nút hủy, phím Escape và trạng thái đang xóa.

### Bài 6: Form chi tiết đơn hàng động

- Thêm/xóa dòng sản phẩm.
- Không cho trùng `productId`.
- Quantity tối thiểu 1.
- Hiển thị thành tiền từng dòng và tổng tạm tính.
- Backend vẫn tính lại tổng tiền, không tin số frontend gửi.

### Bài 7: Đọc và mở rộng cơ chế tự refresh access token

Project đã thực hiện luồng sau. Hãy đọc `api.ts`, lần từng bước và mở rộng test trước khi sửa hành vi:

1. Chỉ cho một request refresh chạy tại một thời điểm.
2. Gửi refresh token tới backend.
3. Lưu token mới.
4. Gọi lại request cũ một lần.
5. Nếu refresh thất bại, xóa token và đưa người dùng về trạng thái đăng nhập.

Tránh vòng lặp refresh vô hạn, không refresh cho chính endpoint login/refresh và luôn dùng access token mới khi retry. Bài thực hành: thêm test refresh thất bại phải xóa token, sau đó thêm thông báo “phiên đã hết hạn” ở component.

### Bài 8: Tạo màn hình Product Detail

Dùng React Router để có URL `/products/:id`. Thêm loading, not found, lỗi server và nút quay lại. Không truyền toàn bộ product chỉ qua state vì người dùng có thể mở URL trực tiếp.

---

## 20. Lộ trình 4 tuần và phiếu tự kiểm tra

### Tuần 1: JavaScript và TypeScript

- `const`, `let`, function, object, array, destructuring, spread.
- `map`, `filter`, `find`, `some`, `reduce`.
- Type, union, optional, generic, unknown.
- Mỗi ngày làm một bài biến đổi dữ liệu nhỏ.

### Tuần 2: React căn bản

- JSX, component, props, state, event.
- Controlled form và render danh sách.
- Tự làm todo app nhỏ trước khi sửa project chính.

### Tuần 3: Kết nối Spring Boot

- Promise, async/await, fetch.
- HTTP method, status, request/response JSON.
- JWT, localStorage, loading và error.
- Quan sát mọi request bằng Network tab.

### Tuần 4: Hoàn thiện sản phẩm

- Tách component.
- Responsive và accessibility cơ bản.
- Làm search, pagination và field error.
- Build production và sửa sạch lỗi TypeScript.

### Phiếu tự kiểm tra

- [ ] `const` và `let` khác nhau thế nào?
- [ ] Vì sao không nên dùng `any` tùy tiện?
- [ ] `null`, `undefined`, optional field khác nhau thế nào?
- [ ] `map`, `filter`, `find`, `reduce` dùng khi nào?
- [ ] Spread có tạo deep copy không?
- [ ] Generic `ApiResponse<T>` giúp gì?
- [ ] Vì sao `catch` nên nhận `unknown`?
- [ ] Promise, `async` và `await` hoạt động ra sao?
- [ ] Props khác state thế nào?
- [ ] Vì sao không mutate state trực tiếp?
- [ ] Khi nào dùng functional state update?
- [ ] `key` trong danh sách React để làm gì?
- [ ] Controlled input là gì?
- [ ] `useEffect` dùng cho loại công việc nào?
- [ ] Vì sao `fetch` cần kiểm tra `response.ok`?
- [ ] Vite proxy làm gì trong project?
- [ ] 401 khác 403 thế nào?
- [ ] Vì sao ẩn nút không thay thế backend security?
- [ ] Cách xem payload và response trong DevTools?
- [ ] Có thể tự thêm một màn hình CRUD mới không?

### Thứ tự đọc source đề xuất

```text
1. src/lib/types.ts   → hiểu dữ liệu
2. src/lib/format.ts  → hiểu hàm thuần và unit test
3. src/lib/errors.ts  → hiểu unknown và lỗi form
4. src/lib/storage.ts → hiểu lưu token
5. src/lib/api.ts     → hiểu HTTP và refresh token
6. src/main.tsx       → hiểu điểm gắn React
7. src/App.tsx        → hiểu state, form, component
8. src/styles.css     → hiểu bố cục và responsive
9. vite.config.ts     → hiểu proxy dev
```

### Câu nhớ cuối cùng

> Frontend không phải một đống nút và CSS. Nó là một vòng lặp dữ liệu: nhận input → cập nhật state → gọi API → nhận response → cập nhật state → render lại. Hiểu vòng lặp này, bạn đã có bộ khung để học mọi thư viện frontend khác.
