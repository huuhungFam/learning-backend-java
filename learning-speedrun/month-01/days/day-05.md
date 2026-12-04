# Ngày 05 Thiết kế bảng và ràng buộc

Phiên bản đề: workbook-1. Mã câu giữ nguyên khi chuyển AI. Bạn có thể làm từng phần rồi nộp chấm; phần trống chưa phải câu sai.

Điền [file trả lời ngày 05](../answers/day-05.txt). Khi cần AI, dùng [PROMPT](../PROMPT.md); khi cần giảng trực tiếp, yêu cầu hỏi một câu mỗi lượt.

## Mục tiêu

Vẽ được quan hệ, chọn PK/FK/UNIQUE/CHECK và tránh lặp dữ liệu gây khó cập nhật.

## Chuẩn bị để hiểu bài

PK nhận diện một dòng, FK giữ tham chiếu hợp lệ, UNIQUE ngăn trùng và CHECK kiểm điều kiện dữ liệu. NOT NULL xử lý dữ liệu thiếu, không thay bằng UNIQUE. Tách bảng theo quan hệ giúp tránh cập nhật nhiều bản sao cùng thông tin. Validation API và ràng buộc DB là hai lớp bảo vệ; hai request đồng thời có thể vượt qua cùng một lượt kiểm trong Java.

Tên kỹ thuật chưa rõ có thể tra [từ và ví dụ](../_support/08_MEMORY_AND_REVIEW.md). Ví dụ mở để học khác phần tự nhớ/kiểm độc lập; ghi hỗ trợ đã dùng.

## Tài liệu và source cần mở

- [V2__add_sales_schema.sql](../../../02-springboot-mybatis/backend/src/main/resources/db/migration/V2__add_sales_schema.sql)

- [03_DATABASE_LABS.md](../_support/03_DATABASE_LABS.md)

## Câu hỏi tự trả lời

### D05-Q01

Vẽ quan hệ User–Customer–Order–Detail–Product từ schema: bên nào một/nhiều và FK nào được phép thiếu?

### D05-Q02

Phân biệt ID kỹ thuật của Supplier với mã nghiệp vụ SUP-01. Tại sao hai cột có thể cùng cần thiết?

### D05-Q03

Nếu copy tên/contact Supplier vào mọi Product, đổi contact có rủi ro gì? Trường hợp giá snapshot đơn hàng có mục đích khác thế nào?

### D05-Q04

Nêu lỗi dữ liệu mà FK, UNIQUE, CHECK và NOT NULL lần lượt ngăn; validation API còn vai trò gì?

### D05-Q05

Hai request đồng thời cùng tạo mã Supplier SUP-01; hãy nêu rủi ro nếu chỉ kiểm mã trùng trong Java trước INSERT.

## D05-LAB01 — Thực hành

Thiết kế Supplier trên giấy với id, code duy nhất, name bắt buộc, contact tùy chọn và active. Bài lõi chưa nối Product. Sau khi chốt phiên lab ghi thử, dùng bảng tạm riêng để kiểm mã trùng/name NULL; dùng fixture lab kiểm Product giá âm/FK không tồn tại và item quantity=0. Ghi câu lệnh, lỗi thật và cách tiếp tục sau transaction lỗi. Chưa tạo migration backend trong ngày này.

## Bằng chứng cần nộp

ERD, lý do tách bảng và bảng lỗi constraint có output thực.

Nộp code/query ở file thật, lệnh và thư mục chạy, Expected viết trước, Actual sau khi chạy. Trong file TXT ghi đường dẫn tương đối và đoạn output ngắn đã bỏ secret; chưa chạy thì ghi rõ. Chỉ sửa source/ghi DB sau khi phạm vi được đồng ý. [Nơi đặt file code và cách chạy](../_support/PRACTICE_FILES.md).

## Cách dùng thời gian và ôn lại

Dùng 5–7 giờ theo [setup](../00_SETUP.md), gồm đọc/giải thích, tự làm, test/debug và nghỉ. Ngày kiểm mốc dùng phần thực hành cho bài kiểm, không cộng thêm một buổi. Q05 dùng ở cuối buổi hoặc lượt ôn; đóng ví dụ trước khi trả lời. Sau khi đọc phản hồi, tự sửa và ghi lần sửa ở đúng mã câu, giữ lại lần trả lời trước.

AI chấm theo [hướng dẫn chung](../_support/GRADING_GUIDE.md) và [tiêu chí theo mã câu](../_support/QUESTION_CRITERIA.md). Câu tương tác bổ sung chỉ hỏi khi cần kiểm chỗ còn mơ hồ; không thay đề chính giữa lần chấm. Ghi mốc học khi bạn yêu cầu lưu; không tự đánh dấu qua ngày vì đã mở file.

[Danh sách ngày](README.md) · [Kế hoạch](../_support/01_PLAN_30_DAYS.md) · [Hướng dẫn sử dụng](../README.md)
