# Cách học, nộp bài và nghỉ mà không nợ tiến độ

## Một lượt học

Mốc gợi ý 60–90 phút có nghỉ, nhưng có thể chia ngắn hơn. Mở bài hiện tại từ STATE/catalog, đọc mục tiêu và một đoạn kiến thức. Tự dự đoán ví dụ rồi mới chạy. Làm một biến thể của bài; dừng khi có kết quả trung gian rõ nếu đã mệt.

Không cần đọc toàn chương, cài cả stack hoặc giải mọi câu trong một lần. Phần G/H/T nói bạn cần giải thích, thực hành có hướng dẫn hay tự làm; không phải điểm số. Các bài cổng áp dụng kiến thức cũ, không thêm một cuộc thi dài.

Thứ tự đọc gợi ý: đề bài→đoạn kiến thức đang cần→phần tương ứng trong [walkthrough](walkthroughs/README.md)→thử ví dụ→làm đề riêng. Walkthrough dài hơn một buổi; không bắt đọc trọn mỗi lần được dẫn tới. Các bài ghi rõ fixture (dữ liệu đầu), steps (việc làm), expected (đối chiếu) và actual (kết quả thật của bạn).

Ví dụ mẫu đã cho logic nên được tính là **H** khi làm theo. Nhãn T trong bài là đích sau khi tự làm đề/biến thể RECALL, không tuyên bố ngay lần copy mẫu đã đạt T. G/H nghĩa giải thích là lõi, thực hành có hướng dẫn theo lab được chọn; H/T ở tầng B là theo mẫu trước, biến thể độc lập sau. Chưa đạt T thì tiếp tục luyện đúng phần, không có deadline.

## Nộp phần đã làm

Mỗi bài có TXT tại `answers/`. Ghi dưới đúng ID Q1/LAB1/CHECK1/RECALL1; giữ phần chưa làm trống. Với code/SQL, nêu đường dẫn vùng thực hành đã được thống nhất và đoạn liên quan. Với lệnh chạy, ghi thư mục, lệnh, phiên bản và kết quả cần thiết; che bí mật.

Ví dụ cách ghi bằng chứng, không phải đáp án:

```text
Execution: not run yet.
Prediction: ...
Reason: ...
Help used: API lookup only.
Next unfinished step: ...
```

Chấm một phần vẫn có ích. “Chưa nộp” khác “sai”; đọc tĩnh khác đã chạy. Bạn không cần tự sửa trạng thái “not submitted” trong header TXT để được chấm: reviewer đọc nội dung thực đã điền. Chỉ lời yêu cầu lưu checkpoint/chấm và lưu tiến độ mới cập nhật STATE/log.

## Mẫu trình bày một bài đã chạy

Đây là ví dụ **DEMO**, không phải nội dung để điền vào bài S00 của bạn. Giả sử một bài khác yêu cầu in `Echo ready`; phần ghi nhận có thể ngắn như sau:

```text
DEMO-Q1:
Prediction: Một dòng Echo ready. Tôi cần compile lại sau khi sửa source.

DEMO-LAB1:
File: C:\CODING\vnpt-study-lab\java-console\EchoDemo.java
Working folder: C:\CODING\vnpt-study-lab\java-console
Commands: javac EchoDemo.java ; java EchoDemo
Actual output: Echo ready

DEMO-CHECK1:
Expected và actual giống nhau. Compile không báo lỗi, exit code 0.

Help used: Theo khung main của walkthrough; tra cách in một dòng.
Next unfinished step: Chưa làm biến thể sau nghỉ.
```

Hai command trong ví dụ ghi nhận nên chạy từng dòng ở terminal; dấu `;` ở bản ghi chỉ ngăn cách hai lệnh. Dùng **ID thật** Q1/LAB1/CHECK1 trong TXT của bài đang học, giữ phần RECALL trống cho tới khi làm lượt sau. Nếu code dài, ghi file/hàm liên quan và đoạn nhỏ cần review; khi gửi AI ngoài máy, phải gửi nội dung file thật hoặc gói bàn giao. Đường dẫn đơn độc chỉ giúp AI đang có quyền đọc repo/lab.

