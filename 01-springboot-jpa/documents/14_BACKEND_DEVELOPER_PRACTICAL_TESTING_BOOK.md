# Kiểm thử thực tế dành cho Backend Developer

Cuốn này dành cho người đi theo hướng Java Backend nhưng cần đủ khả năng kiểm thử phần mình phụ trách. Mục tiêu không phải đào tạo Tester chuyên nghiệp. Sau khi học xong, bạn phải làm được ba việc:

1. Nhận một function trong `Service` hoặc `Controller` và tìm đủ tình huống cần kiểm tra.
2. Viết hai file Excel `Test Scenarios` và `Test Cases` rõ ràng, chạy được và truy vết được về yêu cầu hoặc source.
3. Khi team yêu cầu automation, chuyển các test case quan trọng thành JUnit, Mockito hoặc MockMvc.

Tài liệu [08_TESTING_GUIDE.md](08_TESTING_GUIDE.md) vẫn là nơi tra cứu JUnit, Mockito, `@WebMvcTest`, Testcontainers và concurrency. Cuốn này tập trung vào quy trình làm một task nhỏ giống lúc thực tập.

Lượt đầu thực hành mục 3–8 với đúng một function, sau đó dùng checklist mục 10. Mục 9 chỉ cần khi chuyển case thành automated test; mục 11–13 dùng để báo lỗi và tự luyện. Các bảng case ở mục 5 là tài liệu mẫu để tra cứu, không phải nội dung cần học thuộc.

---

## 1. Backend Developer cần biết kiểm thử đến mức nào

Trong một team, bạn có thể nhận task như:

> Đọc function tạo sản phẩm trong ProductService và API tương ứng trong ProductController. Viết test scenario và test case cho chức năng này.

Với phạm vi đó, đầu ra thường chỉ cần:

- Một file Excel chứa test scenario.
- Một file Excel chứa test case chi tiết và kết quả chạy test.

Bạn không cần tự viết Test Plan cho toàn dự án nếu team không giao. Test Plan thường bao quát phạm vi lớn, lịch, môi trường, nhân sự, rủi ro và tiêu chí hoàn tất.

Tuy nhiên, Backend Developer không nên dừng ở thao tác bấm API. Bạn cần đọc được code để biết:

- Controller nhận dữ liệu gì và trả HTTP status nào.
- DTO có validation nào.
- Service có bao nhiêu nhánh nghiệp vụ.
- Repository nào được gọi và dữ liệu nào bị thay đổi.
- Exception được đổi thành response nào.
- Security yêu cầu đăng nhập và permission gì.

### 1.1 Ba mức kiểm thử cần phân biệt

| Mức | Bạn thực hiện thế nào | Đầu ra |
|---|---|---|
| Thiết kế test | Đọc yêu cầu và source, tìm tình huống | Test Scenarios.xlsx |
| Manual/API test | Gửi request, kiểm tra response và database | Test Cases.xlsx có Actual Result và Pass/Fail |
| Automated test | Viết code chạy tự động | File `*Test.java` |

Khi team yêu cầu cả tài liệu test lẫn automation, hai loại đầu ra này không thay thế nhau. Excel mô tả cần kiểm tra gì; code test giúp chạy lại nhanh và ổn định. Một số team chỉ quản lý test case trên Jira/TestRail hoặc chỉ yêu cầu automated test, vì vậy luôn theo quy trình của team thay vì mặc định mọi nơi đều phải có Excel.

### 1.2 Thuật ngữ đủ dùng

- **Requirement:** yêu cầu chức năng phải đáp ứng.
- **Acceptance criteria:** điều kiện cụ thể để task được chấp nhận.
- **Contract:** thỏa thuận quan sát được của API, gồm request, response, HTTP status và error code.
- **Regression test:** chạy lại test cũ sau khi code thay đổi để phát hiện chức năng đang tốt bị hỏng.
- **Smoke test:** kiểm tra nhanh các luồng chính để quyết định build có đủ ổn định cho kiểm tra sâu hơn hay không.
- **Sanity test:** kiểm tra tập trung chức năng vừa sửa/thêm cùng phần liên quan trực tiếp. Tên gọi có thể khác giữa các team, nên thống nhất phạm vi cụ thể.
- **Mock:** dependency giả có hành vi do test thiết lập, giúp cô lập class đang test.

---

## 2. Bộ tài liệu cũ đang thể hiện quy trình gì

Thư mục [testing-docs](testing-docs/) có các file của nhiều nhóm nhưng vẫn ghép thành một chuỗi học tập hợp lý:

```text
Đặc tả yêu cầu
    ↓
Thanh tra yêu cầu
    ↓
Test Plan
    ↓
Test Scenario
    ↓
Test Case Build 1
    ↓
Regression Build 2
```

Vai trò của từng file:

