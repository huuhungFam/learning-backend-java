# Khi một ứng dụng nhỏ cần mở rộng

Đây là tầng C, học theo bài toán được chọn. Nhận diện khái niệm không đòi lập tức dựng mọi broker, cloud và cluster.

<a id="messaging"></a>
## Hàng đợi công việc

Gọi đồng bộ buộc bên gọi đợi kết quả; hàng đợi cho phép giao việc rồi xử lý sau. RabbitMQ phù hợp lab “xếp một thông báo giả lập cho worker”. Producer gửi, broker giữ/chuyển và consumer xử lý. Acknowledgement nói consumer đã xử lý theo giao thức; cần xác định ack xảy ra trước hay sau tác dụng nghiệp vụ.

Nếu worker xử lý xong nhưng mất kết nối trước ack, message có thể được gửi lại. Vì vậy “nhận message một lần” không phải giả định an toàn. Idempotency dùng khóa/tình trạng xử lý để lặp lại không tạo tác dụng nghiệp vụ trùng. Dead-letter giữ message không xử lý được theo quy tắc, không nên là thùng rác không ai xem.

<a id="events"></a>
## Event stream và ranh giới transaction

Kafka nhấn mạnh log/partition/offset và khả năng replay. Consumer group phân chia việc đọc theo partition; yêu cầu thứ tự cần nêu phạm vi, không giả định thứ tự toàn hệ thống. Đọc và so sánh với queue trước khi chọn lab Kafka.

Ghi DB rồi gửi event có một khoảng lỗi: DB commit nhưng gửi thất bại. Outbox ghi thay đổi nghiệp vụ và bản ghi cần phát trong cùng transaction, rồi publisher chuyển ra ngoài. Vẫn phải nghĩ việc gửi lại và consumer idempotent. Đây là cách phối hợp, không biến hai hệ độc lập thành một transaction ACID duy nhất.

<a id="distributed"></a>
## Tách dịch vụ có chi phí

Modular monolith giữ ranh giới module trong một ứng dụng, giảm chi phí triển khai/phối hợp. Microservices thêm network, lỗi từng phần, quan sát, triển khai và nhất quán dữ liệu liên dịch vụ. Chọn tách vì ranh giới/tải/đội ngũ có lý do, không vì số controller tăng.

Timeout giới hạn đợi, retry cần có giới hạn và tính idempotent, circuit breaker tránh tiếp tục dồn tải vào bên đang lỗi trong những điều kiện phù hợp. Retry đồng loạt có thể làm sự cố nặng hơn. “Eventually consistent” phải nói khi nào người dùng thấy dữ liệu cũ và hệ thống xử lý xung đột ra sao.

<a id="cloud"></a>
## Cloud căn bản và Kubernetes

Nhìn cloud qua compute, storage, network, IAM và chi phí. Một VM cần patch/backup/network rule; dịch vụ managed chuyển một số trách nhiệm cho nhà cung cấp, không xóa trách nhiệm quyền dữ liệu và cấu hình ứng dụng.

Kubernetes điều phối workload, rollout, service và config; Helm đóng gói cấu hình triển khai. Chúng không làm code tự an toàn hoặc dữ liệu tự có backup. Học bằng local/sandbox đã thống nhất trước, không tạo tài nguyên trả phí hoặc public endpoint chỉ để hoàn thành một bài đọc.

Tự kiểm tra: worker nhận cùng message hai lần; bạn muốn điều gì ở trạng thái dữ liệu cuối? Nguồn: [RabbitMQ work queues](https://www.rabbitmq.com/tutorials/tutorial-two-java), [Kafka introduction](https://kafka.apache.org/intro), [Kubernetes concepts](https://kubernetes.io/docs/concepts/).

## Dự đoán lỗi theo thứ tự sự kiện

- **Cache** · A đọc dữ liệu cũ. B cập nhật DB rồi xóa cache. A ghi giá trị cũ trở lại cache. TTL chỉ giới hạn thời gian tồn tại của bản cũ.
- **Hàng đợi** · Consumer xử lý xong nhưng dừng trước khi xác nhận. Khi nhận lại cùng sự kiện, làm sao tránh cộng điểm hai lần? Với email bên ngoài, cần kiểm tra riêng cơ chế chống gửi trùng.

[Walkthrough S14](../walkthroughs/S14.md) · [S16](../walkthroughs/S16.md)
