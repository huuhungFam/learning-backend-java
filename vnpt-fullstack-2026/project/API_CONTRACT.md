# Hợp đồng API theo mốc

Version `support-desk-api-1` · Diễn giải bổ sung 1.1, trước khi có bài nộp · Đặc tả cho bài thực hành, chưa phải server có sẵn. Dùng cùng [SPEC](SPEC.md); khác biệt người học đã thống nhất phải được ghi trước khi chấm bài nối tiếp.

## Mốc C/D: HTTP và dữ liệu

Prefix `/api`. JSON UTF-8. Response DTO không chứa password/hash/field persistence nội bộ. Không trả trực tiếp entity JPA. Ví dụ ID ở dạng số nguyên nhỏ trong phạm vi an toàn của JavaScript; không bắt client dùng ID làm thông tin quyền.

| Endpoint | Input chính | Thành công | Điều kiện |
| --- | --- | --- | --- |
| POST `/api/tickets` | title, description | 201 + Location và Ticket DTO | Owner server xác định; OPEN; tạo history cùng transaction. |
| GET `/api/tickets` | page, size, status, query, sort | 200 Page DTO | Server giới hạn phạm vi đọc. |
| GET `/api/tickets/{id}` | ID path | 200 Ticket DTO | Có trong phạm vi đọc. |
| PATCH `/api/tickets/{id}` | title/description thay đổi; expectedVersion từ F | 200 Ticket DTO | USER sở hữu, còn OPEN; chỉ field được phép. |
| POST `/api/tickets/{id}/claim` | expectedVersion từ F | 200 Ticket DTO | AGENT, OPEN, chưa có assignee. |
| POST `/api/tickets/{id}/resolve` | expectedVersion từ F | 200 Ticket DTO | AGENT đang được giao, IN_PROGRESS. |
| GET `/api/tickets/{id}/history` | ID path | 200 danh sách history theo time/ID | Cùng phạm vi đọc phiếu, không có API sửa history. |

Body JSON của POST claim/resolve trước F là object rỗng. Từ F, expectedVersion bắt buộc là số nguyên không âm. PATCH chỉ chấp nhận field nằm trong hợp đồng; field immutable/role/owner do client gán bị từ chối 400, không gán theo reflection một cách tùy ý.

Title bắt buộc là string, chuẩn hóa rồi kiểm không rỗng/tối đa 120 UTF-16 code unit; description cũng đo theo UTF-16 code unit, tối đa 2.000. Trong bản này chuẩn hóa title theo Java `String.trim()` (bỏ ký tự U+0000..U+0020 ở hai đầu). Ví dụ đầu chỉ dùng chữ/space ASCII cho dễ quan sát. JavaScript `.trim()` dùng tập ký tự khác nên frontend phải dùng helper tương đương khi kiểm contract đầy đủ: `raw.replace(/^[\u0000-\u0020]+|[\u0000-\u0020]+$/g, '')`. Backend vẫn là nơi quyết định giá trị chuẩn. Không âm thầm đổi quy tắc Unicode hoặc đơn vị đo giữa hai phía.

### Field thiếu, null và cập nhật một phần

| Input | POST tạo | PATCH sửa |
| --- | --- | --- |
| Không có title | 400 | Giữ title cũ |
| title null/sai kiểu/rỗng sau chuẩn hóa | 400 | 400, không đổi dữ liệu |
| Không có description | Lưu chuỗi rỗng `""` | Giữ description cũ |
| description null/sai kiểu | 400 | 400 |
| description `""` | Hợp lệ | Xóa nội dung mô tả, lưu `""` |
| description có khoảng trắng/newline | Giữ nguyên, không trim | Giữ nguyên, không trim |
| Field ngoài allowlist | 400 | 400 |

POST chỉ cho title/description. PATCH chỉ cho title/description, thêm expectedVersion từ F. PATCH phải gửi ít nhất một field nội dung; `{}` hoặc chỉ expectedVersion trả 400. Nếu giá trị sau chuẩn hóa bằng dữ liệu cũ, trả 200 DTO hiện tại, không tạo UPDATED history và không tăng version. No-op vẫn phải qua kiểm quyền, version, state và validation như request khác; version cũ không được miễn 409 chỉ vì nội dung trùng. Các field có mặt phải hợp lệ trước khi ghi; một field lỗi làm toàn bộ request thất bại, không cập nhật phần còn lại. Claim/resolve chỉ chấp nhận `{}` trước F hoặc `{"expectedVersion":3}` (ví dụ đang ở phiên bản 3) từ F; không nhận assignee/actor do client gán.

Ví dụ tạo, không phải một đáp án source:

```json
{"title":"Printer does not start","description":"The power light is off."}
```

Ticket DTO có id/code/title/description/status/createdById/assigneeId/createdAt/updatedAt, thêm version từ F. Các giá trị thời điểm trao đổi ISO 8601 UTC có `Z`; frontend chỉ format khi hiển thị. Mô hình date-only dùng riêng khi nghiệp vụ cần, không ép thành thời điểm.

