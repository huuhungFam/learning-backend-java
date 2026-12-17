# JVM và hai thao tác cùng lúc

<a id="memory"></a>
## Stack, heap và vòng đời

Process là một chương trình đang chạy với tài nguyên của nó; thread là tuyến thực thi trong process. JVM quản lý bộ nhớ và thực thi Java. Stack của thread giữ các frame lời gọi/biến cục bộ; object thường nằm trên heap được quản lý. Đây là mô hình để suy luận, không phải lời hứa về mọi tối ưu của JVM.

Garbage collection thu hồi bộ nhớ không còn reachable theo cơ chế JVM. Nó không đóng thay mọi file/connection đúng lúc. Nếu một collection sống lâu giữ reference không cần nữa, object vẫn reachable và có thể làm bộ nhớ tăng.

Tầng A cần đọc được biến/reference/shared state. Heap dump, GC tuning và phân tích mọi flag là phần củng cố sau; không biến bài object đầu tiên thành bài quản trị JVM.

<a id="race"></a>
## Race condition

`count++` nhìn như một dòng nhưng gồm đọc, tính và ghi. Hai thread cùng đọc 5 có thể cùng ghi 6, dù mong đợi sau hai lần tăng là 7. `volatile` có tác dụng về visibility/ordering nhất định, không tự biến chuỗi đọc–sửa–ghi thành atomic.

Service singleton có thể nhận nhiều request trên cùng instance. Field như `currentUser` không nên giữ thông tin riêng request; hai người có thể ghi đè nhau. Dùng tham số/context đúng phạm vi thay vì thêm synchronized cho mọi method.

<a id="db-conflict"></a>
## Bảo vệ quy tắc ở database

Giả sử công việc chưa ai nhận. Hai transaction đều đọc “chưa nhận”, rồi cùng gán người nhận. Kiểm tra bằng if trước khi ghi chưa đủ. Một cách là UPDATE có điều kiện trạng thái/version, kiểm số row được cập nhật; một cách khác là optimistic version của ORM đúng hợp đồng.

```sql
UPDATE work_items
SET owner_id = 7, version = version + 1
WHERE id = 42 AND owner_id IS NULL AND version = 3;
```

Đây là SQL minh họa trên schema `work_items` giả định, không chạy vào project chưa có table. Nếu số row là 0, cần phân biệt không tồn tại, không có quyền hoặc xung đột theo contract; không mặc định retry ghi đè. `synchronized` trong một JVM không thay khóa/ràng buộc DB khi có nhiều instance ứng dụng.

<a id="isolation"></a>
## Khóa, isolation và deadlock

Pessimistic lock giữ tài nguyên để các thao tác cạnh tranh đợi hoặc thất bại theo cơ chế DB. Giữ khóa lâu có thể giảm throughput. Hai transaction giữ hai tài nguyên theo thứ tự ngược nhau có thể deadlock; database thường hủy một transaction, ứng dụng cần xử lý hợp lý.

Isolation bảo đảm một số tính chất quan sát, không có nghĩa tránh mọi lỗi nghiệp vụ nếu thao tác không diễn tả đúng quy tắc. Kiểm bằng hai kết nối và lịch trình bước A/B. H2 hoặc test tuần tự không chứng minh PostgreSQL có cùng hành vi.

<a id="tasks"></a>
## Executor, timeout và giới hạn

Executor quản lý chạy task; phải nghĩ về hàng chờ, số task, thời gian chờ và lỗi. Timeout ở client không chắc task server đã dừng. Retry một thao tác ghi cần idempotency hoặc cơ chế phát hiện trùng.

CompletableFuture phối hợp kết quả bất đồng bộ, không làm query tự nhanh. Virtual thread giúp mô hình thread-per-task trong những tình huống phù hợp, không làm database có thêm connection hay xóa race condition. Đo bottleneck trước khi thêm concurrency.

Tự kiểm tra: cùng một bài thử chạy 100 lần đều đúng có đủ chứng minh không có race không? Hãy thiết kế thứ tự hai transaction để buộc lộ tình huống cạnh tranh. Nguồn: [Dev.java tools/JVM](https://dev.java/learn/), [PostgreSQL explicit locking](https://www.postgresql.org/docs/19/explicit-locking.html).
<!-- beginner-expansion-1.1 -->

## Tách ba câu hỏi khi gặp hai request

Một: chúng có chia object không? Singleton service thường có. Hai: field đó có thể đổi không? final List vẫn có thể add. Ba: nhóm thao tác có atomic không? Kiểm remaining rồi trừ là hai bước logic, một atomic decrement riêng chưa giữ toàn bộ invariant.

Stack/heap là mô hình giải thích cơ bản, chưa cần đoán mọi tối ưu JVM hoặc tự tune GC. Timeout là hết đợi, chưa nói task server đã rollback; retry write cần policy/idempotency. G/H trong cụm này là giải thích trước, lab có hướng dẫn khi đã chọn, không ép thành bài thi đa luồng nâng cao của tầng A.

[Walkthrough S12](../walkthroughs/S12.md) có trace lost update, barrier thay sleep và lịch SQL rõ. Phần container/test lifecycle ở [S13](../walkthroughs/S13.md).
