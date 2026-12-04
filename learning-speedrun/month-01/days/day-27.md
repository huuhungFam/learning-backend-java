# Ngày 27 Bàn giao Git Docker CI và README

Phiên bản đề: workbook-1. Mã câu giữ nguyên khi chuyển AI. Bạn có thể làm từng phần rồi nộp chấm; phần trống chưa phải câu sai.

Điền [file trả lời ngày 27](../answers/day-27.txt). Khi cần AI, dùng [PROMPT](../PROMPT.md); khi cần giảng trực tiếp, yêu cầu hỏi một câu mỗi lượt.

## Mục tiêu

Người khác chạy lại được phần bạn làm và hiểu giới hạn hiện tại.

## Chuẩn bị để hiểu bài

Bàn giao là người khác tái hiện được từ README, cấu hình và commit phù hợp. Git diff cho biết thay đổi; commit ghi một mốc; push chỉ gửi commit lên remote. CI chạy theo sự kiện được cấu hình, không theo mong muốn. Không ghi CI xanh nếu chỉ thấy local test xanh hoặc chưa có workflow run.

Tên kỹ thuật chưa rõ có thể tra [từ và ví dụ](../_support/08_MEMORY_AND_REVIEW.md). Ví dụ mở để học khác phần tự nhớ/kiểm độc lập; ghi hỗ trợ đã dùng.

## Tài liệu và source cần mở

- [Contract ngày 25](../answers/day-25.txt) và [bài triển khai còn dở ngày 26](../answers/day-26.txt).

- [05_PROJECT_AND_PORTFOLIO.md](../_support/05_PROJECT_AND_PORTFOLIO.md)

- [backend-ci.yml](../../../.github/workflows/backend-ci.yml)

- [Dockerfile](../../../02-springboot-mybatis/backend/Dockerfile)

- [Git và phạm vi thay đổi](../_support/references/GIT_WORKFLOW.md)

## Câu hỏi tự trả lời

### D27-Q01

Chọn đúng JDK, DB, thư mục và lệnh từ README phần bạn làm để người khác chạy lại.

### D27-Q02

Giải thích diff, staged change, commit và push bằng một thay đổi nhỏ của module Supplier.

### D27-Q03

Đọc backend-ci.yml: sự kiện nào chạy workflow và tại sao chỉ push nhánh codex có thể chưa có run?

### D27-Q04

So địa chỉ DB khi chạy app từ host với chạy image trong Compose; README cần ghi rõ gì?

### D27-Q05

Dựa vào workflow hiện có, hãy dự đoán điều xảy ra khi chỉ push nhánh học mà chưa mở pull request.

## D27-LAB01 — Thực hành

Sửa phần thiếu ngày 26 trong phạm vi đã đồng ý, chạy hồi quy phù hợp rồi hoàn thiện README cho Supplier: mục tiêu, phần tham khảo, schema/migration, cấu hình, API, lỗi, test/output và giới hạn. Tập demo 10–15 phút một luồng và một lỗi. Review diff trước commit; chỉ commit/push khi được đồng ý. Nộp README/demo notes và output thực, không deploy public mặc định.

## Bằng chứng cần nộp

README tái hiện, diff và demo; không báo CI pass nếu chưa có run thật.

Nộp code/query ở file thật, lệnh và thư mục chạy, Expected viết trước, Actual sau khi chạy. Trong file TXT ghi đường dẫn tương đối và đoạn output ngắn đã bỏ secret; chưa chạy thì ghi rõ. Chỉ sửa source/ghi DB sau khi phạm vi được đồng ý. [Nơi đặt file code và cách chạy](../_support/PRACTICE_FILES.md).

## Cách dùng thời gian và ôn lại

Dùng 5–7 giờ theo [setup](../00_SETUP.md), gồm đọc/giải thích, tự làm, test/debug và nghỉ. Ngày kiểm mốc dùng phần thực hành cho bài kiểm, không cộng thêm một buổi. Q05 dùng ở cuối buổi hoặc lượt ôn; đóng ví dụ trước khi trả lời. Sau khi đọc phản hồi, tự sửa và ghi lần sửa ở đúng mã câu, giữ lại lần trả lời trước.

AI chấm theo [hướng dẫn chung](../_support/GRADING_GUIDE.md) và [tiêu chí theo mã câu](../_support/QUESTION_CRITERIA.md). Câu tương tác bổ sung chỉ hỏi khi cần kiểm chỗ còn mơ hồ; không thay đề chính giữa lần chấm. Ghi mốc học khi bạn yêu cầu lưu; không tự đánh dấu qua ngày vì đã mở file.

[Danh sách ngày](README.md) · [Kế hoạch](../_support/01_PLAN_30_DAYS.md) · [Hướng dẫn sử dụng](../README.md)
