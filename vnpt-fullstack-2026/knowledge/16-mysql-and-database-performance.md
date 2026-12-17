# Củng cố dữ liệu: đổi DBMS và đo hiệu năng

Đây là tầng B. Không cần MySQL/Redis để bắt đầu hoặc công nhận nền PostgreSQL của tầng A. Khi học cụm nào, chỉ chạy những thành phần của cụm đó.

<a id="mysql"></a>
## Chuyển một module nhỏ sang MySQL

SQL cốt lõi chuyển được nhiều ý tưởng, nhưng driver mới không làm mọi schema/query tự tương đương. Kiểm kiểu identity/generated key, boolean, thời gian, collation, so sánh hoa/thường, limit/pagination và transaction mặc định.

Quy trình lab: chọn một module nhỏ → liệt kê schema/query đang dùng → tạo migration riêng theo DBMS → chạy dữ liệu mẫu tương đương → chạy test success/constraint/rollback → ghi khác biệt có bằng chứng. Giữ PostgreSQL gốc để đối chiếu, không sửa bài cũ thành lịch sử mới.

Với isolation/locking, chạy lại lịch hai transaction; không suy từ kết quả PostgreSQL. Cùng tên mức isolation có thể có chi tiết triển khai khác. Chọn đúng tài liệu theo phiên bản MySQL của lab.

<a id="measurement"></a>
## Đo một mục tiêu

“Nhanh hơn” cần định nghĩa: query latency, thời gian API, số query, dữ liệu truyền hay số request hoàn thành trong tải nhất định? Một API chậm có thể do query, pool, network, serialization hoặc phía browser.

Tạo baseline với cùng lượng dữ liệu, cùng điều kiện cache và nhiều lần đo. Giữ tính đúng trước/sau. Thêm index rồi test 10 row không nói nhiều về query trên 100.000 row, nhưng dữ liệu lớn giả lập cũng cần nằm trong tài nguyên lab được phép.

Pagination OFFSET lớn có chi phí khác keyset pagination. Keyset cần quy tắc sort/cursor rõ; không thay format contract mà không cập nhật client/test. Connection pool lớn quá có thể làm DB quá tải thay vì tăng throughput.

<a id="redis"></a>
## Cache-aside và dữ liệu cũ

Cache-aside: ứng dụng hỏi cache, miss thì đọc DB và lưu cache có TTL. Cache không tự biết DB thay đổi. Sau cập nhật cần chiến lược xóa/đổi cache hoặc chấp nhận khoảng dữ liệu cũ có giới hạn được công bố.

Ví dụ báo cáo tổng số phiếu có thể chấp nhận chậm một khoảng ngắn; quyền truy cập hoặc quyết định còn chỗ không nên được tin từ cache cũ tùy tiện. Cache key cần chứa phạm vi dữ liệu, tránh dùng cùng key cho báo cáo của nhiều người.

TTL không giải mọi vấn đề: nhiều request cùng miss có thể cùng đánh DB; dữ liệu lỗi được cache có thể kéo dài lỗi. Bắt đầu một key/TTL/invalidation rõ, mô phỏng cache miss, hit, cập nhật và Redis không sẵn sàng. Đo lợi ích trước khi giữ cache.

<a id="restore"></a>
## Tái lập và phục hồi

Lab chuyển DBMS có database riêng và hướng dẫn reset. Export dữ liệu không tự giữ đầy đủ mọi quyền, extension hoặc cấu hình; mô tả phạm vi backup. Restore xong cần query đối chiếu, không chỉ thấy lệnh exit 0.

Tự kiểm tra: API báo “đã đổi tiêu đề” nhưng danh sách vẫn hiện cũ; tìm bằng chứng để phân biệt cache backend, state frontend và query đọc sai. Nguồn: [MySQL manual](https://dev.mysql.com/doc/refman/8.4/en/), [Redis concepts](https://redis.io/docs/latest/develop/).

<a id="review"></a>
## Tổng kết cụm đã chọn

Mỗi kết luận cần đi kèm phép thử cụ thể. Dữ liệu đọc đúng sau khi đổi DB chưa cho biết ràng buộc còn hoạt động. Truy vấn nhanh hơn chưa cho biết ghi có chậm đi. Một lần đọc cache đúng chưa cho biết người dùng khác có bị lộ dữ liệu. Chọn câu hỏi tương ứng với cụm của bạn rồi ghi [kết quả và giới hạn](../walkthroughs/S14.md#review).
