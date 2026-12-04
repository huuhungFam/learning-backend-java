# Ngày 15 Login JWT và refresh

Phiên bản đề: workbook-1. Mã câu giữ nguyên khi chuyển AI. Bạn có thể làm từng phần rồi nộp chấm; phần trống chưa phải câu sai.

Điền [file trả lời ngày 15](../answers/day-15.txt). Khi cần AI, dùng [PROMPT](../PROMPT.md); khi cần giảng trực tiếp, yêu cầu hỏi một câu mỗi lượt.

## Mục tiêu

Phân biệt mật khẩu, access token, refresh token và vòng rotation.

## Chuẩn bị để hiểu bài

Mật khẩu được kiểm qua hash, không cần lưu raw password để so trực tiếp. Access token dùng gọi API được bảo vệ; refresh token dùng xin cặp mới. Rotation thu hồi refresh cũ trong transaction. Logout của repo thu hồi refresh; access đã cấp còn phụ thuộc hạn và trạng thái user. Tài khoản inactive vẫn có thể bị từ chối dù chữ ký JWT hợp lệ.

Tên kỹ thuật chưa rõ có thể tra [từ và ví dụ](../_support/08_MEMORY_AND_REVIEW.md). Ví dụ mở để học khác phần tự nhớ/kiểm độc lập; ghi hỗ trợ đã dùng.

## Tài liệu và source cần mở

- [AuthService.java](../../../02-springboot-mybatis/backend/src/main/java/com/learning/mybatis/auth/AuthService.java)

- [JwtFilter.java](../../../02-springboot-mybatis/backend/src/main/java/com/learning/mybatis/security/JwtFilter.java)

- [AuthIntegrationTest.java](../../../02-springboot-mybatis/backend/src/test/java/com/learning/mybatis/AuthIntegrationTest.java)

## Câu hỏi tự trả lời

### D15-Q01

Vẽ login so với request có Authorization: Bearer; ở mỗi luồng backend kiểm gì?

### D15-Q02

Vì sao DB lưu hash refresh thay vì raw refresh? Khi người học nộp log cần bỏ gì?

### D15-Q03

Hai request cùng refresh một token cũ: mô tả kết quả hợp lệ mong muốn và cơ chế phối hợp trong source.

### D15-Q04

Chữ ký access token còn hợp lệ nhưng user inactive: hãy theo JwtFilter để giải thích quyết định.

### D15-Q05

Một user active logout rồi dùng access token chưa hết hạn gọi API cần đăng nhập; hãy giải thích kết quả có thể xảy ra theo source.

## D15-LAB01 — Thực hành

Đọc AuthService/JwtFilter và tự vẽ login→access→refresh→rotation→logout. Trong fixture/test hoặc app local đã chốt, kiểm dùng refresh cũ sau rotation và hành vi access sau logout. Không nộp token/raw password. Ghi request theo tên biến tượng trưng, status/body, source quyết định và test/output thật; chưa chạy thì ghi rõ.

## Bằng chứng cần nộp

Sơ đồ hai luồng và bảng token/expiry/logout khớp source.

Nộp code/query ở file thật, lệnh và thư mục chạy, Expected viết trước, Actual sau khi chạy. Trong file TXT ghi đường dẫn tương đối và đoạn output ngắn đã bỏ secret; chưa chạy thì ghi rõ. Chỉ sửa source/ghi DB sau khi phạm vi được đồng ý. [Nơi đặt file code và cách chạy](../_support/PRACTICE_FILES.md).

## Cách dùng thời gian và ôn lại

Dùng 5–7 giờ theo [setup](../00_SETUP.md), gồm đọc/giải thích, tự làm, test/debug và nghỉ. Ngày kiểm mốc dùng phần thực hành cho bài kiểm, không cộng thêm một buổi. Q05 dùng ở cuối buổi hoặc lượt ôn; đóng ví dụ trước khi trả lời. Sau khi đọc phản hồi, tự sửa và ghi lần sửa ở đúng mã câu, giữ lại lần trả lời trước.

AI chấm theo [hướng dẫn chung](../_support/GRADING_GUIDE.md) và [tiêu chí theo mã câu](../_support/QUESTION_CRITERIA.md). Câu tương tác bổ sung chỉ hỏi khi cần kiểm chỗ còn mơ hồ; không thay đề chính giữa lần chấm. Ghi mốc học khi bạn yêu cầu lưu; không tự đánh dấu qua ngày vì đã mở file.

[Danh sách ngày](README.md) · [Kế hoạch](../_support/01_PLAN_30_DAYS.md) · [Hướng dẫn sử dụng](../README.md)
