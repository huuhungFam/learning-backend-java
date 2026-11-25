# Bản đồ kỹ năng và tiêu chí đánh giá

## Ý nghĩa mức

| Mức | Bằng chứng cần có |
| --- | --- |
| Chưa đánh giá | Chưa có bài kiểm tra; không đồng nghĩa mức 0 |
| 0 | Qua kiểm tra cho thấy chưa nhận biết khái niệm |
| 1 | Nhận biết tên và vai trò cơ bản |
| 2 | Theo được ví dụ có hướng dẫn, giải thích một phần |
| 3 | Làm được tình huống quen thuộc khi có gợi ý |
| 4 | Tự triển khai, giải thích và kiểm chứng tình huống mới trong phạm vi |
| 5 | Dạy lại rõ ràng và xử lý trường hợp biên/phản ví dụ |

Nâng mức cần hai kiểm tra độc lập, ít nhất một lần tự nhớ lại sau khoảng khác. Một câu trắc nghiệm đúng hoặc một lần chạy test xanh không đủ cho mức 4.

## Kỹ năng của đợt học

| ID | Kỹ năng | Mục tiêu | Bằng chứng gợi ý |
| --- | --- | --- | --- |
| JAVA | Java đọc và viết code | 4 | Tự dựng DTO/method và giải thích object/null/exception |
| HTTP | HTTP, DTO, validation, lỗi | 4 | Dự đoán và kiểm API hợp lệ/sai input |
| SPRING | DI và luồng controller/service | 4 | Theo request và giải thích dependency/proxy liên quan |
| SQL | SQL, ràng buộc, JOIN, phân trang | 4 | Tự viết query với COUNT/filter khớp |
| MYBATIS | Mapper, XML và mapping | 4 | Thay đổi Java/XML và chứng minh round trip |
| AUTH | Xác thực, phân quyền, ownership | 4 | Kiểm cả đúng quyền, sai quyền và khác chủ |
| TX | Order, rollback, lock và trạng thái | 4 | Bài rollback và giải thích cạnh tranh/idempotency |
| TEST | Kiểm thử và debug | 4 | Tự viết test phát hiện lỗi thực, đọc nguyên nhân fail |
| JPA | Đối chiếu JPA trong module đã học | 3 | Theo entity/repository và so cơ chế lưu/fetch |
| DELIVERY | Git, cấu hình và bàn giao | 4 | Diff đúng phạm vi, hướng dẫn chạy và bằng chứng kiểm tra |

Mục tiêu là kế hoạch, không phải điểm hiện tại. Mỗi mức gắn với **phạm vi đã kiểm**, ví dụ MYBATIS/CRUD Category hoặc TX/rollback Order; mức 4 ở một lát cắt không đại diện mọi bài trong framework. Mục tiêu JPA có thể nâng ở một CRUD cụ thể nếu đã chứng minh độc lập.

## Ghi bằng chứng

Mỗi lần kiểm tra ghi: ngày học, kỹ năng, tình huống, câu trả lời/kết quả, mức hỗ trợ và nơi xem output. Ví dụ mã bằng chứng `D04-CRUD-01`. Không ghi rằng test đã được AI chạy nếu chỉ nhận ảnh/log từ người học.

Không lấy trung bình mọi kỹ năng để che một lỗ hổng cốt lõi. Khi báo tiến độ, nêu riêng phần đạt, chưa đạt và chưa kiểm tra. Khi ôn sai, hỏi thêm tình huống tương đương để phân biệt quên tạm thời, đọc nhầm và hiểu sai cơ chế. Chỉ hạ mức khi bằng chứng mới cho thấy không còn đáp ứng tiêu chí, ghi rõ phần thay đổi. Tra cú pháp/API được ghi riêng với gợi ý logic; đọc lời giải ngay trước khi trả lời không tính là tự nhớ.
