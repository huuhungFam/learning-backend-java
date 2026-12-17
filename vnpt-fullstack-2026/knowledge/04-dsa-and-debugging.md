# Chọn cách làm và tìm lỗi có bằng chứng

<a id="search"></a>
## Tìm kiếm và cấu trúc dữ liệu

Tìm một mã trong List bằng cách duyệt lần lượt rất dễ đọc. Với n phần tử, trường hợp cuối có thể kiểm n lần: O(n). Map thường giúp tra key gần O(1) trung bình, đổi lại dùng thêm bộ nhớ và cần quy tắc key/equality đúng. Không coi O(1) là hứa hẹn mọi lần đều mất đúng một thao tác.

Binary search giảm phạm vi một nửa mỗi bước nhưng cần dữ liệu đã sort đúng thứ tự. Nếu chỉ tìm một lần trong List nhỏ chưa sort, công sức sort có thể không đáng. Big O mô tả cách chi phí tăng khi input lớn, không thay phép đo trên tình huống thật.

Ví dụ 8 mã đã sort: kiểm phần giữa, bỏ nửa không chứa mục tiêu, lặp lại. Cần xác định phần tử không tồn tại trả gì; đừng dùng chỉ số -1 rồi truy cập array[-1].

<a id="ordering"></a>
## Sort và thứ tự ổn định

Comparator quy định cách so hai phần tử. **Sắp xếp ổn định** giữ nguyên thứ tự đầu vào của những phần tử được so là bằng nhau. **Khóa phụ** đặt thêm quy tắc để phân định khi khóa đầu bằng nhau. Ví dụ, hai mục cùng điểm có ID đầu vào 9 rồi 4. Sắp xếp ổn định chỉ theo điểm giữ 9 rồi 4. Thêm khóa phụ ID tăng dần sẽ cho 4 rồi 9.

Với phiếu có cùng thời điểm tạo, dùng ID làm khóa phụ để các trang không đảo ngẫu nhiên. Không sort số bằng `a - b` khi hiệu có thể overflow; dùng phương thức compare phù hợp.

Set/Map không tự cung cấp mọi thứ tự mong muốn. Chọn thứ tự trước khi viết test; test dựa vào thứ tự tình cờ của HashMap sẽ dễ lỗi khi đổi môi trường.

<a id="stack-queue"></a>
## Stack, queue, cây và graph

Stack lấy phần tử thêm sau ra trước, phù hợp lịch sử undo hoặc call stack. Hàng đợi FIFO lấy phần tử đến trước ra trước. Hàng đợi ưu tiên chọn theo độ ưu tiên. Cả hai là mô hình truy cập dữ liệu; một queue trong bộ nhớ khác với message broker bền vững ở chặng sau.

Cây tổ chức quan hệ cha–con; graph cho quan hệ tổng quát như các điểm kết nối. BFS dùng queue để mở rộng theo lớp; DFS dùng stack hoặc đệ quy. Chỉ học sâu khi đã vững collection/vòng lặp. Với graph có chu trình cần tập visited để không đi mãi. Đây là phần củng cố, không chặn ứng dụng CRUD đầu tiên.

<a id="debug"></a>
## Một vòng chẩn đoán

Debugger cho phép dừng trước một dòng để nhìn giá trị thật. Trong IDE, chọn gutter cạnh dòng cập nhật total để đặt breakpoint, chạy bằng **Debug** thay Run, nhập đúng case lỗi. Khi dừng, xem i/value/total trong Variables hoặc thêm Watch. **Step Over** chạy qua dòng hiện tại; **Resume** chạy tới breakpoint tiếp theo. Tên nút/phím tắt khác theo IDE, dùng menu nếu chưa nhớ. So giá trị trước/sau với bảng trace; không sửa giá trị ngay trong debugger rồi coi đó là chương trình đã sửa. Nếu không có debugger, tạm in từng bước bằng console trong lab nhỏ cũng quan sát được cùng cơ chế.

1. Viết kết quả mong đợi và input nhỏ nhất gây sai.
2. Chạy lại để xác nhận lỗi có tái hiện được.
3. Đặt giả thuyết: lỗi parse, chọn nhánh, cập nhật biến hay hiển thị?
4. Quan sát tại ranh giới đó bằng debugger, log hoặc query.
5. Sửa một nguyên nhân, chạy lại ví dụ lỗi và ví dụ vốn đúng.

Ví dụ sum sai ở array có số âm: đặt breakpoint tại điều kiện, xem value và total. Nếu total đã sai trước khi in thì đổi màu giao diện không giải quyết nguyên nhân. Một bug report tốt ghi phiên bản, các bước, input và expected/actual; không cần văn phong dài.

<a id="boundaries"></a>
## Tìm đúng lớp chịu trách nhiệm

| Bằng chứng | Giả thuyết nên kiểm |
| --- | --- |
| Browser không phát request | Handler, form, lỗi JavaScript. |
| Có request nhưng 400 | Payload/query/validation theo contract. |
| SQL trả đúng, API sai | Mapping, tính toán, serialization. |
| API đúng, màn hình cũ | State, cache, request về muộn. |
| Không kết nối được port | Process/network/config trước nghiệp vụ. |

Đây là điểm bắt đầu điều tra, không phải kết luận tự động. Một test giả lập thành công không chứng minh server thật đang chạy. Một log thiếu dòng mong đợi có thể do sai log level, không nhất thiết code chưa chạy.

Tự kiểm tra: sửa một biến thể có cùng lỗi nhưng khác dữ liệu, rồi viết vì sao sửa đó giữ được các trường hợp cũ. Tra sâu hơn: [Dev.java — troubleshooting tools](https://dev.java/learn/), [MDN debugging JavaScript](https://developer.mozilla.org/en-US/docs/Learn_web_development/Core/Scripting/Debugging_JavaScript).

## Một lượt binary search bằng tay (củng cố)

Dãy đã sort [2, 5, 8, 11, 15, 20, 24], tìm 15. Phạm vi index 0..6: giữa 3 là 11, bỏ nửa trái; còn 4..6, giữa 5 là 20, bỏ phần từ 5 trở đi; còn 4..4 là 15, tìm thấy. Tìm 14 thì phạm vi cuối rỗng, trả “không có”, không truy cập index ngoài mảng. Khi chưa sort, quy tắc bỏ nửa không còn đúng.

Với 3 mã chưa sort và chỉ tra một lần, scan đơn giản có thể hợp lý hơn sort rồi binary search. Với nhiều lần tra cùng key, tính cả chi phí dựng Map. Đừng suy độ phức tạp thành số mili giây mà chưa đo.

[Walkthrough S03](../walkthroughs/S03.md) minh họa comparator/Stream; khi debug, lập expected và trace rồi tìm bước đầu tiên lệch, chưa cần học cây/graph sâu.
