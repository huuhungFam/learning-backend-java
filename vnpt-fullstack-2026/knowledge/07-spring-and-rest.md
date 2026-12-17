# Spring: nối các phần của chương trình

<a id="di"></a>
## Dependency Injection trước annotation

Nếu CatalogService cần một CatalogRepository, nó có thể nhận repository qua constructor. Bên ngoài quyết định truyền implementation nào. Đây là Dependency Injection; không cần framework để viết ý tưởng đó.

```java
interface MessageStore { String read(); }
final class MessageService {
    private final MessageStore store;
    MessageService(MessageStore store) { this.store = store; }
    String message() { return store.read(); }
}
```

Spring quản lý việc tạo và nối các object gọi là bean. ApplicationContext chứa các định nghĩa/bean được quản lý. Constructor injection làm dependency hiện rõ và thuận tiện khi test. Không thêm interface cho mọi lớp chỉ vì dùng Spring; tạo abstraction khi có hợp đồng hoặc nhu cầu thay thế hữu ích.

<a id="boot"></a>
## Boot, starter và cấu hình

Spring Boot cung cấp lựa chọn mặc định, dependency management và auto-configuration dựa trên classpath/bean/config. Starter gom nhóm dependency cho chức năng. Auto-configuration không có nghĩa không cần hiểu cấu hình; nó giúp bắt đầu với ít việc lặp hơn.

Maven có lifecycle compile/test/package/verify. `pom.xml` mô tả dependency; BOM giữ các phiên bản thư viện tương thích. Không tự ghim từng transitive dependency theo một bài blog khác phiên bản. Xem [phiên bản đã kiểm chứng](../_support/STACK_VERSIONS.md) và [mẫu của người soạn](../_support/verification/README.md).

Profile chọn tập cấu hình theo môi trường, không tự là cơ chế giữ bí mật. Không commit mật khẩu thật hoặc đặt server secret trong Angular environment: code frontend được gửi tới browser.

<a id="mvc"></a>
## Controller, service và repository

Controller chuyển HTTP thành lời gọi ứng dụng, service giữ quy tắc/use case, repository truy cập dữ liệu. Chia lớp theo trách nhiệm giúp biết sửa ở đâu; không chuyển mọi dòng sang service mà không có ý nghĩa.

```java
@RestController
class GreetingApi {
    @GetMapping("/api/greeting")
    Map<String, String> greeting() {
        return Map.of("message", "Hello");
    }
}
```

Đoạn này cần import/framework và application đã khởi động; là một component, không tự chạy bằng `java GreetingApi.java`. Request GET trả JSON có message. Ví dụ greeting được dùng để quan sát mapping; bài thực hành sẽ tạo endpoint khác.

Repository bộ nhớ ở buổi đầu là mô hình học, chưa giải quyết lưu bền hoặc nhiều request đồng thời. Không gán trạng thái riêng của mỗi người dùng vào field của singleton service.

<a id="validation"></a>
## DTO và validation

DTO là dữ liệu của hợp đồng giao tiếp, không nhất thiết giống entity. DTO tạo phiếu không nên cho client tự đặt createdBy, role hoặc lịch sử. Validation kiểm field như title không rỗng; service kiểm quy tắc như “phiếu đã nhận không được sửa nội dung”. Database giữ constraint tương ứng.

Một lỗi ở controller/service cần chuyển thành response đúng, thay vì nuốt Exception và trả success=false với HTTP 200. Problem Details là format lỗi có hỗ trợ trong Spring; mã lỗi ổn định giúp frontend quyết định thông báo mà không phân tích câu tiếng Việt.

<a id="api"></a>
## Danh sách, lỗi và tài liệu API

Pagination cần page/size hợp lệ và thứ tự ổn định. Sort field phải được cho phép, không nối chuỗi input tùy ý vào SQL. Bộ lọc danh sách luôn nằm trong phạm vi quyền; query `owner=other` không được mở quyền đọc.

OpenAPI mô tả shape, status, quyền và ví dụ; không chứng minh server đã làm đúng. Test nên kiểm input sai, tài nguyên không tồn tại và kết quả thành công. Test unit service có thể dùng fake repository; test API cần kiểm việc chuyển request/response. Test DB thật là việc khác.

Log cần đủ để nối một request với lỗi, nhưng không ghi token/mật khẩu. Correlation ID hỗ trợ lần theo luồng; không để client tự điều khiển nội dung log tùy ý mà không kiểm soát.

Tự kiểm tra: thêm một quy tắc mới cần sửa DTO, service, constraint hay nhiều chỗ? Giải thích từng trách nhiệm. Nguồn: [Spring Boot reference](https://docs.spring.io/spring-boot/4.2/reference/index.html), [Spring error responses](https://docs.spring.io/spring-framework/reference/web/webmvc/mvc-ann-rest-exceptions.html).
<!-- beginner-expansion-1.1 -->

## Một endpoint chạy được cần những phần nào?

Annotation controller rời chưa là ứng dụng. Cần pom dependency phù hợp, application main, package scan đúng, config port và process đã khởi động. GET200 với JSON chứng minh mapping đó chạy; không chứng minh DB hoặc auth khi chưa thêm chúng. Nếu404, kiểm path/method/scan trước khi sửa datasource.

DTO là allowlist hợp đồng. title cần normalize trước kiểm; description thiếu/null/rỗng có ý nghĩa riêng. Advice chuyển lỗi service thành response, không gom mọi exception thành200. Pagination cần dữ liệu và thứ tự cố định để kiểm trang biên.

[Walkthrough S06](../walkthroughs/S06.md) có toàn bộ project tối thiểu và request PowerShell; bài S06-L08 đã có endpoint archive/restore notes cụ thể, không chờ AI tự nghĩ yêu cầu.
