# Ngày 25 Thiết kế module Supplier tự làm

Phiên bản đề: workbook-1. Mã câu giữ nguyên khi chuyển AI. Bạn có thể làm từng phần rồi nộp chấm; phần trống chưa phải câu sai.

Điền [file trả lời ngày 25](../answers/day-25.txt). Khi cần AI, dùng [PROMPT](../PROMPT.md); khi cần giảng trực tiếp, yêu cầu hỏi một câu mỗi lượt.

## Mục tiêu

Chốt yêu cầu, database và API trước khi viết nhiều file.

## Chuẩn bị để hiểu bài

Trước module mới cần chốt contract đủ để người khác kiểm đúng sai. Một lát cắt nhỏ như tạo rồi đọc lại giúp kiểm đường đi từ HTTP tới DB sớm. Quyền, lỗi trùng mã, dữ liệu bị ẩn và pagination đều là nghiệp vụ phải quyết định. Thiết kế trên giấy chưa chứng minh feature đã chạy.

Tên kỹ thuật chưa rõ có thể tra [từ và ví dụ](../_support/08_MEMORY_AND_REVIEW.md). Ví dụ mở để học khác phần tự nhớ/kiểm độc lập; ghi hỗ trợ đã dùng.

## Tài liệu và source cần mở

- [05_PROJECT_AND_PORTFOLIO.md](../_support/05_PROJECT_AND_PORTFOLIO.md)

- [03_PROJECT_BUILD_ORDER.md](../../../02-springboot-mybatis/documents/03_PROJECT_BUILD_ORDER.md)

## Câu hỏi tự trả lời

### D25-Q01

Với Supplier, đề xuất bảng field và PK/UNIQUE/NOT NULL phù hợp mã duy nhất, tên bắt buộc và contact tùy chọn.

### D25-Q02

Hãy viết bảng input/output/lỗi/quyền cho tạo và GET Supplier theo đặc tả LAB01.

### D25-Q03

List và COUNT cần cùng các điều kiện nào khi có keyword và active?

### D25-Q04

Chia module thành luồng ngày 25, phần hoàn thiện ngày 26 và bàn giao ngày 27 để giảm rủi ro thế nào?

### D25-Q05

Đặc tả Supplier yêu cầu mã duy nhất; hãy giải thích nơi cần bảo đảm điều đó khi hai request cùng tạo một mã.

## D25-LAB01 — Thực hành

Chốt module Supplier theo đặc tả ở hướng dẫn project: code duy nhất, name bắt buộc, contact tùy chọn, active/soft delete, search/page; bài lõi chưa gắn Product. Viết ERD, request-response/error, quyền và test plan cho tạo/đọc/sửa/ẩn/trùng/blank/page. Ghi danh sách file/migration mới và được đồng ý phạm vi trước khi tự làm tạo→GET theo ID. Nếu chưa code chỉ nộp thiết kế, không đánh dấu feature xong.

## Bằng chứng cần nộp

Đặc tả đủ để review; nếu đã code, nộp bằng chứng create -> GET. Đặc tả hoặc khung file riêng không tính là feature hoàn chỉnh.

Nộp code/query ở file thật, lệnh và thư mục chạy, Expected viết trước, Actual sau khi chạy. Trong file TXT ghi đường dẫn tương đối và đoạn output ngắn đã bỏ secret; chưa chạy thì ghi rõ. Chỉ sửa source/ghi DB sau khi phạm vi được đồng ý. [Nơi đặt file code và cách chạy](../_support/PRACTICE_FILES.md).

## Cách dùng thời gian và ôn lại

Dùng 5–7 giờ theo [setup](../00_SETUP.md), gồm đọc/giải thích, tự làm, test/debug và nghỉ. Ngày kiểm mốc dùng phần thực hành cho bài kiểm, không cộng thêm một buổi. Q05 dùng ở cuối buổi hoặc lượt ôn; đóng ví dụ trước khi trả lời. Sau khi đọc phản hồi, tự sửa và ghi lần sửa ở đúng mã câu, giữ lại lần trả lời trước.

AI chấm theo [hướng dẫn chung](../_support/GRADING_GUIDE.md) và [tiêu chí theo mã câu](../_support/QUESTION_CRITERIA.md). Câu tương tác bổ sung chỉ hỏi khi cần kiểm chỗ còn mơ hồ; không thay đề chính giữa lần chấm. Ghi mốc học khi bạn yêu cầu lưu; không tự đánh dấu qua ngày vì đã mở file.

[Danh sách ngày](README.md) · [Kế hoạch](../_support/01_PLAN_30_DAYS.md) · [Hướng dẫn sử dụng](../README.md)
