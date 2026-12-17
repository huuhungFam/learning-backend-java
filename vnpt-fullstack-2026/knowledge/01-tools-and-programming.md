# Công cụ và chương trình đầu tiên

Mục đích của công cụ là giúp bạn thấy chương trình đang làm gì. Bạn chưa cần cài toàn bộ stack; giai đoạn này chỉ cần JDK, một editor/IDE và terminal. [Môi trường](../_support/ENVIRONMENT.md) phân biệt việc máy đã có gì với việc người học đã thực hành gì.

<a id="program"></a>
## Source, compiler và runtime

**Source code** là văn bản bạn viết. **Compiler** kiểm tra và dịch nó. **Runtime** thực hiện chương trình. Với Java, JDK chứa công cụ biên dịch và JVM; JVM chạy bytecode. Editor giúp sửa văn bản, còn terminal cho bạn thấy chính xác lệnh được gọi.

Tạo `Hello.java` trong vùng thực hành mới đã thống nhất, với nội dung sau:

```java
public class Hello {
    public static void main(String[] args) {
        System.out.println("Hello, learner!");
    }
}
```

Ở terminal đang đứng tại thư mục chứa file, `javac Hello.java` tạo `Hello.class`; `java Hello` chạy lớp đó. Output là `Hello, learner!`. Tên file khớp tên public class. Không dùng `java Hello.class`. Java 21 cũng có chế độ chạy source, nhưng học hai bước đầu giúp nhìn rõ biên dịch khác chạy.

`main` là điểm bắt đầu; `println` in một dòng. Các từ khóa còn lại sẽ học dần. Khi sửa thông điệp, cần lưu file và biên dịch lại trước khi chạy class, nếu không bạn có thể đang chạy bản cũ.

<a id="paths"></a>
## Terminal đang ở đâu?

Đường dẫn tương đối được hiểu từ thư mục hiện tại. `Hello.java` không có nghĩa terminal sẽ tìm ở mọi thư mục trên máy. PowerShell có `Get-Location`, `Get-ChildItem`, `Set-Location`; học ba thao tác này trước khi dùng lệnh dài.

Ví dụ thư mục có dấu cách phải được đặt trong dấu nháy: `Set-Location 'C:\My Practice'`. Đây là ví dụ đường dẫn; không tự tạo hoặc chuyển tới một chỗ chưa có. Nếu không tìm thấy file, kiểm tra thư mục và đuôi file trước khi đổi code.

PATH là danh sách nơi shell tìm chương trình như `java`. `java -version` và `javac -version` cho biết công cụ đang được gọi, không chứng minh IDE dùng cùng JDK. Chưa sửa PATH hệ thống nếu chỉ cần chọn JDK cho một project.

<a id="errors"></a>
## Ba loại lỗi

| Hiện tượng | Loại lỗi | Quan sát đầu tiên |
| --- | --- | --- |
| Thiếu `;`, compiler từ chối | Biên dịch | Dòng và thông báo đầu tiên có ý nghĩa. |
| Chạy rồi truy cập phần tử ngoài array | Runtime | Exception và dòng thuộc code của mình. |
| Chạy xong nhưng tổng tiền sai | Logic | Input, giá trị trung gian và yêu cầu. |

Đừng sửa nhiều thứ cùng lúc. Chọn một giả thuyết, thay đổi một chi tiết rồi chạy lại. Debugger cho phép đặt breakpoint, xem biến và đi từng dòng. Nó không tự biết yêu cầu nghiệp vụ nào là đúng; bạn phải có ví dụ mong đợi.

<a id="git"></a>
## Lưu thay đổi có kiểm soát

Git theo dõi thay đổi văn bản. `git status` cho biết file nào đổi; `git diff` cho thấy thay đổi chưa đưa vào vùng chờ commit. Dùng `git diff --cached` để xem phần đã đưa vào vùng chờ. Với file chưa được Git theo dõi, cần mở nội dung file để xem; `git diff` thông thường không tự hiển thị toàn bộ file mới.

Commit là một mốc lịch sử, không phải nút chạy chương trình. Branch là một tuyến phát triển từ lịch sử chung, không tự sao chép tất cả file thành thư mục khác. Học đọc diff trước khi học merge/rebase. Khi đến bài thực hành Git, dùng repository hoặc phạm vi đã thống nhất; học một bài không tự cho phép commit/push repository này.

Tự kiểm tra: giải thích được mình đang sửa file nào, chạy từ đâu và output thuộc lần chạy nào. Nguồn tra thêm: [Dev.java — first steps](https://dev.java/learn/getting-started/), [Git book](https://git-scm.com/book/en/v2).

## Chẩn đoán theo dấu hiệu

| Dấu hiệu | Kiểm tra trước |
| --- | --- |
| Không tìm thấy lệnh javac | Mở terminal mới, chạy `javac -version` và kiểm tra JDK, PATH. |
| file not found | Dùng `Get-Location` rồi `Get-ChildItem`. Chú ý phần mở rộng bị ẩn như Hello.java.txt. |
| Vẫn thấy thông điệp cũ | Kiểm tra đã lưu đúng file và lần biên dịch mới nhất có thành công không. |

[Walkthrough S00](../walkthroughs/S00.md)
