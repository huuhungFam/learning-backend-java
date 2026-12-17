# 22 · Thiết kế hệ thống từ yêu cầu cụ thể

Sau L01, bạn có thể chọn một trong hai nhánh. L02–04 quan sát đường đi của yêu cầu và phiên. L05–06 theo dõi dữ liệu cũ. L07 ghép L04 và L05 vào một tình huống. Xem [các điều kiện vào bài](../ROADMAP.md#mo-rong) và [bài mẫu](../walkthroughs/S19.md).

<a id="s19-l01"></a>
## S19-L01 · Bao nhiêu bản API là đủ?

Một **instance** là một bản ứng dụng đang chạy. Tăng CPU/RAM cho một bản là mở rộng dọc. Chạy thêm bản để chia việc là mở rộng ngang. Trước hết cần đo số yêu cầu mỗi giây (RPS) mà một bản xử lý được **trong giới hạn độ trễ và lỗi đã chọn**.

Ví dụ đỉnh 95 RPS, mỗi bản chịu 40 RPS. Hai bản chỉ đủ 80. Cần làm tròn 95/40 lên 3. Muốn mất một bản vẫn đủ công suất thì chạy 4. Khi còn 3, tải trung bình khoảng 31,7 RPS/bản.

Đây là ước lượng. Nếu mọi yêu cầu đều ghi vào một DB chỉ chịu 70 lần ghi/giây, thêm API vẫn thiếu. Hãy thử lại với tỷ lệ đọc/ghi thực tế và theo dõi thời gian chờ DB.

<a id="s19-l02"></a>
## S19-L02 · Một địa chỉ, nhiều nơi xử lý

**Reverse proxy** nhận yêu cầu thay cho ứng dụng và chuyển tiếp tới máy phía sau. Khi có nhiều đích, nó có thể kiêm **load balancer** để chia tải. Nginx trong lab dùng round-robin, lần lượt chọn các đích khỏe có cùng trọng số.

Ví dụ GET thứ nhất tới blue, GET thứ hai tới green. Dù mỗi bên nhận một lượt, một bên có thể mất 5 ms và bên kia 500 ms. Đếm lượt giúp kiểm đường đi. Muốn so hiệu năng phải đo cả thời gian và lỗi. [Cơ chế phân tải của Nginx](https://nginx.org/en/docs/http/load_balancing.html).

<a id="s19-l03"></a>
## S19-L03 · Hỏng một thành phần thì sao?

Khả dụng cao (HA) là duy trì phục vụ khi xảy ra những sự cố **đã xác định**. Thành phần mà chỉ cần nó dừng là cả đường phục vụ đứt được gọi là điểm lỗi duy nhất.

Trong lab, proxy phát hiện lỗi qua yêu cầu thật, tạm tránh đích lỗi 5 giây và có thể thử đích khác với GET. Vì vậy khách có thể vẫn nhận 200 dù log proxy có lỗi kết nối. Nếu chính proxy dừng, có thể chẳng có phản hồi HTTP nào. Cả ba container cũng cùng phụ thuộc một máy. Với lệnh ghi như nhận phiếu, gửi lại mù quáng có thể lặp tác dụng nếu lần trước đã ghi thành công.

<a id="s19-l04"></a>
## S19-L04 · Đăng nhập rồi vẫn gặp 401

Trong mô hình session, trình duyệt mang mã phiên. API cần tra được phiên còn hiệu lực để biết người dùng. Hai tiến trình có hai vùng RAM. Dùng chung bảng Tickets chưa giúp chúng tra được phiên của nhau.

| Cách giữ phiên | Khi đổi máy xử lý |
|---|---|
| RAM riêng | B có thể không tìm thấy phiên do A tạo |
| Gắn khách về A (sticky session) | Thuận tiện khi A sống, có thể mất phiên khi A dừng |
| Kho phiên chung | Cả hai thấy cùng phiên nếu cấu hình, thời hạn và việc thu hồi nhất quán. Cần xử lý cả lúc kho phiên lỗi |

Ví dụ logout ở B đã xóa phiên chung. Yêu cầu sau đó ở A phải kiểm lại phiên. Không dùng bản sao cũ của quyền để cho qua. Bài này mô phỏng trên giấy, giữ cách đăng nhập ở S11.

<a id="s19-l05"></a>
## S19-L05 · Ghi xong, đọc thấy bản cũ

**Primary** nhận ghi. Một **read replica** phục vụ đọc từ bản sao. Trong sao chép bất đồng bộ, máy chính có thể báo thành công trước khi thay đổi xuất hiện ở bản sao. PostgreSQL ghi nhật ký thay đổi (WAL). Nhận được WAL và áp dụng xong WAL là hai mốc khác nhau.

Ví dụ 10:00:00 cập nhật địa chỉ, 10:00:02 bản sao mới áp dụng. Đọc ở giây thứ nhất có thể thấy địa chỉ cũ. Màn hình vừa lưu nên đọc từ nguồn đã biết có thay đổi. Báo cáo cho phép chậm 5 giây có thể đọc bản sao nếu đo được độ trễ trong giới hạn.

Nếu mất liên lạc với primary, kiểm nó còn nhận ghi ở đâu không, bản sao đã nhận và áp dụng đến đâu, chấp nhận mất bao nhiêu dữ liệu và dừng bao lâu. Phải ngăn hai máy cùng nhận ghi trước khi đổi vai trò. Bản sao cũng có thể sao chép lệnh xóa nhầm, vẫn cần bản sao lưu để phục hồi. [PostgreSQL về standby](https://www.postgresql.org/docs/current/warm-standby.html).

<a id="s19-l06"></a>
## S19-L06 · Hai máy cùng ghi cache

Cache chung giúp nhiều API tận dụng cùng kết quả. **Chia mảnh** phân các nhóm khóa cho các nút khác nhau. **Sao chép** giữ thêm bản của cùng dữ liệu. Redis Cluster dùng các nhóm gọi là hash slot để phân khóa. Cả hai cơ chế đều không tự giữ cache đồng bộ với DB. [Redis Cluster](https://redis.io/docs/latest/operate/oss_and_stack/reference/cluster-spec/).

Ví dụ A đọc giá cũ rồi bị chậm. B cập nhật giá và xóa khóa. A trở lại ghi giá cũ vào khóa trống. TTL chỉ giới hạn thời gian tồn tại tính từ lúc ghi. So với giá trị hiện có cũng không đủ khi B đã xóa khóa.

Một cách đơn giản khi cần chính xác ngay là đọc DB. Nếu vẫn cần cache, có thể lấy phiên bản hiện tại từ nguồn chuẩn kèm kiểm quyền, chỉ đọc/ghi khóa theo phiên bản đó. A ghi khóa v1 không làm thay đổi khóa v2. Cách này vẫn tốn một lượt kiểm. Luôn giới hạn dữ liệu theo người được phép xem, kể cả khi cache có sẵn.

<a id="s19-l07"></a>
## S19-L07 · Từ mục tiêu đến bản thiết kế

Viết bốn dòng trước khi vẽ. Ai được làm gì? Điều gì phải đúng ngay? Việc gì có thể chờ bao lâu? Hỏng phần nào thì hệ thống phải còn dùng được?

Ví dụ đặt ghế phải giữ duy nhất một chỗ, thư xác nhận có thể đến sau. Trong cùng giao dịch, ghi thay đổi có điều kiện và một dòng công việc mang ID duy nhất (outbox). Nếu giao dịch thất bại, cả hai cùng hủy. Tiến trình chạy nền (worker) đọc công việc sau khi giao dịch thành công, xử lý rồi đánh dấu xong. Nếu dừng giữa lúc gửi và đánh dấu, bên nhận cần nhận diện cùng ID và bỏ qua tác dụng lặp. Một cờ trong RAM không bảo vệ qua lần khởi động lại.

Trên giấy, nêu cách đo thời gian chờ và cách kiểm khi worker dừng rồi chạy lại. Xem [Support Desk qua năm bước](../project/ARCHITECTURE.md) trước khi làm [đề thiết kế](../lessons/S19-L07.md).
