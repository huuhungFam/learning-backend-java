# Cách học, nộp bài và nghỉ mà không nợ tiến độ

## Một lượt học

Mở [bài đầu](lessons/S00-L01.md) hoặc chọn bài đang học trong [mục lục](CATALOG.md). Mỗi lượt tập trung một ý. Nếu đã quen, thử giải thích và làm bài trước, chỉ tra ví dụ ở bước chưa rõ. Nếu mới học, đọc phần kiến thức được liên kết rồi chạy ví dụ trong thư mục lab riêng.

| Trong đề và TXT | Việc cần làm |
| --- | --- |
| Q1 | Dự đoán trước khi chạy. Trả lời bằng tiếng Việt cũng được. |
| LAB1 | Thực hành với dữ liệu của đề. Ghi file, lệnh và kết quả thật. Bài thiết kế dùng sơ đồ hoặc bảng. |
| CHECK1 | So kết quả với yêu cầu. Nếu khác, giữ cả hai và chỉ ra bước đầu tiên khác dự đoán. |
| RECALL1 | Sau khi nghỉ, thử tình huống mới. Được tra cú pháp, tránh nhìn lại lời giải. |

60–90 phút là gợi ý. Bạn có thể dừng ngay sau khi chạy thành công ví dụ, ghi bước tiếp theo rồi quay lại hôm khác.

<a id="dich"></a>
## Đọc ký hiệu trên đề

**Tầng A/B/C/D** lần lượt là cốt lõi, củng cố, chuyên đề tự chọn và nâng cao tự chọn. [Chọn bài mở rộng](ROADMAP.md#mo-rong) khi cần. **Mốc A–H** cho biết dự án đang cần chức năng nào. Ví dụ S10-L06 thuộc tầng A, xây giao diện ở mốc D.

| Đích | Cách tự kiểm |
| --- | --- |
| G | Giải thích được cơ chế bằng ví dụ của mình. |
| H | Làm theo hướng dẫn, chỉ ra được từng bước có tác dụng gì. |
| T | Tự chọn cách làm, kiểm kết quả và áp dụng được vào biến thể sau nghỉ. |
| G/H | Giải thích là phần chính. Thực hành có hướng dẫn khi chọn lab đó. |
| H/T | Làm theo mẫu trước, tự kiểm bằng biến thể của cụm đã chọn sau. |

Nếu vừa xem lời giải, ghi lại phần được hỗ trợ. Bạn có thể chứng minh khả năng tự làm ở lần sau.

## Nộp phần đã làm

Mỗi bài có TXT tại `answers/`. Ghi dưới đúng ID Q1/LAB1/CHECK1/RECALL1; giữ phần chưa làm trống. Với code/SQL, nêu đường dẫn vùng thực hành đã được thống nhất và đoạn liên quan. Với lệnh chạy, ghi thư mục, lệnh, phiên bản và kết quả cần thiết; che bí mật.

Nếu chưa chạy, ghi “Chưa chạy vì …” và phần đã dự đoán. Có thể giữ nguyên dòng `Submission status: not submitted` trong mẫu, người chấm sẽ đọc nội dung đã điền.

Bạn có thể tự học nhiều bài rồi nhờ chấm một lượt. Ví dụ “Chấm phần tôi đã làm ở S00 và S01, giải thích lỗi theo từng bài, giữ nguyên TXT và code.” Muốn cập nhật [tiến độ](_support/STATE.md), thêm “và lưu tiến độ”. Nếu chưa lưu, dùng ghi chú cuối TXT gần nhất để nhớ chỗ dừng.

## Mẫu trình bày một bài đã chạy

Đây là ví dụ **DEMO**, không phải nội dung để điền vào bài S00 của bạn. Giả sử một bài khác yêu cầu in `Echo ready`; phần ghi nhận có thể ngắn như sau:

```text
DEMO-Q1:
Prediction: Một dòng Echo ready. Tôi cần compile lại sau khi sửa source.

DEMO-LAB1:
File: C:\CODING\vnpt-study-lab\java-console\EchoDemo.java
Working folder: C:\CODING\vnpt-study-lab\java-console
Commands:
  javac EchoDemo.java
  java EchoDemo
Actual output: Echo ready

DEMO-CHECK1:
Expected và actual giống nhau. Compile không báo lỗi, exit code 0.

Help used: Theo khung main của walkthrough; tra cách in một dòng.
Next unfinished step: Chưa làm biến thể sau nghỉ.
```

Chạy từng lệnh trong terminal. Khi gửi AI ngoài máy, đính kèm nội dung liên quan hoặc [gói bàn giao](_support/HANDOFF.md) và source lab cần xem. Đường dẫn trên máy bạn chỉ hữu ích nếu người chấm có quyền đọc thư mục đó.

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
