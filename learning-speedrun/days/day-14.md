# Ngày 14 Đánh giá độc lập và kế hoạch bù

## Mục tiêu

Đo khả năng tự làm sau hai tuần, kết luận từng kỹ năng và ghi việc tiếp theo.

## Tài liệu và source cần mở

- [Đề và rubric cuối](../../learning-speedrun/06_FINAL_ASSESSMENT.md)
- [Bản đồ kỹ năng](../../learning-speedrun/03_SKILL_MAP.md)
- [Checkpoint](../../learning-speedrun/STATE.md)
- [Nhật ký](../../learning-speedrun/SESSION_LOG.md)

Phần tự nhớ trả lời trước khi tra. Trong phần code được tra cú pháp/API nhưng tự chọn logic; ghi riêng tra tài liệu với nhận gợi ý hướng giải hoặc đọc lời giải.

Chỉ mở file được nêu khi cần theo luồng; không cần đọc hết sách trước bài.

## Trình tự bốn giờ lõi

1. Gia sư hỏi từng câu kiểm tra đại diện các kỹ năng, không gửi đáp án.
2. Chốt một biến thể nhỏ mới trong MyBatis, tự thực hiện khoảng 110 phút theo bảng bài cuối; có 15 phút nghỉ trước lượt kiểm thử.
3. Kiểm test/API và xử lý một lỗi; phân biệt phần tự làm với phần có gợi ý.
4. Bảo vệ cách làm bằng một trường hợp biên; so sánh persistence tương ứng trong JPA.
5. Bàn kết quả từng kỹ năng. Sau khi đồng ý lưu, cập nhật STATE và SESSION_LOG; nếu chưa đạt, lập bài bù cụ thể.

Dùng phân bổ riêng trong [bài đánh giá cuối](../06_FINAL_ASSESSMENT.md), tổng bốn giờ đã gồm nghỉ. Gia sư chọn một câu đang kiểm tra và chờ trả lời, không hỏi toàn bộ các bước trong một lượt.

## Bài thực hành

Bài cuối theo rubric: một ticket mới, kiểm thử và bảo vệ lập luận; không chỉ chạy lại script sẵn.

Trước thay đổi, chốt yêu cầu, file/DB được tác động và cách kiểm. Ghi dự đoán trước khi chạy; dùng [mẫu nộp bài](../04_EXERCISES.md). Các hành động mô tả ở đây là bài cần làm trong buổi học, không phải kết quả đã thực hiện khi tạo tài liệu.

## Tình huống cần giải thích hoặc kiểm thử

- Một trường hợp lỗi chưa xuất hiện trong ví dụ trước.
- Một câu về rollback/ownership dù ticket chính là catalog.
- Một so sánh JPA cần nêu đúng điều kiện, không chỉ đọc tên annotation.

Đây là danh sách kiểm cho buổi; AI chọn biến thể và hỏi từng câu. Đọc đáp án có sẵn trong tài liệu không tính là tự nhớ lại.

## Điều kiện qua bài

- [ ] Có bằng chứng độc lập và mức hỗ trợ cho từng kết luận.
- [ ] Nêu rõ đạt/chưa đạt/chưa kiểm, không đồng nhất hết lịch với thành thạo.
- [ ] Có checkpoint có thể tiếp tục trong chat mới và kế hoạch bù 1–3 buổi nếu cần.

Chỉ đánh dấu khi có bằng chứng. Nếu thiếu, ghi blocker hoặc phần bù; không tự nâng điểm theo số ngày.

## Hai giờ bổ sung nếu còn thời gian

Làm bài bù kỹ năng yếu nhất, giữ nguyên kết quả lần đánh giá đầu để thấy tiến bộ thật.

## Ôn và checkpoint

Ôn toàn bộ kỹ năng, mỗi câu một lượt; một ticket không tự chứng minh mọi kỹ năng.

Cuối buổi, bàn điểm đã thể hiện, hỗ trợ đã dùng và việc tiếp theo; người học yêu cầu lưu hoặc đồng ý nội dung rồi cập nhật [STATE](../STATE.md) và nối [SESSION_LOG](../SESSION_LOG.md). Lưu tiến độ không tự bao gồm commit/push.

[Danh sách ngày học](README.md) · [Kế hoạch 14 ngày](../01_PLAN_14_DAYS.md)
