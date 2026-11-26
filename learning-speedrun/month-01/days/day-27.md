# Ngày 27 Bàn giao Git Docker CI và README

## Mục tiêu

Người khác chạy lại được phần bạn làm và hiểu giới hạn hiện tại.

## Mở đúng tài liệu hoặc source

- [05_PROJECT_AND_PORTFOLIO.md](../../../learning-speedrun/month-01/05_PROJECT_AND_PORTFOLIO.md)
- [backend-ci.yml](../../../.github/workflows/backend-ci.yml)
- [Dockerfile](../../../02-springboot-mybatis/backend/Dockerfile)
- [07_GIT_AND_APPROVAL.md](../../../learning-speedrun/07_GIT_AND_APPROVAL.md)

## Thực hiện

1. Hoàn thiện README, cấu hình và lệnh test; phân biệt app/DB trên host với container.
2. Đọc CI đang có: push main/master và pull_request, không mặc định branch học tự có run.
3. Review diff, commit/push trong phạm vi đã được đồng ý và tập demo 10–15 phút.

Dùng năm giờ lõi trong [workflow](../00_SETUP_AND_DAILY_WORKFLOW.md); phần hai giờ thêm dành cho biến thể và ôn, không bắt buộc mở chủ đề mới.
Gia sư hỏi từng câu và chờ. Bài sửa file/DB chỉ thực hiện khi phạm vi đã được chốt.

## Bằng chứng để qua bài

README tái hiện, diff và demo; không báo CI pass nếu chưa có run thật.

Ghi dự đoán trước khi chạy và Expected/Actual sau khi chạy. Phân biệt AI trực tiếp kiểm, người học cung cấp output và phần chưa xác minh. Không đánh dấu đạt chỉ vì đã đọc hoặc bị hết giờ.

## Điểm nhớ sau lần tự thử

**Bàn giao là người khác làm lại được.**

Đóng ví dụ rồi tự trả lời: Push branch học hiện có tự kích hoạt workflow này không?

Nếu vừa được gợi ý, dùng tình huống khác sau quãng học để kiểm tự nhớ. Tra [ví dụ và cách ôn](../08_MEMORY_AND_REVIEW.md) khi cần, không đọc cả thư viện trước chẩn đoán.

## Kết thúc buổi

Thống nhất phần đã thể hiện, hỗ trợ đã dùng, chỗ còn yếu và bước tiếp. Khi yêu cầu lưu, cập nhật [STATE](../STATE.md) và nối [nhật ký](../SESSION_LOG.md). Không tự tạo điểm hoặc commit/push từ lệnh “tiếp tục”.

[Danh sách ngày](README.md) · [Kế hoạch](../01_PLAN_30_DAYS.md)
