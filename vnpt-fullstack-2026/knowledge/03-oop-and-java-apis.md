# Object, quy tắc và những API thường dùng

<a id="objects"></a>
## Class mô tả, object giữ trạng thái

Class là định nghĩa; object là một lần tạo theo định nghĩa đó. Constructor thiết lập trạng thái ban đầu. Field private giúp các đoạn code khác không thay đổi dữ liệu bỏ qua quy tắc.

Một số kiểu sẽ xuất hiện trong ví dụ sau: `long` là số nguyên có miền lớn hơn int; `Long`/`Integer` là kiểu object bọc long/int, có thể nhận null và dùng trong generic như `List<Integer>` (không viết `List<int>`). Tự chuyển từ wrapper null sang primitive có thể ném NullPointerException. `var name = expression` chỉ nhờ compiler suy kiểu từ biểu thức khởi tạo, không là kiểu động như JavaScript; kiểu đã suy không tự đổi sau đó. Chưa cần dùng var khi đang luyện phân biệt kiểu, có thể viết kiểu tường minh.

Trong ví dụ dưới, `throw new IllegalArgumentException(...)` báo input không hợp lệ và dừng luồng hiện tại, không trả một Counter có giá trị âm. Đây là giới thiệu tối thiểu để đọc constructor; chưa yêu cầu tự biết catch. [Walkthrough S02](../walkthroughs/S02.md) giải thích từng phần trước khi bài S02-L08 học xử lý exception đầy đủ.

```java
final class Counter {
    private int value;
    Counter(int initial) {
        if (initial < 0) throw new IllegalArgumentException("negative initial");
        value = initial;
    }
    void increment() { value++; }
    int value() { return value; }
}
```

Hai `new Counter(0)` là hai object khác nhau. Nếu `Counter b = a;`, b và a cùng tham chiếu một object; gọi b.increment() làm a.value() đổi. Java luôn truyền tham số theo giá trị; với object, giá trị được truyền là reference, không phải bản sao sâu của object.

`static` thuộc lớp, không thuộc riêng từng object. `final` của biến reference ngăn gán lại reference, không tự đóng băng object phía sau. Một service singleton có field mutable dùng chung cần được cân nhắc khi nhiều request tới đồng thời.

<a id="interfaces"></a>
## Interface và composition

Interface mô tả khả năng, ví dụ `Notifier.send(message)`. Một service nhận Notifier qua constructor để không tự gắn chặt với cách gửi cụ thể. Đây là composition: object dùng một object khác. Nó giúp test service bằng một implementation ghi nhận thông điệp mà không gửi email thật.

Inheritance dùng cho quan hệ “là một loại” có hành vi thay thế hợp lệ. Đừng kế thừa chỉ để tránh chép hai dòng. Overriding thay implementation cùng hợp đồng; overloading là nhiều hàm cùng tên nhưng khác danh sách tham số. Abstract class có thể chứa trạng thái/hành vi chung, interface tập trung vào hợp đồng. Học qua một ví dụ nhỏ trước khi dùng nhiều tầng trừu tượng.

<a id="transitions"></a>
## Trạng thái và hành động

`enum` liệt kê những giá trị hợp lệ. Phương thức quyết định khi nào được đổi giá trị. Ví dụ trong file `Lamp.java`:

```java
class Lamp {
    enum State { OFF, ON }
    private State state = State.OFF;

    boolean turnOn() {
        if (state != State.OFF) return false;
        state = State.ON;
        return true;
    }
    State state() { return state; }
}
```

Với cùng một đèn, lần bật đầu trả `true`, lần hai trả `false` và trạng thái vẫn là ON. Vẽ từng dòng theo thứ tự “trước → hành động → kết quả → sau”. Nếu thao tác có thể ném lỗi, kiểm tra cả trạng thái sau khi bị từ chối.

<a id="equality"></a>
## Nội dung bằng nhau và object giống nhau

`==` của reference hỏi có cùng object; `equals` có thể định nghĩa bằng nhau theo nội dung. Nếu override equals thì hashCode phải tuân theo: hai object bằng nhau phải có cùng hashCode. Điều này quan trọng khi dùng HashSet/HashMap.

Record phù hợp dữ liệu giá trị nhỏ, có constructor/accessor/equals/hashCode được tạo theo thành phần. Record không tự là JPA entity và không tự bất biến sâu nếu chứa collection mutable. Enum biểu diễn tập trạng thái hữu hạn, giúp compiler phát hiện tên trạng thái sai thay vì để lỗi chuỗi tới runtime.

