# Ngày 17 Đơn hàng tiền và snapshot

Phiên bản đề: workbook-1. Mã câu giữ nguyên khi chuyển AI. Bạn có thể làm từng phần rồi nộp chấm; phần trống chưa phải câu sai.

Điền [file trả lời ngày 17](../answers/day-17.txt). Khi cần AI, dùng [PROMPT](../PROMPT.md); khi cần giảng trực tiếp, yêu cầu hỏi một câu mỗi lượt.

## Mục tiêu

Theo một đơn nhiều mặt hàng, hiểu giá lúc mua và cách tính tiền.

## Chuẩn bị để hiểu bài

Giá dòng đơn là dữ liệu lịch sử lúc đặt, không phải tham chiếu để luôn lấy giá Product mới. Backend tính tiền từ dữ liệu hợp lệ phía server và quantity, dùng BigDecimal. Java collection giúp kiểm ID trùng và chuẩn bị tập cần đọc; enum giữ tập trạng thái rõ ràng. Khi kiểm đơn cũ cần so snapshot và tổng, không chỉ nhìn giá catalog hiện tại.

Tên kỹ thuật chưa rõ có thể tra [từ và ví dụ](../_support/08_MEMORY_AND_REVIEW.md). Ví dụ mở để học khác phần tự nhớ/kiểm độc lập; ghi hỗ trợ đã dùng.

## Tài liệu và source cần mở

- [OrderService.java](../../../02-springboot-mybatis/backend/src/main/java/com/learning/mybatis/order/OrderService.java)

- [OrderRequest.java](../../../02-springboot-mybatis/backend/src/main/java/com/learning/mybatis/order/OrderRequest.java)

- [OrderIntegrationTest.java](../../../02-springboot-mybatis/backend/src/test/java/com/learning/mybatis/OrderIntegrationTest.java)

## Câu hỏi tự trả lời

### D17-Q01

Chỉ ra các nơi OrderService lấy productId, quantity và giá; trường nào không được tin từ client?

### D17-Q02

Đơn gồm 2 món giá 7.50 và 3 món giá 2.00: viết phép tính tiền bằng lời trước khi chạy.

### D17-Q03

Vì sao dùng new BigDecimal từ chuỗi thập phân phù hợp hơn khởi tạo từ một double đã xấp xỉ?

### D17-Q04

Repo xử lý productId trùng trong request đặt hàng thế nào? So với tự gộp số lượng thì contract khác gì?

### D17-Q05

Đặt hai cuốn sổ giá 8.00 rồi Product đổi giá thành 9.00; hãy giải thích đơn cũ phải lấy giá từ đâu khi tính tổng.

## D17-LAB01 — Thực hành

Dùng fixture/test riêng hoặc dữ liệu local đã chốt để tạo đơn nhiều item, tự tính tổng, đọc snapshot tên/giá. Sau đó đổi giá Product trong phạm vi đã đồng ý và GET đơn cũ bằng request mới. Nộp bảng trước/sau, assertion unitPrice/lineTotal/total và output thật. Không dùng DB có đơn cần giữ làm nơi thử tùy ý.

## Bằng chứng cần nộp

Tính tay/Actual tổng đơn và test snapshot.

Nộp code/query ở file thật, lệnh và thư mục chạy, Expected viết trước, Actual sau khi chạy. Trong file TXT ghi đường dẫn tương đối và đoạn output ngắn đã bỏ secret; chưa chạy thì ghi rõ. Chỉ sửa source/ghi DB sau khi phạm vi được đồng ý. [Nơi đặt file code và cách chạy](../_support/PRACTICE_FILES.md).

## Cách dùng thời gian và ôn lại

Dùng 5–7 giờ theo [setup](../00_SETUP.md), gồm đọc/giải thích, tự làm, test/debug và nghỉ. Ngày kiểm mốc dùng phần thực hành cho bài kiểm, không cộng thêm một buổi. Q05 dùng ở cuối buổi hoặc lượt ôn; đóng ví dụ trước khi trả lời. Sau khi đọc phản hồi, tự sửa và ghi lần sửa ở đúng mã câu, giữ lại lần trả lời trước.

AI chấm theo [hướng dẫn chung](../_support/GRADING_GUIDE.md) và [tiêu chí theo mã câu](../_support/QUESTION_CRITERIA.md). Câu tương tác bổ sung chỉ hỏi khi cần kiểm chỗ còn mơ hồ; không thay đề chính giữa lần chấm. Ghi mốc học khi bạn yêu cầu lưu; không tự đánh dấu qua ngày vì đã mở file.

[Danh sách ngày](README.md) · [Kế hoạch](../_support/01_PLAN_30_DAYS.md) · [Hướng dẫn sử dụng](../README.md)
