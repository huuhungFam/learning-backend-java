# Bài làm và bằng chứng của bộ 30 ngày

Mỗi buổi tạo day-NN/README.md khi bắt đầu làm, ghi dự đoán, Actual, lệnh/thư mục chạy, loại hỗ trợ, file đã sửa và chỗ còn yếu. Chưa có bài nào được chấm khi tạo bộ học.

Bài Java độc lập dùng JDK 17, file PracticeMain.java có class public PracticeMain và main; không khai báo package hoặc import Spring trong bài javac thuần. Từ gốc repo, sau khi chốt tạo file:

```powershell
New-Item -ItemType Directory -Force 'learning-speedrun/month-01/work/day-02'
```

Người học tự viết file Java, rồi biên dịch/chạy:

```powershell
& "$env:JAVA_HOME/bin/javac.exe" -encoding UTF-8 -d 'learning-speedrun/month-01/work/day-02/classes' 'learning-speedrun/month-01/work/day-02/PracticeMain.java'
& "$env:JAVA_HOME/bin/java.exe" -cp 'learning-speedrun/month-01/work/day-02/classes' PracticeMain
```

Chọn JAVA_HOME theo [setup](../00_SETUP_AND_DAILY_WORKFLOW.md). Bài backend sửa file thật trong project và branch đã đồng ý, không sao chép một backend thứ ba. Output classes đã được Git bỏ qua bằng [.gitignore](.gitignore).

Bài thi nộp tại final-exam/ sau khi mở đề: ghi commit nền, đặc tả biến thể, Java/SQL/test source, log đã bỏ secret và phần tự đánh giá. Chỉ tạo file kết quả khi có bài thi thật.

Không lưu token/password, class biên dịch hoặc log dài. Chỉ commit/push theo phạm vi đã đồng ý.