- `tai lieu dac ta yeu cau.docx`: mô tả chức năng, đầu vào, xử lý và kết quả.
- `FORM THANH TRA...ATM.docx`: ví dụ phát hiện yêu cầu thiếu, sai, mâu thuẫn hoặc mơ hồ.
- `Plan_QuanLyBanHang...docx`: phạm vi, phần cần test, loại test, môi trường và lịch.
- `scenarios.xlsx`: danh sách tình huống tổng quát và liên kết về requirement.
- `Test Cases (1).xlsx`: bước chạy chi tiết, test data, expected, actual và kết quả của từng build.

### 2.1 Những gì nên học từ bộ cũ

- Mỗi scenario có ID riêng.
- Scenario phải chỉ về requirement hoặc function nguồn.
- Một scenario có thể tách thành nhiều test case.
- Test case cần test data cụ thể.
- Expected Result phải viết trước khi chạy.
- Build sau dùng lại test cũ để regression.

### 2.2 Những gì không nên sao chép nguyên mẫu

Bộ cũ có một số lỗi cần tránh:

- Scenario ID đôi chỗ đặt nhầm module.
- Requirement tham chiếu đôi chỗ không khớp chức năng.
- Tên City, Customer và Invoice bị dùng lẫn nhau.
- Expected Result có chỗ quá chung chung như “successfully”.
- Actual Result khác Expected Result nhưng Result vẫn là `Pass`.
- Test case phụ thuộc trực tiếp vào kết quả của test case trước.
- Một test case kiểm tra nhiều hành vi nên khó xác định nguyên nhân khi Fail.
- Priority và loại Regression/Sanity chưa nhất quán.

Quy tắc quan trọng:

```text
Chưa đến lượt hoặc chưa bắt đầu chạy → Not Executed
Không thể chạy vì có trở ngại cụ thể → Blocked
Actual Result khớp Expected Result   → Pass
Actual Result không khớp             → Fail
```

Không được đánh dấu Pass chỉ vì đã thực hiện xong các bước.

---

## 3. Hai file Excel bạn thường phải viết

### 3.1 File Test Scenarios

File này trả lời câu hỏi:

> Chức năng cần được kiểm tra theo những hướng lớn nào?

Các cột tối thiểu:

| Cột | Ý nghĩa | Ví dụ |
|---|---|---|
| Scenario ID | Mã duy nhất | `TS_PRODUCT_CREATE_01` |
| Requirement/Source | Nơi sinh ra yêu cầu | `ProductController#create`, `ProductService#create` |
| Description | Tình huống tổng quát | Tạo sản phẩm với dữ liệu hợp lệ |
| Priority | Mức quan trọng | P1, P2 hoặc P3 |
| Number of Test Cases | Số test case dự kiến | 2 |

Không viết các bước bấm chi tiết trong file Scenario.

#### Quy ước Priority đơn giản

- `P1`: chức năng chính, bảo mật, mất dữ liệu, sai tiền hoặc không thể tiếp tục nghiệp vụ.
- `P2`: hành vi có ảnh hưởng vừa phải, có cách xử lý thay thế hoặc không chặn luồng chính.
- `P3`: trường hợp ít gặp, nội dung thông báo hoặc hành vi phụ ít ảnh hưởng.

Priority dựa trên mức ảnh hưởng và xác suất xảy ra, không dựa máy móc vào loại test. Validation của trường dữ liệu cốt lõi có thể là P1; validation ít ảnh hưởng có thể là P2. Nếu team đã có quy ước riêng thì dùng quy ước của team.

### 3.2 File Test Cases

File này trả lời câu hỏi:

> Phải chuẩn bị gì, thao tác thế nào và dựa vào đâu để kết luận Pass hoặc Fail?

Các cột nên có:

| Cột | Nội dung |
|---|---|
| Test Case ID | Mã duy nhất của test case |
| Scenario ID | Liên kết về scenario cha |
| Title | Một hành vi cụ thể cần kiểm tra |
| Preconditions | Trạng thái cần có trước khi chạy |
| Steps/Actions | Các bước có thể lặp lại được |
| Test Data | Request, tài khoản, ID và dữ liệu database |
| Expected Result | Kết quả phải xảy ra theo contract |
| Actual Result | Kết quả quan sát sau khi chạy |
| Result | Pass, Fail, Blocked hoặc Not Executed |
| Priority | P1, P2 hoặc P3 |
| Evidence | Response, ảnh, log hoặc câu SQL kiểm tra |
| Note/Defect ID | Ghi chú hoặc mã bug nếu Fail |

#### Quy tắc đặt ID

```text
Scenario: TS_<MODULE>_<ACTION>_<NUMBER>
Test case: TC_<MODULE>_<ACTION>_<NUMBER>
```

Ví dụ:

```text
TS_PRODUCT_CREATE_01
TC_PRODUCT_CREATE_001
TC_PRODUCT_CREATE_002
```

ID phải ổn định. Không đổi ID chỉ vì sửa câu chữ.

---

## 4. Quy trình nhận một function và tìm test case

Giả sử bạn được giao:

```text
Hãy viết test case cho ProductService.create và ProductController.create.
```

Đừng mở Excel và nghĩ test ngay. Làm theo bảy bước sau.

### Bước 1: Xác định phạm vi

Ghi rõ:

