# Hiểu JVM bằng một hàng đợi nhỏ

Mọi bài dùng [HeapLab.java](../_support/examples/jvm/HeapLab.java). Mỗi vòng tạo 64 mảng, mỗi mảng chứa 64 KiB dữ liệu. Hàng đợi chỉ giữ các mảng mới nhất đến giới hạn đã chọn. 1 KiB = 1.024 byte, 1 MiB = 1.024 KiB.

<a id="s18-l01"></a>
## JVM làm gì khi chạy Java?

`javac` chuyển mã nguồn thành bytecode trong file .class. JVM nạp lớp, kiểm tra và thực thi các lệnh đó. Với HotSpot, những đoạn được chạy nhiều có thể được trình biên dịch JIT chuyển thành mã máy khi chương trình đang chạy.

Ví dụ hàm static `allocate` được gọi trong vòng lặp. `javap -c` cho thấy lệnh gọi trong bytecode. Muốn biết CPU thực sự tốn thời gian ở đâu, cần đo khi chạy.

<a id="s18-l02"></a>
## Khung gọi hàm và đối tượng

Khi đọc đoạn mã này, hãy hình dung hai khung gọi cùng trỏ tới một hàng đợi.

```text
Stack của luồng main                  Heap
  main     → live ──┐
  allocate → live ──┴─→ hàng đợi → [mảng 1] [mảng 2]
```

Mỗi lần gọi có một khung riêng chứa biến cục bộ. Java sao chép giá trị tham chiếu vào tham số. Vì vậy cả hai biến live nhìn thấy cùng hàng đợi. Khi allocate kết thúc, khung của nó biến mất nhưng main vẫn còn tham chiếu.

Hai mảng giữ 128 KiB dữ liệu. Heap còn chứa các đối tượng khác, phần quản lý mảng và hàng đợi. Bộ nhớ của cả tiến trình còn bao gồm stack, mã máy và nhiều vùng ngoài heap.

<a id="s18-l03"></a>
## Garbage Collection (GC)

Khi một mảng bị lấy khỏi hàng và không còn đường tham chiếu mạnh nào từ các gốc đang sống, bộ thu gom rác có thể thu hồi nó sau đó. JVM quyết định thời điểm. Tần suất tạo đối tượng và lượng dữ liệu còn sống là hai thông tin khác nhau.

Ví dụ rút gọn `Pause Young ... 18M->4M(32M) 1.2ms`. Heap đang dùng giảm từ 18M xuống 4M trong lần thu gom, dung lượng heap được báo là 32M, khoảng dừng là 1,2 ms. Giao diện chậm còn có thể do mạng, SQL hay chờ khóa.

<a id="s18-l04"></a>
## Tại sao GC không giải phóng hết?

Giả sử giao diện chỉ dùng 10 ảnh nhưng danh sách vẫn giữ mọi ảnh đã mở. JVM thấy danh sách đang được dùng nên các ảnh vẫn có thể truy cập. Việc giữ lâu hơn nhu cầu là dấu hiệu cần điều tra.

Vẽ số phần tử sau mỗi vòng. Dãy 64, 100, 100 gợi ý một giới hạn 100. Dãy 64, 128, 192 mới chỉ cho thấy xu hướng tăng trong ba lượt. Cần kiểm tra với cùng tải lâu hơn và tìm đối tượng giữ tham chiếu. Mẫu cố ý giới hạn tối đa 128 mảng, không cần làm máy hết bộ nhớ.

<a id="s18-l05"></a>
## Profiling bằng Java Flight Recorder

JFR ghi các sự kiện trong JVM. Stack trace của một mẫu cấp phát cho biết chương trình đi qua những hàm nào khi tạo đối tượng. Chẳng hạn `main → allocate → byte[]` giúp tìm dòng cần đọc. Lấy mẫu có thể bỏ qua nhiều lần cấp phát.

Muốn điều tra rò rỉ, cần thêm bằng chứng về đối tượng còn sống sau GC và đường tham chiếu giữ chúng. Chỉ ghi JFR của chương trình giả. Tệp ghi có thể chứa thông tin máy và tham số chạy, giữ ngoài TXT và Git.

<a id="s18-l06"></a>
## Điều chỉnh một biến rồi đo lại

`-Xms` đặt kích thước heap ban đầu, `-Xmx` đặt giới hạn tối đa. Giữ hai giá trị bằng nhau trong thí nghiệm để dễ so sánh. Heap rộng hơn có thể giảm số lần thu gom nhưng chiếm thêm bộ nhớ. Giữ nguyên dữ liệu, phiên bản JVM và cách đo.

Ví dụ ba lượt A có tổng thời gian dừng 8, 13, 9 ms. Sắp thành 8, 9, 13 nên trung vị là 9 ms. Nếu B là 8, 10, 9 ms thì chưa thấy khác biệt về trung vị. Trước khi áp dụng cấu hình cho API thật, cần đo thêm độ trễ, số yêu cầu xử lý được và giới hạn bộ nhớ.

Tra cứu [JVM runtime areas](https://docs.oracle.com/javase/specs/jvms/se21/html/jvms-2.html#jvms-2.5), [lệnh java](https://docs.oracle.com/en/java/javase/21/docs/specs/man/java.html) và [JFR](https://docs.oracle.com/en/java/javase/21/docs/specs/man/jfr.html).
