# HTTP và mạng cần để làm backend

Mục tiêu là biết request dừng ở đâu, không học thuộc toàn bộ mô hình mạng trước khi viết API.

## Một request đi từ máy khách tới API

Ví dụ URL http://localhost:8081/api/v1/categories có scheme http, host localhost, port 8081 và path /api/v1/categories. Với domain công khai thường cần DNS tìm địa chỉ; localhost/hosts/cache không nhất thiết tạo một DNS query ra mạng.

Trong bài local HTTP này, kết nối dùng TCP đến cổng app. HTTPS còn có TLS để bảo vệ kết nối và xác minh chứng chỉ. HTTP/1.1 và HTTP/2 thường chạy trên TCP; không khái quát thành “mọi HTTP dùng TCP”, vì HTTP/3 dùng QUIC trên UDP. Tháng này chỉ cần nhận biết giới hạn đó.

**Điểm nhớ: tìm đúng nhà, đúng cửa rồi mới đọc đúng phiếu.** Host/address là nhà, port là cửa, HTTP method/path/body là việc muốn làm. Ví dụ chỉ để nhớ tầng kiểm tra, không thay sơ đồ giao thức.

## Từ cần hiểu trước khi làm lab

| Từ | Hiểu ngắn gọn |
| --- | --- |
| Client / server | Bên gửi request / bên nhận và xử lý request trong lượt giao tiếp đang xét |
| DNS / port | Cơ chế tra tên host ra địa chỉ / số cổng giúp kết nối đến dịch vụ trên máy đích |
| TCP / TLS | Giao thức kết nối truyền dữ liệu tin cậy / giao thức bảo vệ dữ liệu trên kết nối và kiểm chứng chỉ khi dùng HTTPS |
| Header / body | Thông tin đi kèm request/response / phần nội dung, chẳng hạn JSON; header không phải field trong JSON |
| Origin / preflight | Bộ scheme-host-port / request OPTIONS mà browser gửi trước một số request để kiểm chính sách CORS |
| Proxy / upstream | Thành phần trung gian nhận request / dịch vụ phía sau mà thành phần đó chuyển request tới |
| Host / container | Máy chạy Docker / môi trường tiến trình được Docker cô lập; localhost được hiểu theo nơi tiến trình đang chạy |

## Phân biệt các nhóm lỗi

| Hiện tượng | Kiểm trước | Điều chưa được kết luận |
| --- | --- | --- |
| Không phân giải được hostname | DNS/tên host/hosts | Chưa biết controller có lỗi hay không |
| Connection refused | App có lắng nghe đúng host/port không | Chưa phải lỗi validation JSON |
| Connect timeout | Kết nối/mạng/firewall/đích | Không mặc định là SQL chậm |
| Read timeout sau khi đã kết nối | Log app, downstream, DB và timeout từng tầng | Tăng timeout chưa chắc sửa nguyên nhân |
| HTTP 404/405/415 | Path/method/Content-Type | TCP có thể đã kết nối bình thường |
| HTTP 401/403 | Token, quyền, trạng thái user | Không coi là DNS hỏng |
| HTTP 502/504 khi có proxy | Proxy và upstream | Phải xác định tầng phát sinh |
| Browser báo CORS, Postman gọi được | Origin, preflight và response headers | CORS không thay authentication |

Một lần Test-NetConnection thành công không chứng minh API trả đúng nghiệp vụ; một response HTTP lỗi vẫn có thể chứng minh kết nối đã tới HTTP server.

## Lab N01 Quan sát trước khi thay đổi

Từ terminal riêng, chỉ đọc trạng thái, không tắt service:

```powershell
Test-NetConnection -ComputerName localhost -Port 8081
curl.exe -i 'http://localhost:8081/actuator/health'
```

Nếu app chưa chạy, ghi đúng kết quả thất bại; đó không phải bài đã pass. Sau khi chốt bật app, chạy lại để so sánh.

Muốn quan sát DNS public có thể dùng:

```powershell
Resolve-DnsName example.com
```

Không cần bật VPN, sửa DNS hoặc tắt firewall để hoàn thành bài. Mọi thay đổi cấu hình phải có lý do từ bằng chứng và phạm vi được đồng ý.

## Lab N02 HTTP request và response

Gửi GET Category public; ghi status, Content-Type, body. Sau đó thử path không có, method không hỗ trợ và body sai Content-Type trên endpoint có đủ quyền. Dự đoán kết quả trước khi chạy, đối chiếu với contract thật.

Phân biệt method và path; header Authorization khác JSON body; status HTTP khác field status trong một wrapper JSON. Khi app cần login, dùng token đúng backend và không ghi token vào bài nộp.

## Lab N03 CORS không phải quyền nghiệp vụ

Origin gồm scheme, host và port. http://localhost:5173 khác http://localhost:8081; localhost khác 127.0.0.1. Browser có thể gửi OPTIONS preflight trước request thực.

Ví dụ quan sát preflight trên app local đã được chốt chạy:

```powershell
curl.exe -i -X OPTIONS 'http://localhost:8081/api/v1/categories' -H 'Origin: http://localhost:5173' -H 'Access-Control-Request-Method: POST' -H 'Access-Control-Request-Headers: authorization,content-type'
```

curl không tự chặn đọc response như browser; phải kiểm Access-Control-Allow-* và request tiếp theo để kết luận. Đừng sửa bằng cách cho mọi origin hoặc vô hiệu hóa security. Không gửi credential thật tới dịch vụ ngoài.

## Lab N04 localhost trong Docker

App chạy trên host nối PostgreSQL qua localhost:5433 của MyBatis. App trong Compose dùng service DNS postgres:5432. Trong container, localhost trỏ về chính container đó, không phải host hay container DB bên cạnh.

Giữ nguyên schema nghiệp vụ, giải thích vì sao cùng DB có hai địa chỉ truy cập tùy nơi đứng. Đây là bài đọc cấu hình trước khi sửa DB_URL.

## Đầu ra cần nộp

Bảng gồm URL/nơi gọi, dự đoán, lỗi hoặc response thật, tầng đã xác minh và bước kiểm tiếp. Có ít nhất một lỗi kết nối, một lỗi HTTP và một tình huống CORS/Compose được giải thích. Nếu chưa có Docker, ghi bài thực hành container chưa chạy; không điền output tưởng tượng.

Nguồn: [HTTP overview](https://developer.mozilla.org/en-US/docs/Web/HTTP/Guides/Overview), [CORS](https://developer.mozilla.org/en-US/docs/Web/HTTP/Guides/CORS).
