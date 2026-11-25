# Đánh giá cuối ngày 14

Bài cuối kiểm tra kỹ năng đã học bằng tình huống mới. Gia sư chọn dữ liệu và biến thể khi bắt đầu; không cung cấp đáp án trước, không hỏi cả đề trong một tin nhắn.

## Cấu trúc trong bốn giờ lõi

| Phần | Thời gian | Yêu cầu |
| --- | --- | --- |
| Nhớ lại và đọc code | 30 phút | Câu hỏi đại diện từng kỹ năng, từng câu một |
| Ticket thực hành | 120 phút | Thay đổi nhỏ MyBatis đã chốt; tự thực hiện |
| Kiểm thử và debug | 45 phút | Thành công, lỗi, quyền hoặc rollback theo ticket |
| Giải thích và JPA | 30 phút | Bảo vệ cách làm; so sánh cơ chế tương ứng |
| Kết luận và checkpoint | 15 phút | Ghi mức thực tế và kế hoạch bù |

Có thể dành phần bổ sung để củng cố chỗ yếu, không dùng giờ bổ sung để xóa dấu vết những lần cần gợi ý.

## Tiêu chí của ticket

- Contract rõ: input, output, lỗi và quyền.
- Luồng Java/SQL/mapping đúng với yêu cầu.
- Không lấy giá/ownership từ input trái quy tắc nghiệp vụ.
- Test có thể phát hiện lỗi; kết quả thực tế khớp Expected.
- Người học giải thích được diff và một trường hợp biên.
- README có bước chạy và bằng chứng; giữ nguyên phần ngoài phạm vi.

Nếu ticket không liên quan Order/Auth, dùng câu hỏi hoặc tình huống kiểm chứng riêng để đánh giá TX/AUTH; không tự suy ra mọi kỹ năng đều đạt từ một CRUD.

## Kết luận

Dùng từng dòng trong [bản đồ](03_SKILL_MAP.md), không gộp một điểm tổng để bỏ qua phần yếu. MyBatis cốt lõi hướng tới mức 4, JPA trong phạm vi đối chiếu hướng tới 3. Điểm phải có bằng chứng qua hai kiểm tra độc lập, một lần tự nhớ lại; bài cuối không xóa lịch sử hỗ trợ.

Nếu chưa đạt, ghi rõ kỹ năng, bằng chứng thiếu và bài bù 1–3 buổi. Kết thúc ngày 14 không tự đồng nghĩa hoàn thành mục tiêu. Không gọi việc xong lộ trình là đủ kinh nghiệm production hay đã thành thạo mọi chủ đề Java.
