# Môi trường theo đúng thời điểm

Đây là hướng dẫn của bộ học mới. Không yêu cầu cài toàn bộ stack ở S00. Bảng ghi việc cần có khi vào bài, chưa xác nhận người học đã tự thực hiện. Bằng chứng người soạn ở [verification](verification/README.md) được tách riêng.

| Thời điểm | Chuẩn bị | Dấu hiệu sẵn sàng |
| --- | --- | --- |
| S00 | JDK 21, một IDE/editor, PowerShell | Tìm đúng file, `java -version`/`javac -version`, compile/run Hello. |
| S01-L07 | Maven Wrapper/JUnit ở ví dụ tối thiểu | [Ví dụ test](examples/java-basics/README.md) có ba test pass, quan sát được test đỏ trong bản sao lab. |
| S04 | PostgreSQL local, SQL client, database giả riêng | Kết nối đúng đích, SELECT và dựng lại fixture. Chưa cần Docker. |
| S05/S06 | JDBC driver, Spring toolchain, browser/Postman | Phân biệt kết nối DB với request API; một query/endpoint nhỏ chạy được. |
| S07 và các bài nối DB ở S10–S12 | DB test riêng + migration/fixture | Test không ghi vào DB học tay; chạy lại ổn định. |
| S08/S09 | S08 dùng máy chủ tĩnh. Tới S09 chuẩn bị Node/npm, sau đó Angular CLI. | Không dùng file:// cho module/fetch; bộ phiên bản theo STACK_VERSIONS. |
| S10/S11 | API và dev proxy `/api` | HTTP thường chạy trước auth; quan sát cookie/token ở đúng origin. |
| S13 | Docker runtime/Compose rồi Testcontainers | Kiểm điều kiện máy, container/volume thuộc lab riêng; DB ready thật, không chỉ process start. |
| B/C | MySQL/Redis/Keycloak/broker theo cụm | Chỉ mở thành phần đang học, phiên bản/port/dữ liệu riêng và cách dừng/reset. |
| D | Chỉ cần JDK 21 ở S18. S17 và S19-L02/L03 dùng Compose. S19-L06 dùng Redis của S14. | Lệnh jfr có trong JDK. Lab nào cần Docker thì kiểm `docker version` và `docker compose version`. |

<a id="lab-docker"></a>
## Chuẩn bị chung cho các bài Docker tự chọn

1. Chọn **một dòng** dưới đây. Từ `_support/examples/`, chép cả thư mục mẫu vào vùng thực hành riêng. Với events và signals, chép thêm java-basics cạnh nó, giữ `.mvn` và `mvnw.cmd`. Bỏ qua mọi thư mục `target`. Lần đầu cần mạng để tải thư viện và image.
2. Mở PowerShell ngay trong thư mục mẫu vừa chép, cạnh `compose.yaml`. Chạy `docker compose ls -a` và `Get-NetTCPConnection -State Listen | Select-Object LocalPort`. Khi dựng mới, tên project và các cổng của dòng đã chọn phải còn trống. Nếu bị trùng, kiểm tra chủ sở hữu trước khi tiếp tục.
3. Chỉ dùng dữ liệu giả trên 127.0.0.1. Quay lại bài bằng liên kết ở cột đầu, chạy từng lệnh và dừng nếu bước chuẩn bị lỗi.

