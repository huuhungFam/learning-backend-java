# Hai ranh giới: HTTP và JDBC

Hai phần này được học riêng. HTTP là cách client trao đổi với server; JDBC là cách chương trình Java làm việc với SQL database. Một ứng dụng có thể dùng JDBC mà không có web, hoặc có HTTP mà chưa cần database.

<a id="http"></a>
## Request và response

Request có method, URL, header và có thể có body. Response có status, header và có thể có body. GET đọc tài nguyên, POST thường tạo hoặc thực hiện hành động, PATCH cập nhật một phần. Ý nghĩa idempotent nói về tác dụng dự kiến khi lặp lại, không yêu cầu mọi response giống hệt nhau.

```http
POST /api/reading-items HTTP/1.1
Content-Type: application/json

{"title":"Java notes"}
```

Đây là hình dạng request minh họa, không phải endpoint có sẵn trong repository. JSON là format dữ liệu; Java object phải được chuyển thành JSON và ngược lại. Chuỗi JSON hợp lệ vẫn có thể sai yêu cầu, ví dụ title rỗng.

201 báo đã tạo, 400 báo input không hợp lệ theo hợp đồng, 401 cần xác thực, 403 bị từ chối, 404 không có tài nguyên trong phạm vi công bố, 409 xung đột với trạng thái hiện tại. Chỉ status chưa đủ để kết luận lỗi đến từ lớp nào; xem body/header và log liên quan.

<a id="network"></a>
## Lần theo một địa chỉ

URL gồm scheme, host, port và path. DNS giúp tìm địa chỉ từ tên; TCP cung cấp kết nối truyền byte; TLS bảo vệ kết nối và xác thực server theo chứng thư. HTTP dùng những lớp này để trao đổi. Không cần thuộc mọi packet để giải thích browser đang gọi host/port nào.

`localhost` là máy từ góc nhìn của process đang chạy. Bên trong container, localhost không tự là Windows host hoặc container database khác. `connection refused` thường cần kiểm process/port/listen trước khi sửa SELECT.

Origin gồm scheme + host + port. Hai port khác nhau là hai origin, dù cùng localhost. CORS là cơ chế browser kiểm việc truy cập khác origin; không phải cơ chế xác thực người dùng và không chặn mọi client gọi server.

<a id="cookies"></a>
## Cookie, session và dữ liệu browser

Cookie được browser gửi theo scope/chính sách; session ID thường là mã liên kết tới trạng thái xác thực phía server. Local storage giữ dữ liệu JavaScript có thể đọc, không tự là nơi an toàn cho bí mật. HttpOnly hạn chế JavaScript đọc cookie, nhưng không tự chặn browser gửi request.

Chỉ nhìn thấy cookie không chứng minh đã đăng nhập: session có thể được tạo trước xác thực. Các thuộc tính Secure, SameSite, Path có ý nghĩa khác nhau. [Luồng auth](../project/API_CONTRACT.md#auth) sẽ dùng proxy cùng origin trước để giảm số yếu tố mới.

<a id="jdbc"></a>
## Kết nối và PreparedStatement

JDBC có Connection, PreparedStatement và ResultSet. Connection là một phiên làm việc với database, không phải bản sao toàn bộ dữ liệu. PreparedStatement truyền giá trị qua tham số, tránh nối input trực tiếp vào SQL.

```java
String sql = "SELECT title FROM reading_items WHERE id = ?";
try (var statement = connection.prepareStatement(sql)) {
    statement.setLong(1, requestedId);
    try (var rows = statement.executeQuery()) {
        if (rows.next()) System.out.println(rows.getString("title"));
    }
}
```

Đây là đoạn nằm trong chương trình đã có connection và requestedId, không phải file chạy độc lập. Chỉ số tham số JDBC bắt đầu từ 1. Dấu `?` dành cho value, không thay thế tùy ý tên table/cột; sort field cần allowlist khi được chọn từ request.

<a id="jdbc-transaction"></a>
## Transaction khác đóng kết nối

Nếu mỗi statement autocommit riêng, bước một có thể đã lưu trước khi bước hai lỗi. Khi bài yêu cầu một transaction, tắt autocommit cho phạm vi đó, commit khi mọi bước xong, rollback khi lỗi rồi trả lỗi cho bên gọi. Luôn đóng/trả connection; nếu dùng pool, phải bảo đảm state connection được quản lý đúng.

Pool tái sử dụng kết nối thay vì mở mới cho mọi request. Pool lớn không tự làm hệ thống nhanh; database có giới hạn và query có thời gian giữ kết nối. Trước khi tối ưu pool, đo query và thời gian chờ.

Tự kiểm tra: một POST báo thành công nhưng SELECT ở kết nối khác không thấy dữ liệu; hãy liệt kê điều cần quan sát về commit/database đích thay vì đoán lỗi browser. Nguồn: [MDN HTTP](https://developer.mozilla.org/en-US/docs/Web/HTTP), [JDBC Connection](https://docs.oracle.com/en/java/javase/21/docs/api/java.sql/java/sql/Connection.html).
<!-- beginner-expansion-1.1 -->

## Lần theo một request không có phép nhảy

Browser gửi POST JSON; controller parse thành DTO; service kiểm input/quy tắc; JDBC bind giá trị vào SQL; database commit; ứng dụng mới trả success tương ứng. JSON không đi thẳng vào bảng và cookie không thay SQL password. Mỗi ranh giới có lỗi riêng: TCP refused trước HTTP, 400 do input, SQL constraint do dữ liệu vi phạm, 404 do tài nguyên không có trong scope.

PreparedStatement giữ cấu trúc SQL riêng khỏi giá trị. Dấu ? không dùng cho tên table/sort; những thứ đó cần allowlist. Một transaction local dùng cùng Connection cho mọi write; mở connection mới cho history có thể làm mất all-or-nothing.

[Walkthrough S05](../walkthroughs/S05.md) có pom, imports, file path, classpath Windows và khung rollback. Đọc output connection khác để xác nhận commit, không chỉ dòng INSERT đầu.
