# Dùng AI để hiểu và kiểm chứng

<a id="bounded-help"></a>
## Thu nhỏ câu hỏi

Một prompt hữu ích nêu mục tiêu, code/input tối thiểu, expected/actual và giới hạn trợ giúp. Ví dụ: “Hàm cộng số dương trả sai với array này. Giải thích biến nào nên quan sát; chưa viết lại hàm.” Nó giúp bạn giữ phần tư duy đang luyện thay vì nhận cả một dự án khó kiểm.

Khi cần lời giải, có thể yêu cầu; hãy xem đó là ví dụ có hỗ trợ. Sau đó giải thích lại và làm biến thể mới ở buổi khác. Không cần giấu việc dùng AI, vì mục đích là biết mình đang ở đâu để học tiếp.

<a id="verification"></a>
## Code hợp lý chưa chắc chạy đúng

AI có thể trộn phiên bản import/config hoặc bỏ qua trường hợp lỗi. Kiểm theo thứ tự: đúng yêu cầu → đúng API/phiên bản → build → test nhỏ → ranh giới thật cần chứng minh. Một đoạn trả JSON thành công không chứng minh quyền tài nguyên, rollback hoặc CSRF.

Hãy tự đặt counterexample: input rỗng, hai người dùng, request lặp, lỗi ở bước hai, response về đảo thứ tự. Nếu AI chỉ giải thích bằng lời, ghi đó là suy luận; không gán “đã test”. Khi log cho thấy assumption sai, sửa assumption thay vì sửa expected cho qua.

<a id="review"></a>
## Review và refactor với AI

Yêu cầu chỉ ra lỗi cùng dòng/bằng chứng/tác động, rồi đề xuất phạm vi sửa nhỏ. Trước refactor giữ test hành vi để biết có đổi contract không. Đọc diff sau khi AI sửa: dependency mới, file cấu hình mới hoặc thay validation có thể là tác động ngoài yêu cầu ban đầu.

Khi sinh test, expected phải đến từ yêu cầu, không chỉ sao chép output code. Test mirror implementation dễ xác nhận cùng một hiểu nhầm hai lần. AI có thể gợi ý tình huống, nhưng bạn cần giải thích vì sao nó là case hợp lệ.

<a id="privacy"></a>
## Bối cảnh đủ dùng, dữ liệu tối thiểu

Không đưa credential, cookie, token, dữ liệu khách hàng hoặc source nội bộ chưa được phép vào prompt. Tạo ví dụ giả có cùng cơ chế. Với AI ngoài repo, gửi gói nội dung thật cần thiết; nó không đọc được đường dẫn máy chỉ vì bạn viết đường dẫn.

Mỗi lần xuất handoff là một snapshot: sửa bài thì xuất lại. Gói có STATE chưa học không được hiểu là đã hoàn thành vì có nhiều file. Hướng dẫn [bàn giao](../_support/HANDOFF.md) giữ đúng phạm vi và dấu vết trợ giúp.

Tự luyện: chọn một gợi ý AI nghe có lý, viết test có thể bác bỏ nó. Tiêu chí là cách bạn kiểm chứng, không phải số dòng AI sinh ra. Đọc thêm các tài liệu chính thức của công nghệ đang dùng để đối chiếu API thay vì coi lời giải thích của AI là nguồn gốc duy nhất.
<!-- beginner-expansion-1.1 -->

## Một vòng dùng AI mà vẫn giữ phần tư duy

Trước: “Với {2, -1, 3}, tôi dự đoán tổng dương5 nhưng actual4. Chỉ giúp tôi chọn biến để trace, chưa viết lại hàm.” Sau gợi ý: ghi đã mở gợi ý nào, vẽ trace, chạy lại case lỗi và case cũ. Nếu đã xem logic lời giải, làm biến thể đếm chẵn ở lượt sau để kiểm tự chọn cách giải.

Khi AI sinh config, dừng ở câu hỏi import/artifact/version có đúng không rồi build mẫu nhỏ. Sửa expected theo actual để test xanh sẽ che cùng một lỗi hai lần. Handoff cần file thật, contract và nguồn evidence; đường dẫn trên máy bạn không là nội dung mà AI ngoài repo đã đọc.

[Walkthrough S16](../walkthroughs/S16.md) có bug-report/decision practice; [cách học](../STUDY_GUIDE.md) giải thích H/T và ba mức gợi ý để trợ giúp không trở thành áp lực.
