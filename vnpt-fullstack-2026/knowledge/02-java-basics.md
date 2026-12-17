# Java cơ bản: từ dữ liệu tới một hàm nhỏ

<a id="values"></a>
## Biến và kiểu dữ liệu

Một biến có tên, kiểu và giá trị hiện tại. `int openCount = 3;` có nghĩa lưu số nguyên 3 dưới tên `openCount`. `String title = "Printer";` là văn bản, còn `boolean resolved = false;` là một điều kiện đúng/sai. Tên tốt mô tả ý nghĩa; kiểu quyết định thao tác nào hợp lệ.

`int` không biểu diễn mọi số nguyên; khi vượt giới hạn có thể overflow. `double` dùng số dấu phẩy động nên không biểu diễn chính xác mọi số thập phân. Bài về tiền sẽ dùng BigDecimal; hiện tại tính số lượng nhỏ để tập cơ chế. Chuỗi `"12"` khác số `12`: ghép chuỗi không phải cộng số.

<a id="conditions"></a>
## Điều kiện chọn một đường đi

```java
int remaining = 2;
if (remaining > 0) {
    System.out.println("Available");
} else {
    System.out.println("Full");
}
```

Chỉ một nhánh được chạy. Với remaining bằng 0, kết quả là `Full`. `&&` cần cả hai điều kiện đúng; `||` cần ít nhất một điều kiện đúng. So sánh `==` khác phép gán `=`. Hãy lập bảng cho giá trị âm, 0 và dương trước khi thêm điều kiện phức tạp.

`switch` phù hợp khi lựa chọn theo một giá trị hữu hạn như trạng thái. Không cố dùng nó thay mọi if; chọn cách đọc rõ yêu cầu.

<a id="loops"></a>
## Lặp và theo dõi trạng thái

```java
int sum = 0;
for (int value : new int[]{2, -1, 3}) {
    if (value > 0) {
        sum += value;
    }
}
System.out.println(sum);
```

Output là 5. Đọc theo bảng: ban đầu sum=0; gặp 2 thành 2; gặp -1 giữ 2; gặp 3 thành 5. Đây là lý do dự đoán bằng tay giúp debug. Array rỗng không chạy thân vòng lặp, sum vẫn 0.

`for` theo chỉ số cần chú ý chỉ số đầu 0 và điều kiện `< length`. `while` phù hợp khi lặp đến khi một điều kiện thay đổi, nhưng phải có đường kết thúc. Với input từ người dùng, đừng cho vòng lặp chạy mãi khi dữ liệu không hợp lệ.

<a id="methods"></a>
## Hàm có hợp đồng nhỏ

```java
static int positiveTotal(int[] values) {
    int total = 0;
    for (int value : values) {
        if (value > 0) total += value;
    }
    return total;
}
```

Hàm nhận array và trả tổng số dương. `return` đưa kết quả về bên gọi; in ra màn hình là một tác dụng khác. Hàm này giả định array không null và tổng chưa overflow. Ghi giả định giúp người đọc không tưởng nó giải mọi tình huống. Khi cần chấp nhận null, phải thêm quy tắc rõ ràng chứ không đoán trả 0.

Một bài toán dài nên chia thành đọc dữ liệu, xử lý và hiển thị. Bắt đầu với phần xử lý không cần bàn phím để dễ test. Dùng bảng `[2,-1,3]→5`, `[]→0`, `[-3]→0` để kiểm đầu ra. Sau khi biết hàm, có thể viết test tự động nhỏ; chưa cần Spring.

<a id="arrays-strings"></a>
## Array và String

Array có độ dài cố định; `items.length` là số phần tử, không phải chỉ số cuối. String là văn bản bất biến: `trim()` trả chuỗi mới, không sửa chuỗi cũ. So sánh nội dung bằng `equals`, không dựa vào `==` của reference. Nếu chưa chắc giá trị có null, `"OPEN".equals(status)` tránh gọi phương thức trên null.

Ví dụ tiêu đề `"  Printer  "` sau trim là `"Printer"`. Quy tắc “không được rỗng” nên áp sau trim. Độ dài ký tự hiển thị và UTF-16 code unit có khác biệt; bài nhập môn chỉ dùng dữ liệu đơn giản, phần Unicode đọc sau.

<a id="mini-test"></a>
## Test đầu tiên

Test thiết lập input, gọi hàm, so sánh kết quả thật với mong đợi. JUnit Jupiter có `assertEquals(expected, actual)`. Test đỏ là thông tin về một yêu cầu chưa đạt; sửa test mong đợi để né lỗi sẽ làm mất giá trị kiểm tra. Maven/test setup được chỉ dẫn riêng trong bài, không yêu cầu học hết hệ thống dependency.

[Project ví dụ tối thiểu](../_support/examples/java-basics/README.md) có hàm và ba test để quan sát cách chạy. Đây là ví dụ đã giải; bài luyện và recall vẫn cần phần tự làm riêng.

Tự kiểm tra: đổi yêu cầu từ “số dương” thành “số chẵn”, tự xác định bảng ví dụ mới. Tra cú pháp: [Java language basics](https://dev.java/learn/language-basics/), [JUnit guide](https://docs.junit.org/current/user-guide/).
<!-- beginner-expansion-1.1 -->

## Vì sao cần bảng trace trước test?

Với array {1, -2, 4}, một hàm đếm số dương phải cho2, không phải tổng5. Bảng i/value/count bắt đầu count0, lần lượt1, 1, 2. Nếu actual là5, kiểm xem bạn đang cộng value thay vì tăng count. Nếu mảng rỗng vẫn báo2 sau lần gọi trước, kiểm accumulator có bị đặt thành field dùng chung không.

Viết hợp đồng trước: array không null, không sửa input, trả int, trường hợp rỗng là0. Các giá trị ngoài hợp đồng chưa phải case bị chấm sai hồi tố; muốn mở rộng cần công bố quy tắc trước. Khi tách hàm, main chỉ gọi/in, không bắt hàm tính toán tự quyết định giao diện.

[Walkthrough S01](../walkthroughs/S01.md) có chương trình chạy được, bảng từng vòng và đường sang project test nhỏ; học theo đúng phần của bài hiện tại.
