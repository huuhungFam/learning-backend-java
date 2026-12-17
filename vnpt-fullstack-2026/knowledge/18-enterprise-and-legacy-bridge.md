# Đọc một hệ thống doanh nghiệp đã có

Mục tiêu tầng C là biết lần theo hệ thống khác với project mới. “Cũ” không tự có nghĩa sai; cần hiểu môi trường, ràng buộc nâng cấp và hành vi được kiểm chứng trước khi sửa.

<a id="oracle"></a>
## Oracle và PL/SQL

Oracle vẫn là DBMS quan hệ nhưng có kiểu dữ liệu, cú pháp và công cụ riêng. PL/SQL thêm biến/điều kiện/vòng lặp/procedure vào môi trường Oracle; không phải mọi SQL đều là PL/SQL. View là truy vấn đặt tên; procedure đóng gói thao tác; trigger tự chạy theo sự kiện được cấu hình.

Một trigger có thể làm việc ghi dữ liệu phát sinh hành vi không thấy ở service. Khi đọc hệ thống, kiểm schema object và transaction boundary, không chỉ code Java. Chọn một procedure đơn giản và lập bảng input/output/lỗi trước khi viết mới. Không chuyển cú pháp PostgreSQL hoặc hành vi NULL/chuỗi rỗng sang Oracle theo suy đoán.

Lab Oracle có tiêu chí riêng về schema, quyền, công cụ và dữ liệu giả; chưa có server Oracle không phải lý do chấm bài suy luận thành đã chạy. Không cần Oracle để hoàn thành nền PostgreSQL/MySQL đã chọn.

<a id="servlet"></a>
## Servlet, JSP và hệ thống web truyền thống

Servlet tham gia xử lý request/response trong container; Spring MVC đặt abstraction cao hơn trên nền servlet stack. JSP render view phía server, khác Angular render giao diện client. WAR triển khai vào application server ngoài khác mô hình executable JAR của Boot.

Khi lần theo request, tìm URL mapping, filter/security, controller/servlet, service và DB. Nếu giao diện được render server, phiên/cookie vẫn có vai trò nhưng luồng response khác JSON SPA. Đừng thêm Angular vào một hệ thống chỉ vì đang học Angular.

`javax.*` và `jakarta.*` phản ánh các thế hệ API khác nhau trong hệ sinh thái Java enterprise. Không thay toàn bộ chuỗi bằng search/replace mà bỏ qua phiên bản container/framework và thư viện phụ thuộc.

<a id="mybatis"></a>
## SQL viết tay và MyBatis

MyBatis ánh xạ kết quả SQL tới object; người viết kiểm soát SQL nhiều hơn so với cách dùng ORM thông thường. Điều đó không xóa nhu cầu quản lý transaction, binding tham số, pagination hoặc test database.

Khi đọc mapper, nối method Java → SQL/XML/annotation → tham số → result mapping → transaction bên gọi. Không bắt học MyBatis trước JPA trong tuyến này. Chọn một query để đối chiếu hai cách, không xây hai backend lớn cùng lúc.

<a id="migration"></a>
## Cách sửa hệ thống chưa quen

1. Xác định phiên bản runtime và cách chạy hiện tại.
2. Lần theo một luồng nhỏ, ghi các ranh giới và dữ liệu.
3. Tái hiện hành vi/test trước khi đổi kiến trúc.
4. Sửa phạm vi hẹp, kiểm tra tương thích dữ liệu và rollback.
5. Ghi điều đã xác minh, điều mới chỉ suy luận và phần cần người có ngữ cảnh xác nhận.

Tự kiểm tra: thấy lỗi sau một lần nâng framework; bạn cần bằng chứng nào để phân biệt đổi API, đổi schema và thay đổi cấu hình? Nguồn: [Oracle PL/SQL](https://docs.oracle.com/en/database/oracle/oracle-database/23/lnpls/), [Jakarta Servlet](https://jakarta.ee/specifications/servlet/), [MyBatis guide](https://mybatis.org/mybatis-3/).
<!-- beginner-expansion-1.1 -->

## Đọc một luồng trước khi thay framework

Ví dụ request /orders tới filter rồi servlet/service/mapper/procedure: ghi từng nơi nhận input, kiểm quyền, mở transaction và tạo response. Nếu trigger thêm history, service code không chứa INSERT history vẫn có thể phát sinh dữ liệu. Cần đọc schema objects và kiểm runtime trước khi kết luận “code thừa”.

javax/jakarta, executable JAR/WAR và version server là điều kiện tương thích, chưa phải lời khuyên search-replace toàn repo. Oracle lab phải có engine thật để kiểm dialect; chỉ đọc vẫn là G, không phải đã chạy H. MyBatis là nhánh đọc thêm, khoanh một query trước, không bắt xây backend thứ hai.

[Walkthrough S16](../walkthroughs/S16.md) cho mẫu contract lựa chọn chuyên đề và bằng chứng nhỏ; không cần hoàn thành mọi nhánh để công nhận nền.
