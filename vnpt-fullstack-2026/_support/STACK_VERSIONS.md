# Phiên bản của tài liệu 1.1 (giữ snapshot 1.0 để đối chiếu)

Ngày đối chiếu/kiểm chứng: 17/12/2026, giờ địa phương. Đây là bản của mẫu tác giả, không phải mức kỹ năng hoặc xác nhận toàn bộ môi trường thực hành của người học.

| Thành phần | Bản/đường chọn | Bằng chứng |
| --- | --- | --- |
| JDK | Java/Javac 21.0.1 đã có trên máy | Chạy compile/run ví dụ và test; ngôn ngữ dùng `--release 21`, không preview. |
| Maven | 3.9.16 portable / Wrapper | Artifact từ Maven Central, kiểm SHA-512; mẫu Java/Spring verify thành công. |
| Spring Boot | 4.2.0 | Parent/BOM tải được, backend mẫu build và HTTP/DB/auth chạy thật. |
| Spring Framework/Security | Theo BOM, quan sát Framework 7.1.0, Security 7.2.0 | Không ghim lại transitive versions thủ công. |
| JUnit | Jupiter theo BOM Boot, không tự ép JUnit 5 | Mẫu ba test chạy pass; xem dependency thực khi tạo project mới. |
| PostgreSQL | 19.0, image official dùng cho tác giả | SQL, rollback, hai session cạnh tranh và backend JDBC đã chạy. Không dùng DB người học. |
| Node/npm | 22.23.2 / 12.0.2 | Có trên máy, build/test frontend. Không tự nâng npm trong đợt. |
| Angular framework | 22.3.3 | Build với CLI/build 22.3.1 và lockfile thực tế. |
| Angular CLI/build | 22.3.1 | CLI và framework không nhất thiết cùng số patch; giữ cùng dòng tương thích. |
| TypeScript | 6.0.3 | Đúng khoảng Angular 22 yêu cầu; không lấy latest 7.x riêng lẻ. |
| RxJS | 7.8.2 | Được giải quyết trong lockfile của mẫu. |
| Vitest | 5.1.2 | Hai test Angular component/HTTP giả lập đã chạy. |
| Docker server | 29.9.3 | Chỉ dùng container tác giả có nhãn riêng, dừng sau kiểm chứng. |

Angular Material theo dòng Angular 22 khi tới bài UI kit; chưa được kiểm chứng như dependency runtime trong mẫu hiện tại. MySQL/Redis/Keycloak/RabbitMQ/Kafka/Oracle/Kubernetes là lab B/C: phải chọn bản còn hỗ trợ, kiểm tương thích và ghi bản thực trước khi chạy lab đó. Xem phạm vi thử RabbitMQ và Redis trong [báo cáo riêng](verification/README.md).

## Bổ sung bản 1.1

Mẫu [jpa-basics](examples/jpa-basics/README.md) giữ Boot4.2.0/Java21/PostgreSQL19.0; Flyway12.11.0 và Testcontainers2.0.5 do BOM quản lý, dùng artifact/package theo dòng2.x. Sáu test JPA/JDBC container đã chạy không skipped; chi tiết trong [báo cáo1.1](verification/REVISION_REVIEW.md).

Walkthrough tầng B chọn MySQL8.4, Redis8 (ghi patch/digest thực trước lab), Keycloak server26.8.3 theo Docker guide và keycloak-js26.2.5 đã kiểm registry. Adapter/server có nhịp phát hành riêng. Kết quả mẫu Redis dùng riêng cho S19-L06. Material22 và lab Compose/OIDC chưa được kế thừa kết quả runtime từ fixture1.0. Pin patch/digest sau kiểm lab nếu muốn tái lập lâu dài.

Các đoạn minh họa cơ chế không phụ thuộc mọi số patch trên. Với bài cấu hình/import, dùng đúng snapshot đã kiểm hoặc kiểm lại mẫu trước khi đổi dòng. Không tự nâng major trong lúc người học làm dở; cập nhật có mốc, lý do và kiểm chứng riêng.

Nguồn phiên bản: [Spring requirements](https://docs.spring.io/spring-boot/system-requirements.html), [Angular compatibility](https://angular.dev/reference/versions), Maven Central và npm registry. Lockfile/pom của [fixture](verification/README.md) là bản ghi dependencies thực, không suy phiên bản chỉ từ nhãn mới nhất trên trang web.

## Mẫu tự chọn bổ sung

- S13-L08 và S19-L02/L03 dùng `nginx:1.28-alpine`. S16-L05 dùng `rabbitmq:4-alpine` (lúc thử là 4.4.2), Java client 5.37.1 theo BOM Spring Boot 4.2.0.
- S17 dùng Spring Boot 4.2.0, `eclipse-temurin:21-jre`, `prom/prometheus:v3.5.0`, `grafana/grafana:12.2.0`. S18 dùng công cụ đi cùng JDK 21.
- Các tag Docker có thể thay đổi. Ghi phiên bản và mã image khi cần so kết quả hai máy. [Cổng và cách chuẩn bị](ENVIRONMENT.md) · [Phạm vi đã thử](verification/README.md).