- Function Service: `ProductService.create(ProductRequest)`.
- Endpoint Controller: `POST /api/v1/products`.
- DTO đầu vào: `ProductRequest`.
- Response: `ApiResponse<ProductResponse>`.
- Exception liên quan: `AppException` và validation exception.
- Permission: `PRODUCT_WRITE`.

Không tự mở rộng sang update, delete hoặc getAll nếu task chỉ giao create.

### Bước 2: Đọc Controller để lấy HTTP contract

Từ `ProductController.create()` ta biết:

```java
@PreAuthorize("hasAuthority('PRODUCT_WRITE')")
@PostMapping
public ResponseEntity<ApiResponse<ProductResponse>> create(
        @Valid @RequestBody ProductRequest request
) {
    // gọi productService.create(request)
    // trả HTTP 201 Created
}
```

Các test bắt nguồn từ Controller:

- Request đúng và đủ quyền → HTTP 201.
- Không có JWT → HTTP 401.
- Có JWT nhưng thiếu `PRODUCT_WRITE` → HTTP 403.
- Body không phải JSON hợp lệ → HTTP 400, code `SYS_4001` theo handler hiện tại.
- Body vi phạm `@Valid` → HTTP 400.

Contract hiện tại đã phân biệt rõ: sai email/mật khẩu tại endpoint login trả HTTP 401, code `AUTH_1010`; còn API protected thiếu hoặc có access token không hợp lệ trả HTTP 401, code `AUTH_1008`. Tài khoản bị khóa trả HTTP 403, code `AUTH_1011`. Khi làm dự án khác vẫn phải đối chiếu API specification hoặc hỏi team; không tự sửa Expected Result chỉ để khớp implementation.

### Bước 3: Đọc Request DTO để lấy validation cases

`ProductRequest` quy định:

| Field | Điều kiện |
|---|---|
| `name` | Không null, không rỗng, không chỉ có khoảng trắng, tối đa 200 ký tự |
| `description` | Có thể null, tối đa 1000 ký tự |
| `price` | Không null, không âm; tối đa 13 chữ số nguyên và 2 chữ số thập phân; giá 0 hợp lệ |
| `stockQuantity` | Không null, không âm; số lượng 0 hợp lệ |
| `categoryId` | Không null và phải lớn hơn 0 |

Mỗi validation rule phải có ít nhất một test case đại diện. Với boundary quan trọng, kiểm tra cả hai phía:

```text
name dài 200 ký tự → hợp lệ
name dài 201 ký tự → không hợp lệ
price = 0          → hợp lệ
price = -0.01      → không hợp lệ
price = 0.001      → không hợp lệ (quá 2 chữ số thập phân)
price = 10000000000000 → không hợp lệ (quá 13 chữ số nguyên)
stockQuantity = 0  → hợp lệ
stockQuantity = -1 → không hợp lệ
```

Không tự kỳ vọng `price = 0` bị từ chối vì code hiện dùng `@DecimalMin(... inclusive = true)`.

### Bước 4: Đọc Service để lấy business cases

`ProductService.create()` có các nhánh chính:

```text
Tìm category theo categoryId
    ├─ không tồn tại → CATEGORY_NOT_FOUND
    ├─ inactive      → CATEGORY_INACTIVE
    └─ active
         ↓
       map request thành entity
         ↓
       gắn category
         ↓
       save product
         ↓
       map entity thành response
```

Các test bắt nguồn từ Service:

- Category tồn tại và active → tạo thành công.
- Ở Service unit test: category không tồn tại → `CATEGORY_NOT_FOUND`; category inactive → `CATEGORY_INACTIVE`.
- Khi chạy qua API: hai lỗi trên lần lượt thành HTTP 404/code `CAT_2001` và HTTP 409/code `CAT_2003`.
- Product được lưu với đúng category.
- Response chứa dữ liệu của product đã lưu.

### Bước 5: Đọc exception handler

`GlobalExceptionHandler` quyết định lỗi Java được đổi thành HTTP response. Vì vậy Expected Result không chỉ ghi “hiển thị lỗi”. Hãy ghi cụ thể:

```json
{
  "status": 404,
  "code": "CAT_2001",
  "message": "Không tìm thấy danh mục",
  "path": "/api/v1/products"
}
```

Nếu contract có nhiều field, chỉ kiểm tra các field có ý nghĩa ổn định. Không ép test phụ thuộc timestamp hoặc request ID nếu task không yêu cầu.

### Bước 6: Nhóm thành Scenario

Không tạo một scenario cho từng giá trị nhỏ. Nhóm theo mục đích:

| Scenario ID | Description | Priority | Số TC |
|---|---|---:|---:|
| `TS_PRODUCT_CREATE_01` | Tạo sản phẩm với dữ liệu hợp lệ | P1 | 3 |
| `TS_PRODUCT_CREATE_02` | Kiểm tra validation của request | P1 | 14 |
| `TS_PRODUCT_CREATE_03` | Kiểm tra trạng thái category | P1 | 2 |
| `TS_PRODUCT_CREATE_04` | Kiểm tra authentication và permission | P1 | 2 |
| `TS_PRODUCT_CREATE_05` | Kiểm tra dữ liệu được lưu và response | P2 | 2 |

