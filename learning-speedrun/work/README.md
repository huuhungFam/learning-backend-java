# Nơi lưu bài thực hành

Thư mục này dành cho bài làm và bằng chứng trong quá trình học. Chưa có bài nào được thực hiện hoặc chấm điểm.

## Chọn chỗ viết trước khi làm

- Bài Java độc lập: `work/day-02/PracticeMain.java`, kèm DTO nhỏ trong cùng file nếu muốn chạy một lệnh.
- Ghi chú/dự đoán/bằng chứng: `work/day-NN/README.md`.
- Bài sửa API/SQL/test: sửa file thật trong backend đã thống nhất, không chép một backend thứ ba vào đây.
- Output biên dịch Java: thư mục `classes` của bài; đã được Git bỏ qua bằng [.gitignore](.gitignore).

Tên day-NN là quy ước đặt tên; thay bằng số ngày thật. Thư mục bài được tạo khi bắt đầu bài, không phải dấu hiệu đã hoàn thành.

## Chạy bài Java ngày 2

Từ gốc repo, sau khi đã chốt tạo file và chọn JDK 17:

```powershell
New-Item -ItemType Directory -Force 'learning-speedrun/work/day-02'
```

Người học tự tạo `PracticeMain.java` có class public `PracticeMain`, method `public static void main(String[] args)` và DTO nhỏ phục vụ bài. Tên file phải khớp class public. Không khai báo package trong bài độc lập này. Không import thư viện Spring/Jakarta vì bài đang dùng javac thuần.

```powershell
& "$env:JAVA_HOME/bin/javac.exe" -encoding UTF-8 -d 'learning-speedrun/work/day-02/classes' 'learning-speedrun/work/day-02/PracticeMain.java'
& "$env:JAVA_HOME/bin/java.exe" -cp 'learning-speedrun/work/day-02/classes' PracticeMain
```

Nếu cần annotation validation, chuyển sang bài trong backend và chạy qua Maven sau khi chốt phạm vi. Viết setter/DTO thuần Java không tự kích hoạt @Valid hoặc Bean Validation.

## README của một bài

Dùng [mẫu nộp bài](../04_EXERCISES.md), thêm thời gian thực tế, loại hỗ trợ, lệnh chạy và file liên quan. Giữ source đầu vào và dự đoán; chỉ lưu đoạn log/response cần chứng minh behavior. Không ghi token/password.

Khi review Git, kiểm đúng file bài làm. Output classes/log không phải source cần commit. Không đặt đáp án do AI viết vào bài rồi báo rằng người học đã tự hoàn thành.
