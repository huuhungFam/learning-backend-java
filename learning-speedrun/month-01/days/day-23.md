# Ngày 23 Lần theo lỗi mạng và Docker DNS

## Mục tiêu

Tìm lỗi theo bằng chứng từ client tới app rồi DB, không sửa cấu hình mò.

## Mở đúng tài liệu hoặc source

- [04_NETWORK_LABS.md](../../../learning-speedrun/month-01/04_NETWORK_LABS.md)
- [docker-compose.yml](../../../02-springboot-mybatis/backend/docker-compose.yml)
- [application.yml](../../../02-springboot-mybatis/backend/src/main/resources/application.yml)

## Thực hiện

1. Làm N04: đứng trên host và trong Compose, giải thích hai địa chỉ DB.
2. Phân tích refused/timeout/HTTP lỗi/CORS bằng log hoặc lab đã chốt.
3. Đề xuất đúng một bước kiểm tiếp cho mỗi giả thuyết và nêu cách bác bỏ.

Dùng năm giờ lõi trong [workflow](../00_SETUP_AND_DAILY_WORKFLOW.md); phần hai giờ thêm dành cho biến thể và ôn, không bắt buộc mở chủ đề mới.
Gia sư hỏi từng câu và chờ. Bài sửa file/DB chỉ thực hiện khi phạm vi đã được chốt.

## Bằng chứng để qua bài

Bảng chẩn đoán có nơi gọi, response/lỗi thật hoặc log được cấp.

Trước khi chạy, viết kết quả mong đợi (Expected). Sau khi chạy, ghi kết quả thực tế (Actual) rồi so sánh. Ghi rõ ai đã kiểm, hỗ trợ đã dùng và phần chưa xác minh. Chỉ đánh dấu đạt khi có bằng chứng làm được.

## Điểm nhớ sau lần tự thử

**Đứng ở đâu thì localhost ở đó.**

Đóng ví dụ rồi tự trả lời: App trong container dùng localhost:5433 để tìm DB ở container khác; hãy giải thích địa chỉ đó đang trỏ về đâu.

Nếu vừa được gợi ý, dùng tình huống khác sau quãng học để kiểm tự nhớ. Tra [ví dụ và cách ôn](../08_MEMORY_AND_REVIEW.md) khi cần, không đọc cả thư viện trước chẩn đoán.

## Kết thúc buổi

Thống nhất phần đã thể hiện, hỗ trợ đã dùng, chỗ còn yếu và bước tiếp. Khi yêu cầu lưu, cập nhật [STATE](../STATE.md) và nối [nhật ký](../SESSION_LOG.md). Không tự tạo điểm hoặc commit/push từ lệnh “tiếp tục”.

[Danh sách ngày](README.md) · [Kế hoạch](../01_PLAN_30_DAYS.md)
