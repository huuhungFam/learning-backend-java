# Bài làm và bằng chứng của bộ 30 ngày

Mỗi buổi điền TXT đã có ở [answers](../answers/README.md), theo đúng mã trong đề. Ghi dự đoán, Actual, lệnh/thư mục chạy, hỗ trợ, file đã sửa và chỗ còn yếu. Không cần tạo thêm README mỗi ngày. Chưa có bài nào được chấm khi tạo bộ học.

## Ghi ngắn để học lại được

Sườn TXT đã có các trường cần điền. Mẫu dưới đây giải thích những ý nên giữ khi bạn yêu cầu lưu tiến độ; mỗi ý vài dòng, để trống phần chưa có bằng chứng. AI nhận xét vào review riêng, không điền những trường này thay bạn.

```text
Chủ đề và phạm vi bài:
Cơ chế bằng lời của tôi:
Một câu nhớ kèm điều kiện:
Lỗi tôi đã gặp hoặc điều còn nhầm:
Expected — kết quả mong đợi trước khi chạy:
Actual — kết quả thực tế và lệnh/file để kiểm lại:
Phần tự làm / gợi ý hoặc lời giải đã dùng:
Ai đã kiểm, phần nào chưa xác minh:
Ý cần ôn ở buổi kế tiếp hoặc sau vài buổi:
Câu đang chờ hoặc bước làm tiếp:
```

Gia sư chỉ ghi câu nhớ và lỗi thực sự do người học thể hiện; mẫu này chưa phải nhật ký hay kết quả học đã có.

## Bài Java độc lập

Bài Java độc lập dùng JDK 17, file PracticeMain.java có class public PracticeMain và main; không khai báo package hoặc import Spring trong bài javac thuần. Từ gốc repo, sau khi chốt tạo file:

```powershell
New-Item -ItemType Directory -Force 'learning-speedrun/month-01/answers/day-02'
```

Người học tự viết file Java, rồi biên dịch/chạy:

```powershell
& "$env:JAVA_HOME/bin/javac.exe" -encoding UTF-8 -d 'learning-speedrun/month-01/answers/day-02/classes' 'learning-speedrun/month-01/answers/day-02/PracticeMain.java'
& "$env:JAVA_HOME/bin/java.exe" -cp 'learning-speedrun/month-01/answers/day-02/classes' PracticeMain
```

Chọn JAVA_HOME theo [setup](../00_SETUP.md). Bài backend sửa file thật trong project và branch đã đồng ý, không sao chép một backend thứ ba. Output classes đã được Git bỏ qua bằng [.gitignore](../answers/.gitignore).

Bài thi nộp tại answers/day-30/ sau khi mở đề: ghi commit nền, đặc tả biến thể, Java/SQL/test source, log đã bỏ secret và phần tự đánh giá. Chỉ tạo file kết quả khi có bài thi thật.

Không lưu token/password, class biên dịch hoặc log dài. Chỉ commit/push theo phạm vi đã đồng ý.