### Bước 7: Viết Test Case chi tiết

Mỗi test case chỉ nên có một lý do chính để Fail.

---

## 5. Bộ ví dụ hoàn chỉnh cho hai file Excel

### 5.1 Nội dung Test Scenarios.xlsx

| Scenario ID | Requirement/Source | Description | Priority | Number of Test Cases |
|---|---|---|---|---:|
| `TS_PRODUCT_CREATE_01` | `ProductController#create`, `ProductService#create` | Tạo sản phẩm bằng dữ liệu hợp lệ | P1 | 3 |
| `TS_PRODUCT_CREATE_02` | `ProductRequest` | Từ chối dữ liệu vi phạm validation | P1 | 14 |
| `TS_PRODUCT_CREATE_03` | `ProductService#create` | Xử lý category không tồn tại hoặc inactive | P1 | 2 |
| `TS_PRODUCT_CREATE_04` | `ProductController#create` | Chặn request chưa đăng nhập hoặc thiếu permission | P1 | 2 |
| `TS_PRODUCT_CREATE_05` | `ProductService#create` | Lưu đúng quan hệ Product–Category và trả đúng response | P2 | 2 |

### 5.2 Bộ 23 test case khởi đầu

Đây là danh sách đủ để điền vào cột ID, Scenario, Title và Expected Result chính. Các cột Preconditions, Steps, Test Data, Actual Result, Evidence và Defect ID được viết chi tiết cho các case đại diện ở mục 5.3.

| Test Case ID | Scenario ID | Nội dung kiểm tra | Expected Result chính |
|---|---|---|---|
| `TC_PRODUCT_CREATE_001` | `TS_PRODUCT_CREATE_01` | Tạo product với dữ liệu phổ biến hợp lệ | HTTP 201; lưu product đúng |
| `TC_PRODUCT_CREATE_002` | `TS_PRODUCT_CREATE_01` | Tạo product khi không truyền description | HTTP 201; description có thể null |
| `TC_PRODUCT_CREATE_003` | `TS_PRODUCT_CREATE_01` | Dùng các boundary hợp lệ: name 200, description 1000, price 0, stock 0 | HTTP 201 |
| `TC_PRODUCT_CREATE_004` | `TS_PRODUCT_CREATE_02` | Name là null | HTTP 400; `fieldErrors.name` tồn tại |
| `TC_PRODUCT_CREATE_005` | `TS_PRODUCT_CREATE_02` | Name là chuỗi rỗng | HTTP 400; `fieldErrors.name` tồn tại |
| `TC_PRODUCT_CREATE_006` | `TS_PRODUCT_CREATE_02` | Name chỉ chứa khoảng trắng | HTTP 400; `fieldErrors.name` tồn tại |
| `TC_PRODUCT_CREATE_007` | `TS_PRODUCT_CREATE_02` | Name dài 201 ký tự | HTTP 400; `fieldErrors.name` tồn tại |
| `TC_PRODUCT_CREATE_008` | `TS_PRODUCT_CREATE_02` | Description dài 1001 ký tự | HTTP 400; `fieldErrors.description` tồn tại |
| `TC_PRODUCT_CREATE_009` | `TS_PRODUCT_CREATE_02` | Price là null | HTTP 400; `fieldErrors.price` tồn tại |
| `TC_PRODUCT_CREATE_010` | `TS_PRODUCT_CREATE_02` | Price âm | HTTP 400; `fieldErrors.price` tồn tại |
| `TC_PRODUCT_CREATE_011` | `TS_PRODUCT_CREATE_02` | Stock quantity là null | HTTP 400; `fieldErrors.stockQuantity` tồn tại |
| `TC_PRODUCT_CREATE_012` | `TS_PRODUCT_CREATE_02` | Stock quantity âm | HTTP 400; `fieldErrors.stockQuantity` tồn tại |
| `TC_PRODUCT_CREATE_013` | `TS_PRODUCT_CREATE_02` | Category ID là null | HTTP 400; `fieldErrors.categoryId` tồn tại |
| `TC_PRODUCT_CREATE_014` | `TS_PRODUCT_CREATE_02` | Category ID bằng 0 | HTTP 400; `fieldErrors.categoryId` tồn tại |
| `TC_PRODUCT_CREATE_015` | `TS_PRODUCT_CREATE_02` | Category ID âm | HTTP 400; `fieldErrors.categoryId` tồn tại |
| `TC_PRODUCT_CREATE_016` | `TS_PRODUCT_CREATE_03` | Category không tồn tại | HTTP 404; code `CAT_2001`; không lưu product |
| `TC_PRODUCT_CREATE_017` | `TS_PRODUCT_CREATE_03` | Category inactive | HTTP 409; code `CAT_2003`; không lưu product |
| `TC_PRODUCT_CREATE_018` | `TS_PRODUCT_CREATE_04` | Không gửi JWT | HTTP 401; code `AUTH_1008`; không lưu product |
| `TC_PRODUCT_CREATE_019` | `TS_PRODUCT_CREATE_04` | Có JWT nhưng thiếu `PRODUCT_WRITE` | HTTP 403; code `AUTH_1009`; không lưu product |
| `TC_PRODUCT_CREATE_020` | `TS_PRODUCT_CREATE_05` | Kiểm tra quan hệ Product–Category sau khi lưu | `products.category_id` đúng category gửi lên |
| `TC_PRODUCT_CREATE_021` | `TS_PRODUCT_CREATE_05` | Kiểm tra response được map từ entity đã lưu | Response chứa ID và dữ liệu product đã lưu |
| `TC_PRODUCT_CREATE_022` | `TS_PRODUCT_CREATE_02` | Price bằng 0.001 | HTTP 400; `fieldErrors.price` tồn tại; không lưu product |
| `TC_PRODUCT_CREATE_023` | `TS_PRODUCT_CREATE_02` | Price bằng 10000000000000 | HTTP 400; `fieldErrors.price` tồn tại; không lưu product |

