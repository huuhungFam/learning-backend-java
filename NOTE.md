# Sổ tay Hỏi - Đáp: Kiến trúc và Thực tiễn Dự án Spring Boot

Dưới đây là tập hợp nguyên văn các câu hỏi trong quá trình phân tích code và những lời giải đáp chi tiết từ góc nhìn thực chiến của một Senior Backend Engineer. Dù hơi dài nhưng việc giữ lại bối cảnh (context) thế này sẽ giúp bạn dễ hiểu và dễ ngấm hơn khi ôn tập.

---

## ❓ Câu hỏi 1: Trong dự án thực tế thì người ta có sử dụng thread không?

**💡 Trả lời:**
Câu trả lời ngắn gọn là: **CÓ, dự án thực tế sử dụng Thread (luồng) rất nhiều, nhưng hiếm khi lập trình viên phải tự tay tạo Thread mới (kiểu `new Thread()`).** 

Trong môi trường Spring Boot thực tế, Thread được quản lý tự động bởi framework theo các cơ chế sau:

1. **Xử lý Request đồng thời (Thread Pool của Web Server)**
Mặc định, Spring Boot sử dụng **Tomcat** làm web server nhúng. Tomcat duy trì sẵn một **Thread Pool** (hồ chứa luồng). 
- Khi có 100 người dùng gọi API `/api/v1/orders` cùng một lúc, Tomcat sẽ tự động lấy 100 Thread từ Pool ra để xử lý 100 request đó song song. 
- Bạn không cần viết code xử lý đa luồng, Spring Boot đã làm sẵn việc đó.
- **Lưu ý cực kỳ quan trọng:** Vì nhiều Thread chạy vào cùng một Service class cùng lúc, các class như `OrderService` hay `ProductController` phải là **Stateless** (Không chứa các biến lưu trạng thái của người dùng) để tránh lỗi đụng độ dữ liệu (Race Condition).

2. **Xử lý bất đồng bộ bằng `@Async`**
Trong dự án thực tế, có những tác vụ mất nhiều thời gian nhưng Client (Frontend/Mobile) không cần chờ kết quả ngay. Ví dụ: Gửi email xác nhận sau khi đặt hàng thành công, đẩy Push Notification, hoặc sinh file Excel báo cáo.
Thay vì bắt người dùng chờ 5 giây để gửi xong email, lập trình viên sẽ dùng annotation **`@Async`** của Spring. Spring sẽ đẩy việc gửi email sang một **Thread chạy ngầm (Background Thread)** khác, còn API sẽ trả về kết quả "Đặt hàng thành công" ngay lập tức cho người dùng.

3. **Các tác vụ chạy định kỳ (Scheduled Jobs)**
Các hệ thống thực tế luôn có các công việc cần chạy lặp đi lặp lại. Ví dụ: 12h đêm dọn dẹp các mã giảm giá hết hạn, hoặc cứ mỗi 5 phút kiểm tra xem có đơn hàng nào chưa thanh toán để tự động hủy.
Người ta sẽ dùng annotation **`@Scheduled`**. Spring sẽ tự tạo ra các Thread riêng biệt để canh giờ và chạy các đoạn code này mà không ảnh hưởng đến các luồng đang xử lý API của người dùng.

4. **Java 21 và Virtual Threads (Công nghệ mới)**
Project của chúng ta đang dùng Java 21 và Spring Boot 3.3.0. Một trong những tính năng "vũ khí tối thượng" của Java 21 là **Virtual Threads (Luồng ảo)**.
- Trước đây (Thread hệ điều hành): Máy chủ chỉ chịu được vài ngàn luồng cùng lúc là hết RAM.
- Virtual Thread: Rất nhẹ, có thể tạo hàng triệu luồng cùng lúc. Bạn chỉ cần thêm `spring.threads.virtual.enabled=true` trong file `application.yml`, ứng dụng sẽ tự động chạy trên Virtual Threads, chịu tải tốt hơn hàng chục lần so với thông thường.

---

## ❓ Câu hỏi 2: Tại sao không làm thư mục dto và trong thư mục đó có 2 thư mục response và request dto? Không tách riêng thư mục repository và controller nữa? Dự án thực tế bây giờ người ta tổ chức thế à?

