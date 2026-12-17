# Ví dụ đã giải để quan sát JUnit

Đây là ví dụ dạy học với ba trường hợp đã có trong chương Java, không phải bài làm của bạn. Không chép file này vào TXT rồi coi là tự làm. Bài luyện/recall thay yêu cầu hoặc dữ liệu để bạn tự quyết định.

Chạy khi đã tới bài setup test và có phạm vi thực hành phù hợp. Từ gốc repository:

```powershell
Set-Location vnpt-fullstack-2026/_support/examples/java-basics
.\mvnw.cmd test
```

Wrapper tải bản Maven đã khóa nếu chưa có; cần mạng lần đầu. Parent trong pom cung cấp phiên bản compiler/test, project này không chạy Spring server và không cần database. Đọc cấu trúc dần ở bài Maven; hôm nay chỉ cần thấy input, expected và actual.

Kết quả đúng là ba test pass. Khi luyện, sao chép ví dụ sang vùng thực hành riêng đã thống nhất rồi cố ý đổi một expected để quan sát test đỏ; giữ ví dụ gốc để đối chiếu. Không đổi expected chỉ để che lỗi logic. [Bằng chứng tác giả](../../verification/README.md) không tính là bạn đã làm bài.
