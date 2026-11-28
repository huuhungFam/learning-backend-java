# Ngày 06 HTTP DNS TCP TLS và cổng

## Mục tiêu

Biết request dừng ở tầng nào trước khi quy lỗi cho code Java.

## Mở đúng tài liệu hoặc source

- [04_NETWORK_LABS.md](../../../learning-speedrun/month-01/04_NETWORK_LABS.md)
- [docker-compose.yml](../../../02-springboot-mybatis/backend/docker-compose.yml)

## Thực hiện

1. Tách scheme/host/port/path của URL MyBatis; giải thích DNS và trường hợp localhost.
2. Làm N01/N02: kiểm cổng và HTTP trên môi trường đã chốt, hoặc phân tích log mẫu nếu app chưa chạy.
3. Phân biệt lỗi kết nối với 401/404; nêu TLS bảo vệ gì mà không cần triển khai chứng chỉ.

Dùng năm giờ lõi trong [workflow](../00_SETUP_AND_DAILY_WORKFLOW.md); phần hai giờ thêm dành cho biến thể và ôn, không bắt buộc mở chủ đề mới.
Gia sư hỏi từng câu và chờ. Bài sửa file/DB chỉ thực hiện khi phạm vi đã được chốt.

## Bằng chứng để qua bài

Một sơ đồ client -> app -> DB và hai bảng chẩn đoán có giới hạn bằng chứng.

Trước khi chạy, viết kết quả mong đợi (Expected). Sau khi chạy, ghi kết quả thực tế (Actual) rồi so sánh. Ghi rõ ai đã kiểm, hỗ trợ đã dùng và phần chưa xác minh. Chỉ đánh dấu đạt khi có bằng chứng làm được.

## Điểm nhớ sau lần tự thử

**Đúng nhà, đúng cửa rồi mới đọc phiếu.**

Đóng ví dụ rồi tự trả lời: curl nhận HTTP 404 từ đúng cổng 8081; em sẽ kiểm điều gì tiếp theo?

Nếu vừa được gợi ý, dùng tình huống khác sau quãng học để kiểm tự nhớ. Tra [ví dụ và cách ôn](../08_MEMORY_AND_REVIEW.md) khi cần, không đọc cả thư viện trước chẩn đoán.

## Kết thúc buổi

Thống nhất phần đã thể hiện, hỗ trợ đã dùng, chỗ còn yếu và bước tiếp. Khi yêu cầu lưu, cập nhật [STATE](../STATE.md) và nối [nhật ký](../SESSION_LOG.md). Không tự tạo điểm hoặc commit/push từ lệnh “tiếp tục”.

[Danh sách ngày](README.md) · [Kế hoạch](../01_PLAN_30_DAYS.md)
