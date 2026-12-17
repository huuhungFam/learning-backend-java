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

## Kiểm tra trước khi bàn giao

Thử làm theo hướng dẫn trên thư mục sạch. Ghi phiên bản, thư mục chạy, cấu hình mẫu, lệnh khởi động và cách dừng. Kiểm tra một câu SQL sau khi DB sẵn sàng, một request qua proxy và dữ liệu sau khi phục hồi sang DB mới. Đánh dấu riêng bước nào mới đọc cấu hình và bước nào đã chạy.

[Walkthrough S13](../walkthroughs/S13.md)

<a id="s13-l08"></a>
## S13-L08 · Phát hành và quay lui (B, tự chọn)

Nếu muốn quan sát lỗi trong một API sau khi chạy, có thể học riêng [S17](../lessons/S17-L01.md) ở tầng D ngay sau S13-L07.

CI kiểm tra thay đổi bằng build và test. Với **continuous delivery**, bản đã kiểm có thể đưa lên môi trường đích sau quyết định phát hành. Nếu tự động đưa lên môi trường thật ngay khi qua đủ kiểm tra thì đó là **continuous deployment**.

Ví dụ một bản web đã qua test. Bạn chọn bản, đưa nó lên máy, thử nhanh một chức năng quan trọng (smoke test) rồi quyết định giữ hay quay về bản tốt gần nhất (rollback). Trang báo bảo trì vẫn có thể trả 200. Vì thế cần so cả nội dung mong đợi với phiên bản vừa chọn.

Trong [lab](../walkthroughs/S13.md#s13-l08), ba tệp HTML đóng vai các bản đã đóng gói. Chỉ bước triển khai trên máy, kiểm và quay lui được tự động hóa. Không có pipeline phát hành thật. Thay container có thể gây gián đoạn. Quay lui ứng dụng cũng không tự hoàn tác thay đổi schema hay dữ liệu. [Làm bài](../lessons/S13-L08.md).
