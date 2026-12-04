# Ngày 14 Kiểm mốc một task MyBatis nhỏ

Phiên bản đề: workbook-1. Mã câu giữ nguyên khi chuyển AI. Bạn có thể làm từng phần rồi nộp chấm; phần trống chưa phải câu sai.

Điền [file trả lời ngày 14](../answers/day-14.txt). Khi cần AI, dùng [PROMPT](../PROMPT.md); khi cần giảng trực tiếp, yêu cầu hỏi một câu mỗi lượt.

## Mục tiêu

Tự thực hiện một yêu cầu nhỏ (ticket), từ đặc tả input/output/lỗi/quyền tới test.

## Chuẩn bị để hiểu bài

Mốc này kiểm khả năng tự hoàn thành một thay đổi nhỏ từ contract tới test. Được tra tài liệu API nhưng phải tự chọn logic. Giữ phạm vi hẹp để có thời gian kiểm dữ liệu, validation và quyền. Bài đã được AI viết hộ chỉ là luyện có hỗ trợ; khi cần kiểm độc lập hãy dùng biến thể được ghi lại trước khi làm.

Tên kỹ thuật chưa rõ có thể tra [từ và ví dụ](../_support/08_MEMORY_AND_REVIEW.md). Ví dụ mở để học khác phần tự nhớ/kiểm độc lập; ghi hỗ trợ đã dùng.

## Tài liệu và source cần mở

- [02_SKILL_MAP_AND_GATES.md](../_support/02_SKILL_MAP_AND_GATES.md)

- [03_PROJECT_BUILD_ORDER.md](../../../02-springboot-mybatis/documents/03_PROJECT_BUILD_ORDER.md)

## Câu hỏi tự trả lời

### D14-Q01

Từ ticket hasDescription trong LAB01, tách acceptance criteria thành input/output/lỗi/quyền.

### D14-Q02

Đề xuất fixture tối thiểu có description NULL, rỗng, toàn khoảng trắng, có chữ và Category inactive.

### D14-Q03

Chỉ ra các vị trí dự kiến sửa từ controller tới XML và query COUNT.

### D14-Q04

Nêu một test hồi quy cần chạy bên cạnh test mới và lý do chọn.

### D14-Q05

Content đã lọc còn hàng nhưng totalElements vẫn tính cả hàng hết; hãy mô tả một test bắt được sự lệch đó.

## D14-LAB01 — Thực hành

Ticket mặc định mới: thêm hasDescription tùy chọn cho GET /api/v1/categories. Thiếu: giữ behavior cũ; true: chỉ description có ít nhất một ký tự không phải khoảng trắng; false: NULL/rỗng/toàn khoảng trắng; abc:400. Quy ước khoảng trắng trong ticket này là dấu cách ASCII U+0020. Giữ active/keyword/page/size và quyền như hiện tại. Content/COUNT cùng điều kiện; không migration. Tự code và test theo fixture Q02 sau khi chốt phạm vi. Nếu đã làm đúng ticket này, ghi biến thể tương đương trước làm. Nộp diff, test/output, contract và mức hỗ trợ.

## Bằng chứng cần nộp

Bằng chứng mốc 14 và danh sách phần tự làm/cần gợi ý.

Nộp code/query ở file thật, lệnh và thư mục chạy, Expected viết trước, Actual sau khi chạy. Trong file TXT ghi đường dẫn tương đối và đoạn output ngắn đã bỏ secret; chưa chạy thì ghi rõ. Chỉ sửa source/ghi DB sau khi phạm vi được đồng ý. [Nơi đặt file code và cách chạy](../_support/PRACTICE_FILES.md).

## Cách dùng thời gian và ôn lại

Dùng 5–7 giờ theo [setup](../00_SETUP.md), gồm đọc/giải thích, tự làm, test/debug và nghỉ. Ngày kiểm mốc dùng phần thực hành cho bài kiểm, không cộng thêm một buổi. Q05 dùng ở cuối buổi hoặc lượt ôn; đóng ví dụ trước khi trả lời. Sau khi đọc phản hồi, tự sửa và ghi lần sửa ở đúng mã câu, giữ lại lần trả lời trước.

AI chấm theo [hướng dẫn chung](../_support/GRADING_GUIDE.md) và [tiêu chí theo mã câu](../_support/QUESTION_CRITERIA.md). Câu tương tác bổ sung chỉ hỏi khi cần kiểm chỗ còn mơ hồ; không thay đề chính giữa lần chấm. Ghi mốc học khi bạn yêu cầu lưu; không tự đánh dấu qua ngày vì đã mở file.

[Danh sách ngày](README.md) · [Kế hoạch](../_support/01_PLAN_30_DAYS.md) · [Hướng dẫn sử dụng](../README.md)