**💡 Trả lời:**
Câu hỏi này mang đậm tính kiến trúc phần mềm! Những gì bạn mô tả (tạo thư mục `controller`, `service`, `repository`, `dto/request`, `dto/response`...) được gọi là kiến trúc **Package by Layer (Gói theo Tầng)**. Đây là cách dạy phổ biến ở trường đại học và các dự án cũ. 

Tuy nhiên, project này đang sử dụng kiến trúc **Package by Feature (Gói theo Tính năng / Module)**. Đây chính xác là cách mà các dự án thực tế hiện đại (đặc biệt là các dự án theo hướng Microservices, Domain-Driven Design) đang tổ chức.

Lý do tại sao các Senior Engineer hiện nay lại chuộng **Package by Feature**:

1. **Tránh việc "nhảy cóc" giữa hàng tá thư mục khi code**
Khi dùng *Package by Layer*, nếu sếp yêu cầu bạn thêm một trường mới vào `Product`, bạn sẽ phải mở 5 thư mục nằm rải rác: `entity/Product.java`, `dto/request/ProductRequest.java`, `repository/ProductRepository.java`... Quá trình này cực kỳ mất thời gian khi dự án phình to hàng trăm class. 
Ngược lại, với *Package by Feature*, mọi thứ liên quan đến `Product` nằm chung trong đúng 1 thư mục là `com.learning.product`. Bạn chỉ cần mở đúng thư mục đó ra là thấy toàn bộ vòng đời của chức năng.

2. **Tính đóng gói (Encapsulation) & Bảo mật code**
Trong Java, có một mức truy cập (Access Modifier) rất hay là **Package-Private** (không ghi public hay private). Với Package by Feature, bạn có thể để `ProductController` là `public` (để bên ngoài gọi vào), nhưng `ProductRepository` thì để *Package-Private*. Tức là các module khác (như Order) **không thể** tự ý gọi chéo vào Repository của Product để sửa Database, mà bắt buộc phải thông qua `ProductService`. Điều này giúp code cực kỳ an toàn, không bị rối rắm (Spaghetti code).

3. **Dễ dàng tách thành Microservices sau này**
Ngày nay, các dự án Monolith thường được định hướng chẻ ra thành Microservices khi phình to. Với *Package by Feature*, muốn tách service Sản phẩm ra? Rất đơn giản, bạn chỉ cần copy nguyên thư mục `product` bê sang một project mới là xong 90% công việc. Nếu dùng *Package by Layer*, việc bóc tách mạng nhện này là cơn ác mộng.

*Lưu ý:* Trong kiến trúc Feature, nếu một tính năng quá phức tạp với hàng chục DTO, người ta vẫn có thể tạo thư mục con `dto/request` và `dto/response` nằm **bên trong** thư mục tính năng đó. Nhưng nếu số lượng file ít (như project Mini Order), việc phân chia như vậy làm cây thư mục sâu thêm không cần thiết, ta chỉ cần dùng hậu tố tên file (`ProductRequest`, `ProductResponse`) là đủ.

---

## ❓ Câu hỏi 3: Cho tôi hỏi thằng exception return thì ResponseEntity khong có 1 wrapper class như các thằng controller khác à?

**💡 Trả lời:**
Nhìn lướt qua thì có vẻ như nó không được wrap, nhưng thực ra là **CÓ DÙNG** wrapper class đó, và điều đặc biệt là nó **dùng chung chính cái wrapper class của Controller (`ApiResponse`) luôn**!

Nếu bạn để ý kỹ kiểu trả về trong `GlobalExceptionHandler`:
```java
public ResponseEntity<ApiResponse<Void>> handleResourceNotFoundException(...)
```
Chúng ta đang tái sử dụng class `ApiResponse<T>` để bọc lỗi (truyền kiểu Generic là `<Void>` để báo rằng trường data lúc này là null).

Trong thực tế dự án, có 2 trường phái thiết kế Response:

