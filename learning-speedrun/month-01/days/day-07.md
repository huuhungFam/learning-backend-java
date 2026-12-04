# Ngày 07 Kiểm mốc nền Java SQL và HTTP

Phiên bản đề: workbook-1. Mã câu giữ nguyên khi chuyển AI. Bạn có thể làm từng phần rồi nộp chấm; phần trống chưa phải câu sai.

Điền [file trả lời ngày 07](../answers/day-07.txt). Khi cần AI, dùng [PROMPT](../PROMPT.md); khi cần giảng trực tiếp, yêu cầu hỏi một câu mỗi lượt.

## Mục tiêu

Tự giải một tình huống khác ví dụ tuần đầu và xác định nền cần bù.

## Chuẩn bị để hiểu bài

Đây là mốc kiểm nền: tự làm trước, dùng tiêu chí chấm để tìm phần cần bù. Được tra cú pháp nhưng phải ghi nếu đã nhận gợi ý logic. Dữ liệu của bài kiểm khác phần minh họa; nếu đã được hướng dẫn đúng bài này thì đề nghị biến thể tương đương và lưu đặc tả. Cuối buổi dành thời gian sửa lỗi, không đổi điểm vì hết lịch.

Tên kỹ thuật chưa rõ có thể tra [từ và ví dụ](../_support/08_MEMORY_AND_REVIEW.md). Ví dụ mở để học khác phần tự nhớ/kiểm độc lập; ghi hỗ trợ đã dùng.

## Tài liệu và source cần mở

- [02_SKILL_MAP_AND_GATES.md](../_support/02_SKILL_MAP_AND_GATES.md)

- [03_DATABASE_LABS.md](../_support/03_DATABASE_LABS.md)

## Câu hỏi tự trả lời

### D07-Q01

Với List/Map/Set, hãy chọn cấu trúc cho hàm lọc số dương khác nhau nhưng giữ lần xuất hiện đầu tiên.

### D07-Q02

Khách có 2 đơn, mỗi đơn 2 item: giải thích vì sao COUNT sau JOIN có thể không bằng số đơn.

### D07-Q03

Trong quan hệ Order–Detail, PK/FK bảo vệ điều gì khi xóa hoặc thêm dòng sai?

### D07-Q04

Một client nhận HTTP 403 từ API: bước kiểm tiếp nào phù hợp hơn kiểm DNS, và vì sao?

### D07-Q05

Bài Java ra kết quả đúng nhưng phải chép logic từ mẫu; em sẽ ghi mức hỗ trợ cho bài đó thế nào?

## D07-LAB01 — Thực hành

Java: tự viết hàm nhận List<Integer>, trả các số >0 khác nhau theo thứ tự đầu tiên; bỏ phần tử null, list null ném IllegalArgumentException, không sửa input. Kiểm [3,-2,3,0,5,null,1], rỗng và null. SQL trên fixture: (1) mọi Category với số Product active và tổng stock của các Product đó, kể cả nhóm 0; (2) mọi Customer với tổng số đơn mọi trạng thái, không nhân theo item. Giải thích thêm tình huống giả định: curl nhận HTTP 404 trong khi cổng 8081 kết nối được. Nộp Java/SQL/output và tự đánh giá phần có hỗ trợ.

## Bằng chứng cần nộp

Bằng chứng mốc 7, không điền điểm từ tự báo hoặc giờ đã học.

Nộp code/query ở file thật, lệnh và thư mục chạy, Expected viết trước, Actual sau khi chạy. Trong file TXT ghi đường dẫn tương đối và đoạn output ngắn đã bỏ secret; chưa chạy thì ghi rõ. Chỉ sửa source/ghi DB sau khi phạm vi được đồng ý. [Nơi đặt file code và cách chạy](../_support/PRACTICE_FILES.md).

## Cách dùng thời gian và ôn lại

Dùng 5–7 giờ theo [setup](../00_SETUP.md), gồm đọc/giải thích, tự làm, test/debug và nghỉ. Ngày kiểm mốc dùng phần thực hành cho bài kiểm, không cộng thêm một buổi. Q05 dùng ở cuối buổi hoặc lượt ôn; đóng ví dụ trước khi trả lời. Sau khi đọc phản hồi, tự sửa và ghi lần sửa ở đúng mã câu, giữ lại lần trả lời trước.

AI chấm theo [hướng dẫn chung](../_support/GRADING_GUIDE.md) và [tiêu chí theo mã câu](../_support/QUESTION_CRITERIA.md). Câu tương tác bổ sung chỉ hỏi khi cần kiểm chỗ còn mơ hồ; không thay đề chính giữa lần chấm. Ghi mốc học khi bạn yêu cầu lưu; không tự đánh dấu qua ngày vì đã mở file.

[Danh sách ngày](README.md) · [Kế hoạch](../_support/01_PLAN_30_DAYS.md) · [Hướng dẫn sử dụng](../README.md)
