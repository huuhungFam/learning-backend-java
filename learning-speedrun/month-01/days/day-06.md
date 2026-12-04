# Ngày 06 HTTP DNS TCP TLS và cổng

Phiên bản đề: workbook-1. Mã câu giữ nguyên khi chuyển AI. Bạn có thể làm từng phần rồi nộp chấm; phần trống chưa phải câu sai.

Điền [file trả lời ngày 06](../answers/day-06.txt). Khi cần AI, dùng [PROMPT](../PROMPT.md); khi cần giảng trực tiếp, yêu cầu hỏi một câu mỗi lượt.

## Mục tiêu

Biết request dừng ở tầng nào trước khi quy lỗi cho code Java.

## Chuẩn bị để hiểu bài

URL gồm scheme, host, port và path. DNS thường giúp tìm địa chỉ từ tên host; localhost không nhất thiết phải hỏi DNS ra mạng. TCP kết nối tới dịch vụ; HTTPS bổ sung TLS. Nhận HTTP 404 khác với chưa kết nối được tới cổng. Tháng này phân tích luồng HTTP local và nhận biết HTTP/3 có cơ chế truyền khác, không học thuộc mọi giao thức.

Tên kỹ thuật chưa rõ có thể tra [từ và ví dụ](../_support/08_MEMORY_AND_REVIEW.md). Ví dụ mở để học khác phần tự nhớ/kiểm độc lập; ghi hỗ trợ đã dùng.

## Tài liệu và source cần mở

- [04_NETWORK_LABS.md](../_support/04_NETWORK_LABS.md)

- [docker-compose.yml](../../../02-springboot-mybatis/backend/docker-compose.yml)

## Câu hỏi tự trả lời

### D06-Q01

Tách http://localhost:8081/api/v1/categories?page=2 thành scheme/host/port/path/query; phần nào controller dùng làm input?

### D06-Q02

Vì sao localhost và một domain công khai có thể khác nhau ở bước phân giải địa chỉ?

### D06-Q03

So connection refused với HTTP 401 và 404: mỗi kết quả cho biết request đã tới tầng nào?

### D06-Q04

TLS bảo vệ điều gì khi dùng HTTPS? Vì sao cổng mở chưa chứng minh API trả đúng dữ liệu?

### D06-Q05

curl nhận HTTP 404 từ đúng cổng 8081; em sẽ kiểm điều gì tiếp theo?

## D06-LAB01 — Thực hành

Làm N01/N02 trong hướng dẫn mạng: Test-NetConnection localhost:8081, rồi curl.exe -i health và GET categories nếu app đã được chốt chạy. Ghi status/header/body hoặc lỗi thật. Nếu chưa chạy app, phân tích tình huống giả định A: connection refused; B: có HTTP 404 từ server. Lập bảng nơi gọi, bằng chứng đã có và một bước kiểm tiếp; ghi rõ giả định khác đo thực.

## Bằng chứng cần nộp

Một sơ đồ client -> app -> DB và hai bảng chẩn đoán có giới hạn bằng chứng.

Nộp code/query ở file thật, lệnh và thư mục chạy, Expected viết trước, Actual sau khi chạy. Trong file TXT ghi đường dẫn tương đối và đoạn output ngắn đã bỏ secret; chưa chạy thì ghi rõ. Chỉ sửa source/ghi DB sau khi phạm vi được đồng ý. [Nơi đặt file code và cách chạy](../_support/PRACTICE_FILES.md).

## Cách dùng thời gian và ôn lại

Dùng 5–7 giờ theo [setup](../00_SETUP.md), gồm đọc/giải thích, tự làm, test/debug và nghỉ. Ngày kiểm mốc dùng phần thực hành cho bài kiểm, không cộng thêm một buổi. Q05 dùng ở cuối buổi hoặc lượt ôn; đóng ví dụ trước khi trả lời. Sau khi đọc phản hồi, tự sửa và ghi lần sửa ở đúng mã câu, giữ lại lần trả lời trước.

AI chấm theo [hướng dẫn chung](../_support/GRADING_GUIDE.md) và [tiêu chí theo mã câu](../_support/QUESTION_CRITERIA.md). Câu tương tác bổ sung chỉ hỏi khi cần kiểm chỗ còn mơ hồ; không thay đề chính giữa lần chấm. Ghi mốc học khi bạn yêu cầu lưu; không tự đánh dấu qua ngày vì đã mở file.

[Danh sách ngày](README.md) · [Kế hoạch](../_support/01_PLAN_30_DAYS.md) · [Hướng dẫn sử dụng](../README.md)