CHECK1 là phần bạn đối chiếu, không là quyền tự ghi đã hoàn thành vào STATE. Được tra API khi tự kiểm; nếu expected khác actual, giữ cả hai và mô tả khác biệt, không thay expected để test xanh.

## Dùng dữ liệu mẫu đúng ngữ cảnh

Trong bài có fixture ghi `id1/id2`, đó là ID cố định **khi bạn tự seed fixture ấy**. Khi API/identity tự sinh ID, ghi ID thực server trả rồi dùng nó cho các bước sau; có thể đặt tên T1/T2 trong ghi chú, không giả định mọi lần tạo luôn có id1. Với bài kiểm nhiều case có mutation, chuẩn bị state đầu riêng hoặc reset đúng vùng fixture của bài, không để case trước âm thầm làm đổi kỳ vọng case sau.

Walkthrough là ví dụ đã giải; đề có thể thay thông điệp, tên domain hoặc quy tắc. Đọc mục “Đề bài cụ thể” trước khi copy mẫu. Kết quả mẫu khác dữ liệu đề không tự là lỗi chương trình: hãy đối chiếu input của từng bên trước. Chỉ dùng contract Tickets khi đề dẫn tới; booking/notes/Color là những lab nhỏ có quy tắc riêng.

## Dùng gợi ý và AI

Có thể đọc [_support/HINTS.md](_support/HINTS.md) khi cần. Ghi rõ đã tra API, nhận gợi ý khái niệm, được chỉ vị trí/cách sửa hay xem lời giải. Nếu đã được cung cấp logic, coi đó là bài luyện có hỗ trợ; ở buổi sau làm RECALL biến thể để có bằng chứng tự làm.

Không cần thuộc API. Tra tên hàm hợp lệ khác với nhờ AI làm toàn bộ phần tư duy đang luyện. Khi hỏi, nêu một điểm: “Tôi chưa hiểu vì sao biến này đổi”, “Giải thích thông báo lỗi này, chưa viết lại code”. Giải thích bằng tiếng Việt được chấp nhận; ngữ pháp tiếng Anh không làm mất kết quả kỹ thuật.

Đọc thêm [dùng AI để hiểu và kiểm chứng](knowledge/19-ai-assisted-development.md) khi cần prompt mẫu, cách review/refactor và giới hạn dữ liệu được chia sẻ.

## Khi nghỉ hoặc quên

Nếu muốn lưu, ghi điểm đang dở và điều cần làm tiếp. Lần trở lại, đọc STATE, nhắc bối cảnh và thử một thao tác quen thuộc; quên gì ôn đúng phần đó. Không làm lại toàn tuyến hoặc tự mở bài thi chẩn đoán.

Sau một cụm bài, người dạy chọn một việc mới và một việc cũ liên quan để ôn nhẹ. Trong giai đoạn frontend có thể ôn hàm Java hoặc query SQL nhỏ; không có số bài/tuần bắt buộc. RECALL là bài sau nghỉ, không yêu cầu phải chờ đủ số ngày.

## Phạm vi thực hành

Đọc bài không tự là quyền sửa source/DB cũ, cài tool, chạy dịch vụ, commit/push hay deploy. Khi thống nhất một vùng thực hành cho đợt, quyền đó giữ xuyên suốt, không hỏi lại từng lệnh đã nằm trong phạm vi. SQL có dữ liệu giả trong database lab riêng; lệnh reset phải chỉ đúng đích.

Nguồn tiếp tục: [catalog](CATALOG.md), [tiêu chí review](_support/GRADING_GUIDE.md), [môi trường](_support/ENVIRONMENT.md).
