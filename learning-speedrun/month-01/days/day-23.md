# Ngày 23 Lần theo lỗi mạng và Docker DNS

Phiên bản đề: workbook-1. Mã câu giữ nguyên khi chuyển AI. Bạn có thể làm từng phần rồi nộp chấm; phần trống chưa phải câu sai.

Điền [file trả lời ngày 23](../answers/day-23.txt). Khi cần AI, dùng [PROMPT](../PROMPT.md); khi cần giảng trực tiếp, yêu cầu hỏi một câu mỗi lượt.

## Mục tiêu

Tìm lỗi theo bằng chứng từ client tới app rồi DB, không sửa cấu hình mò.

## Chuẩn bị để hiểu bài

localhost luôn được hiểu từ nơi tiến trình gọi đang chạy. App trên host đi tới cổng host được publish; app trong Compose dùng DNS service và cổng container. Refused, connect timeout, read timeout và HTTP 5xx là bằng chứng khác nhau. Mỗi giả thuyết cần một bước kiểm có kết quả đủ để bác bỏ nó.

Tên kỹ thuật chưa rõ có thể tra [từ và ví dụ](../_support/08_MEMORY_AND_REVIEW.md). Ví dụ mở để học khác phần tự nhớ/kiểm độc lập; ghi hỗ trợ đã dùng.

## Tài liệu và source cần mở

- [04_NETWORK_LABS.md](../_support/04_NETWORK_LABS.md)

- [docker-compose.yml](../../../02-springboot-mybatis/backend/docker-compose.yml)

- [application.yml](../../../02-springboot-mybatis/backend/src/main/resources/application.yml)

## Câu hỏi tự trả lời

### D23-Q01

Đọc Compose MyBatis: từ host và từ container app, hãy ghi địa chỉ DB phù hợp cho từng nơi.

### D23-Q02

Trong container app, localhost đang chỉ đâu? Vì sao sửa mỗi số port chưa chắc tìm được container DB?

### D23-Q03

So connection refused, connect timeout và read timeout sau kết nối: mỗi loại gợi ý bước kiểm nào?

### D23-Q04

Proxy trả504 nhưng app log có request đang chờ DB: nêu một phép kiểm giúp thu hẹp nguyên nhân.

### D23-Q05

App trong container dùng localhost:5433 để tìm DB ở container khác; hãy giải thích địa chỉ đó đang trỏ về đâu.

## D23-LAB01 — Thực hành

Lập bảng ít nhất ba tình huống: host gọi DB qua localhost:5433, app trong Compose dùng postgres:5432, app trong Compose dùng localhost:5433. Với mỗi tình huống ghi dự đoán, config nguồn và kết quả thật nếu đã chạy Docker. Phân tích thêm tình huống giả định proxy trả HTTP 504 ở Q04; chưa chạy container thì ghi phân tích cấu hình, không tự điền output. Không đổi DB_URL hoặc bật/tắt dịch vụ khi chưa chốt.

## Bằng chứng cần nộp

Bảng chẩn đoán có nơi gọi, response/lỗi thật hoặc log được cấp.

Nộp code/query ở file thật, lệnh và thư mục chạy, Expected viết trước, Actual sau khi chạy. Trong file TXT ghi đường dẫn tương đối và đoạn output ngắn đã bỏ secret; chưa chạy thì ghi rõ. Chỉ sửa source/ghi DB sau khi phạm vi được đồng ý. [Nơi đặt file code và cách chạy](../_support/PRACTICE_FILES.md).

## Cách dùng thời gian và ôn lại

Dùng 5–7 giờ theo [setup](../00_SETUP.md), gồm đọc/giải thích, tự làm, test/debug và nghỉ. Ngày kiểm mốc dùng phần thực hành cho bài kiểm, không cộng thêm một buổi. Q05 dùng ở cuối buổi hoặc lượt ôn; đóng ví dụ trước khi trả lời. Sau khi đọc phản hồi, tự sửa và ghi lần sửa ở đúng mã câu, giữ lại lần trả lời trước.

AI chấm theo [hướng dẫn chung](../_support/GRADING_GUIDE.md) và [tiêu chí theo mã câu](../_support/QUESTION_CRITERIA.md). Câu tương tác bổ sung chỉ hỏi khi cần kiểm chỗ còn mơ hồ; không thay đề chính giữa lần chấm. Ghi mốc học khi bạn yêu cầu lưu; không tự đánh dấu qua ngày vì đã mở file.

[Danh sách ngày](README.md) · [Kế hoạch](../_support/01_PLAN_30_DAYS.md) · [Hướng dẫn sử dụng](../README.md)