Đây là bộ khởi đầu theo phạm vi bài học, không phải bằng chứng đã bao phủ mọi input. Khi nhận task thật, bổ sung trường hợp JSON sai kiểu, boundary giá tối đa `9999999999999.99`, tài khoản bị khóa hoặc điều kiện khác từ acceptance criteria của team.

`TC_PRODUCT_CREATE_003` gom nhiều boundary hợp lệ để giữ bộ manual test gọn. Khi một boundary có rủi ro cao hoặc case này Fail, tách nó thành test case riêng để xác định chính xác nguyên nhân.

### 5.3 Các test case viết chi tiết

#### Test case thành công

| Field | Nội dung |
|---|---|
| Test Case ID | `TC_PRODUCT_CREATE_001` |
| Scenario ID | `TS_PRODUCT_CREATE_01` |
| Title | Tạo sản phẩm với toàn bộ dữ liệu hợp lệ |
| Preconditions | Category ID 1 tồn tại và active; tài khoản có `PRODUCT_WRITE` |
| Steps | 1. Đăng nhập. 2. Gửi POST `/api/v1/products`. 3. Kiểm tra response. 4. Kiểm tra database. |
| Test Data | `name=TEST_TC_PRODUCT_CREATE_001`, `price=15000000`, `stockQuantity=10`, `categoryId=1` |
| Expected Result | HTTP 201; `status=201`; message tạo thành công; response có tên và giá đúng; database có product gắn category 1 |
| Actual Result | Chỉ điền sau khi chạy |
| Result | `Not Executed` trước khi chạy |
| Priority | P1 |
| Evidence | Sau khi chạy, đính kèm response và kết quả truy vấn theo tên test duy nhất |
| Note/Defect ID | Để trống khi chưa có lỗi |

#### Test case validation

| Field | Nội dung |
|---|---|
| Test Case ID | `TC_PRODUCT_CREATE_004` |
| Scenario ID | `TS_PRODUCT_CREATE_02` |
| Title | Từ chối tên sản phẩm chỉ chứa khoảng trắng |
| Preconditions | Tài khoản có `PRODUCT_WRITE` |
| Steps | Gửi POST `/api/v1/products` với `name="   "` |
| Test Data | Body hợp lệ ngoại trừ `name` |
| Expected Result | HTTP 400; `code=SYS_4000`; `fieldErrors` chứa field `name`; database không tạo product mới |
| Actual Result | Chỉ điền sau khi chạy |
| Result | `Not Executed` trước khi chạy |
| Priority | P1 |
| Evidence | Sau khi chạy, lưu response 400 và kết quả truy vấn chứng minh không có product mới |
| Note/Defect ID | Để trống khi chưa có lỗi |

#### Test case lỗi nghiệp vụ

| Field | Nội dung |
|---|---|
| Test Case ID | `TC_PRODUCT_CREATE_016` |
| Scenario ID | `TS_PRODUCT_CREATE_03` |
| Title | Từ chối tạo sản phẩm khi category không tồn tại |
| Preconditions | Category ID 999 không tồn tại; tài khoản có `PRODUCT_WRITE` |
| Steps | Gửi request hợp lệ với `categoryId=999` |
| Expected Result | HTTP 404; `code=CAT_2001`; không có product mới trong database |
| Actual Result | Chỉ điền sau khi chạy |
| Result | `Not Executed` trước khi chạy |
| Priority | P1 |
| Evidence | Sau khi chạy, lưu response 404 và kết quả truy vấn database |
| Note/Defect ID | Để trống khi chưa có lỗi |

#### Test case Security