Ví dụ response tạo ở F (code do server cấp, giá trị chỉ minh họa, client không dự đoán code từ id):

```json
{"id":7,"code":"TKT-DEMO-7","title":"Printer does not start","description":"The power light is off.","status":"OPEN","createdById":1,"assigneeId":null,"createdAt":"2026-12-17T01:00:00Z","updatedAt":"2026-12-17T01:00:00Z","version":0}
```

Ở C/D/E bỏ field version. Từ F, version là số nguyên không âm, khởi tạo 0, tăng đúng 1 cho mỗi mutation thực sự thành công (PATCH đổi nội dung, claim, resolve). No-op không tăng; request lỗi không tăng/không history. Mốc C/D dùng actor USER1 cố định phía server cho create/edit; claim/resolve chỉ ở lab actor AGENT đã công bố, chưa có auth thật. Không mở query/header tùy ý để client giả actor; mốc E thay bằng danh tính xác thực.

PATCH ví dụ `{"description":""}` giữ title, xóa description; từ F thêm expectedVersion đang đọc. Với các điều kiện khác hợp lệ, `{"title":null}` bị từ chối với 400. Response thành công trả DTO toàn bộ để frontend thay state bằng dữ liệu server chuẩn, không chỉ ghép input chưa normalize.

## Danh sách ổn định

page từ 0, size mặc định 20, cho phép 1–100. query trim, giới hạn 120 ký tự, tìm substring title không phân biệt hoa/thường trong phạm vi của lab; ký tự wildcard SQL `%`/`_` phải được hiểu như dữ liệu tìm kiếm nếu người dùng nhập literal theo quy ước này. status là enum đã công bố.

Sort mặc định `createdAt,desc`, khóa phụ ID cùng chiều; allowlist `createdAt`/`title` và direction asc/desc. Contract không mở tên cột SQL tùy ý. Ở dữ liệu tiếng Việt/collation khác nhau, ghi khác biệt DBMS thay vì hứa thứ tự Unicode tương đương mọi nơi.

Page DTO: `items`, `page`, `size`, `totalElements`, `totalPages`. Trang vượt số trang trả 200 với items rỗng và metadata đúng, không coi là ticket không tồn tại. Không khóa client vào JSON Page nội bộ của thư viện.

page mặc định 0; query thiếu/rỗng sau chuẩn hóa không lọc title; status thiếu là mọi status trong scope, status rỗng/lạ 400. sort nhận một cặp `field,direction` theo allowlist, tham số sai/âm/không parse được 400. totalElements là tổng **sau filter và scope**, totalPages là ceil(totalElements/size), bằng 0 khi không row. Ví dụ không row: `{"items":[],"page":0,"size":20,"totalElements":0,"totalPages":0}`. Trang vượt cuối giữ totalElements/totalPages của query, không đổi về 0. Giới hạn query 120 dùng cùng đơn vị UTF-16; normalize whitespace như title, literal `%`/`_` được escape khi xây LIKE.

History DTO: `id,ticketId,actorId,event,occurredAt,fromStatus,toStatus`; event CREATED/UPDATED/CLAIMED/RESOLVED. CREATED có fromStatus null, toStatus OPEN; UPDATED giữ OPEN→OPEN; CLAIMED OPEN→IN_PROGRESS; RESOLVED IN_PROGRESS→RESOLVED. Sắp occurredAt asc, id asc. Ví dụ: `{"id":11,"ticketId":7,"actorId":1,"event":"CREATED","occurredAt":"2026-12-17T01:00:00Z","fromStatus":null,"toStatus":"OPEN"}`. updatedAt đổi khi mutation thực, GET/no-op không đổi.

## Lỗi nhất quán

| HTTP | code mẫu | Tình huống |
| --- | --- | --- |
| 400 | INVALID_INPUT | JSON/query/field sai hoặc field cập nhật ngoài hợp đồng. |
| 401 | UNAUTHENTICATED | GET nghiệp vụ chưa có phiên; mutation có CSRF hợp lệ nhưng chưa xác thực. |
| 403 | FORBIDDEN / CSRF_INVALID | Đã xác thực nhưng thiếu quyền thao tác; hoặc CSRF bị chặn trước bước AuthN. |
| 404 | NOT_FOUND | Không có hoặc ngoài phạm vi đọc của người gọi. |
| 409 | STALE_VERSION / INVALID_STATE | Version cũ hoặc trạng thái không cho phép hành động, nếu người gọi có quyền nhận thông tin đó. |

Lỗi dùng `application/problem+json` với type/title/status/detail và phần mở rộng code; fieldErrors khi validation field. instance nếu có phải được định nghĩa theo phiên bản và chính sách định danh lỗi, không phụ thuộc đường dẫn mặc định thư viện. traceId chỉ thêm khi đã có cơ chế tương ứng. Không trả stack trace/secret. Frontend dùng code, không phân tích câu thông báo để quyết định logic.

```json
{"type":"about:blank","title":"Invalid input","status":400,"detail":"Check the highlighted fields.","code":"INVALID_INPUT","fieldErrors":{"title":"must not be blank"}}
```