**Trường phái 1: Tách riêng SuccessResponse và ErrorResponse**
Cách này rành mạch, nhưng gây cực hình cho các bạn làm Frontend. Vì khi gọi API, họ sẽ không biết API lúc nào trả về cấu trúc Success, lúc nào trả cấu trúc Error để mà parse dữ liệu, buộc họ phải viết nhiều code `if/else` để dò dẫm.

**Trường phái 2: Dùng chung 1 Wrapper duy nhất (Cách làm của project này)**
Tất cả API, dù thành công hay thất bại, đều trả về 1 class duy nhất là `ApiResponse`.

- Khi thành công (Success):
  `{"status": 200, "message": "Success", "data": {...}, "error": null}`
- Khi thất bại (Exception):
  `{"status": 404, "message": "Không tìm thấy Product", "data": null, "error": "Not Found"}`

**Lợi ích:** Frontend chỉ cần định nghĩa **đúng 1 Model/Interface duy nhất** để hứng JSON này. Nhận API xong, họ chỉ cần check: `if (response.status == 200)` thì lấy data xài, ngược lại thì hiện cái popup thông báo lấy từ trường `response.message`. Rất nhàn cho Frontend và chuẩn chỉ từ phía Backend!

---

## ❓ Câu hỏi 4: Có cần thiết sử dụng log @Slf4j ?

**💡 Trả lời:**
**CÓ, BẮT BUỘC PHẢI CÓ** trong bất kỳ dự án thực tế nào. Khi đi làm, viết `System.out.println` vào code có thể khiến bạn bị senior phàn nàn ngay lập tức trong quá trình review code.

Lý do vì sao dự án thực tế luôn dùng Logger (cụ thể là dùng `@Slf4j` của Lombok cho tiện):

1. **Truy vết lỗi (Tracing) trên Server**
Khi bạn đưa ứng dụng lên server thực tế (Docker, AWS), không có cửa sổ console nào hiện lên để bạn ngồi nhìn code chạy cả. Nếu 1 đơn hàng bị lỗi trong hàng ngàn request, làm sao bạn biết nó lỗi ở đâu? Logger sẽ tự động ghi lại thời gian (Timestamp), tên Class, tên Thread, và chi tiết lỗi vào một **File Log** (vd: `app-2023.log`). Sau này có sự cố, bạn chỉ cần mở file log ra tìm mã đơn hàng là thấy ngay lỗi ở dòng nào.

2. **Phân loại mức độ nghiêm trọng (Log Levels)**
Logger cho phép bạn chia mức độ: `log.info()`, `log.debug()`, `log.warn()`, `log.error()`. Trên Server thật, người ta chỉ bật chế độ hiển thị `INFO` và `ERROR` để tránh làm đầy ổ cứng. Khi cần fix bug, họ đổi cấu hình sang hiển thị `DEBUG` mà không cần phải sửa code.

3. **Hiệu năng (Performance)**
`System.out.println` là một hàm đồng bộ (blocking) và rất chậm. Nó có thể làm nghẽn Server nếu hàng ngàn request cùng gọi. Logger sử dụng cơ chế chạy bất đồng bộ và bộ đệm (buffer) rất tối ưu.

4. **Sự tiện lợi của `@Slf4j`**
Thay vì phải gõ thủ công dòng code dài ngoẵng `private static final Logger log = LoggerFactory.getLogger(Class.class);` ở mọi file, bạn chỉ cần gắn `@Slf4j` trên đầu Class, thư viện Lombok sẽ tự động sinh code logger đó lúc biên dịch. Bạn chỉ việc gõ `log.info(...)` rất nhàn rỗi.

---

## ❓ Câu hỏi 5: Có cần 1 exceptionhandler bắt lỗi chung (dành cho lỗi chưa được định nghĩa)?

**💡 Trả lời:**
**CÓ, ĐÂY LÀ MỘT YÊU CẦU BẮT BUỘC (MUST-HAVE)** trong bất kỳ hệ thống thực tế nào. 

Trong file `GlobalExceptionHandler.java`, hàm ở dưới cùng `@ExceptionHandler(Exception.class)` chính là lưới bắt lỗi chung này. Nó nhận tham số là `Exception.class` - class "Ông Nội" của mọi loại lỗi trong Java. Bất cứ lỗi nào không lường trước (như NullPointerException, rớt mạng DB) sẽ bị chiếc lưới này tóm gọn.

