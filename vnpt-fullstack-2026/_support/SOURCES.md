# Nguồn và mức bằng chứng

Đối chiếu ban đầu 17/12/2026. Tách thông tin tuyển dụng, tài liệu API và kết quả chạy thật. Link hoạt động không chứng minh mọi nhận định đã được xác minh; thông tin chi tiết/giới hạn ở PLAN phần 3.

Bản 1.1 bổ sung [walkthrough](../walkthroughs/README.md), nguồn chính thức tại từng phần để tra sau khi đọc giải thích tại chỗ. Đã đối chiếu [Boot Flyway](https://docs.spring.io/spring-boot/how-to/data-initialization.html), [Angular CLI/proxy](https://angular.dev/tools/cli/serve), [Testcontainers PostgreSQL](https://java.testcontainers.org/modules/databases/postgres/), [Keycloak Docker](https://www.keycloak.org/getting-started/getting-started-docker), [JS adapter](https://www.keycloak.org/securing-apps/javascript-adapter) và [Spring Resource Server](https://docs.spring.io/spring-security/reference/servlet/oauth2/resource-server/jwt.html) khi soạn cấu hình. Runtime mới và phần chưa chạy được phân biệt trong [rà soát1.1](verification/REVISION_REVIEW.md); không biến tài liệu chính thức thành bằng chứng lab đã chạy.

## Nguồn có mã

| Mã | Nguồn | Cách dùng |
| --- | --- | --- |
| R01 | [VNPT Technology — Fullstack](https://vnpt-technology.vn/vi/recruit_detail/58) | Đã đọc nội dung vị trí trong đợt lập kế hoạch; không suy thành chuẩn chung hoặc số lượng toàn thị trường. |
| R02 | [VNPT AI — Java](https://vnptai.io/vi/apply/job10) | Tín hiệu bổ trợ, còn hạn chế truy cập/metadata; không dùng một mình để xếp hạng hay làm chuẩn bắt buộc. |
| R03 | [Softdreams — Java 1–2 năm, TopCV](https://www.topcv.vn/viec-lam/java-developer-tu-1-2-nam-kinh-nghiem/1954519.html) | Đã đọc nội dung vị trí trong đợt lập kế hoạch; không suy thành chuẩn chung hoặc số lượng toàn thị trường. |
| R04 | [Viettel, Trung tâm Kinh doanh thiết bị số — Java, TopCV](https://www.topcv.vn/viec-lam/nhan-vien-lap-trinh-java-tai-cau-giay-ha-noi/1258240.html) | Đã đọc nội dung vị trí trong đợt lập kế hoạch; không suy thành chuẩn chung hoặc số lượng toàn thị trường. |
| R05 | [Kobizo — Junior Java/React, 123job](https://www.123job.vn/viec-lam/junior-dev-fullstack-java-kiem-reactjs-thu-nhap-upto-18-trieu-tai-ha-noi-yreJ4VZjqz) | Tín hiệu bổ trợ, còn hạn chế truy cập/metadata; không dùng một mình để xếp hạng hay làm chuẩn bắt buộc. |
| R06 | [COZWORK — Junior Java, LinkedIn](https://vn.linkedin.com/jobs/view/junior-java-developer-at-cozwork-joint-stock-company-4288735028) | Tín hiệu bổ trợ, còn hạn chế truy cập/metadata; không dùng một mình để xếp hạng hay làm chuẩn bắt buộc. |
| R07 | [Softdreams — Fresher Java, TopCV](https://www.topcv.vn/viec-lam/fresher-java-spring-boot-angular/1080531.html) | Đã đọc nội dung vị trí trong đợt lập kế hoạch; không suy thành chuẩn chung hoặc số lượng toàn thị trường. |
| T01 | [Dev.java — Learn](https://dev.java/learn/) | Nguồn API/cơ chế để tra đúng phiên bản; không thay bằng chứng chạy. |
| T02 | [MDN Curriculum](https://developer.mozilla.org/en-US/curriculum/) | Nguồn API/cơ chế để tra đúng phiên bản; không thay bằng chứng chạy. |
| T03 | [TypeScript Handbook](https://www.typescriptlang.org/docs/handbook/intro.html) | Nguồn API/cơ chế để tra đúng phiên bản; không thay bằng chứng chạy. |
| T04 | [Angular — Testing](https://angular.dev/guide/testing) | Nguồn API/cơ chế để tra đúng phiên bản; không thay bằng chứng chạy. |
| T05 | [Angular — NgModules](https://angular.dev/guide/ngmodules/overview) | Nguồn API/cơ chế để tra đúng phiên bản; không thay bằng chứng chạy. |
| T06 | [Angular — Reactive Forms](https://angular.dev/guide/forms/reactive-forms) | Nguồn API/cơ chế để tra đúng phiên bản; không thay bằng chứng chạy. |
| T07 | [Angular — Version compatibility](https://angular.dev/reference/versions) | Nguồn API/cơ chế để tra đúng phiên bản; không thay bằng chứng chạy. |
| T08 | [Spring Boot — Testing](https://docs.spring.io/spring-boot/reference/testing/index.html) | Nguồn API/cơ chế để tra đúng phiên bản; không thay bằng chứng chạy. |
| T09 | [Spring Boot — Database Initialization](https://docs.spring.io/spring-boot/how-to/data-initialization.html) | Nguồn API/cơ chế để tra đúng phiên bản; không thay bằng chứng chạy. |
| T10 | [Spring Security — Session Management](https://docs.spring.io/spring-security/reference/servlet/authentication/session-management.html) | Nguồn API/cơ chế để tra đúng phiên bản; không thay bằng chứng chạy. |
| T11 | [OWASP — Authorization Cheat Sheet](https://cheatsheetseries.owasp.org/cheatsheets/Authorization_Cheat_Sheet.html) | Nguồn API/cơ chế để tra đúng phiên bản; không thay bằng chứng chạy. |
| T12 | [Keycloak — JavaScript adapter](https://www.keycloak.org/securing-apps/javascript-adapter) | Nguồn API/cơ chế để tra đúng phiên bản; không thay bằng chứng chạy. |
| T13 | [Spring Boot — System Requirements](https://docs.spring.io/spring-boot/system-requirements.html) | Nguồn API/cơ chế để tra đúng phiên bản; không thay bằng chứng chạy. |
| T14 | [PostgreSQL — Tutorial](https://www.postgresql.org/docs/current/tutorial.html) | Nguồn API/cơ chế để tra đúng phiên bản; không thay bằng chứng chạy. |
| T15 | [Angular — Security](https://angular.dev/best-practices/security) | Nguồn API/cơ chế để tra đúng phiên bản; không thay bằng chứng chạy. |
| T16 | [Spring Security — CSRF](https://docs.spring.io/spring-security/reference/servlet/exploits/csrf.html) | Nguồn API/cơ chế để tra đúng phiên bản; không thay bằng chứng chạy. |
| T17 | [Docker Desktop — Windows](https://docs.docker.com/desktop/setup/install/windows-install/) | Nguồn API/cơ chế để tra đúng phiên bản; không thay bằng chứng chạy. |
| T18 | [Testcontainers — Runtime requirements](https://java.testcontainers.org/supported_docker_environment/) | Nguồn API/cơ chế để tra đúng phiên bản; không thay bằng chứng chạy. |
| T19 | [Spring Framework — Error Responses](https://docs.spring.io/spring-framework/reference/web/webmvc/mvc-ann-rest-exceptions.html) | Nguồn API/cơ chế để tra đúng phiên bản; không thay bằng chứng chạy. |
| T20 | [Angular — Serving apps/proxy](https://angular.dev/tools/cli/serve) | Nguồn API/cơ chế để tra đúng phiên bản; không thay bằng chứng chạy. |

## Nguồn bổ sung theo chương

Các chương đặt link chính thức tại đoạn cần tra: Java API, Git, MDN, TypeScript, Hibernate, MySQL, Redis, RabbitMQ, Kafka, Kubernetes, Oracle/Jakarta/MyBatis. Link tra cứu không được ghi là lab đã chạy; xem REPORT và giới hạn trong verification.

## Cập nhật quyết định

Nếu dùng một JD làm căn cứ chính, mở lại nội dung đầy đủ, ghi kinh nghiệm/bắt buộc/ưu tiên/ngày truy cập và đoạn hỗ trợ kết luận. Không mở được thì giữ nhãn hạn chế và chọn theo stack hoặc nguồn khác. Không dùng số kết quả search làm thống kê.

Khi đổi API/major, ghi phiên bản và chạy lại mẫu trước khi công bố hướng dẫn cấu hình mới. Không cập nhật source người học theo suy đoán từ tài liệu phiên bản khác.

## Khả năng truy cập trong lần kiểm cuối

Kiểm HTTP HEAD ban đầu trên 60 URL: 54 trả 200, 6 bị chặn/lỗi kết nối (MySQL manual, một LinkedIn, VNPT AI và ba TopCV). Đây là kiểm đường dẫn, không phải kiểm nội dung hoặc kết luận URL đã chết. Giữ nguồn chính thức và nhãn hạn chế phù hợp. Xem [bản ghi](verification/EXTERNAL_LINK_CHECK.json); nguồn tuyển dụng cần mở lại nội dung khi dùng làm căn cứ mới.

## Tra cứu thêm cho lab tự chọn

- [Docker Compose và tên dịch vụ](https://docs.docker.com/compose/how-tos/networking/) giải thích vì sao Prometheus gọi API theo tên api trong khi trình duyệt dùng cổng máy học.
- [RabbitMQ về xác nhận](https://www.rabbitmq.com/docs/confirms) giúp phân biệt bên phát với bên nhận. [Bài mẫu fanout](https://www.rabbitmq.com/tutorials/tutorial-three-java) minh họa cách phân phối.
- Các chương [giám sát](../knowledge/20-observability.md), [JVM](../knowledge/21-jvm-performance.md) và [thiết kế](../knowledge/22-system-design.md) dẫn tới tài liệu của từng công cụ ngay tại chủ đề.
