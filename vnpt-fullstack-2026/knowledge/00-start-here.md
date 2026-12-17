# Bắt đầu mà không cần nhớ lại mọi thứ

Bạn không cần học bù toàn bộ kiến thức cũ trước khi mở bài đầu. Bộ này bắt đầu từ việc chạy một chương trình nhỏ. Khi gặp chỗ từng biết nhưng đã quên, hãy xem đó là một phần cần ôn, không phải bằng chứng rằng mình không thể học lập trình.

## Cách dùng ba loại tài liệu

**Bài học** trong `lessons/` cho biết việc nhỏ cần làm hôm nay. **Kiến thức** trong thư mục này giải thích cơ chế và ví dụ. **Bài làm** trong `answers/` là nơi bạn ghi suy nghĩ, code hoặc đường dẫn tới vùng thực hành đã thống nhất. Đừng chép ví dụ minh họa rồi coi nó là bài độc lập: bài học sẽ đổi một chi tiết để bạn tự quyết định.

Một chặng có nhiều bài; một bài có thể chia nhiều buổi. Không cần đọc hết chương trước khi làm bài đầu. Mở [catalog](../CATALOG.md), chọn bài đang học và chỉ đọc đoạn được dẫn. Khi cần ôn, có thể quay lại kiến thức mà không đặt lại toàn bộ tiến độ.

<a id="routine"></a>
## Một lượt học nhẹ

1. Đọc mục tiêu và nhắc lại một ví dụ quen thuộc.
2. Đọc đoạn giải thích, rồi tự dự đoán ví dụ sẽ làm gì.
3. Chạy hoặc quan sát bằng chứng nếu môi trường đã sẵn sàng.
4. Làm biến thể của bài, ghi chỗ đã thử và chỗ đang kẹt.
5. Dừng ở một điểm rõ ràng. Chỉ yêu cầu lưu checkpoint khi muốn ghi tiến độ chính thức.

Ví dụ: hôm nay bạn chỉ cần sửa thông điệp của một chương trình và chạy lại. Chưa cần hiểu toàn bộ cú pháp `public static void main`. Người dạy sẽ chỉ rõ phần đang dùng tạm và bài nào giải thích nó. Một đoạn code có từ lạ không đồng nghĩa phải học hết mọi từ đó ngay.

<a id="help"></a>
## Khi bị kẹt

Thay vì “code không chạy”, hãy ghi: tôi đang ở thư mục nào; tôi chạy lệnh nào; tôi mong thấy gì; thực tế thấy gì; tôi đã sửa gì. Đây là cách biến một vấn đề lớn thành thông tin có thể kiểm tra.

Có thể hỏi AI: “Giải thích riêng thông báo lỗi này bằng tiếng Việt, chưa viết lại cả chương trình.” Sau khi nhận trợ giúp, hãy tự đổi một dữ liệu và dự đoán lại. Nếu AI đã cung cấp cách giải, ghi rõ điều đó. Bài được hỗ trợ vẫn có giá trị luyện tập; bằng chứng tự làm sẽ đến từ biến thể khác sau một khoảng nghỉ.

Bạn được tra tài liệu API và ghi chú khi kiểm tra. Điều cần giữ là tự quyết định cách làm và giải thích vì sao, thay vì nhớ nguyên lời giải. Không có yêu cầu phải thuộc mọi tên hàm.

<a id="evidence"></a>
## Hiểu, chạy được và tự làm là ba việc khác nhau

Đọc code rồi giải thích hợp lý là bằng chứng đọc hiểu. Output đúng là bằng chứng chương trình đã chạy trong một môi trường cụ thể. Tự làm một biến thể mới là bằng chứng áp dụng. Một việc không tự thay thế hai việc còn lại.

Nếu máy chưa sẵn sàng, bạn có thể làm phần dự đoán hoặc thiết kế. Ghi “chưa chạy”, không coi đó là thất bại kỹ thuật và cũng không ghi là đã kiểm chứng. File TXT trống nghĩa là chưa nộp, không phải trả lời sai.

Từ mới gặp nhiều: **input** là dữ liệu vào; **output** là kết quả ra; **state** là trạng thái hiện tại; **bug** là hành vi khác mong đợi; **test** là cách kiểm tra một yêu cầu cụ thể.

Đi tiếp: [công cụ và chương trình](01-tools-and-programming.md). Xem [hướng dẫn học](../STUDY_GUIDE.md) để biết cách nộp bài và quay lại sau nghỉ.
<!-- beginner-expansion-1.1 -->

## Đọc thế nào khi gần như bắt đầu lại?

Bạn chỉ cần ba nơi cho một bài: đề trong lessons, đoạn kiến thức đề dẫn tới, và walkthrough để nhìn cách chạy. Ví dụ ở walkthrough là phần có hỗ trợ; đề bài có input riêng; RECALL là việc mới ở lượt sau. Không phải đọc PLAN hàng trăm dòng hoặc từ điển từ đầu trước khi viết chương trình đầu tiên.

Ví dụ một buổi rất nhỏ: mở S00-L01, tạo file, dừng sau compile thành công nếu đã mệt. Lượt sau chạy file và đổi thông điệp. Nếu lỗi công cụ, ghi “chưa chạy vì…” rồi hỏi đúng thông báo lỗi; không bị xem là làm sai logic. Chưa biết một từ thì tra nghĩa, quay lại đúng dòng đang học.

[Walkthrough S00](../walkthroughs/S00.md) hướng dẫn từ chỗ đặt file, lệnh, output đến đọc lỗi. [Mục lục walkthrough](../walkthroughs/README.md) chỉ dùng để tìm, không là danh sách phải học ngay.