Tại sao "chiếc lưới" này lại bắt buộc phải có?

1. **Bảo mật (Ngăn rò rỉ thông tin):** Nếu không có hàm này, Spring Boot sẽ ném nguyên màn hình trắng chứa Stack Trace (chi tiết code) ra ngoài cho Client. Hacker sẽ nhìn thấy toàn bộ tên class, thư mục code, câu SQL của bạn. Hàm này che đậy lỗi thật và chỉ báo ra ngoài câu an toàn: *"Lỗi máy chủ, vui lòng thử lại"*.
2. **Tránh Crash ứng dụng Frontend:** Đảm bảo luôn trả về JSON hợp lệ (`ApiResponse`) cho Frontend, thay vì trả mã HTML làm văng App Mobile.
3. **Còi Báo Động (Alert):** Những lỗi rơi vào đây chứng tỏ có bug. Thực tế người ta sẽ dùng Logger để ghi lại toàn bộ lỗi ở đây (`log.error("Lỗi: ", ex)`), đồng thời kích hoạt tự động gửi tin nhắn báo động qua Slack, Telegram hoặc Email cho team Backend sửa gấp lúc nửa đêm.

---

## ❓ Câu hỏi 6: Các file python đó là gì? Mà sao chỉnh sửa nó nhiều thế?

**💡 Trả lời:**
Đó là một thủ thuật "công nghiệp" của AI để làm việc với code nhanh hơn! 😂

Các file Python (`gen_auth.py`, `gen_order.py`, `gen_common.py`...) **hoàn toàn không thuộc về dự án Spring Boot**. Chúng chỉ là những "kịch bản tự động" (Automation Scripts) do AI viết ra dùng làm công cụ để sinh ra (generate) file Java.

Thay vì mở thủ công 20 file Java để gõ comment tiếng Việt (việc này sẽ tốn rất nhiều thời gian và dễ sót), AI đã:
1. Đưa toàn bộ code Java cùng comment tiếng Việt vào file kịch bản Python.
2. Chạy file Python một lần duy nhất.
Ngay lập tức, kịch bản Python sẽ tự động "ghi đè" (overwrite) ra 20+ file Java chuẩn xác chỉ trong nháy mắt. 

Sau khi dự án đã hoàn tất, bạn có thể **xóa toàn bộ các file `.py` này đi** cho thư mục gọn gàng. Dự án Backend chuẩn chỉ cần các thư mục `src`, `docs`, file cấu hình `pom.xml` và `docker-compose.yml` là đủ chạy mượt mà!

---

## ? C�u h?i 7: C� c?n thi?t ph?i s? d?ng ENUM cho code exception v� n?i dung exception?

**?? Tr? l?i:**
**C�, R?t C?n Thi?t trong c�c d? �n th?c t? quy m� v?a v� l?n.**

Trong h? th?ng m?i nh?t, m�nh d� refactor to�n b? d? �n d? s? d?ng 1 Enum duy nh?t l� `ErrorCode` v� 1 Exception duy nh?t l� `AppException`. L� do ch�nh:
1. **Qu?n l� t?p trung:** Khi c?n s?a d?i th�ng b�o l?i, ta ch? c?n v�o `ErrorCode.java` s?a 1 l?n duy nh?t thay v� t�m ki?m trong h�ng ch?c file Service.
2. **�?nh nghia M� L?i N?i B? (Internal Error Code):** Frontend kh�ng ch? d?a v�o m� HTTP (400, 404, 500) m� c�n c?n m� l?i c? th? (v� d?: `AUTH_1002`) d? bi?t ch�nh x�c l?i g� (sai m?t kh?u hay t�i kho?n b? kh�a) nh?m hi?n th? giao di?n ph� h?p.
3. **H? tr? da ng�n ng? (i18n):** Frontend c� th? d?a v�o Internal Error Code d? �nh x? sang file d?ch ng�n ng? c?a h? (Ti?ng Anh/Ti?ng Vi?t).

M� h�nh n�y d� du?c �p d?ng tri?t d? v�o h? th?ng Mini Order th�ng qua class `ApiResponse` ch?a tru?ng `code`.