| Bài | Thư mục mẫu | Project Compose | Cổng trên máy |
| --- | --- | --- | --- |
| [Phát hành](../walkthroughs/S13.md#s13-l08) | release | vnpt-release-lab | 18088 |
| [RabbitMQ](../walkthroughs/S16.md#s16-l05) | events | vnpt-events | 15683 |
| [Giám sát](../walkthroughs/S17.md#setup) | signals | vnpt-signals | API 18087, Prometheus 19090, Grafana 13000 |
| [Cân tải](../walkthroughs/S19.md#s19-l02) | balance | vnpt-balance | 18089 |

Khi nghỉ, dùng lệnh dừng của đúng bài. Giữ lại bằng chứng trước khi dọn lab.

## Một cách chạy chính trong mỗi bài

Tuyến đầu là Windows + PowerShell + Java 21, PostgreSQL local khi đến SQL. Linux và container là nội dung S13; ví dụ lệnh phải ghi rõ shell. Có thể dùng công cụ đã có nếu tương thích, không cài lại máy chỉ để tên tool giống ảnh minh họa.

## Cài công cụ khi cần

Đây là thao tác cho buổi thực hành tương lai, không phải xác nhận công cụ đã cài trên máy người học. Nếu máy đã có bản tương thích thì kiểm và dùng tiếp.

1. **S00 — JDK/editor:** lấy JDK 21 từ [Eclipse Temurin](https://adoptium.net/temurin/releases/?version=21) hoặc nhà cung cấp JDK được chọn. Với Windows chọn installer đúng kiến trúc máy, bật tùy chọn PATH nếu cần. Mở terminal mới, chạy java/javac -version. JDK có compiler; chỉ JRE có thể chưa đủ. Chọn một IDE/editor, tạo file UTF-8, không cần cài nhiều IDE.
2. **S01-L07 — Maven/JUnit:** dùng Wrapper đã có ở [java-basics](examples/java-basics/README.md); copy mẫu sang lab khi thử sửa. Chạy từ thư mục có pom.xml. Không cần cài Maven global. Lần đầu cần mạng tải distribution/dependency; đợi tải hoàn tất, đọc lỗi đầu nếu mạng/proxy chặn.
3. **S04 — PostgreSQL local:** dùng [bộ cài Windows chính thức được PostgreSQL dẫn tới](https://www.postgresql.org/download/windows/). Cài server/client; ghi port thật và giữ credential quản trị ngoài bài làm. Qua pgAdmin tạo login lab và database vnpt_fs_lab_dev/vnpt_fs_lab_test do login đó sở hữu, chỉ dữ liệu giả. Không đổi/xóa DB có sẵn. Nếu login lab chưa có quyền CREATE DATABASE, tạo DB mới bằng tài khoản quản trị cho đúng đích, không cấp superuser chỉ để chạy bài. Kiểm SELECT current_database(), current_user; theo [S04](../walkthroughs/S04.md).
4. **S08/S09 — Node/npm:** lấy dòng tương thích từ [Node downloads](https://nodejs.org/en/download), mở terminal mới, kiểm node --version/npm.cmd --version và STACK_VERSIONS. TS/Angular CLI cài local qua lệnh pinned trong [S09](../walkthroughs/S09.md), không cần đổi PowerShell execution policy toàn máy; dùng npm.cmd/npx.cmd trên Windows. Static server S08 có thể dùng Python/editor đã có, không yêu cầu Node trước bài web.
5. **S13 — Docker:** theo [Docker Desktop Windows](https://docs.docker.com/desktop/setup/install/windows-install/), kiểm yêu cầu virtualization/WSL theo máy. Sau cài, docker version phải có Server. Thiếu điều kiện máy thì ghi blocked, không đổi H2 rồi tuyên bố đã kiểm PostgreSQL. [S13](../walkthroughs/S13.md) có kiểm ready, port, volume và cách dừng đúng lab.

**Cấu trúc lab gợi ý:** một thư mục cha riêng, bên trong java-console, jdbc-lab, boot-lab, web-lab, ts-lab, angular-lab; session/Compose/IAM là các lab tách riêng về sau. Đây không phải yêu cầu tạo tất cả ngay. `$labRoot` trong ví dụ là biến đường dẫn bạn tự chọn, không phải biến HOME của hệ thống. Không dùng các project tham chiếu làm nơi thử lệnh.

**Nếu gặp lỗi:** chưa nhận lệnh→kiểm cài/PATH/terminal mới; dependency tải lỗi→kiểm mạng/proxy; port refused→kiểm process/port; DB authentication→kiểm user/database; lỗi source→đọc compiler. Chỉ thay đúng yếu tố có bằng chứng, không cài lại cả stack cho một dấu chấm phẩy.

Port đề xuất cho thực hành tương lai: API 18080, PostgreSQL 55432, Angular 4200. Kiểm port trống lúc setup và ghi giá trị thực; không đổi project/dịch vụ khác để chiếm port. Database dự kiến `vnpt_fs_lab_dev` và `vnpt_fs_lab_test`, chỉ dữ liệu giả. Tạo/đổi chúng khi đã thống nhất phạm vi thực hành.

Mẫu tác giả dùng port 18181/18182/55439 và container DB tạm riêng; đó không phải dịch vụ người học cần có từ buổi đầu. Các dịch vụ kiểm chứng được dừng sau khi kiểm tra, không để một server nền không giải thích.

## Chẩn đoán trước khi sửa

Với pgAdmin khi mới học SQL: đăng nhập server bằng tài khoản quản trị của bộ cài; mở Login/Group Roles→Create, đặt tên `vnpt_lab`, password lab trong Definition, bật **Can login?** trong Privileges và giữ superuser tắt. Ở Databases→Create, đặt tên DB lab và owner `vnpt_lab`. Tạo kết nối mới dùng user lab tới DB đó, chạy `SELECT current_user,current_database();` để xác nhận. Chỉ tạo role/DB mới cho lab; các DB/project đã có giữ nguyên. Mật khẩu thực bạn chọn được giữ ngoài TXT/Git; placeholder trong ví dụ phải được thay bằng giá trị lab của bạn khi chạy.

1. Xem thư mục hiện tại, đường dẫn file/config và tool version.
2. Kiểm process/địa chỉ/port lắng nghe.
3. Kiểm DBMS/database/schema/user thực đang dùng, che bí mật khi ghi output.
4. Xem lỗi đầu tiên có ý nghĩa và lớp gây lỗi: compiler/runtime/network/SQL/nghiệp vụ/UI.
5. Thay một yếu tố rồi lặp lại input đã thất bại.

Readiness cần kiểm kết nối phục vụ thật. Khi container DB đang init, một server tạm có thể nhận kết nối Unix rồi dừng để khởi động server chính; không chỉ nhìn dòng “started”. Bài lab phải có tiêu chí sẵn sàng cụ thể.

Trong kiểm chứng tác giả, JVM dùng tên zone `Asia/Saigon` bị PostgreSQL image thử nghiệm từ chối. Mẫu được chạy bằng `java -Duser.timezone=UTC ...`, chỉ đổi timezone của process đó. Không đổi timezone Windows hoặc sửa dữ liệu đang có để chữa lỗi cấu hình; phải đọc chính thông báo lỗi và xác định môi trường thật.

## Nếu thiếu công cụ

Làm phần suy luận trước và ghi chưa chạy. Không đánh dấu transaction/lock/cookie đã được chứng minh. PostgreSQL local là tuyến test sớm; chưa có Docker không bắt đổi sang H2 rồi nhận kết luận về PostgreSQL. Khi tới phần container, trạng thái có thể là đang chờ môi trường, không coi đó là bài sai.

Vùng source của người học sẽ được thống nhất riêng khi cần, không mặc định `01-springboot-jpa/`, `02-springboot-mybatis/`, `backend/` hoặc một DB cũ. Quyền cùng đợt giữ hiệu lực, không hỏi lại từng thao tác đã được cho phép. Reset chỉ đúng tài nguyên lab có đích/tên/nhãn rõ.