| Field | Nội dung |
|---|---|
| Test Case ID | `TC_PRODUCT_CREATE_019` |
| Scenario ID | `TS_PRODUCT_CREATE_04` |
| Title | Chặn người dùng không có PRODUCT_WRITE |
| Preconditions | Đăng nhập bằng tài khoản chỉ có quyền đọc sản phẩm |
| Steps | Gửi POST `/api/v1/products` với body hợp lệ |
| Expected Result | HTTP 403; `code=AUTH_1009`; database không có product mới |
| Actual Result | Chỉ điền sau khi chạy |
| Result | `Not Executed` trước khi chạy |
| Priority | P1 |
| Evidence | Sau khi chạy, lưu response 403 và kết quả truy vấn database |
| Note/Defect ID | Để trống khi chưa có lỗi |

---

## 6. Cách viết Expected Result có thể kiểm chứng

Expected Result yếu:

```text
Tạo thành công.
Hiển thị lỗi.
Dữ liệu đúng.
```

Expected Result tốt:

```text
- HTTP status là 201.
- Response status là 201.
- Response data.name bằng "Laptop A".
- Product mới tồn tại trong bảng products.
- Product.category_id bằng 1.
```

Một Expected Result tốt trả lời được:

- Kiểm tra ở đâu: response, database, log hay state?
- Giá trị chính xác là gì?
- Điều gì không được xảy ra?

### Kiểm tra cả “không xảy ra”

Khi request sai, đừng chỉ kiểm tra HTTP 400. Cần kiểm tra database không bị thay đổi. Trên môi trường dùng chung, không nên chỉ so tổng số record vì request của người khác có thể chạy cùng lúc. Hãy dùng dữ liệu test duy nhất rồi truy vấn đúng dữ liệu đó.

```text
Test data: name = TEST_TC_PRODUCT_CREATE_006
Sau request lỗi, truy vấn theo đúng name này trả về 0 record.
```

Đây là tư duy Backend Developer: lỗi đầu vào không được tạo dữ liệu rác hoặc tạo trạng thái dở dang.

---

## 7. Kỹ thuật tìm test case không cần học thuộc hàng trăm mẫu

### 7.1 Happy path

Chức năng thực hiện thành công với dữ liệu phổ biến.

### 7.2 Negative path

- Dữ liệu thiếu.
- Dữ liệu sai kiểu.
- Quan hệ không tồn tại.
- Trạng thái không cho phép thao tác.
- Không đăng nhập hoặc không đủ quyền.

### 7.3 Boundary value

Nếu giới hạn là 200 ký tự, kiểm tra 199, 200 và 201 khi rủi ro cao. Ít nhất phải có 200 và 201.

Nếu giá trị tối thiểu là 0, kiểm tra:

```text
-1   → không hợp lệ
 0   → hợp lệ
 1   → hợp lệ
```

### 7.4 Decision table

Ví dụ authentication và permission:

| Có JWT | Có PRODUCT_WRITE | Kết quả |
|---|---|---|
| Không | Không xét | 401 |
| Có | Không | 403 |
| Có | Có | Đi tiếp vào nghiệp vụ |

### 7.5 State transition

Hữu ích cho `OrderService.updateStatus()`:

| Trạng thái hiện tại | Trạng thái mới | Hợp lệ? |
|---|---|---|
| PENDING | PROCESSING | Có |
| PENDING | CANCELLED | Có |
| PENDING | DELIVERED | Không |
| DELIVERED | CANCELLED | Không |
| CANCELLED | PENDING | Có theo rule hiện tại của project |
| Một trạng thái | Chính trạng thái đó | Có; được xem là idempotent |

Bảng trên bám `OrderStatus.canTransitionTo()` hiện tại. Khi làm project khác, phải đọc source hoặc acceptance criteria; không tự suy luận theo tên trạng thái.

### 7.6 Side effect

Kiểm tra những thay đổi ngoài giá trị return:

- Product đã được save chưa?
- Stock đã bị trừ chưa?
- Refresh token cũ đã bị revoke chưa?
- Soft delete đã đặt `active=false` chưa?
- Khi lỗi xảy ra, các thay đổi có rollback không?

---

## 8. Chạy test thủ công như một Backend Developer

### 8.1 Chuẩn bị môi trường

Mở Docker Desktop và chờ Docker Engine ở trạng thái running. Chỉ mở cửa sổ Docker Desktop chưa đủ nếu engine vẫn đang khởi động hoặc lỗi. Sau đó, từ thư mục `backend/`:

```powershell
docker compose up -d postgres
.\mvnw.cmd spring-boot:run
```

Hoặc chạy cả app bằng Docker:

```powershell
docker compose --profile full up -d --build
```

Kiểm tra health:

```text
GET http://localhost:8080/actuator/health
```

### 8.2 Chuẩn bị dữ liệu

Mỗi test case phải nói rõ dữ liệu tồn tại trước khi chạy:

- Tài khoản nào được dùng.
- Permission nào cần có.
- Category nào active hoặc inactive.
- ID nào chắc chắn không tồn tại.
- Số bản ghi trước khi gửi request.

Không dùng dữ liệu mà người chạy phải tự đoán.

### 8.3 Thực thi từng bước

Có thể dùng Swagger hoặc Postman. Ví dụ với Postman:

1. Gửi `POST http://localhost:8080/api/v1/auth/login`.
2. Body JSON:

```json
{
  "email": "staff@example.com",
  "password": "Staff@123"
}
```

