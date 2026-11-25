# Ngày 13 Ticket tổng hợp do người học thực hiện

## Mục tiêu

Tự làm một yêu cầu nhỏ mới từ input/output, code đến test và hướng dẫn chạy. Giải thích được toàn bộ thay đổi mình đã làm.

## Tài liệu và source cần mở

- [Ngân hàng bài tập](../../learning-speedrun/04_EXERCISES.md)
- [Thứ tự xây MyBatis](../../02-springboot-mybatis/documents/03_PROJECT_BUILD_ORDER.md)
- [Hướng dẫn API](../../02-springboot-mybatis/documents/05_API_PRACTICE_AND_TESTING.md)
- [Quy trình test thực tế JPA](../../01-springboot-jpa/documents/14_BACKEND_DEVELOPER_PRACTICAL_TESTING_BOOK.md)

Tra đúng chương cần thiết; không đọc cả lời giải trước khi viết thiết kế.

Chỉ mở file được nêu khi cần theo luồng; không cần đọc hết sách trước bài.

## Trình tự bốn giờ lõi

1. Ôn kỹ năng yếu nhất bằng một tình huống chưa đọc trước.
2. Chọn ticket E13 khác bài đã được hướng dẫn, chốt API/field/DB/quyền và tiêu chí xong trước khi sửa.
3. Người học viết kế hoạch file và test, sau đó tự code. AI chỉ hỏi hoặc gợi ý theo mức cần thiết.
4. Chạy test thành công/thất bại và kiểm round trip; nếu có migration mới, không sửa migration cũ đã áp dụng.
5. Viết README thao tác của ticket trong vị trí đã chốt. Review diff và thảo luận commit/push riêng theo phạm vi.

Dùng phân bổ thời gian trong [workflow](../00_SETUP_AND_WORKFLOW.md). Gia sư chọn một câu đang kiểm tra và chờ trả lời, không hỏi toàn bộ các bước trong một lượt.

## Bài thực hành

E13: ticket hoàn chỉnh với contract, code, test, bằng chứng và README, trong giới hạn thời gian của buổi.

Chốt với gia sư phạm vi sửa trước khi làm; ghi dự đoán và kết quả theo [mẫu nộp bài](../04_EXERCISES.md). Đây là yêu cầu thực hành, chưa phải kết quả đã đạt.

## Tình huống cần giải thích hoặc kiểm thử

- Tham số vắng mặt phải giữ hành vi cũ nếu contract yêu cầu.
- Input sai, không có dữ liệu, thiếu quyền và tác động lên COUNT khi phù hợp.
- Test phải phát hiện lỗi liên quan yêu cầu, không chỉ kiểm mock được gọi.

Gia sư chọn một tình huống mỗi lượt. Khi kiểm tra tự nhớ, trả lời trước khi xem lời giải.

## Điều kiện qua bài

- [ ] Người học tự giải thích toàn bộ diff.
- [ ] Có bài lỗi và thành công kiểm chứng đúng behavior.
- [ ] README đủ để người khác chạy lại; ghi rõ phần cần gợi ý, không tính tự làm nếu AI đã viết thay.

Chỉ đánh dấu khi có bằng chứng. Nếu thiếu, ghi blocker hoặc phần bù; không tự nâng điểm theo số ngày.

## Điểm nhớ sau khi đã tự thử

**Chuông phải kêu khi đúng lỗi xuất hiện.**

Xem [ví dụ của ngày 13](../08_EXAMPLES_AND_MEMORY.md#ngày-13-test-phải-đụng-đúng-chỗ-có-thể-sai) khi cần một cách giải thích khác. Gặp từ lạ thì tra [bảng từ ngắn](../08_EXAMPLES_AND_MEMORY.md#từ-hay-gặp-trong-bài), không cần học thuộc cả bảng.

**Đóng ví dụ rồi tự trả lời:** Nếu test filter chỉ kiểm status 200, nó có phát hiện được việc backend quên áp dụng filter không?

Gia sư hỏi câu trên hoặc một biến thể, mỗi lượt một câu. Vừa đọc ví dụ xong chỉ tính là luyện có hỗ trợ; kiểm tra tự nhớ bằng tình huống khác sau quãng học tiếp.

## Hai giờ bổ sung nếu còn thời gian

Tự đề xuất cách làm tương ứng bằng JPA ở mức thiết kế; chỉ triển khai thêm nếu đủ thời gian và đã bàn.

## Ôn và checkpoint

Ôn xen kẽ toàn tuyến; giữ một biến thể mới cho ngày 14 thay vì dùng lại nguyên ticket.

Cuối buổi, thống nhất kết quả và việc tiếp theo. Khi bạn yêu cầu lưu, cập nhật [STATE](../STATE.md) và [nhật ký](../SESSION_LOG.md); commit/push theo phạm vi đã đồng ý.

[Danh sách ngày học](README.md) · [Kế hoạch 14 ngày](../01_PLAN_14_DAYS.md)