Ví dụ khai báo `record ItemCode(String value) {}` rồi tạo hai `new ItemCode("A1")`: equals trả true theo thành phần, trong khi hai lần new vẫn là hai object khác nhau. Với một lớp thường, bạn phải định nghĩa equality phù hợp nếu muốn cùng hành vi đó.

<a id="exceptions"></a>
## Exception và nguồn lực

Exception báo một đường xử lý không hoàn thành bình thường. `throw` tạo việc chuyển điều khiển; `catch` xử lý loại lỗi cụ thể. Không catch mọi Exception rồi trả “thành công”, vì bên gọi sẽ tin dữ liệu đã được ghi. Lỗi validation và database mất kết nối có nguyên nhân và cách phản hồi khác nhau.

`try-with-resources` đóng nguồn lực như file/kết nối khi rời khối, kể cả có exception. Đóng kết nối khác với commit transaction; bài JDBC sẽ tách hai việc. Stack trace nên đọc từ lỗi và dòng của mình; không đưa stack trace chứa thông tin nhạy cảm vào response cho người dùng.

<a id="collections"></a>
## List, Set, Map và generic

List giữ thứ tự và cho phép trùng; Set biểu diễn tập phần tử không trùng theo quy tắc equality; Map gắn key với value. `Map<String,Integer>` nói key là chuỗi và value là số nguyên, giúp phát hiện việc đặt sai kiểu sớm.

Ví dụ `counts.merge("OPEN", 1, Integer::sum)` tăng bộ đếm; trước khi dùng cách viết ngắn này, hãy tự viết get/put để hiểu trạng thái đổi ra sao. HashMap không tự giữ thứ tự nhập. Khi báo cáo cần thứ tự ổn định, hãy sort hoặc chọn cấu trúc phù hợp.

Không dùng `List.of(...)` rồi thêm phần tử: collection đó không cho sửa cấu trúc. Trả collection mutable nội bộ cho bên ngoài có thể làm object mất quy tắc bảo vệ.

<a id="standard-apis"></a>
## Tiền, thời gian, file và Stream

Tiền: `new BigDecimal("0.1")` giữ ý nghĩa thập phân từ chuỗi; xác định scale/rounding khi chia. `equals` của BigDecimal xét cả scale, nên so sánh số học thường dùng compareTo theo yêu cầu.

Thời điểm tuyệt đối dùng Instant; ngày không giờ dùng LocalDate; lịch theo địa phương cần ZoneId. Một thời điểm có thể hiển thị thành ngày khác tại múi giờ khác. Không lưu chuỗi đã format giao diện làm nguồn thời gian chuẩn.

File văn bản cần encoding rõ, thường UTF-8. Đọc dòng, xử lý rồi ghi kết quả ra file khác để đối chiếu trước khi ghi đè dữ liệu. Stream mô tả pipeline như filter/map/collect; không mặc định nhanh hơn vòng lặp và không nên dùng side effect khó thấy trong pipeline. Optional biểu diễn có/không có giá trị, không phải lý do để gọi get() vô điều kiện.

Ví dụ sau là phần nằm trong main; cần import `java.nio.file.Files`, `java.nio.file.Path`, `java.nio.charset.StandardCharsets` và `java.io.IOException`. Tạo file giả `titles.txt` trong thư mục chạy trước khi thử:

```java
try (var reader = Files.newBufferedReader(Path.of("titles.txt"), StandardCharsets.UTF_8)) {
    String line;
    while ((line = reader.readLine()) != null) {
        System.out.println(line.trim());
    }
} catch (IOException error) {
    System.out.println("Cannot read titles.txt: " + error.getMessage());
}
```

File có hai dòng `  Java  ` và `SQL` sẽ in hai dòng `Java`, `SQL`. Nếu không đọc được file, thông báo lỗi không được diễn giải thành “danh sách không có title”. Reader tự đóng khi rời try, không cần chờ garbage collection.

Nguồn tra: [Java OOP](https://dev.java/learn/oop/), [Collections](https://dev.java/learn/api/collections-framework/). Bài luyện không yêu cầu thuộc toàn bộ API; hãy chọn một thao tác và chứng minh bằng ví dụ.

## Kiểm tra hai biến có dùng chung dữ liệu

Vẽ `a → Wallet ← b` và `c → Wallet khác`. Nếu gọi `b.add(2)`, cả a và b đều thấy số dư mới. Nếu gán lại b sang ví khác, a vẫn chỉ đến ví ban đầu. Thử dự đoán trước khi chạy.

[Walkthrough S02](../walkthroughs/S02.md) · [S03](../walkthroughs/S03.md)