3. Copy `data.accessToken` từ response.
4. Tạo request `POST http://localhost:8080/api/v1/products`.
5. Chọn Authorization → Bearer Token và dán access token.
6. Gửi body có dữ liệu riêng cho test case:

```json
{
  "name": "TEST_TC_PRODUCT_CREATE_001",
  "description": "Created by manual test TC_PRODUCT_CREATE_001",
  "price": 15000000,
  "stockQuantity": 10,
  "categoryId": 1
}
```

7. Ghi lại:

- Method và URL.
- Header `Authorization`.
- Request body.
- Response status và body.
- Dữ liệu database sau request.

Mở PostgreSQL trong container:

```powershell
docker compose exec postgres psql -U admin -d mini_order_db
```

Sau đó kiểm tra đúng record của test:

```sql
SELECT id, name, price, stock_quantity, category_id, active
FROM products
WHERE name = 'TEST_TC_PRODUCT_CREATE_001';
```

Không đưa access token, password hoặc secret vào ảnh/evidence được chia sẻ ngoài team.

### 8.4 Điền Actual Result

Không viết `Same as expected` khi test Fail. Ghi sự thật quan sát được:

```text
HTTP 201. Product ID 25 được tạo dù name chỉ chứa khoảng trắng.
```

Sau đó:

```text
Result: Fail
Defect ID: BUG-123
```

### 8.5 Dọn dữ liệu test

- Dùng dữ liệu riêng cho từng test.
- Không xóa nhầm dữ liệu của người khác.
- Không để test sau phụ thuộc test trước.
- Nếu phải dùng chung môi trường, thêm tiền tố hoặc timestamp vào dữ liệu test.

---

## 9. Chuyển test case Excel thành automated test

Backend Developer nên hiểu bước này dù task đầu tiên chỉ yêu cầu Excel.

### 9.1 Khi nào dùng Mockito Service test

Dùng khi cần kiểm tra logic của Service mà không kết nối database thật.

Ánh xạ từ Excel sang code:

| Excel | JUnit/Mockito |
|---|---|
| Preconditions và Test Data | Arrange |
| Steps/Actions | Act |
| Expected Result | Assert và Verify |

Ví dụ category không tồn tại:

```java
@Test
void create_ShouldThrowCategoryNotFound_WhenCategoryDoesNotExist() {
    ProductRequest request = validProductRequest();
    request.setCategoryId(999L);
    when(categoryRepository.findById(999L)).thenReturn(Optional.empty());

    AppException exception = assertThrows(
            AppException.class,
            () -> productService.create(request)
    );

    assertEquals(ErrorCode.CATEGORY_NOT_FOUND, exception.getErrorCode());
    verify(productRepository, never()).save(any(Product.class));
}
```

Điểm quan trọng không chỉ là bắt đúng exception. `verify(..., never())` chứng minh dữ liệu không được lưu khi category không tồn tại.

### 9.2 Khi nào dùng MockMvc Controller test

Dùng khi cần kiểm tra:

- URL và HTTP method.
- JSON request/response.
- `@Valid`.
- HTTP status.
- Authentication và permission.
- Mapping exception thành error contract.

Khi test Controller độc lập, mock `ProductService`; không mock `ProductRepository` vì Controller không gọi Repository trực tiếp.

Ví dụ validation dưới đây là fragment đặt bên trong class `@WebMvcTest` đã cấu hình `MockMvc` và mock `ProductService` như hướng dẫn trong `08_TESTING_GUIDE.md`:

Source chạy được nằm ở [ProductControllerTest.java](../backend/src/test/java/com/learning/product/ProductControllerTest.java). Phải import SecurityConfig/JWT filter/entry point và mock các dependency được chỉ rõ trong sách `08`; nếu dùng security mặc định của MVC slice, POST có thể bị CSRF trả 403 trước khi tới validation.

```java
mockMvc.perform(post("/api/v1/products")
        .with(user("staff").authorities(
                new SimpleGrantedAuthority("PRODUCT_WRITE")))
        .contentType(MediaType.APPLICATION_JSON)
        .content("""
            {
              "name": " ",
              "price": 100,
              "stockQuantity": 1,
              "categoryId": 1
            }
            """))
    .andExpect(status().isBadRequest())
    .andExpect(jsonPath("$.code").value("SYS_4000"))
    .andExpect(jsonPath("$.fieldErrors.name").exists());

verifyNoInteractions(productService);
```

### 9.3 Khi nào dùng integration test

Dùng cho luồng cần chứng minh các tầng hoạt động cùng nhau:

```text
HTTP → Security → Controller → Service → JPA → Database → Response
```

Không cần biến mọi test case Excel thành integration test. Chỉ tự động hóa các luồng quan trọng và các lỗi dễ tái diễn.

---

## 10. Quy trình hoàn thành task trong team

### Trước khi viết

- Đọc ticket và acceptance criteria.
- Xác nhận đúng function và phạm vi.
- Đọc Controller, DTO, Service, Exception và Repository liên quan.
- Hỏi lại nếu yêu cầu mâu thuẫn; không tự phát minh Expected Result.

