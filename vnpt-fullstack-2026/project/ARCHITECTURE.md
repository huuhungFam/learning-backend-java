# Support Desk qua năm bước

Theo dõi cùng một việc từ khi người dùng tạo phiếu đến lúc nhân viên nhận phiếu. Đây là bản đồ đọc kèm [mốc A–H](MILESTONES.md). Các nhánh có dấu * là lựa chọn để thử riêng. Giữ [quy tắc Tickets](SPEC.md) và [hợp đồng API](API_CONTRACT.md) xuyên suốt.

## 1 · Chạy trên một máy, mốc A–B

```text
Người dùng → Console → Java quản lý phiếu → List trong RAM  (A)
                                          → JDBC → PostgreSQL (B)
```

Ban đầu, thử tạo và tìm phiếu bằng ID. Thoát rồi mở lại chương trình. Khi cần giữ phiếu qua lần tắt máy, thay kho RAM bằng DB. Thử ghi lỗi và kiểm giao dịch có được hủy trọn vẹn không.

## 2 · Nhiều máy gọi cùng một API, mốc C–D

```text
Angular hoặc curl → HTTP → Controller → Service → Repository → PostgreSQL
                            dữ liệu vào   quy tắc    JPA
```

Controller nhận yêu cầu, service điều phối việc tạo phiếu cùng lịch sử trong một giao dịch, repository đọc ghi dữ liệu. Thử trực tiếp API trước khi nối Angular. Nếu API trả đúng mà màn hình trống, kiểm phản hồi và cách giao diện đọc dữ liệu. [Các bước tích hợp](MILESTONES.md#tich-hop).

## 3 · Bảo vệ phiếu và xử lý việc có thể chờ, mốc E–F

```text
Trình duyệt → Security (session, CSRF) → Service kiểm quyền → DB phiếu + lịch sử
                                           └→ Cache đọc*       └→ Outbox*
                                                                ↓
                                              Worker* ← Hàng đợi* ← Bộ phát*
```

Khi hai AGENT cùng nhận một phiếu OPEN, kiểm quyền và dùng expectedVersion cho lệnh claim ở mốc F. Chỉ một thay đổi được ghi cùng một dòng CLAIMED. Kiểm lại phạm vi đọc của người thua trước khi trả 404 hoặc 409. [Quy tắc xung đột](API_CONTRACT.md#concurrency).

Nếu cần thông báo trễ, ghi ý định gửi vào outbox cùng giao dịch. Worker có thể đọc ngay bảng đó. Chỉ thêm [broker](../lessons/S16-L05.md) khi cần tách nhiều bên nhận. Thử giao lại cùng ID. Chỉ thêm [cache](../lessons/S14-L03.md) cho đường đọc đã đo, kiểm quyền trước khi trả dữ liệu. Phiên ở S11 vẫn dùng được.

## 4 · Phát hành và tìm lỗi, mốc G

```text
CI → bản đã kiểm → phê duyệt → chạy bằng Compose → thử nhanh → giữ hoặc quay lui*
Trình duyệt → proxy → API → DB
                       ├→ log có trace ID*
                       └← Prometheus lấy số đo* ← Grafana truy vấn*
```

Thử [phát hành lỗi](../lessons/S13-L08.md). Sau đó dùng [lab giám sát](../lessons/S17-L01.md) để phân biệt API có thể trả 503 với việc mất kết nối. Nếu nghi JVM gây chậm, [đo trên mẫu Java](../lessons/S18-L01.md) trước khi đổi cấu hình. Các lab chạy riêng, không yêu cầu ghép cả bộ công cụ vào Tickets.

## 5 · Chịu thêm tải và sự cố, mở rộng tự chọn

```text
                 ┌→ API A ─┐
Khách → cân tải ─┤         ├→ kho phiên chung*
                 └→ API B ─┘→ DB chính → bản sao cho phép đọc trễ*
```

Hai API chỉ minh họa đường đi. Chọn số bản theo tải sau khi mất một bản. Cả A và B đều phải kiểm phiên, quyền và phiên bản theo cùng quy tắc. Quyết định nhận phiếu tại DB chính. Nếu dùng bản sao cho báo cáo, đặt giới hạn độ trễ và kiểm cách xử lý khi vượt giới hạn.

**Tự thử** · Che một API, rồi che bộ cân tải. Mỗi lần, vẽ lại đường còn phục vụ được và ghi điều chưa chứng minh trên một máy. [Thực hành S19](../walkthroughs/S19.md) · [Chọn bài mở rộng](../ROADMAP.md#mo-rong)
