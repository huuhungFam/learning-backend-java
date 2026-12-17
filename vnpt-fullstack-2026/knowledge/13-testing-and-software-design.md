# Chất lượng: kiểm tra điều mình hứa

<a id="test-cases"></a>
## Từ yêu cầu đến ví dụ

Một yêu cầu như “tiêu đề hợp lệ” còn mơ hồ. Hãy viết: trim input; kết quả không rỗng; không dài hơn 120 ký tự theo quy ước đã chọn. Từ đó lấy ví dụ thường, rỗng, chỉ khoảng trắng và vượt giới hạn. Test có ích khi kết quả mong đợi xuất phát từ yêu cầu, không phải chép output hiện tại của code.

Mô hình Arrange–Act–Assert là chuẩn bị dữ liệu → gọi hành vi → đối chiếu. Một test nên thất bại với thông báo giúp biết yêu cầu nào sai. Không phụ thuộc thứ tự chạy, đồng hồ thật hay database dùng chung nếu chưa kiểm soát chúng.

<a id="unit"></a>
## Unit test và test double

Unit test kiểm một phần nhỏ như quy tắc chuyển trạng thái. Fake implementation có thể giữ dữ liệu trong bộ nhớ; mock ghi nhận/cấu hình tương tác. Mockito hữu ích khi cần kiểm cách phối hợp dependency, nhưng mock càng nhiều không tự làm test càng chắc.

Nếu mock repository luôn trả thứ mình muốn, test không chứng minh SQL, transaction hoặc constraint. Nếu assert chỉ rằng method vừa được gọi theo đúng implementation, một refactor vô hại cũng có thể làm test gãy dù hành vi vẫn đúng. Ưu tiên kiểm kết quả người dùng/use case quan tâm.

<a id="integration"></a>
## Test từng ranh giới

| Loại test | Chứng minh được | Chưa tự chứng minh |
| --- | --- | --- |
| Hàm/service nhỏ | Logic với input đã cho | Mapping HTTP hoặc DB thật. |
| API/controller | Payload, status, validation trong môi trường test | Browser cookie/CORS thật. |
| DB tích hợp | Query, mapping, constraint, transaction trên DBMS đã chạy | Mọi tải/độ trễ production. |
| Angular HTTP giả lập | Client xử lý success/error/request đúng | Server hoặc proxy đang hoạt động. |
| E2E | Một hành trình qua các thành phần nối thật | Mọi nhánh nghiệp vụ hoặc mọi lỗi cạnh tranh. |

PostgreSQL test riêng bảo vệ dữ liệu học. Testcontainers tự tạo vòng đời container cho test, cần Docker runtime thật. Nó khác H2 và khác kết nối vào database dev có dữ liệu của bạn. Coverage cho biết phần code được chạm, không cho biết mọi khẳng định có ý nghĩa.

<a id="design"></a>
## Thiết kế từ trách nhiệm

Layered architecture tách giao tiếp, nghiệp vụ và persistence. Module theo nghiệp vụ gom những phần thay đổi cùng nhau, ví dụ tickets, accounts; bên trong module có thể vẫn phân lớp. Cần nhìn cả hai chiều, không tạo hàng chục abstraction trước một quy tắc nhỏ.

SOLID được học qua vấn đề: một service vừa tính quyền vừa format HTML vừa gọi database sẽ khó test/sửa. Tách trách nhiệm và đảo dependency khi giúp cô lập biến đổi. Factory/Strategy/Adapter là tên các cách giải, không phải danh sách bắt buộc phải xuất hiện trong project.

Một quyết định kiến trúc ngắn nên ghi bối cảnh, lựa chọn, lý do và đánh đổi. Ví dụ dùng session để bắt đầu với ít bên tham gia; hậu quả là phải quản lý cookie/CSRF/vòng đời phiên.

<a id="collaboration"></a>
## Làm việc có thể bàn giao

Acceptance criteria diễn tả điều quan sát được, ví dụ “USER không xem được phiếu người khác bằng API trực tiếp”. ERD thể hiện dữ liệu; sequence diagram thể hiện thứ tự tương tác. Mỗi hình trả lời một câu hỏi, không vẽ chỉ để đủ hồ sơ.

Một thay đổi nhỏ có diff dễ đọc, test liên quan và mô tả trước/sau. Bug report cần bước tái hiện, expected/actual, phạm vi môi trường, không chỉ ảnh đỏ. PR/review kiểm tác động và bằng chứng; không suy ra code an toàn chỉ vì build xanh.

Tự kiểm tra: nếu test transaction tự được framework rollback sau bài, làm sao biết service cũng rollback đúng khi lỗi? Nguồn tra: [JUnit guide](https://docs.junit.org/current/user-guide/), [Spring testing](https://docs.spring.io/spring-boot/reference/testing/index.html), [Angular HTTP testing](https://angular.dev/guide/http/testing).
<!-- beginner-expansion-1.1 -->

## Một test cần phát hiện được một lỗi có nghĩa

Với rule qty<=stock, case qty=stock giúp bắt dấu < thay <=; case qty>stock phải kiểm cả exception và state giữ nguyên. Chỉ assert service gọi repository.save chưa chứng minh rule đúng. Arrange đặt fixture, Act gọi một hành vi, Assert đối chiếu yêu cầu độc lập với implementation.

Với rollback, query DB sau service transaction kết thúc; với quyền, cần request trực tiếp hai danh tính; với client mapping, có thể dùng HttpTestingController. Một browser journey không thay mọi DB race schedule. Chạy lại cùng test kiểm ổn định, biến thể đổi rule/data mới kiểm thêm khả năng chuyển giao.

[Walkthrough S10](../walkthroughs/S10.md) có HTTP test hoàn chỉnh; [S12](../walkthroughs/S12.md) có lịch DB; [S13](../walkthroughs/S13.md) dẫn lớp Testcontainers và lifecycle/fixture cụ thể.