Giữ status/error của filter bảo mật nhất quán với controller; không để error dispatch làm đổi một lỗi CSRF thành response khó hiểu. Mẫu tác giả đã kiểm status; mẫu đó chưa phải implementation đầy đủ mọi Problem Details của contract này.

<a id="auth"></a>
## Mốc E: session/cookie qua cùng origin

DTO auth của **Tickets** được chốt như sau: GET `/api/auth/me` trả 200 `{"id":1,"displayName":"Learner","role":"USER"}` (giá trị minh họa), không hash/password/email mặc định. Login thành công trả 200 body rỗng; client gọi me để lấy thông tin công khai. GET csrf trả 200 `{"headerName":"X-XSRF-TOKEN"}` và cấp/duy trì cookie CSRF theo cấu hình SPA đã chọn; không trả session id trong JSON. Login thất bại trả 401, không tiết lộ username có tồn tại hay không. Snapshot notes riêng dùng me `{"name":"one"}` để kiểm luồng tối thiểu; frontend Tickets phải dùng DTO Tickets ở đây.

Browser ở Angular dev server, mọi URL API tương đối đi qua proxy `/api`; bản đóng gói dùng Nginx cho cùng origin. Origin là scheme/host/port. Đây là lựa chọn mẫu, không phải mọi ứng dụng buộc dùng cấu trúc này.

| Bước | Request | Kết quả cần kiểm |
| --- | --- | --- |
| Lấy CSRF | GET `/api/auth/csrf` | 200; client có token/header phù hợp; có thể tạo phiên chưa xác thực. |
| Đăng nhập | POST `/api/auth/login`, form URL-encoded với username/password và CSRF header | 200 xác nhận, cookie phiên; sai credential trả 401. Không redirect sang HTML. |
| Làm mới token | GET CSRF sau login | Token dùng cho mutation theo cấu hình hiện hành. |
| Đọc user | GET `/api/auth/me` | 200 user DTO công khai nếu đã AuthN, 401 nếu chưa. |
| Ghi nghiệp vụ | POST/PATCH, JSON + cookie phiên + CSRF header | Status theo endpoint; thiếu/sai token bị từ chối, không tắt CSRF. |
| Logout | POST `/api/auth/logout` có token | 204, vô hiệu phiên và dọn state client. |
| Sau logout | GET `/api/auth/me` hoặc GET nghiệp vụ | 401; lấy token mới theo luồng nếu muốn login lại. |

Cookie phiên HttpOnly; CSRF cookie đọc bằng JS là cookie riêng trong mô hình SPA đã chọn. SameSite/Secure/Path cần được kiểm theo HTTP local/HTTPS, không sao chép config local sang production. Với khác origin, học credentials/CORS/cookie như bài đối chiếu riêng.

<a id="concurrency"></a>
## Mốc F: cập nhật đồng thời

Request sửa/claim/resolve gửi expectedVersion đã đọc. Server kiểm client version rồi dùng transaction/khóa optimistic hoặc update có điều kiện để chặn cạnh tranh DB. Chỉ so version trong Java rồi ghi không bảo vệ được race giữa hai transaction.

Kịch bản hai AGENT đọc cùng phiếu OPEN/version 3: cùng gửi claim. Một người thắng, một người không được ghi history thành công; dữ liệu cuối chỉ có một assignee và version tăng theo quy tắc. Bên thua có thể không còn quyền đọc sau khi người kia nhận; dùng 404 nếu ngoài phạm vi đọc theo SPEC, hoặc 409 nếu vẫn có quyền đọc. Đề lab phải cố định vai trò/phạm vi đọc trước khi kỳ vọng status, không yêu cầu rò dữ liệu chỉ để luôn trả 409.

Thứ tự quyết định ở F: qua filter AuthN/CSRF→xác định row trong scope (ngoài scope 404)→quyền action (thiếu 403)→expectedVersion (cũ 409 STALE_VERSION)→state (sai 409 INVALID_STATE)→mutation atomic/history. JSON/query sai định dạng có thể bị 400 trước service; không dùng request đồng thời nhiều lỗi để kiểm một thứ tự chưa cố định. Nếu race làm DB update 0/optimistic failure, rollback transaction ghi trước, đánh giá lại scope trong lần đọc hiện hành phù hợp rồi mới chọn 404/409; không tiếp tục SQL trên transaction aborted. Test từng lỗi riêng với các điều kiện còn lại hợp lệ.

## Tiến hóa hợp đồng và test

Từ C tới E thêm auth; từ E tới F thêm version. Ghi snapshot và cập nhật client/test có chủ đích. Test cần success/input sai/not-found/quyền/trang rỗng/xung đột ở mốc tương ứng; không đòi mốc C có E/F trước khi học.

Nguồn cơ chế: [Spring Problem Details](https://docs.spring.io/spring-framework/reference/web/webmvc/mvc-ann-rest-exceptions.html), [Spring CSRF SPA](https://docs.spring.io/spring-security/reference/servlet/exploits/csrf.html#csrf-integration-javascript-spa), [Angular security](https://angular.dev/best-practices/security).
