# Chạy lại hệ thống và biết nó đang hỏng ở đâu

<a id="linux"></a>
## Linux theo nhu cầu vận hành

Học thư mục, file, quyền, process, port và log trước khi học shell script dài. `pwd`, `ls`, `cd` tương ứng nhu cầu xem nơi đang đứng/liệt kê/chuyển thư mục, nhưng cú pháp khác PowerShell. File executable và quyền đọc/ghi quyết định chương trình có thể làm gì; không chữa mọi lỗi bằng quyền tối đa.

Một process không lắng nghe port mong muốn là vấn đề khác với API trả 500. Kiểm process, địa chỉ listen, port và log khởi động. Tách lỗi app/database/network/config để tránh sửa nghiệp vụ khi database chưa sẵn sàng.

<a id="containers"></a>
## Image, container và volume

Image là gói/các lớp dùng để tạo môi trường chạy; container là một instance đang chạy hoặc dừng từ image. Volume giữ dữ liệu ngoài vòng đời writable layer của container. Xóa container có thể không xóa volume; ngược lại chạy không gắn storage phù hợp có thể mất dữ liệu khi instance bị thay.

Port mapping nối port host với port container; trong network Compose, app thường gọi database theo service name. Localhost bên trong app container là chính app container. Biến môi trường giúp truyền config, không phải kho bí mật thần kỳ; công cụ inspect/log vẫn có thể lộ giá trị nếu dùng không đúng.

Trước bài thực hành, kiểm Docker/điều kiện máy và phạm vi tạo tài nguyên theo [environment](../_support/ENVIRONMENT.md). Không dùng lệnh dọn mọi container/volume để sửa một lab. Chỉ dừng/reset tài nguyên có tên và nhãn thuộc lab đã xác nhận.

<a id="compose-proxy"></a>
## Compose và reverse proxy

Compose mô tả nhiều service của một ứng dụng nhỏ. Database process khởi động chưa chắc sẵn sàng nhận query; health/readiness giúp tách “đã chạy” và “đã phục vụ được”. App cần xử lý mất kết nối/khởi động lại theo phạm vi bài.

Reverse proxy nhận request rồi chuyển tới backend phù hợp. Bản nền phục vụ frontend và `/api` cùng origin, thuận tiện cho session/CSRF. Dev proxy không tự là cấu hình production. TLS ở proxy cần được nối đúng với cách backend hiểu scheme/secure cookie; học từng phần thay vì sao chép cả cấu hình ngoài mạng.

<a id="ci"></a>
## CI tái lập một số kiểm tra

Pipeline cơ bản lấy code, chọn JDK/Node đã khóa, cài dependency từ lockfile, chạy test và build. Cache giảm thời gian, không nên làm build phụ thuộc vào dữ liệu bí mật hoặc trạng thái máy của người viết.

CI xanh chứng minh các bước trong pipeline đã đạt trên commit/môi trường đó. Nó không chứng minh mọi hành vi chưa được test. Học GitHub Actions trong vùng riêng của bài; hiểu mapping sang job/stage/artifact/cache/secret ở GitLab CI, không học thuộc ba file YAML cùng lúc. Jenkins có mô hình tương tự nhưng thêm vận hành server/plugin.

<a id="operations"></a>
## Log, backup và khôi phục

Runbook ghi phiên bản, cách chạy/dừng, cấu hình cần có, health check, vị trí log và cách khôi phục. Người khác theo được runbook là bằng chứng tốt hơn câu “máy tôi chạy được”.

Backup chỉ có giá trị khi restore đã được thử. Dùng dữ liệu giả, phục hồi sang database lab khác rồi đối chiếu row/ràng buộc. Rollback application không tự đảo migration phá dữ liệu; cần kế hoạch thay đổi tương thích hoặc bản backup phù hợp.

Metric như latency/error rate/pool wait bổ sung cho log. Đo trước/sau cùng điều kiện, không dựng Grafana chỉ để có screenshot. Quan sát nhiều dịch vụ và tracing sâu là tầng B/C.

Tự kiểm tra: app container báo không nối được `localhost:5432`; hãy vẽ host/network và xác định localhost thuộc process nào. Nguồn: [Docker getting started](https://docs.docker.com/get-started/), [GitHub Actions](https://docs.github.com/en/actions), [Nginx guide](https://nginx.org/en/docs/beginners_guide.html).
<!-- beginner-expansion-1.1 -->

## Tái lập cần cả dấu hiệu thành công và cách dừng

Image là khuôn chạy, container là instance, volume giữ dữ liệu theo lifecycle riêng. Container started nhưng DB đang init chưa là ready; kiểm kết nối SQL phục vụ thật. Trong Compose, API gọi DB qua service name/internal port, browser gọi published port của proxy. Localhost của container không là host.

Runbook ghi tool/version, cwd, config giả, build/run/stop, port và backup/restore. YAML đã viết chưa là CI đã chạy. Backup file được tạo chưa chứng minh restore usable:cần kiểm row/schema/constraint trên database mới, không ghi đè nguồn.

[Walkthrough S13](../walkthroughs/S13.md) có commands, Dockerfile/Compose/Nginx, Testcontainers và pg_dump/pg_restore; các phần runtime đã/chưa kiểm được báo riêng.