### Khi thiết kế

- Tạo scenario trước, test case sau.
- Mỗi test case truy vết được về scenario.
- Expected Result cụ thể và đo được.
- Có happy, negative, boundary, permission và side effect phù hợp.
- Không tạo hàng chục test chỉ để tăng số lượng.

### Khi thực thi

- Ghi đúng môi trường/build.
- Không sửa Expected Result sau khi thấy Actual Result chỉ để test thành Pass.
- Fail phải có mô tả tái hiện được.
- Chụp evidence hoặc lưu response khi quy trình team yêu cầu.

### Nếu có automated test

Chạy test class đang làm:

```powershell
.\mvnw.cmd -Dtest=ProductServiceTest test
```

Sau đó chạy toàn bộ regression:

```powershell
.\mvnw.cmd clean test
```

Trước khi tạo PR:

- Test mới phải Fail nếu cố ý làm sai logic cần bảo vệ.
- Test không phụ thuộc thứ tự chạy.
- Test không dùng thời gian hoặc dữ liệu ngẫu nhiên thiếu kiểm soát.
- Tên test nói rõ hành vi và điều kiện.
- Không mock chính class đang được test.

---

## 11. Mẫu báo lỗi ngắn gọn khi test Fail

```text
Title: POST /api/v1/products accepts a blank product name

Environment:
- Build/commit: <SHA hoặc version>
- API: POST /api/v1/products
- Database: PostgreSQL test

Preconditions:
- User has PRODUCT_WRITE
- Category 1 is active

Steps:
1. Send a valid request but set name to three spaces.
2. Check the response and products table.

Expected:
- HTTP 400, code SYS_4000.
- No product is created.

Actual:
- HTTP 201.
- A product with a blank name is created.

Evidence:
- Response body: ...
- Created product ID: ...
```

Không ghi “API bị lỗi” vì người sửa không biết cách tái hiện.

---

## 12. Bài thực hành giống task thực tập

### Bài 1: ProductService.create

Đầu ra:

- 5 scenario.
- Khoảng 18–22 test case, không cần ép đúng một con số.
- Ít nhất một test case về boundary.
- Ít nhất một test case kiểm tra database không thay đổi khi lỗi.

### Bài 2: ProductService.update

Tìm test cho hai nhánh:

- Giữ nguyên category.
- Đổi sang category khác.

Chú ý kiểm tra category mới không tồn tại hoặc inactive.

### Bài 3: ProductService.delete

Đây là soft delete. Expected Result đúng là:

```text
Product vẫn tồn tại trong database nhưng active=false.
```

Không ghi “record đã bị xóa khỏi database”.

### Bài 4: OrderService.updateStatus

Thêm hai nhóm boundary: hoàn kho đến đúng `Integer.MAX_VALUE` vẫn thành công; vượt mức đó trả `409/ORD_5007` và giữ nguyên trạng thái/kho. Khi tạo đơn, tổng đúng `9999999999999.99` hợp lệ; tổng lớn hơn trả `409/ORD_5006`. Kiểm tra cả tổng nhiều dòng vì giá từng sản phẩm hợp lệ chưa bảo đảm tổng đơn hợp lệ.

Tạo decision table cho mọi transition hợp lệ và không hợp lệ. Sau đó chọn các case quan trọng để chuyển thành JUnit.

### Bài 5: AuthController.login

Bao phủ:

- Đúng email/password.
- Sai email.
- Sai password.
- Body thiếu field.
- Tài khoản bị khóa.
- Response thành công có access token và refresh token.
- Response lỗi không làm lộ password hoặc thông tin nhạy cảm.

---

## 13. Checklist tự đánh giá

Bạn sẵn sàng nhận task test function khi có thể trả lời “Có” cho các câu sau:

- [ ] Tôi phân biệt được Scenario và Test Case.
- [ ] Tôi biết đọc validation từ Request DTO.
- [ ] Tôi tìm được các nhánh nghiệp vụ trong Service.
- [ ] Tôi biết lấy HTTP method, status và permission từ Controller.
- [ ] Tôi biết lấy error code từ `ErrorCode` và `GlobalExceptionHandler`.
- [ ] Tôi viết Expected Result cụ thể, đo được.
- [ ] Tôi không đánh Pass khi Actual khác Expected.
- [ ] Tôi kiểm tra cả response và thay đổi database khi cần.
- [ ] Test case của tôi không phụ thuộc thứ tự chạy.
- [ ] Tôi biết khi nào chỉ cần Excel và khi nào cần JUnit/Mockito/MockMvc.
- [ ] Tôi chạy được test class riêng và toàn bộ test suite.
- [ ] Tôi mô tả được bug để developer khác tái hiện.

### Câu chốt

Backend Developer biết kiểm thử không cần làm toàn bộ công việc của Tester. Bạn cần hiểu phần code mình chịu trách nhiệm, chứng minh các nhánh quan trọng hoạt động đúng và để lại test case đủ rõ cho người khác chạy lại.
