# Chấm bài qua file và tiếp tục giữa các AI

Vai trò/quyền thống nhất ở [PROMPT](../PROMPT.md). Đọc khi người học nộp bài, không đưa tiêu chí thành lời giải trước lượt chẩn đoán.

## Quy trình

1. Đọc đề đúng ngày và phiên bản, TXT tương ứng, review của ngày đó và review ngày trước gần nhất nếu có. Với phần nối tiếp, đọc cả contract/bài nộp mà đề dẫn tới; Supplier ngày 26–27 cần contract ngày 25. Ghi commit nguồn nếu truy cập Git được; không giả vờ biết commit khi chỉ nhận file.
2. Lập danh sách mã câu trong đề, kiểm mã trùng/thiếu/lạ trong TXT. Phần câu hỏi được copy vào sườn không phải đáp án. Chỉ đánh giá phần dưới trường Trả lời hoặc các trường thực hành đã điền; header “chưa nộp” có thể chưa được đổi dù đã điền một phần. Với câu lý thuyết, lập luận là bằng chứng phù hợp; không đòi output chạy code khi đề không yêu cầu chạy.
3. Chấm theo [tiêu chí từng mã](QUESTION_CRITERIA.md) và contract trong đề. Tôn trọng cách giải đúng khác mẫu; nếu thiếu source hoặc wording đề chưa đủ rõ thì nói phần chưa kết luận, không bịa điều kiện để trừ.
4. Nhận xét mỗi mã bằng trạng thái và lý do/bằng chứng. Với bài code/SQL, ghi riêng review tĩnh và thực thi, H2/PostgreSQL; mọi output phải có nguồn và lệnh/môi trường nếu có.
5. Giao một việc sửa cụ thể hoặc một câu kiểm chứng khi còn mơ hồ, không tự viết hộ phần đang chấm độc lập. Khi được yêu cầu lời giải, giúp nhưng ghi hỗ trợ đã dùng; phần mới hiểu sau lời giải chưa phải tự làm độc lập.
6. Ghi review riêng; khi có yêu cầu lưu tiến độ mới cập nhật STATE và nối SESSION_LOG. Nếu không có quyền ghi thì trả nội dung để người học lưu, không nói đã cập nhật.

## Trạng thái từng câu

| Trạng thái | Khi dùng |
| --- | --- |
| Đúng | Đáp án thỏa contract và có bằng chứng đủ cho phần được chấm |
| Đúng một phần | Chứng minh được một phần, nêu rõ phần còn thiếu/sai |
| Cần sửa | Có đáp án nhưng sai cơ chế/contract, đưa case cho thấy lỗi |
| Chưa nộp | Trường trả lời còn trống hoặc chỉ chứa lời nhắc trong sườn |
| Chưa đủ bằng chứng | Có tuyên bố nhưng thiếu code/source/output cần để kiểm |

Không quy mọi câu chưa nộp thành sai; không dùng phần trả lời đúng sau gợi ý để ghi là tự nhớ. Tra cú pháp/API khác gợi ý logic hoặc lời giải. Bài thường không cần tổng điểm giả chính xác; ghi tiến bộ theo kỹ năng/phạm vi ở [bảng kỹ năng](02_SKILL_MAP_AND_GATES.md). Ngày 7/14/21 có bài tổng hợp trong đề, dùng bằng chứng thực để chọn phần cần bù.

## Mẫu review

Tạo `answers/day-NN-review.md` sau lần nộp thật, theo mẫu này. Khi chấm lại thêm một lượt; giữ nhận xét và đáp án gốc để nhìn quá trình sửa.

```text
Ngày/buổi và người/AI review:
Đề workbook-1 / biến thể / commit nguồn nếu biết:
Bài nộp và file thực sự đã đọc:
Mức hỗ trợ đã khai báo, phần chưa rõ:

Mã câu | Trạng thái | Bằng chứng/nhận xét | Cần sửa/kiểm thêm

Phần AI trực tiếp chạy và output:
Phần chỉ review tĩnh hoặc dùng log người học:
Kỹ năng đã thể hiện và giới hạn:
Một lỗi dễ nhầm, giải thích ngắn có điều kiện:
Việc cần làm tiếp và câu đang chờ:
Đã lưu STATE/SESSION_LOG chưa, theo yêu cầu nào:
```

Ngày 30 dùng [rubric 100 điểm](07_EXAM_RUBRIC.md), cùng mẫu kết quả thi và điều kiện độc lập; các mã D30-A/B/C/D/E tương ứng phần A/B/C/D/E. Chưa mở thi thì chỉ là review/luyện đề. Không điền điểm sẵn hoặc kết luận sẵn sàng từ việc chạy source tham khảo.
