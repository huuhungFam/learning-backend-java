# Kế hoạch Java Fullstack hướng VNPT — học lại từ nền tảng

> Bản kế hoạch/nội dung 1.1 · Cập nhật sau tự đánh giá: 17/12/2026 · Course: `vnpt-fullstack-2026-v1`.
> Trạng thái: đã bổ sung bài cụ thể, walkthrough và kiểm nhất quán. Source dự án Tickets và bài làm cá nhân vẫn là thực hành tương lai. Kiểm chứng kỹ thuật không thay việc quan sát học thực tế của người mới.
> Nhánh dành cho bộ mới: `vnpt-fullstack-2026`. Số 2026 là tên bộ tài liệu, không phải hạn hoàn thành.

**Cách dùng** · Mở [hướng dẫn học](STUDY_GUIDE.md) để bắt đầu. Dùng [mục lục](CATALOG.md) để tra bài. Kế hoạch này lưu lý do chọn công nghệ, phạm vi và các quyết định trước đây.

**Hiện tại** · 20 chặng, 135 bài, 405 gợi ý. [20 bài bổ sung](ROADMAP.md#mo-rong) đều tự chọn. Tuyến A vẫn kết thúc ở S13-L07. Xem [kiến trúc qua năm bước](project/ARCHITECTURE.md).

**Đợt rà soát trước khi mở rộng** · Giữ 17 chặng, 115 bài và 345 gợi ý. Rút gọn phần hướng dẫn lặp, bổ sung [các bước tích hợp Tickets](project/MILESTONES.md#tich-hop) và tách [ba lựa chọn của S14](ROADMAP.md#chon). Các mục ở phần nhật ký phản ánh thời điểm lập kế hoạch.

Lịch sử · [Bản 1.1](_support/verification/REVISION_REVIEW.md) · [Kiểm chứng trước xuất bản](_support/verification/BEGINNER_READINESS.md) · [Dọn nhánh](_support/verification/BRANCH_CLEANUP.md).

## 1. Yêu cầu đã chốt và phạm vi của bản kế hoạch

| Nội dung | Quyết định thiết kế |
| --- | --- |
| Điểm bắt đầu | Người học tự mô tả đã nghỉ học lâu, lệ thuộc vào việc AI sinh code và gần như quên nền. Thiết kế từ mức mới bắt đầu; đây chưa phải kết quả kiểm tra năng lực. |
| Mục tiêu | Hiểu và tự thực hành được Java Fullstack: Java, Spring Boot, Angular, SQL, bảo mật, kiểm thử và vận hành cơ bản. Có nền để đọc yêu cầu tuyển dụng VNPT và doanh nghiệp khác. |
| Thời gian | Không đặt hạn tháng/tuần, không yêu cầu học bù, không chạy đua hoàn thành danh sách công nghệ. |
| Nhịp học | Nhẹ nhàng, một ý mới chính mỗi buổi, được học lại và chia nhỏ bài. Chuyển chặng dựa trên bằng chứng thực hành. |
| Tài liệu | Giải thích bằng tiếng Việt rõ ràng, thân thiện với người mới; giữ thuật ngữ tiếng Anh kèm nghĩa; ví dụ có đầu vào, kết quả và giải thích. |
| Lựa chọn công nghệ | Xem nguồn VNPT và nơi tuyển khác. Khi chưa đủ dữ liệu so sánh tần suất, chọn thứ phù hợp stack và khả năng học; ghi rõ lý do. |
| Tính độc lập | Viết mới nội dung, ví dụ, bài tập và tiến độ. Không sao chép bài làm, điểm, checkpoint hoặc lịch học của các bộ cũ. |

Người học đã yêu cầu rà lần cuối và thực thi nếu chốt. Bản 1.0 triển khai tài liệu, bài/TXT chưa điền, contract, khung tiến độ, điểm dẫn và công cụ kiểm/bàn giao. Ví dụ tác giả được kiểm chứng bằng source riêng và dữ liệu giả trong tài nguyên tạm, không sửa source/DB/cấu hình project cũ. Chưa có bài học hay đánh giá của người học; không commit/push/deploy trong đợt này.

Nhánh Git vẫn chia sẻ lịch sử và các file sẵn có của repository. “Lộ trình mới hoàn toàn” ở đây là độc lập về chương trình và dữ liệu học; không phải xóa lịch sử hoặc xóa tài liệu cũ.

### 1.1. Phạm vi cần đạt và cách đọc kế hoạch

| Tầng | Phạm vi | Ý nghĩa hoàn thành |
| --- | --- | --- |
| A — Nền Fullstack | Phần nền của S00–S13, các mốc sản phẩm A–G | Tự xây, giải thích, kiểm thử và chạy lại được ứng dụng Java/Spring/PostgreSQL/Angular có bảo mật cơ bản. Chuyên đề nâng sâu được ghi riêng không chặn mốc này. |
| B — Củng cố stack | S14: MySQL, hiệu năng/Redis; S15: JWT/OAuth2/OIDC/Keycloak; S12-L06/L07 và lab phát hành S13-L08 | Là phần học tiếp được đề xuất để bao quát stack mục tiêu. Có thể hoàn thành từng cụm, không phải điều kiện công nhận tầng A. |
| C — Chuyên đề chọn theo hướng | Oracle/PLSQL, Java web cũ, messaging/hệ phân tán/cloud/Kubernetes ở S16 và chuyên đề liên quan | Chọn theo nhu cầu hoặc sở thích sau nền tảng; không bắt học sâu mọi công nghệ để kết thúc chương trình chính. |
| D — Nâng cao tự chọn | S17 giám sát, S18 JVM, S19 thiết kế | Chọn chặng theo nhu cầu, không cần hoàn tất tầng C. |

Tầng A là cột mốc năng lực của bộ học, không tương đương chức danh hay cam kết tuyển dụng. Giữ các cụm B ban đầu để củng cố stack. S13-L08, tầng C và D có thể bổ sung dần. Không có hạn hoàn thành cho bất kỳ tầng nào.

Ba mức đích dùng trong chương trình: **G — giải thích được**, **H — thực hành được với hướng dẫn**, **T — tự làm được một biến thể và kiểm chứng**. Đây là yêu cầu đầu ra của nội dung, chưa phải mức đã đạt của người học. Quy trình thu bằng chứng nằm ở phần 5.2.

| Phạm vi | Mức đích |
| --- | --- |
| S00–S03: chạy chương trình, Java, OOP, collection, test quy tắc nhỏ | T; công cụ sâu và API ít dùng chỉ cần H/tra cứu. |
| S04–S07: SQL, HTTP/JDBC, REST, JPA và transaction cơ bản | T; giải thích khóa/xung đột ban đầu ở G, thí nghiệm nâng sâu theo S12. |
| S08–S10: web nền, TypeScript, Angular và tích hợp | T cho luồng giao diện chính; không yêu cầu tự xây UI kit hoặc state framework. |
| S11: xác thực, quyền tài nguyên và bảo vệ session | T cho cấu hình/hành vi đã học và test âm; cơ chế mật mã ở G. |
| S12 phần nền: module, shared state, xung đột và test hệ thống | T cho một cách xử lý xung đột; G/H cho JVM và đồng thời căn bản. |
| S13 phần nền: chạy lại, đóng gói, CI, log và phục hồi lab | T theo runbook đã xác định. Lab phát hành cục bộ S13-L08 ở B có đích H. |
| S14/S15: chuyển đổi DBMS, cache và IAM | H cho tích hợp mẫu, sau đó T cho một thay đổi nhỏ và kiểm chứng trong từng cụm được chọn hoàn thành. |
| Tầng C | G để định vị; H/T chỉ với lab chuyên đề đã chọn, không áp cho toàn bộ danh mục. |
| Tầng D | H cho các lab có hướng dẫn, G cho bài tính và thiết kế trên giấy. |

Số chặng thể hiện thứ tự đọc mặc định, không phải mọi chặng trước đều là tiên quyết bắt buộc. Các nhánh độc lập và điều kiện cụ thể được ghi tại phần 6. Đọc mục 1.1 để biết đích, mục 5 để biết cách học, mục 6 để biết nội dung; phần nguồn và triển khai dành cho việc tra cứu/soạn giáo trình.

## 2. Kết quả rà soát khung trước

Stack ban đầu lấy từ [cuộc chat do người học cung cấp](https://chatgpt.com/share/6b22c5d5-0560-83ec-b61d-a68c6b018d17), đã đọc được trong phiên trao đổi trước. Cuộc chat là đầu vào về định hướng; các kết luận tuyển dụng cần đối chiếu với nguồn gốc.

| Cần bổ sung hoặc đổi | Cách đưa vào bộ mới | Vì sao |
| --- | --- | --- |
| Thêm chặng làm quen lại | File/thư mục, terminal, chương trình chạy như thế nào, IDE, đọc lỗi và debug | Người gần như bắt đầu lại cần biết quan sát chương trình trước khi dùng framework. |
| Tách Java thành nhiều phần | Cú pháp → hàm → OOP → Collections/API → ứng dụng nhỏ | Tránh vừa gặp class, generic, annotation và Spring trong cùng bài. |
| Bổ sung thói quen kiểm tra | Dự đoán kết quả, chạy thử, trường hợp biên, kiểm thử nhỏ ngay khi đã hiểu hàm | Chạy được một lần chưa chứng minh chương trình đúng. |
| Tăng SQL và cơ chế dữ liệu | NULL, constraint, transaction, index, JDBC trước JPA | Hiểu việc database thực hiện thay vì chỉ gọi repository. |
| Làm rõ nền web | HTTP, browser, JSON, cookie, origin, mạng cơ bản | Là kiến thức dùng chung cho backend, frontend và Security. |
| Bổ sung frontend nền tảng | HTML/CSS/JavaScript trước TypeScript, sau đó mới Angular | Có thể lần theo lỗi khi framework không che được cơ chế bên dưới. |
| Bổ sung chất lượng giao diện | Ngữ nghĩa HTML, bàn phím, label, responsive, trạng thái loading/empty/error | Fullstack cần tạo được luồng sử dụng rõ ràng, không chỉ có form gửi request. |
| Đổi thứ tự Security | Vệ sinh dữ liệu và bí mật xuyên suốt; session/phân quyền trước OAuth2/OIDC/Keycloak | Không buộc người mới triển khai hệ thống phát hành token từ đầu. |
| Hiện đại hóa có kiểm soát | Angular standalone, Reactive Forms, kiểm thử theo công cụ hiện hành | Có phần đọc code cũ riêng để không trộn hai thế hệ hướng dẫn. |
| Bổ sung kỹ năng phần mềm | Phân tích yêu cầu, Git, viết lỗi tái hiện được, review, tài liệu | Cần biết giải thích và bàn giao thay đổi. |
| Tách tiến độ học khỏi AI | Ghi rõ trợ giúp; luyện sửa biến thể mới và giải thích sau nghỉ | Giảm tình trạng hiểu khi nhìn code nhưng không tự viết hoặc sửa được. |
| Bỏ lịch cố định và tỷ lệ cứng | Không áp 2–3 tháng hoặc phần trăm thời gian từ cuộc chat | Quỹ thời gian đã được xác nhận là không giới hạn. |
| Đặt công nghệ lớn đúng chỗ | Redis, IAM sau hệ thống cơ bản; messaging/cloud sau đó; Kubernetes chuyên sâu tùy hướng | Giữ đủ đường mở rộng mà không dồn nhiều công cụ vào lúc bắt đầu. |

“Đầy đủ” được hiểu là bao quát năng lực của stack đã chọn: hiểu cơ chế, làm được, kiểm thử được và giải thích được lựa chọn. Không có điểm kết thúc để biết hết mọi công nghệ của ngành CNTT; nội dung ngoài stack được ghi rõ mức độ và điều kiện học tiếp.

## 3. Đối chiếu tuyển dụng và giới hạn của bằng chứng

### 3.1. Cách đọc nguồn

- Ưu tiên trang chính thức của doanh nghiệp; dùng tin đăng trên nền tảng tuyển dụng để bổ sung khi có nội dung cụ thể.
- Đọc phần yêu cầu và kinh nghiệm, không suy từ tiêu đề hoặc nhãn “Junior”. Một tin có thể đòi nhiều hơn mức nhãn gợi ý.
- Cùng một vị trí đăng ở nhiều URL/nền tảng không tính thành nhiều nhu cầu độc lập.
- Phân biệt bắt buộc, ưu tiên và công nghệ xuất hiện trong mô tả công việc.
- Đây là khảo sát định tính có chủ đích, thiên về Java Backend/Fullstack ở Việt Nam; không phải mẫu ngẫu nhiên đại diện thị trường.
- Không dùng tổng kết quả tìm kiếm, số tin trên trang danh sách hoặc số người cần tuyển để suy ra tỷ lệ phổ biến công nghệ.
- Ngày truy cập không phải ngày đăng. Tin hết hạn vẫn có thể tham khảo yêu cầu lịch sử; không coi là cơ hội đang mở.

### 3.2. Nguồn tuyển dụng đã đọc

Các mô tả sau là tóm tắt, không sao chép nguyên JD.

| Mã | Nguồn | Phạm vi và tín hiệu dùng cho kế hoạch |
| --- | --- | --- |
| R01 | [VNPT Technology — Fullstack](https://vnpt-technology.vn/vi/recruit_detail/58) | Trang chính thức, ghi 1–2 năm kinh nghiệm, hạn 31/12/2026. Yêu cầu Java/OOP, nền dữ liệu/giải thuật và một trong Angular/React. Spring/JPA, nhiều DBMS và container nằm ở phần ưu tiên. |
| R02 | [VNPT AI — Java](https://vnptai.io/vi/apply/job10) | Ghi tối thiểu một năm. Nêu Java 17/21+, Spring Boot, REST và SQL; MySQL/PostgreSQL/Oracle là các lựa chọn. GitLab CI/Jenkins, OAuth2/OIDC/Keycloak và kiểm chứng code AI là tín hiệu mở rộng. Nội dung đọc qua kết quả tìm kiếm; mở trực tiếp có lúc báo lỗi, nên cần đối chiếu lại trước khi viết bài chi tiết. |
| R03 | [Softdreams — Java 1–2 năm, TopCV](https://www.topcv.vn/viec-lam/java-developer-tu-1-2-nam-kinh-nghiem/1954519.html) | Tin ghi 1–2 năm và chấp nhận thời gian thực tập/thực tế. Trọng tâm Java/OOP, MySQL hoặc SQL Server, nền HTML/CSS/JS; Spring và Angular được ưu tiên. Hạn hiển thị 31/12/2026. |
| R04 | [Viettel, Trung tâm Kinh doanh thiết bị số — Java, TopCV](https://www.topcv.vn/viec-lam/nhan-vien-lap-trinh-java-tai-cau-giay-ha-noi/1258240.html) | Nhãn kinh nghiệm một năm nhưng nội dung khá rộng: Angular/Spring, Oracle, Redis, Docker và GitLab. Hạn 16/12/2026, đã qua tại ngày rà soát. Dùng để nhận diện hướng mở rộng, không lấy toàn bộ làm chuẩn nhập môn. |
| R05 | [Kobizo — Junior Java/React, 123job](https://www.123job.vn/viec-lam/junior-dev-fullstack-java-kiem-reactjs-thu-nhap-upto-18-trieu-tai-ha-noi-yreJ4VZjqz) | Tin tổng hợp đã hết hạn, mô tả dùng Spring Boot/React và làm việc với BA/QA. Trường kinh nghiệm hiển thị lỗi nên chỉ dùng xác nhận React cũng xuất hiện, không dùng so sánh mức kinh nghiệm hay tần suất. |
| R06 | [COZWORK — Junior Java, LinkedIn](https://vn.linkedin.com/jobs/view/junior-java-developer-at-cozwork-joint-stock-company-4288735028) | Trang đã đọc nêu ít nhất một năm, Spring/JPA, MySQL/Postgres và JUnit. Ngày đăng chỉ ở dạng tương đối; truy cập lại không ổn định. Nguồn bổ trợ, không dùng kết luận xu hướng theo năm. |
| R07 | [Softdreams — Fresher Java, TopCV](https://www.topcv.vn/viec-lam/fresher-java-spring-boot-angular/1080531.html) | Hạn 30/06/2025, đã hết hạn. Nhãn dưới một năm nhưng phần thân yêu cầu 6 tháng–1 năm. Dùng tham khảo trình tự nền Java/SQL/web; không tính thành doanh nghiệp độc lập thứ hai so với R03. |

Một tin tổng hợp FPT IS tìm thấy có tiêu đề Java/Angular nhưng thân mô tả ReactJS. Không sử dụng tin đó để kết luận Angular nhiều hơn React hoặc ngược lại.

### 3.3. Kết luận sử dụng được

1. Java, Spring, SQL và nền tảng lập trình là hướng nhất quán với mục tiêu đã chọn.
2. Angular và React đều có tín hiệu. Chọn Angular theo định hướng Java Fullstack của bộ này và nguồn VNPT; chưa đủ căn cứ tuyên bố nó được tuyển nhiều hơn toàn thị trường.
3. PostgreSQL và MySQL đều phù hợp. Chọn PostgreSQL học sâu cơ chế; MySQL có lab chuyển đổi thuộc tầng B. Lab này cần có bằng chứng khi hoàn thành cụm MySQL, nhưng không chặn tầng A. Đây là lựa chọn chương trình, không phải kết luận PostgreSQL phổ biến hơn.
4. Oracle có nhu cầu thực tế trong một số hệ thống doanh nghiệp. Có nhánh SQL/PLSQL sau khi đã chắc SQL, không bắt đầu bằng ba hệ quản trị cùng lúc.
5. Với migration, UI kit, công cụ E2E hoặc hệ thống CI, mẫu JD này không đủ để xếp hạng. Chọn theo khả năng tích hợp và mục tiêu học, ghi rõ trong bảng quyết định.
6. Không gán kiến thức mọi vị trí của tập đoàn VNPT cho một ứng viên Fullstack. Không tự suy ra mức nghề nghiệp hay khả năng trúng tuyển từ việc học xong tài liệu.

### 3.4. Độ chắc của nguồn và điều kiện sử dụng

| Nhóm bằng chứng | Nguồn hiện có | Được dùng đến đâu |
| --- | --- | --- |
| Đã đọc trang gốc/chính thức | R01 | Hỗ trợ các yêu cầu đã nêu cho đúng vị trí; không suy thành chuẩn chung cả VNPT. |
| Đã đọc nội dung tin trên nền tảng | R03/R04/R07 | Hỗ trợ kỹ năng của tin đó, giữ cảnh báo kinh nghiệm/ngày hết hạn; không xem như đã đối chiếu bản nội bộ doanh nghiệp. |
| Bổ trợ, hạn chế khả năng xác minh | R02: đọc qua kết quả tìm kiếm; R05: trường kinh nghiệm lỗi; R06: truy cập lại không ổn định | Ghi là tín hiệu tham khảo, không dùng một mình để quyết định nội dung bắt buộc hoặc tuyên bố tần suất. |

Trước khi dùng một JD làm căn cứ chính cho chương/chuyên đề, người soạn cần mở lại phần yêu cầu đầy đủ, ghi ngày truy cập, kinh nghiệm, bắt buộc/ưu tiên và đoạn thông tin hỗ trợ kết luận trong `SOURCES.md`. Nếu không truy cập được thì giữ trạng thái chưa đối chiếu đầy đủ; dùng nguồn khác có nội dung kiểm chứng được hoặc nêu rõ lựa chọn dựa vào stack. Không điền thông tin thiếu bằng suy đoán.

Chỉ mở lại quyết định công nghệ khi mục tiêu học đổi, có dữ liệu so sánh phù hợp hơn hoặc có vấn đề tương thích/duy trì. Không đổi stack chỉ vì một JD mới. Nếu muốn kết luận công nghệ nào xuất hiện nhiều hơn, phải có mẫu cùng nhóm vị trí/thời gian/khu vực, loại trùng và tách yêu cầu/ưu tiên; bản này chưa có thống kê đó.

## 4. Bảng quyết định công nghệ

Đây là lựa chọn đã chốt cho bản kế hoạch 1.0. Mã T trong bảng là tài liệu kỹ thuật ở cuối file. Bảng có cả công nghệ tầng A, B và C; việc xuất hiện ở đây không tự làm nó thành bắt buộc của tầng A. Mức đích và tầng xem mục 1.1 và từng cụm tại phần 6.

| Nhóm lựa chọn | Chọn cho tuyến chính | Phần đối chiếu/học sau | Cơ sở |
| --- | --- | --- | --- |
| Ngôn ngữ backend | Java 21 | Đọc khác biệt dự án Java 17 và bản LTS mới khi cần | Khớp stack mục tiêu, R02. Không dùng tính năng preview trong bài nền. |
| Framework web | Spring Boot + Spring MVC | Servlet nền để hiểu cơ chế; WebFlux học sau nếu có nhu cầu | R01–R03; một mô hình request/response đồng bộ trước. |
| Build | Maven và Maven Wrapper | Đọc cấu trúc Gradle sau | Phù hợp Spring và cách tổ chức một dự án Java cho người mới; chưa có bằng chứng tần suất để xếp hạng Maven/Gradle. |
| Truy cập dữ liệu | SQL → JDBC → Spring Data JPA/Hibernate | MyBatis/JdbcTemplate khi cần đối chiếu SQL viết tay | R01/R06 và mục tiêu hiểu ORM. MyBatis không phải điều kiện học JPA. |
| Database chính | PostgreSQL | MySQL thực hành sau; Oracle/PLSQL nhánh chuyên đề | R01–R04/R06; tập trung một DBMS trước. Không coi cách khóa/isolation của các hệ giống nhau. |
| Quản lý schema | Flyway với migration SQL | Liquibase đọc hiểu khi dự án cần | Dùng lại kiến thức SQL, tích hợp Spring; T09. Không tuyên bố Flyway được tuyển nhiều hơn. |
| Frontend framework | Angular + TypeScript | React/Next/Vue chỉ giới thiệu để định vị | R01/R03/R04, phù hợp tuyến đã chọn; R05 cho thấy lựa chọn khác vẫn tồn tại. |
| Angular kiến trúc | Standalone, router, DI, typed Reactive Forms | Đọc NgModule và template-driven form ở chuyên đề code cũ | T05/T06; Angular khuyến nghị standalone cho code mới. |
| Trạng thái và bất đồng bộ | State cục bộ/Signals; RxJS cho luồng bất đồng bộ và HTTP | NgRx khi có bài toán đủ phức tạp | Giảm công cụ dư thừa; vẫn học Observable, subscription, hủy request và xử lý lỗi. |
| Giao diện | CSS nền → SCSS cơ bản → Angular Material | PrimeNG/Bootstrap/Tailwind nhận diện, không làm nhiều UI kit trong một dự án học | Phù hợp Angular; chưa đủ bằng chứng tuyển dụng để xếp hạng UI kit. |
| Node | Node.js bản LTS tương thích + npm | Không mở thêm backend Node | Là công cụ build/test frontend; đối chiếu bảng tương thích T07. |
| Auth bản đầu | Spring Security, session/cookie và RBAC | Token/JWT sau khi hiểu HTTP và phân quyền | Chọn cách ít thành phần để thấy rõ cơ chế; T10/T11. |
| IAM mở rộng | OAuth2/OIDC + Keycloak, Spring Security OAuth2 Client/Resource Server | Phân biệt session/BFF với SPA dùng token | R02, T12. Không tự xây authorization server hoặc bộ mật mã. |
| Backend test | JUnit Jupiter, Mockito khi cần, Spring test; PostgreSQL riêng cho test | Testcontainers sau phần Docker S13; nhận diện JUnit cũ khi đọc dự án | R06, T08. Phiên bản JUnit đi theo BOM của Spring Boot đã chọn. Không yêu cầu container để học transaction lần đầu. |
| Frontend test | Angular TestBed + Vitest | Đọc Jasmine/Karma trong code cũ | Angular CLI hiện dùng Vitest cho dự án mới, T04. |
| Kiểm thử đầu cuối | Playwright cho vài luồng quan trọng | Cypress chỉ đối chiếu khi cần | Một công cụ phù hợp việc chạy browser/CI; chưa có bằng chứng thị trường để xếp hạng. |
| API và tài liệu | OpenAPI; Postman cho thao tác quan sát | Biết đọc request dưới dạng HTTP/curl | R02; Postman không thay cho kiểm thử tự động. |
| Kiểu kiến trúc | Một ứng dụng phân lớp, sau đó tổ chức module theo nghiệp vụ | Modular monolith → bài tách dịch vụ nhỏ khi đã đủ nền | Tránh cần vận hành nhiều dịch vụ ngay từ đầu. |
| Cache | Redis, sau khi đo được vấn đề hoặc có bài toán cụ thể | Không mở MongoDB chỉ để thêm một database | R04; học TTL, dữ liệu cũ và invalidation cùng lúc với cache. |
| Logging/quan sát | SLF4J/Logback, health, metric cơ bản, correlation ID | Micrometer/Prometheus/Grafana/ELK ở phần mở rộng | Phù hợp Spring; học đọc log trước khi dựng nhiều hệ thống quan sát. |
| Vận hành | Linux căn bản, Docker, Compose, Nginx | Cloud và Kubernetes sau | R01/R02/R04; tiếp cận một máy và một hệ thống nhỏ trước. |
| CI | GitHub Actions để thực hành trong repo này | Đối chiếu cùng pipeline sang GitLab CI; Jenkins đọc khái niệm | Repo có `.github/workflows/`; R02/R04 có tín hiệu GitLab. Đây là lựa chọn theo môi trường, chưa phải xếp hạng thị trường. |
| Messaging | RabbitMQ cho lab hàng đợi công việc đầu tiên | Kafka khi học event streaming, consumer group và replay | Chọn theo bài toán hàng đợi; chưa đủ dữ liệu R01–R07 để nói broker nào phổ biến hơn. |
| Công cụ phát triển | Một IDE Java, một editor frontend, browser DevTools, một SQL client | Dự kiến IntelliJ IDEA + VS Code + DBeaver; điều chỉnh theo công cụ đã có và điều kiện giấy phép | Dùng công cụ để quan sát và sửa lỗi; không coi thuộc phím tắt IDE là năng lực lập trình. |
| Sinh code hỗ trợ | Viết tường minh lúc học nền, mapping DTO thủ công trước | Lombok/MapStruct sau khi hiểu code tương đương | Tránh giấu constructor, accessor, mapping và lỗi dữ liệu với người mới. |

### 4.1. Quy tắc phiên bản

- Java 21 là baseline ngôn ngữ của kế hoạch này.
- Trước khi tạo project, chọn một dòng Spring Boot ổn định còn được duy trì và tương thích Java 21; khóa bản cụ thể cùng dependency do BOM quản lý. Không lấy cấu hình cũ trong repo làm mặc định.
- Tài liệu Spring Boot chính thức hiện hiển thị dòng 4.2; vì vậy không khóa sẵn JUnit 5 hoặc chép nguyên hướng dẫn Boot 3 vào project mới. T08 và T13 là nơi kiểm tra, không phải bằng chứng bộ mẫu đã chạy.
- Angular, CLI, Material, Node, TypeScript và RxJS phải theo cùng ma trận tương thích T07. Không tự cài bản mới nhất từng gói độc lập.
- Ghi bản thực chạy trong `STACK_VERSIONS.md` khi triển khai. Ví dụ, lệnh chạy và nguồn tài liệu phải phù hợp bản đó; không tự nâng major trong lúc học dở một chặng.
- Phân biệt phần dùng được lâu dài (cơ chế, SQL cơ bản, OOP) và phần cần kiểm tra lại (API thư viện, công cụ test, cấu hình bảo mật).
- Bản kế hoạch này chưa kiểm chứng build/runtime của bất kỳ tổ hợp phiên bản mới nào.

### 4.2. Chuẩn bị môi trường đúng thời điểm

Tuyến chạy đầu tiên dự kiến là **Windows + PowerShell + JDK 21**, PostgreSQL cài local cho S04–S12. Dùng một cách chính trong mỗi bài, không xen lệnh Linux vào ví dụ Windows mà thiếu nhãn. Linux trở thành nội dung riêng ở S13. Đây là thiết kế cho các đợt thực hành sau, chưa phải xác nhận đã cài hoặc chạy trên máy người học.

| Thời điểm | Cần chuẩn bị | Kiểm tra tối thiểu trước khi vào bài |
| --- | --- | --- |
| S00 | JDK, một IDE, terminal; Git sau file đầu tiên | Xác định đúng thư mục, phiên bản Java và chạy một chương trình nhỏ; đọc được diff của thay đổi. |
| Cuối S01/đầu S02, trước test tự động đầu tiên | Project Java tối thiểu, Maven Wrapper, dependency JUnit phù hợp | Chạy được một test đúng và quan sát một test cố ý sai; giải thích lệnh đã chạy. Không cần biết hết Maven. |
| Trước S04 | PostgreSQL local, một SQL client, tài khoản và database lab riêng | Kết nối, xem database/schema hiện tại, chạy SELECT đơn giản; biết dựng lại dữ liệu mẫu. |
| Trước S05/S06 | JDBC driver, cấu hình local, browser DevTools/Postman; bộ phiên bản Spring đã chốt | Gọi được database từ chương trình nhỏ hoặc đọc được lỗi kết nối; API mẫu trả HTTP/JSON. |
| Trước phần module/fetch của S08 và S09 | Node/npm tương thích, static dev server; Angular CLI khi tới Angular | Trang được phục vụ qua HTTP, không hướng dẫn fetch từ `file://`; chạy script build/test nhỏ đúng package và thư mục. |
| S07–S12, trước test tích hợp DB | Database test riêng, migration, fixture dữ liệu và cách reset | Test không ghi vào database học tay; chạy lại cho kết quả ổn định, có bằng chứng trên PostgreSQL thật. |
| Đầu S13 | Docker/container runtime đáp ứng máy và điều kiện sử dụng; Compose | Chạy một container mẫu, đọc log, hiểu dữ liệu nào tạm/dữ liệu nào giữ. Kiểm tra điều kiện máy theo T17. |
| Sau phần Docker cơ bản của S13 | Testcontainers và runtime tương thích T18 | Chạy lại một nhóm test DB với container riêng, quan sát vòng đời và dọn dẹp; không coi “skipped” là đã kiểm tra DB. |
| Tầng B/C | MySQL/Redis/Keycloak/broker theo từng lab | Chỉ mở thành phần của lab đang học; khóa phiên bản, port và dữ liệu riêng, có hướng dẫn dừng/reset. |
| Tầng D | [Môi trường lab](_support/ENVIRONMENT.md) | S18 chỉ cần JDK 21. S17 và phần thực hành Nginx của S19 dùng Compose. S19-L06 cần Redis của S14. |

Quy ước môi trường dự kiến:

- Project mới có vùng làm việc riêng được chốt trước khi viết source. Mỗi hướng dẫn ghi thư mục chạy, lệnh, kết quả mong đợi và cách sửa lỗi thường gặp.
- Port dự kiến: API `18080`, PostgreSQL local `55432`, Angular dev server `4200`; kiểm tra khả dụng lúc setup rồi ghi giá trị thực trong tài liệu. Không chiếm lại port hoặc đổi cấu hình project cũ theo suy đoán.
- Tách database `vnpt_fs_lab_dev` và `vnpt_fs_lab_test`; tên chỉ là dự kiến, cần xác nhận phạm vi tạo khi thực hành. Lab chỉ chứa dữ liệu giả, reset phải chỉ đúng database/schema lab và có hướng dẫn kiểm tra đích.
- Đưa cấu hình mẫu không có bí mật vào tài liệu; cấu hình local thật nằm ngoài Git. Giải thích phần cấu hình frontend được browser nhìn thấy.
- Nếu máy chưa đáp ứng Docker, vẫn học/test trên PostgreSQL local. Phần container/Testcontainers được đánh dấu đang chờ môi trường và chưa hoàn thành; không thay bằng H2 rồi công bố đã chứng minh hành vi PostgreSQL.
- Không cần cài Docker/WSL trước buổi Java đầu tiên. Không tăng số công cụ chỉ để “đủ stack”.

## 5. Cách tổ chức học nhẹ nhàng

### 5.1. Nhịp một buổi

Mốc tham khảo là 60–90 phút, có nghỉ; được chia thành hai lượt ngắn hơn nếu mệt. Không cần ngồi đủ thời gian mới được tính là đã học.

1. Nhớ lại một ví dụ nhỏ đã học, có thể mở ghi chú nếu cần.
2. Gặp một tình huống cụ thể và một ý mới chính.
3. Xem ví dụ tối thiểu, dự đoán kết quả rồi chạy/quan sát khi đến buổi thực hành.
4. Tự làm một biến thể ngắn; nếu kẹt, nhận gợi ý từng mức.
5. Ghi điều đã rõ, chỗ chưa rõ và điểm bắt đầu lần sau.

Sau một cụm bài có buổi ôn, sửa lỗi và nghỉ. Không quy định phải xong một chương mỗi buổi. Có thể dừng ở một bước rõ ràng, tiếp tục lần sau mà không “nợ tiến độ”.

### 5.2. Từ biết đến tự làm

Mỗi mục kiến thức cần bằng chứng phù hợp, không dùng một điểm tổng để che lấp lỗ hổng:

| Mức quan sát | Ví dụ bằng chứng |
| --- | --- |
| Nhận biết | Chỉ ra phần đầu vào/đầu ra và gọi đúng khái niệm. |
| Giải thích | Nói được vì sao chương trình ra kết quả đó, có thể dùng tiếng Việt. |
| Làm với hỗ trợ | Hoàn thành khi có ví dụ, checklist hoặc gợi ý; ghi rõ hỗ trợ. |
| Tự làm | Giải một biến thể chưa thấy, dùng tài liệu tra API khi cần và nêu được cách kiểm tra. |
| Nhớ lại sau nghỉ | Sau một khoảng nghỉ phù hợp, tự sửa hoặc giải thích một tình huống mới cùng cơ chế. |

Mốc chuyển chặng có thể gồm nhiều lần kiểm tra nhỏ, không thi nhiều giờ liên tục. Quên một phần thì quay lại đúng phần đó. Tra tài liệu chính thức là kỹ năng hợp lệ; cần phân biệt tra API với để AI làm thay phần tư duy cần luyện.

Một bài/nhóm bài dùng để chuyển chặng phải khai báo trước:

1. Việc cần làm và kiến thức đang kiểm tra; ví dụ mẫu đã xem không được dùng nguyên làm bài độc lập.
2. Đầu vào, kết quả mong đợi, trường hợp thường/biên/lỗi và cách quan sát. Chỉ đòi những trường hợp phù hợp mục tiêu bài.
3. Mức đích G/H/T; tài liệu, ghi chú và công cụ được dùng. Mặc định được tra API/tài liệu, không chép lời giải của chính bài.
4. Cách ghi trợ giúp: **tra cứu**, **gợi ý khái niệm**, **chỉ vị trí/cách sửa**, **xem code lời giải**. Hai mức sau cần một biến thể khác để có bằng chứng T cho phần được trợ giúp.
5. Tiêu chí đạt từng mục và lỗi cần ôn. Không lấy việc làm tốt giao diện bù cho quy tắc dữ liệu/phân quyền sai.
6. Bằng chứng chạy: lệnh, bản công cụ liên quan, input/output hoặc kết quả test. Nếu chưa chạy được thì ghi review tĩnh hoặc bị chặn môi trường, chưa xác nhận hành vi runtime.

Được chuyển tiếp khi các mục đích T của cụm đã có bằng chứng phù hợp và không còn lỗ hổng tiên quyết chặn bài sau; mục H/G được đánh giá đúng mức của nó. Phần củng cố hoặc tùy chọn còn thiếu được giữ riêng. Nếu cần gợi ý, cho ôn đúng khái niệm và thử lại bằng biến thể mới; không bắt làm lại cả chặng, không giới hạn số lần thử, không gắn thời hạn thi.

### 5.2.1. Bài độc lập sau nghỉ

“Sau nghỉ” nghĩa là không làm ngay tiếp nối việc vừa xem lời giải: mặc định kiểm tra ngắn ở một buổi sau, sau khi đã chuyển sang hoạt động khác. Không bắt chờ đủ số ngày và không dùng kiểm tra tốc độ. Bài nhỏ có thể được làm trong nhiều lượt nếu cần.

Người soạn ghi sẵn cơ chế giữ nguyên và chi tiết thay đổi của biến thể, đồng thời ẩn lời giải khỏi đề. Nếu người học chỉ còn nhớ mẫu mà chưa giải thích được lựa chọn, ghi mức có hỗ trợ và cho ôn, chưa gán tự làm. Phần 6.3 đưa ví dụ bằng chứng; đây chưa phải đề kiểm tra đang được giao.

### 5.3. Quy ước tương tác và dùng AI

- Khi học tương tác: mỗi lượt một câu ngắn rồi chờ. Đề cơ bản bằng tiếng Anh có hỗ trợ tiếng Việt; giải thích kiến thức bằng tiếng Việt khi cần.
- Khi tự học qua file: đọc/chấm phần đã nộp cùng ngữ cảnh phụ thuộc, không ép chờ từng câu.
- Có thuật ngữ mới phải giải nghĩa trước; không đánh lỗi ngữ pháp thành lỗi kỹ thuật.
- Trình tự trợ giúp gợi ý: nhắc mục tiêu → câu hỏi định hướng → gợi ý vị trí lỗi → ví dụ tương tự → lời giải có giải thích khi cần.
- Không cấm AI. Lúc luyện nền, thử viết cách làm bằng lời hoặc vài dòng code trước; nhờ AI giải thích một điểm hẹp, sau đó tự sửa và kiểm chứng.
- Bài có AI hỗ trợ được ghi nhận đúng mức. Bài tự làm dùng biến thể mới, không chỉ chép lại lời giải vừa xem.
- Không đưa mật khẩu, token, dữ liệu cá nhân thật hoặc dữ liệu nội bộ vào prompt, ví dụ và log.
- Không khởi động bài kiểm tra hay chấm mức năng lực chỉ vì đã tạo kế hoạch này.

### 5.4. Ôn tích lũy và trở lại sau khi nghỉ

- Sau một cụm khoảng 3–5 bài nhỏ, dành một lượt ôn nếu phù hợp sức học; đây là điểm nhắc để người dạy cân nhắc, không phải lịch bắt buộc. Chọn một việc mới học và một việc cũ liên quan, không ôn toàn bộ danh sách.
- Khi học frontend kéo dài, xen một bài Java/SQL nhỏ đã biết; khi trở lại backend, có thể ôn một request/giao diện. `CATALOG.md` sẽ ghi bài ôn đi kèm để tránh quên một tuyến trong thời gian dài.
- Khi quay lại sau nghỉ, đọc điểm dừng cuối, nhắc lại bối cảnh và làm một thao tác quen thuộc. Nếu còn nhớ thì tiếp tục; nếu vướng thì ôn đúng phần đó. Không tự mở bài thi chẩn đoán toàn diện hoặc đặt lại tiến độ.
- Khi người học yêu cầu lưu checkpoint, ghi bài/câu đang dở, cách chạy gần nhất, mức trợ giúp và việc nên ôn lần tới. Việc ôn không tự sửa STATE nếu chưa có yêu cầu lưu.
- Nếu một bài vượt quá sức một buổi, tách tại một kết quả trung gian quan sát được: chạy được hàm, đọc được truy vấn hoặc nhận được response. Bài tách thêm không có nghĩa là học chậm hay nợ lịch.
- Khi mắc cùng một điểm sau vài lượt trợ giúp, đổi cách minh họa: bảng giá trị, sơ đồ hoặc ví dụ nhỏ hơn. Giảm số yếu tố mới trước khi tăng số bài luyện.

## 6. Chương trình theo điều kiện tiên quyết

Số chặng là đơn vị tổ chức tài liệu, không phải số tuần. Mỗi dòng nội dung dưới đây còn phải tách thành nhiều bài, mỗi bài có thể có nhiều buổi.

### S00 — Làm quen lại với việc viết và chạy chương trình

- **Điều kiện:** không yêu cầu nền lập trình được xác nhận trước.
- **Học:** source và chương trình chạy; file/thư mục, đường dẫn tuyệt đối/tương đối, terminal hiện ở đâu, biến môi trường/PATH ở mức sử dụng; input → xử lý → output; JDK/JVM; IDE và debugger; lỗi biên dịch, lỗi khi chạy và lỗi logic. Git dùng lưu thay đổi cơ bản sau khi có file đầu tiên.
- **Ví dụ:** chương trình in lời chào, thay một giá trị, dự đoán kết quả; chủ động tạo lỗi nhỏ rồi đọc thông báo.
- **Đầu ra:** tự chạy lại chương trình, tìm đúng file cần sửa và mô tả một lỗi bằng kết quả mong đợi/thực tế.

### S01 — Java cơ bản và tư duy giải bài

- **Điều kiện:** S00.
- **Học:** kiểu dữ liệu, biến, toán tử, biểu thức boolean; if/switch, vòng lặp; hàm/tham số/return; phạm vi biến; array và String; phân rã yêu cầu, bảng ví dụ, trường hợp rỗng/sai; debug từng bước. Sau khi hiểu hàm, có mini-bài project Maven/JUnit để kiểm tra đầu ra; không chờ học xong Collections/Stream mới test tự động.
- **Ví dụ:** tính tổng các số hợp lệ; tìm phiếu theo mã trong một danh sách nhỏ; nhập sai thì giải thích và cho nhập lại.
- **Đầu ra:** tự viết chương trình nhỏ từ mô tả ngắn, kiểm tra trường hợp thường và trường hợp biên.

### S02 — OOP và cách mô hình hóa đơn giản

- **Điều kiện:** S01.
- **Học:** class/object, constructor, field/method; primitive/reference, null, truyền tham số; encapsulation, interface, composition và inheritance; static/final; record và enum ở ví dụ thích hợp; equals/hashCode trước khi dùng tập hợp dựa trên hash; exception và hợp đồng của hàm.
- **Ví dụ:** `SupportTicket` có trạng thái và quy tắc đóng/mở; từ chối chuyển trạng thái không hợp lệ.
- **Đầu ra:** tách dữ liệu và hành vi hợp lý, giải thích object nào thay đổi sau một lời gọi hàm, viết được quy tắc nghiệp vụ nhỏ.

### S03 — Collections, API Java, DSA cơ bản và test đầu tiên

- **Điều kiện:** S02.
- **Học:** List/Set/Map/Queue; generics; comparator; tìm kiếm, sắp xếp, Big O qua ví dụ vừa sức; lambda/Stream sau vòng lặp; Optional hợp lý; BigDecimal, ngày giờ/múi giờ, file I/O, UTF-8, try-with-resources. Tiếp tục Maven/dependency và test từ mini-bài cuối S01/đầu S02; không đưa tất cả API vào cùng bài.
- **Ví dụ:** quản lý phiếu trong bộ nhớ; loại mã trùng, lọc trạng thái, sắp theo ngày; lưu/đọc một file nhỏ; kiểm thử quy tắc chuyển trạng thái.
- **Đầu ra:** chọn collection có lý do, hiểu code vòng lặp tương đương Stream, tự viết test giúp phát hiện một lỗi thật.

### S04 — SQL và PostgreSQL nền tảng

- **Điều kiện:** tư duy dữ liệu cơ bản từ S01–S03; không cần Spring.
- **Học:** database/table/row; kiểu dữ liệu, NULL và logic ba giá trị; SELECT/INSERT/UPDATE/DELETE; PK/FK/UNIQUE/CHECK; JOIN, GROUP BY/HAVING, subquery; quan hệ và chuẩn hóa đủ dùng; transaction/ACID nhập môn; index và EXPLAIN ở ví dụ nhỏ. CTE/window function ở bài củng cố, không dồn vào bài SELECT đầu tiên.
- **Ví dụ:** khách hàng, phiếu, nhân viên xử lý và lịch sử trạng thái; thống kê số phiếu theo trạng thái, tránh đếm trùng do JOIN.
- **Đầu ra:** tự thiết kế schema nhỏ, viết truy vấn và dùng constraint bảo vệ một quy tắc. Nêu rõ thao tác nào phải cùng transaction.

### S05 — Cách web hoạt động và JDBC

- **Điều kiện:** S03/S04.
- **Học:** hai cụm độc lập: web/mạng với client/server, URL, DNS, IP/port, TCP/TLS, HTTP/JSON/cookie/origin; JDBC với PreparedStatement, quản lý kết nối và transaction. Không yêu cầu biết HTTP để hiểu JDBC. Browser DevTools/Postman dùng quan sát web; SQL client/log dùng quan sát dữ liệu.
- **Ví dụ:** phác họa đường đi khi xem một phiếu; chương trình Java ghi phiếu và lịch sử bằng SQL tham số hóa.
- **Đầu ra:** đọc được request/response, giải thích đường đi dữ liệu và rollback khi bước ghi thứ hai thất bại.

### S06 — Spring Core, Spring Boot và REST API

- **Điều kiện:** S02/S03/S05.
- **Học:** DI bằng ví dụ Java thuần trước; IoC/bean/context; constructor injection; Boot starter và auto-configuration; MVC/controller/service; DTO, validation, lỗi tập trung; status code; pagination/filter/sort; config/profile, log; OpenAPI và unit/API test.
- **Ví dụ:** API quản lý phiếu dùng bộ nhớ trước; request sai trả lỗi rõ ràng, tài nguyên không tồn tại xử lý riêng.
- **Đầu ra:** tự viết một endpoint mới, giải thích object được tạo ở đâu, validation ở đâu và cách thử thành công/thất bại. Response thống nhất nhưng không ép mọi lỗi thành HTTP 200.

### S07 — JPA/Hibernate và dữ liệu nhất quán

- **Điều kiện:** S04/S06.
- **Học:** entity và persistence context; vòng đời, dirty checking, flush; mapping và quan hệ; ownership; repository/JPQL; fetch và N+1; DTO/projection; ranh giới transaction, rollback, proxy và self-invocation ở mức cần dùng; migration Flyway; optimistic locking. Đọc SQL do ORM tạo ra.
- **Ví dụ:** thay repository bộ nhớ bằng PostgreSQL; thêm phiếu và lịch sử trong một transaction; hai người cùng sửa một phiếu.
- **Đầu ra:** dùng migration dựng lại schema, chứng minh rollback, tìm N+1 trong ví dụ đã học và có test tích hợp trên database PostgreSQL test riêng. Chạy PostgreSQL local ở đây; Testcontainers có lab sau Docker S13. H2 không thay bằng chứng về khóa/isolation của PostgreSQL.
- **Chia buổi:** transaction/locking là cụm riêng sau mapping cơ bản; không yêu cầu hiểu tất cả trong bài entity đầu tiên.

### S08 — HTML, CSS và JavaScript cho người mới

- **Điều kiện:** cụm HTTP của S05; không bắt buộc hoàn thành toàn bộ Spring/JPA trước HTML/CSS/JavaScript. Ví dụ giao diện đầu dùng dữ liệu tĩnh; tới fetch cần endpoint đơn giản ở S06 hoặc backend mẫu do người soạn cung cấp.
- **Học:** tài liệu HTML/ngữ nghĩa; form/label, bàn phím và accessibility cơ bản; CSS box model, cascade, layout Flex/Grid, responsive; JavaScript types/function/object/array; scope/closure; DOM/event; module; Promise/async-await, fetch; event loop nhập môn; cookie/storage và giới hạn bảo mật. Chuẩn bị static dev server khi dùng module/fetch theo mục 4.2.
- **Ví dụ:** màn hình danh sách phiếu, form tạo phiếu và gọi API; có loading/empty/error, không chỉ happy path.
- **Đầu ra:** dựng được trang nhỏ không cần framework, dùng DevTools tìm request lỗi và xử lý form có phản hồi dễ hiểu.

### S09 — TypeScript và Angular nền tảng

- **Điều kiện:** S08; hiểu object, module và bất đồng bộ JavaScript.
- **Học:** cụm TypeScript tách khỏi cụm Angular: type/interface, union/narrowing, generics, strict null; kiểu không tự xác thực JSON runtime. Sau đó Node/npm/lockfile, Angular CLI/standalone/template; binding, control flow, input/output, lifecycle; service/DI, router, Signals cục bộ, Material sau CSS nền.
- **Ví dụ:** chuyển màn hình phiếu sang component Angular; trạng thái phiếu có kiểu rõ ràng và thông báo lỗi có ngữ cảnh.
- **Đầu ra:** tự thêm component và route, giải thích dữ liệu đi từ đâu đến đâu. Chưa bắt dùng state store toàn cục.

### S10 — Angular thực tế và tích hợp fullstack

- **Điều kiện:** S06/S07/S09.
- **Học:** typed Reactive Forms, validation; Observable cơ bản trước luồng RxJS phức tạp; HttpClient và các operator cần thiết; hủy subscription/request, tìm kiếm có debounce và tránh kết quả cũ đè kết quả mới; interceptor; state loading/empty/error, lazy loading; test service/component/HTTP bằng TestBed/Vitest; hợp đồng API và thay đổi schema tương thích. Đặt proxy `/api` trước lần gọi backend đầu để chuẩn bị luồng session ở S11.
- **Ví dụ:** danh sách → xem → tạo → cập nhật phiếu; tìm kiếm có phân trang; báo lỗi field và lỗi server rõ ràng.
- **Đầu ra:** lần theo một luồng từ browser đến SQL, tự sửa một lỗi tích hợp và kiểm thử hành vi của form/HTTP.

### S11 — Security Fundamentals và bảo mật ứng dụng

- **Điều kiện:** HTTP/cookie, API, dữ liệu và một luồng giao diện đã rõ. Thói quen giữ bí mật và SQL tham số hóa đã có từ chặng trước.
- **Học:** tài sản/nguy cơ, trust boundary, xác thực khác phân quyền; password hashing khác mã hóa; Spring Security filter chain; session/cookie/logout, RBAC, quyền trên từng tài nguyên; XSS/CSRF/CORS, SQL injection, TLS, validation server, secrets và log an toàn; test âm cho quyền truy cập.
- **Ví dụ:** khách chỉ xem phiếu của mình; nhân viên chỉ xử lý phiếu được phân công; sửa ID trên URL hoặc gọi API trực tiếp vẫn bị kiểm tra.
- **Đầu ra:** không nhầm route guard/ẩn nút với phân quyền backend; giải thích lựa chọn session và cookie; có test 401/403 và truy cập chéo người dùng phù hợp hợp đồng API.
- **Giới hạn lab:** chạy local với tài khoản/dữ liệu giả. Không mở endpoint chưa bảo vệ ra Internet trước khi hoàn thành phần liên quan.
- **Tích hợp:** thực hành theo luồng cùng origin qua proxy, session/CSRF và hợp đồng tại mục 7.4; phân biệt cookie phiên đăng nhập với CSRF token. CORS riêng origin là bài đối chiếu sau, không phải cách sửa mọi lỗi 403.

### S12 — Thiết kế, JVM, đồng thời và kiểm thử hệ thống

- **Điều kiện:** nền Java, transaction và dự án nhỏ đã hoạt động.
- **Học:** các cụm riêng: thiết kế module/SOLID; JVM/process/thread/shared state; test xung đột và optimistic locking; test hệ thống/E2E. Phần nền cần hiểu một request có thể chạy cùng request khác và chọn một cách giữ đúng quy tắc. Executor/timeout, pessimistic locking/deadlock/isolation thuộc tầng B. Chẩn đoán JVM sâu ở S18, tầng D.
- **Ví dụ:** hai nhân viên cùng nhận phiếu; tái hiện lỗi, chọn cách đảm bảo quy tắc và kiểm thử. Dùng Playwright cho một số hành trình quan trọng khi đã tích hợp.
- **Đầu ra:** tầng A tự tái hiện xung đột, dùng một cách xử lý đúng và giải thích/test được kết quả; giải thích stack/heap/shared state ở mức G/H. Thread dump/profiling và các chiến lược khóa khác là tầng B, không chặn hoàn thành nền. Không yêu cầu tự viết thư viện concurrency.
- **Chia buổi:** đây là nhiều cụm bài riêng; chỉ bắt đầu concurrency sau khi biến, reference và transaction đã vững.
- **Liên hệ sớm:** S06 ghi rõ repository bộ nhớ chỉ là mô hình học, không mặc nhiên an toàn khi nhiều request cùng sửa dữ liệu; không bắt người học triển khai thread pool trước S12.

### S13 — Linux, đóng gói, CI và vận hành hệ thống nhỏ

- **Điều kiện:** ứng dụng tích hợp có test và cấu hình môi trường rõ.
- **Học:** filesystem/permission/process/port/log trên Linux; build artifact, Docker image/container/volume/network; Compose, health/readiness, Nginx, HTTPS ở lab phù hợp; biến môi trường và secrets; CI build/test; backup/restore database, chạy migration và kế hoạch khôi phục; log/correlation ID/metric căn bản.
- **Ví dụ:** dựng ứng dụng + database + reverse proxy từ hướng dẫn; cố ý làm sai cấu hình rồi phân biệt lỗi app/database/network.
- **Đầu ra:** người khác chạy lại được trên môi trường đã mô tả; pipeline kiểm tra build/test; biết dừng/khởi động và phục hồi dữ liệu lab.
- **Phạm vi:** kế hoạch có học triển khai; quyền triển khai thật, cài công cụ, thay cấu hình máy hoặc xuất bản được xác định riêng khi đến bước đó.
- **Phân tầng:** tầng A cần đóng gói/chạy lại, CI, đọc log và phục hồi lab theo hướng dẫn. Sau Docker cơ bản, chuyển nhóm test DB sang Testcontainers; việc này có bằng chứng riêng. Phát hành cục bộ thuộc B. Quan sát API và bài tập cân tải nằm ở S17 và S19 thuộc D.

### S14 — Củng cố database, hiệu năng và Redis

- **Điều kiện:** MySQL cần S04/S07 và schema/migration đã rõ; hiệu năng cần biết đọc query/plan và đo baseline; Redis cần API đã hoạt động và khả năng chạy lab riêng, thường sau S13. Không bắt xong toàn bộ cụm S12/S13 chỉ để học khác biệt SQL.
- **Học:** thực hành MySQL với một phần schema/nghiệp vụ tương đương; khác biệt cú pháp, kiểu, collation, timezone và transaction; đọc plan/đo truy vấn; composite index, pagination, pool; backup/restore; Redis cache-aside, TTL/invalidation và lỗi dữ liệu cũ.
- **Ví dụ:** chuyển một module nhỏ sang MySQL rồi chạy bộ kiểm tra tương ứng; đo một màn hình thống kê trước/sau cải thiện truy vấn; chỉ thêm cache sau khi đã xác định mục tiêu.
- **Đầu ra:** không giả định đổi driver là đổi DBMS xong; trình bày được bằng chứng hiệu năng và tình huống cache sai.
- **Nhánh kế tiếp:** Oracle/PLSQL cơ bản, view/procedure/trigger, khác biệt isolation và đọc hệ thống Java web truyền thống. Là chuyên đề theo hướng doanh nghiệp; không bắt mọi ứng dụng phải dùng trigger/procedure.
- **Phân tầng:** ba cụm B độc lập: MySQL; hiệu năng DB; Redis. MySQL được công nhận hoàn thành qua lab chuyển đổi nhỏ, không yêu cầu tự quản trị toàn bộ DBMS. Oracle/Java web cũ là C, có đề/tiêu chí riêng nếu được chọn, không ghép vào đầu ra MySQL.

### S15 — JWT, OAuth2/OIDC và IAM với Keycloak

- **Điều kiện:** S10/S11 và cách chạy lab Keycloak riêng đã rõ; không cần hoàn thành MySQL/Redis ở S14 trước. Đây là tầng B.
- **Học:** token/claim/signature/expiry, access/refresh; JWT không phải cơ chế mã hóa mặc định; issuer/audience/JWKS, OAuth2 khác OIDC; authorization code/PKCE, public/confidential client; realm/client/role/SSO/logout; mapping quyền và Resource Server của Spring.
- **Ví dụ:** lab tích hợp Keycloak phát hành token; backend kiểm tra token và quyền, frontend xử lý hết hạn theo luồng đã chọn.
- **Đầu ra:** vẽ và giải thích luồng đăng nhập, phân biệt ID/access token, chứng minh token sai/thiếu quyền bị từ chối. Không đặt client secret vào Angular hoặc mặc định lưu token dài hạn ở localStorage.
- **So sánh:** thực hành một luồng token có kiểm soát; đối chiếu với session/BFF. Chọn kiến trúc auth của dự án theo threat model, không coi mọi SPA bắt buộc dùng JWT.

### S16 — Hệ thống mở rộng và hướng học tiếp

- **Điều kiện:** hệ thống nhỏ đã được kiểm thử, giải thích và vận hành ổn trong lab.
- **Học theo cụm:** RabbitMQ với hàng đợi công việc, retry/idempotency/dead letter; Kafka để hiểu stream/replay; timeout/retry/circuit breaker; outbox/eventual consistency; ranh giới modular monolith/microservices. Cloud căn bản gồm compute/storage/network/IAM/cost, sau đó Kubernetes/Helm khi cần.
- **Ví dụ:** gửi thông báo giả lập ngoài transaction chính; xử lý một message trùng mà không tạo tác dụng nghiệp vụ lần hai; so sánh với gọi đồng bộ.
- **Đầu ra:** giải thích lý do thêm broker/tách dịch vụ và tác động khi một thành phần lỗi.
- **Mức độ:** phần mở rộng có bài thực hành chọn lọc, không đòi học sâu cả RabbitMQ lẫn Kafka hay mọi nhà cung cấp cloud để công nhận nền Fullstack.
- **Phân tầng:** tầng C. Chọn một bài toán rồi mới chọn lab hàng đợi/stream/cloud; ghi cụ thể đầu ra G/H/T của lab được chọn. Không tự giao toàn bộ danh mục như phần còn nợ của tầng A/B.

### Mở rộng theo nhu cầu

Hai lab riêng gồm [phát hành và quay lui cục bộ](lessons/S13-L08.md) sau S13-L07 và [giao lại sự kiện qua RabbitMQ](lessons/S16-L05.md) sau S16-L02. Mỗi lab có thể chia buổi dựng mẫu và buổi thử lỗi.

### S17 — Giám sát và truy vết

Sau S13-L07, lần theo log, đọc bộ đếm Actuator, kiểm Prometheus, tạo bảng Grafana và nối trace với lỗi. Đầu ra là báo cáo một lỗi có bằng chứng và giới hạn kết luận.

### S18 — JVM và hiệu năng

Sau S12-L03, đi từ bytecode, stack và heap tới GC, tham chiếu giữ lâu, JFR và so hai mức heap. Đầu ra là bảng đo lặp, giải thích khi nào nên giữ nguyên cấu hình.

### S19 — Mở rộng và thiết kế hệ thống

Sau S13-L07, tính tải rồi thử phân tải và sự cố. Mô phỏng phiên và bản sao trước khi thiết kế Tickets. Lab cache chung có thể bỏ qua. Đầu ra là sơ đồ, giả định tải và bảng kiểm phục hồi. [Điều kiện từng nhánh](ROADMAP.md#mo-rong).

### 6.1. Các tuyến luyện xuyên suốt

| Tuyến | Bắt đầu và cách tăng dần |
| --- | --- |
| DSA/tư duy | Từ tìm kiếm trong array, đếm bằng Map, stack/queue và Big O; cây/graph/đệ quy ở củng cố. Không biến chương trình thành luyện đề thi thuật toán liên tục. |
| Debug | Từ in giá trị → breakpoint → stack trace → request/log/SQL → lỗi môi trường. Mỗi cụm có lỗi được thiết kế để tập chẩn đoán. |
| Test | Từ bảng ví dụ → test hàm → API/database → component → E2E. Không trì hoãn toàn bộ kiểm thử đến cuối, không chạy theo con số coverage tuyệt đối. |
| Security | Từ dữ liệu giả/secrets, SQL tham số hóa → trust boundary → quyền tài nguyên → session/token/IAM → cấu hình vận hành. |
| Git và hợp tác | Thay đổi nhỏ, đọc diff, commit trong bài được cho phép → branch/merge/conflict → PR/review/revert. Quy trình đơn giản trước; Git Flow là một phương án để đọc hiểu. |
| Tiếng Anh kỹ thuật | Từ tên biến/thông báo lỗi → đoạn tài liệu ngắn → tự tìm đúng API. Không yêu cầu đọc cả tài liệu tiếng Anh để hiểu bài đầu. |
| Phân tích và viết tài liệu | Mô tả đầu vào/đầu ra → acceptance criteria → ERD/sequence → quyết định kiến trúc, bug report, runbook. |
| Dùng AI | Hỏi một điểm hẹp → giải thích lại → tự sửa → kiểm chứng bằng test/nguồn; ghi mức hỗ trợ khi đánh giá. |

### 6.2. Thứ tự tách các chặng rộng

Các mã `.a`, `.b` dưới đây là cụm nội dung của kế hoạch, không phải ID bài nộp. Bài thật vẫn dùng `SNN-LNN`. Mỗi cụm còn chia nhiều bài; mỗi bài chỉ thêm một cơ chế chính và giữ bối cảnh còn lại quen thuộc. Không đồng thời đưa vào thư viện mới, nghiệp vụ mới và cách chạy mới trong cùng một bài nhập môn.

| Chặng | Thứ tự cụm và kết quả trung gian |
| --- | --- |
| S03 | `.a` collection/generic cơ bản: lưu và tìm dữ liệu → `.b` chọn Set/Map với equals/hashCode: xử lý trùng → `.c` comparator/DSA/Big O: so sánh cách làm → `.d` lambda/Stream: viết lại vòng lặp đã hiểu → `.e` tiền/ngày giờ/file: từng API có ví dụ/test riêng. Maven/test được luyện từ trước. |
| S04 | `.a` table và truy vấn một bảng → `.b` constraint/quan hệ → `.c` JOIN/tổng hợp → `.d` transaction cơ bản → `.e` index/EXPLAIN. Không yêu cầu đọc plan trước khi viết được truy vấn đúng. |
| S05 | `.a` HTTP: quan sát một request/response → `.b` mạng/cookie/origin: giải thích đường đi → `.c` JDBC: thực hiện một SQL tham số hóa → `.d` transaction JDBC: hai bước cùng commit/rollback. Cụm JDBC có thể học trước cụm web. |
| S06 | `.a` DI Java thuần → `.b` Boot/MVC và endpoint đơn giản → `.c` DTO/validation/error → `.d` danh sách/filter/page → `.e` config/log/OpenAPI/test. Mỗi bước có request và kết quả quan sát được. |
| S07 | `.a` entity/repository và SQL sinh ra → `.b` migration/quan hệ → `.c` transaction/rollback → `.d` fetch/N+1/DTO → `.e` xung đột cập nhật nhập môn. Cơ chế đồng thời sâu chuyển S12, không cần biết mọi loại khóa để làm API dữ liệu đầu tiên. |
| S08 | `.a` HTML và form tĩnh → `.b` CSS/layout/bàn phím → `.c` JavaScript dữ liệu/hàm → `.d` DOM/event → `.e` Promise/fetch/trạng thái lỗi. Có giao diện nhìn thấy ngay từ cụm đầu. |
| S09 | `.a` TypeScript trên ví dụ JS đã biết → `.b` công cụ npm/Angular và component đầu → `.c` template/input/output → `.d` service/DI/router → `.e` Signals và Material trên màn hình đã hoạt động. Không học TypeScript và vòng đời Angular lần đầu cùng bài. |
| S10/S11 | S10: form → Observable/HTTP → tìm kiếm/cancel → test tích hợp; S11: quyền/trust boundary → login/session → CSRF/logout → quyền tài nguyên/test âm. Chỉ triển khai auth sau khi request thường đã chạy được. |
| S12 | `.a` module/SOLID qua sửa code → `.b` JVM/reference/shared state → `.c` hai request xung đột và một cách giải → `.d` E2E cho hành trình đã ổn. Executor và khóa sâu thuộc B. Profiling ở S18 thuộc D. |
| S13 | `.a` đọc process/port/log → `.b` image/container/volume → `.c` Compose/proxy/config → `.d` CI và Testcontainers → `.e` backup/restore và runbook. Có thể làm riêng CI build/test trước khi hoàn thành Docker. |
| S14/S15/S16 | S14 tách MySQL, đo hiệu năng, Redis; S15 tách token, OAuth/OIDC, Keycloak, tích hợp/test; S16 chỉ chọn một lab theo bài toán. Không gom các công cụ thành một buổi setup lớn. |

### 6.3. Ví dụ bằng chứng cho từng chặng

Bảng này định hướng người soạn đề và độ sâu cần đạt, chưa giao bài hay chấm người học. Đề thực tế phải công bố input/output, điều kiện đạt từng mục, dữ liệu mẫu và biến thể sau nghỉ theo mục 5.2. Những công cụ chưa học không được thành yêu cầu ngầm.

| Chặng | Sản phẩm và điều kiện quan sát tối thiểu |
| --- | --- |
| S00 | Chạy chương trình lời chào từ đúng thư mục; sửa thông điệp và chạy lại; đọc được thông báo của một lỗi đơn giản. |
| S01 | Hàm cộng các số dương: `[2, -1, 3] → 5`, `[] → 0`, toàn số âm → 0; giải thích vòng lặp và sửa một biến thể mới. Có bảng kết quả trước khi học JUnit. |
| S02 | Object phiếu cho phép chuyển trạng thái hợp lệ và từ chối bước không hợp lệ theo bảng quy tắc; giải thích trạng thái trước/sau và thử lỗi. |
| S03 | Tìm dữ liệu theo mã, xử lý mã trùng theo quy tắc đã cho; giải thích chọn List/Set/Map; test phát hiện lỗi cố ý. File/ngày giờ có tiêu chí H riêng, không ngầm yêu cầu thuộc mọi API. |
| S04 | Schema nhỏ và truy vấn JOIN/tổng hợp khớp dữ liệu mẫu, gồm trường hợp chưa có phiếu; constraint chặn tham chiếu/mã không hợp lệ. Không đạt nếu thống kê đếm trùng nhưng giao diện đẹp. |
| S05 | Đọc được method/status/body của request mẫu; lab JDBC hai lần ghi thành công cùng tồn tại, lần lỗi có rollback và không để dữ liệu dở dang. Thu bằng chứng từ query kiểm tra. |
| S06 | Endpoint tạo/xem phiếu: thành công, input sai và không tồn tại cho response đúng hợp đồng; tự thêm một field/quy tắc nhỏ với test. |
| S07 | Migration dựng được DB test sạch; lỗi giữa hai lần ghi rollback đúng; quan sát query trước/sau xử lý ví dụ N+1. Không chỉ dùng mock repository để kết luận transaction hoạt động. |
| S08 | Trang form có label, dùng được bằng bàn phím; gửi dữ liệu và hiển thị rõ thành công/lỗi/loading; nhận diện một request lỗi qua DevTools. |
| S09 | Component và route mới hiển thị dữ liệu có kiểu; truyền dữ liệu parent/child đúng; giải thích service và state hiện tại. |
| S10 | Form + danh sách nối backend; tìm kiếm nhanh không bị response cũ ghi đè; test mô phỏng response thành công/lỗi. Có thể dùng dữ liệu/API mẫu đã khóa. |
| S11 | Hai tài khoản giả kiểm chứng được quyền tài nguyên; login, refresh trang, POST có CSRF, logout và truy cập sau logout theo hợp đồng; sửa ID/call API trực tiếp không vượt quyền. |
| S12 | Tái hiện hai người cùng nhận/sửa phiếu theo kịch bản; một thao tác thành công, thao tác còn lại nhận kết quả xung đột đã định; dữ liệu cuối vẫn đúng. JVM cơ bản kiểm bằng giải thích/quan sát, không thi xử lý mọi deadlock. |
| S13 | Một người khác theo runbook chạy được lab trên môi trường đã xác định; CI build/test thành công thật; backup/restore dữ liệu giả cho kết quả đối chiếu. Container chưa chạy thì ghi chưa hoàn thành phần đó. |
| S14, tầng B | MySQL: module nhỏ vượt qua bộ test tương đương và ghi khác biệt; hiệu năng: có baseline/phép đo lặp; Redis: dữ liệu cập nhật không bị cache cũ giữ sai ngoài quy tắc TTL/invalidation đã công bố. Thu kết quả riêng từng cụm. |
| S15, tầng B | Luồng OIDC mẫu hoạt động; token hết hạn/sai issuer/audience hoặc thiếu quyền bị xử lý đúng; tự thêm một quyền và kiểm chứng cả cho phép/từ chối. |
| S16, tầng C | Lab đã chọn có tình huống lỗi và cách kiểm tra cụ thể, ví dụ nhận message trùng nhưng chỉ tạo một tác dụng nghiệp vụ. Không có tiêu chí “hoàn thành mọi cloud/broker”. |
| S17–S19, tầng D | Chọn từng cụm. Với giám sát, lần được một lỗi. Với JVM, giải thích bằng số đo. Với thiết kế, nêu giả định, cách kiểm sự cố và giới hạn mô phỏng. |

### 6.4. Bài chuyển giao sang bối cảnh mới

Sau khi đã làm vững trong dự án chính, mỗi nhóm kỹ năng cốt lõi có một bài nhỏ ở miền khác. Giữ cơ chế cần luyện, đổi tên gọi và một quy tắc có ý nghĩa; không chỉ đổi tên biến của cùng lời giải.

| Cơ chế | Bối cảnh chuyển giao mẫu | Cần chứng minh |
| --- | --- | --- |
| Collection và phân rã bài | Danh sách sách mượn hoặc mặt hàng | Tự chọn cấu trúc lưu, xử lý trùng/tìm kiếm thay vì chép mô hình phiếu. |
| SQL/transaction | Đặt chỗ với số chỗ có hạn | Xác định dữ liệu/ràng buộc và thao tác phải cùng transaction. |
| HTTP/validation | API đăng ký một buổi học | Chuyển yêu cầu bằng lời thành request, lỗi và test. |
| Angular/bất đồng bộ | Tìm sách hoặc lịch hẹn | Xử lý form/loading/error và response về không đúng thứ tự. |
| Phân quyền | Ghi chú riêng của từng người dùng | Tự nhận ra cần kiểm tra quyền sở hữu tại server, không dựa vào nút trên UI. |

Đây là bài ngắn, không tạo thêm dự án lớn hoặc mở thêm công nghệ. Người dạy phải giải thích bối cảnh đủ để kiến thức nghiệp vụ mới không che lấp năng lực kỹ thuật đang kiểm tra.

## 7. Bài tập và dự án tích lũy

### 7.1. Từ ví dụ nhỏ tới dự án

Không dựng toàn bộ hệ thống lớn ở buổi đầu. Bắt đầu bằng chương trình tính toán/lọc dữ liệu ngắn; tới khi hiểu class mới có mô hình phiếu. Dùng một miền nghiệp vụ quen dần để giảm công sức phải học lại bối cảnh.

Dự án đề xuất: **hệ thống quản lý yêu cầu hỗ trợ dịch vụ**, dữ liệu giả. Đây là miền mô phỏng phục vụ học, không mô tả hệ thống nội bộ VNPT.

Phạm vi bản nền được giới hạn trước khi viết `SPEC.md`:

| Thành phần | Phạm vi bản đầu |
| --- | --- |
| Account | Mã, email, tên hiển thị, một vai trò `USER`/`AGENT`/`ADMIN`; thông tin hash mật khẩu khi tới S11. Dùng tài khoản seed giả, chưa có màn quản trị tài khoản. |
| Ticket | Mã, tiêu đề, mô tả, trạng thái, người tạo, người nhận xử lý, thời điểm tạo/cập nhật; `version` bổ sung khi học kiểm soát cập nhật. |
| TicketHistory | Ghi sự kiện tạo/nhận/hoàn tất, người thực hiện, thời điểm và trạng thái trước/sau; server tạo, không cho client tự sửa lịch sử. |
| Luồng trạng thái | `OPEN → IN_PROGRESS → RESOLVED`; nhận xử lý chuyển OPEN sang IN_PROGRESS và gán AGENT hiện tại, hoàn tất chuyển sang RESOLVED. Bản đầu chưa mở lại/đổi người nhận. |
| USER | Tạo, xem/tìm phiếu của mình; sửa tiêu đề/mô tả khi còn OPEN. Người tạo lấy từ danh tính phía server, không tin `createdBy` client gửi lên. |
| AGENT | Xem phiếu OPEN hoặc phiếu được giao cho mình; tự nhận một phiếu OPEN chưa có người xử lý; hoàn tất phiếu mình đang xử lý. Không sửa nội dung thay USER. |
| ADMIN | Xem toàn bộ phiếu/lịch sử; bản đầu chưa có quyền chuyển trạng thái hay sửa chủ sở hữu tùy ý. Vai trò dùng để luyện khác biệt phạm vi đọc, không mở toàn bộ nghiệp vụ quản trị. |
| Màn hình | Đăng nhập/đăng xuất khi tới S11; danh sách, chi tiết, tạo/sửa nội dung, nhận xử lý/hoàn tất theo vai trò. |
| Quy tắc dữ liệu | Tạo phiếu và lịch sử cùng transaction; mỗi phiếu chỉ có một người nhận; chuyển trạng thái sai hoặc cập nhật với version cũ không được ghi đè dữ liệu. |

Khách hàng và nhân viên trong các ví dụ SQL ban đầu được biểu diễn bằng Account/vai trò ở bản tích hợp; chưa cần thêm hệ thống hồ sơ khách hàng/nhân sự. Trước S11, danh tính chỉ giả lập phía server và được ghi rõ chưa có xác thực/phân quyền thật. Quy tắc một người nhận được giải thích sớm; kiểm chứng hai request đồng thời ở S12.

Ngoài bản đầu: đăng ký công khai, quên mật khẩu/MFA, bình luận/chat, upload file, email/SMS thật, SLA, thanh toán, đa tổ chức/tenant, tìm kiếm Elasticsearch, dashboard phức tạp, xóa phiếu và toàn bộ tích hợp ngoài. Các phần này chỉ được thêm bằng yêu cầu thay đổi riêng có mục tiêu học. Thao tác DELETE được thực hành [trên bảng SQL tạm](walkthroughs/S04.md#mutations) và [minh họa bằng HTTP](knowledge/06-http-and-jdbc.md#http).

| Mốc sản phẩm | Phạm vi tăng thêm | Ví dụ bằng chứng |
| --- | --- | --- |
| A | Java console quản lý phiếu trong bộ nhớ | Tự chạy, kiểm tra quy tắc bằng test nhỏ. |
| B | SQL schema và JDBC | Constraint, truy vấn và rollback có kết quả quan sát được. |
| C | Spring API + JPA/PostgreSQL | Hợp đồng API, migration và test tích hợp. |
| D | Trang HTML/JS rồi Angular | Người dùng tạo/tìm/xem phiếu, lỗi được hiển thị rõ. |
| E | Phân quyền theo người dùng/nghiệp vụ | Gọi API trực tiếp vẫn được kiểm tra quyền; test truy cập chéo. |
| F | Xung đột cập nhật và chất lượng | Tái hiện hai AGENT cùng nhận phiếu, chỉ một lần nhận thành công; API báo xung đột và dữ liệu/lịch sử vẫn đúng. |
| G | Đóng gói, CI và tài liệu chạy lại | Build/test tái lập, vận hành và phục hồi lab. |
| H | Lab củng cố MySQL/Redis/Keycloak | Mỗi lab có mục tiêu riêng, không thêm tất cả cùng một lần. |

Mỗi mốc có yêu cầu thay đổi nhỏ sau khi hoàn thành, ví dụ thêm một trạng thái hoặc một quy tắc phân công. Khả năng sửa và giải thích quan trọng hơn việc có nhiều màn hình.

Thay đổi nghiệp vụ ngoài phạm vi bản đầu là biến thể có kiểm soát hoặc mốc nâng sau, không âm thầm ghép vào điều kiện hoàn thành mốc cũ. Mỗi mốc ghi rõ xuất phát từ snapshot/contract nào; giữ mốc trước có thể chạy lại để đối chiếu.

### 7.2. Cách đánh giá

- Mỗi bài nêu rõ điều kiện tiên quyết, sản phẩm cần nộp và tiêu chí quan sát được; không chấm theo độ dài bài trả lời.
- Khi chấm không sửa bài làm/source của người học; ghi review riêng.
- Tách “chưa nộp”, “đã đọc tĩnh” và “đã chạy”. Mỗi kết luận runtime có lệnh, môi trường và kết quả tương ứng.
- Có bài tự làm sau nghỉ bằng biến thể mới. Chỉ mở bài đánh giá khi đến buổi học hoặc người học yêu cầu.
- Chấm bài không tự lưu checkpoint; cập nhật STATE/log khi được yêu cầu lưu tiến độ, theo quy ước repo.

### 7.3. Hợp đồng API dùng chung cho frontend/backend

Đây là quy ước dự kiến của giáo trình, không phải API đã triển khai. Tới mốc C phải tạo `project/API_CONTRACT.md` có request/response mẫu, quyền, lỗi và test tương ứng trước khi frontend tích hợp. Endpoint và payload chỉ được dùng khi khái niệm liên quan đã học; không giao toàn bộ bảng sau cho buổi REST đầu tiên.

| Hạng mục | Quy ước dự kiến |
| --- | --- |
| Tiền tố và dữ liệu | Endpoint dưới `/api`; JSON UTF-8; DTO riêng, không trả trực tiếp entity hoặc password hash. ID có kiểu thống nhất; enum dùng tên đã công bố. |
| Nhóm endpoint | Tạo/xem/tìm phiếu; sửa nội dung; thao tác `POST /api/tickets/{id}/claim` và `/resolve`; đọc lịch sử. Account demo seed sẵn, không thêm CRUD tài khoản vào bản đầu. |
| Thành công | GET/sửa/thao tác nghiệp vụ trả 200 với DTO; tạo trả 201 với `Location` và DTO. Bài có response không body phải công bố riêng. Không bọc mọi kết quả bằng HTTP 200. |
| Input và validation | Tiêu đề trim, không rỗng, tối đa 120 ký tự; mô tả tối đa 2.000 ký tự. Server là nơi quyết định cuối; frontend hiển thị cùng quy tắc. Field chỉ server quản lý như owner/assignee/history không được gán qua DTO cập nhật nội dung. |
| Danh sách | `page` bắt đầu 0, `size` mặc định 20, khoảng cho phép 1–100; sort theo danh sách field được cho phép, thêm ID làm khóa phụ để ổn định. Filter trạng thái và chuỗi tìm kiếm tiêu đề có nghĩa thống nhất. |
| Phạm vi đọc | Server áp quyền vào cả danh sách, chi tiết và lịch sử; filter không được mở rộng quyền. Kết quả trang có `items`, `page`, `size`, `totalElements`, `totalPages`; không phụ thuộc format Page nội bộ của thư viện. |
| Lỗi input/nghiệp vụ | 400 khi JSON/field/query sai; 404 khi không có phiếu hoặc phiếu ngoài phạm vi đọc của người dùng; 409 khi trạng thái không cho phép thao tác hoặc version cũ. Người được đọc phiếu nhưng không được thực hiện hành động nhận 403. |
| Lỗi xác thực | GET nghiệp vụ chưa đăng nhập trả 401; request thay đổi dữ liệu đã có CSRF hợp lệ nhưng chưa đăng nhập cũng trả 401. Thiếu/sai CSRF có thể bị chặn bằng 403 trước bước kiểm tra đăng nhập; thiếu quyền trả 403. Không redirect API sang HTML login. Phân biệt nguyên nhân bằng mã lỗi và test đã công bố. |
| Format lỗi | Dùng Problem Details theo RFC 9457/Spring `ProblemDetail`, thêm `code` ổn định, `fieldErrors` khi có, `traceId` khi đã học logging. Không dùng nội dung thông báo tiếng Việt làm khóa xử lý logic; không trả stack trace/bí mật. T19 là nguồn kiểm tra cơ chế, chi tiết theo phiên bản đã khóa. |
| Cập nhật xung đột | Từ mốc F, request sửa/claim/resolve gửi `expectedVersion`; server đối chiếu và dùng cơ chế concurrency đã chọn. Test mô phỏng hai request trên cùng phiên bản, chỉ một thao tác hợp lệ được ghi cùng lịch sử; phía thất bại nhận 409 nếu còn quyền đọc, hoặc 404 nếu đã ngoài phạm vi đọc theo SPEC; đề lab phải cố định quyền/kịch bản trước khi kiểm status. |
| Ngày giờ | Server lưu thời điểm theo kiểu phù hợp và trao đổi ISO 8601 có offset, chuẩn xuất UTC; frontend định dạng cho người xem. Không so sánh thứ tự bằng chuỗi ngày đã định dạng giao diện. |
| Tiến hóa hợp đồng | Mỗi mốc ghi thay đổi DTO/schema và test cần sửa; thêm `expectedVersion` là thay đổi được thông báo, không lén khiến mốc cũ lỗi. Quy tắc API versioning sâu học sau. |

Test hợp đồng cần có thành công, input sai, không tồn tại, không có quyền, trang rỗng và xung đột khi tới mốc liên quan. Test HTTP giả lập của Angular kiểm hành vi client; test tích hợp backend kiểm API/DB; E2E xác minh một số hành trình nối thật. Không dùng một loại test để tuyên bố đã kiểm tra mọi lớp.

### 7.4. Luồng Angular–Spring với session/cookie

Chọn kiến trúc mẫu đầu: browser truy cập Angular dev server; frontend gọi URL tương đối `/api/...`; dev proxy chuyển request tới Spring. Khi học đóng gói, Nginx phục vụ frontend và proxy `/api` cùng origin. Chưa dùng Keycloak ở mốc này. T20 là hướng dẫn proxy; T15/T16 là nguồn về CSRF.

1. Trước auth, dùng GET và một POST thường để quan sát đường đi qua proxy. Nêu rõ scheme/host/port tạo origin, không đánh đồng origin với site hoặc domain của cookie.
2. Tới S11, cung cấp endpoint lấy CSRF token, ví dụ `GET /api/auth/csrf`. Token được đưa tới client theo cấu hình đã chọn và không được coi là thông tin đăng nhập. Việc endpoint này có thể tạo session được mô tả rõ, không gán mọi session cho người đã xác thực.
3. Đăng nhập qua `POST /api/auth/login` bằng luồng xử lý sẵn của Spring Security, thông tin form URL-encoded và CSRF header; không tự viết cách nhét user vào session. Hợp đồng phải mô tả field và content type thay vì giả định endpoint login cũng nhận JSON.
4. Thành công trả 200 với thông tin người dùng công khai hoặc DTO xác nhận đã định; login sai trả 401, không trả HTML redirect. Cookie phiên được quản lý phía browser; `GET /api/auth/me` trả 200 với user hoặc 401 nếu chưa xác thực. Lấy CSRF token mới sau đăng nhập theo cấu hình framework trước thao tác thay đổi dữ liệu tiếp theo.
5. POST/PATCH nghiệp vụ gửi cookie phiên và CSRF header phù hợp. Cookie phiên dùng HttpOnly; CSRF cookie cần JavaScript đọc trong mô hình đã chọn được cấu hình riêng, không bỏ HttpOnly của cookie phiên để sửa lỗi CSRF.
6. `POST /api/auth/logout` có CSRF, trả 204 và vô hiệu phiên theo cấu hình; xóa state người dùng trên frontend. Thử lại GET API nghiệp vụ phải nhận 401; nếu muốn đăng nhập lại, khởi tạo/lấy token mới theo luồng đã công bố.
7. Test thêm tải lại trang khi phiên còn hiệu lực, phiên hết hạn, login sai, thiếu CSRF và truy cập chéo tài khoản. Frontend hiển thị thông báo phù hợp; không tự gửi lại mù quáng mọi request thay đổi dữ liệu.

Ở lab HTTP local và lab HTTPS phải giải thích khác biệt Secure/SameSite/Path và cách browser gửi cookie. Giá trị thực được chốt cùng phiên bản/cách triển khai; không chép nguyên cấu hình local vào hướng dẫn triển khai. Khi học riêng origin ở bài đối chiếu, bổ sung credential, CORS allowlist và chính sách cookie; không dùng wildcard hoặc tắt CSRF làm cách sửa mặc định.

Nguồn Angular mô tả hỗ trợ XSRF phía client có phạm vi URL; backend vẫn phải cấp/kiểm token. Spring có lưu ý riêng cho SPA và vòng đời token sau login/logout. Vì vậy phải chạy kiểm chứng luồng trên tổ hợp đã khóa trước khi soạn bài cấu hình chi tiết; bản kế hoạch không khẳng định những bước này đã chạy trên máy người học.

## 8. Chuẩn diễn giải và ví dụ cho giáo trình

### 8.1. Cấu trúc một bài kiến thức

Dùng hai mẫu khác nhau để tài liệu dễ đọc. **Bài học ngắn** có bốn phần: mục tiêu/từ mới cần thiết → ví dụ tối thiểu có kết quả → một biến thể tự làm với gợi ý mở dần → cách kiểm tra và điểm dừng. Có thể dẫn đến đoạn giải thích đầy đủ thay vì chép lại mọi phần dưới đây. Không ép bài đầu về biến thành một chương dài mười mục.

**Chương kiến thức tham khảo** dùng cấu trúc đầy đủ sau; mỗi bài ngắn dẫn đến đúng đoạn cần đọc, không giao cả chương dài trong một buổi:

1. **Bạn sắp giải quyết việc gì?** Một tình huống gần gũi, giới hạn rõ.
2. **Cần biết trước gì?** Liên kết đúng bài tiên quyết; có đoạn ôn ngắn.
3. **Từ mới.** Thuật ngữ Anh, nghĩa Việt và một câu dễ hiểu.
4. **Cơ chế.** Giải thích từng bước; sơ đồ khi giúp nhìn ra luồng dữ liệu.
5. **Ví dụ tối thiểu.** Tên file, nơi chạy, input, output, giải thích từng phần liên quan.
6. **Thay đổi một chi tiết.** Dự đoán trước khi chạy để thấy tác động.
7. **Lỗi thường gặp.** Triệu chứng, cách quan sát và cách sửa; không chỉ đưa code cuối.
8. **Bài luyện vừa sức.** Một bài chính, có gợi ý mở dần và bài củng cố tùy sức.
9. **Tự kiểm tra.** Một việc cụ thể cần tự làm/giải thích.
10. **Nguồn.** Đặt liên kết cạnh phần cần đối chiếu; tài liệu nâng cao đọc sau được đánh dấu.

Ví dụ phải viết mới, có thể chạy độc lập ở chặng đầu. Ở chặng sau cần nêu mốc dự án hoặc contract mà ví dụ phụ thuộc. Trích code ngắn phải ghi nguồn khi lấy từ ngoài; ưu tiên tự viết ví dụ thay vì dịch nguyên chương tài liệu.

Một bài được coi là cần chia nhỏ nếu ví dụ tối thiểu phải giải thích đồng thời nhiều cơ chế chưa học hoặc người học chưa có kết quả trung gian để quan sát. Không dùng số trang/số chữ cứng để quyết định độ dễ. Phần đọc thêm, lịch sử công nghệ và tối ưu nâng cao luôn tách khỏi đường đọc chính.

### 8.2. Ví dụ về mức độ giải thích mong muốn

**Khái niệm: transaction — một nhóm thao tác dữ liệu được xử lý như một đơn vị.**

Giả sử khi tạo phiếu, ứng dụng cần làm hai việc: lưu phiếu và ghi lịch sử “đã tạo”. Nếu phiếu được lưu nhưng ghi lịch sử thất bại, dữ liệu có thể thiếu phần lịch sử mà quy tắc ứng dụng yêu cầu.

Với một transaction bao quanh hai thao tác, ứng dụng chỉ xác nhận thành công khi cả hai hoàn tất. Nếu thao tác thứ hai lỗi trước khi commit, transaction được rollback để không giữ thay đổi thứ nhất. Bài học cần cho người học quan sát số dòng trong database ở cả hai tình huống.

Sau khi hiểu ví dụ này mới giới thiệu API JDBC hoặc `@Transactional`, vị trí đặt nó và điều kiện rollback. Phần isolation và hai transaction chạy đồng thời là bài khác, không nhồi vào định nghĩa đầu tiên.

Đây là mẫu văn phong cho giáo trình, chưa phải một bài học hoàn chỉnh hay lời xác nhận đã chạy lab.

## 9. Cấu trúc bộ tài liệu

Cấu trúc chính dưới đây đã được triển khai. Xem README/CATALOG để mở nội dung thật; ví dụ tác giả và công cụ có mục riêng, không trộn với đáp án người học.

```text
vnpt-fullstack-2026/
  PLAN.md
  README.md
  PROMPT.md
  ROADMAP.md
  CATALOG.md
  knowledge/
    00-start-here.md
    01-tools-and-programming.md
    02-java-basics.md
    03-oop-and-java-apis.md
    04-dsa-and-debugging.md
    05-sql-and-postgresql.md
    06-http-and-jdbc.md
    07-spring-and-rest.md
    08-jpa-and-transactions.md
    09-html-css-javascript.md
    10-typescript.md
    11-angular-and-rxjs.md
    12-security-and-iam.md
    13-testing-and-software-design.md
    14-jvm-and-concurrency.md
    15-linux-docker-and-ci.md
    16-mysql-and-database-performance.md
    17-cache-messaging-and-cloud.md
    18-enterprise-and-legacy-bridge.md
    19-ai-assisted-development.md
    20-observability.md
    21-jvm-performance.md
    22-system-design.md
  walkthroughs/
    README.md
    SNN.md
  lessons/
    SNN-LNN.md
  answers/
    SNN-LNN.txt
  reviews/
  project/
    SPEC.md
    API_CONTRACT.md
    MILESTONES.md
    ARCHITECTURE.md
    DECISIONS.md
  _support/
    SOURCES.md
    STACK_VERSIONS.md
    GLOSSARY.md
    GRADING_GUIDE.md
    STATE.md
    SESSION_LOG.md
    ENVIRONMENT.md
    HINTS.md
    HANDOFF.md
    catalog.json
    tools/
    examples/
    verification/
```

- `knowledge/` chứa diễn giải kiến thức thật. Một chương dài có thể chia nhiều file khi triển khai để đọc nhẹ hơn.
- `lessons/` chứa mục tiêu buổi, hoạt động và bài tập, dẫn đến đúng đoạn kiến thức. `answers/` là bài làm gốc; `reviews/` là nhận xét riêng.
- `CATALOG.md` nối chặng → bài → kiến thức → contract/mốc dự án → điều kiện đánh giá, thay vì chỉ liệt kê link.
- Mỗi mục catalog ghi tầng A/B/C/D, đích G/H/T, cụm tiên quyết thực sự, môi trường cần, mốc dự án, bài ôn/chuyển giao, gợi ý và bằng chứng sau nghỉ. Không biến số thứ tự chặng thành phụ thuộc ngầm lên toàn bộ nội dung trước đó.
- `SPEC.md` khóa phạm vi nghiệp vụ; `API_CONTRACT.md` chứa payload/quyền/status/lỗi và phiên bản hợp đồng theo mốc; `MILESTONES.md` nối các mốc đó với bài/test. `DECISIONS.md` giải thích lựa chọn, không thay hợp đồng bằng mô tả chung.
- `SOURCES.md` lưu lý do dùng nguồn, ngày đối chiếu và giới hạn; `STACK_VERSIONS.md` ghi bản đã kiểm tra; `GLOSSARY.md` là từ điển tra nhanh.
- `PROMPT.md` là quy ước cho mọi AI làm việc với bộ mới. AI ngoài máy phải được cấp nội dung/gói bàn giao thực tế.
- `STATE.md` khởi tạo chưa có bằng chứng học; không sao chép trạng thái bộ cũ hoặc ghi hoàn thành vì tài liệu đã được tạo.
- Khi triển khai bộ học chính thức, cập nhật điểm dẫn root README/AGENTS và skill phù hợp để mở đúng bộ mới trên nhánh này, giữ liên kết lưu trữ tới snapshot nhánh gốc. Bản 1.0 đã cập nhật các điểm dẫn mặc định trên nhánh này; bộ cũ giữ nguyên ở nhánh gốc.
- Source tương lai có vị trí riêng được chốt trước; không tái sử dụng project tham chiếu hoặc sửa cấu hình dùng chung theo suy đoán.

## 10. Công việc triển khai và phạm vi đã thực hiện

Các checkbox là công việc soạn tài liệu, không phải tiến độ hoặc điểm của người học. Đánh dấu đã soạn nội dung không có nghĩa đã chạy mọi bài: runtime đã kiểm là mẫu Java/HTTP/DB/Angular/auth và các ví dụ nêu trong verification. JPA runtime đầy đủ và các lab B/C chưa chạy được ghi riêng; kiểm lại cấu hình thực trước buổi thực hành tương ứng. Chưa có thử nghiệm khả năng đọc/làm với người học thật để suy ra mức đạt của họ.

- [x] Ghi lại nhu cầu mới: gần như bắt đầu lại, không hạn thời gian, diễn giải rõ và thân thiện.
- [x] Rà soát thiếu sót của khung trước, chọn stack và ghi mức tin cậy của bằng chứng.
- [x] Lưu bản kế hoạch độc lập để đối chiếu và sửa.
- [x] Cập nhật v0.2 theo cả 12 điểm tự rà soát, bổ sung cách xử lý và bảng đối chiếu.
- [x] Khóa bản kế hoạch hiện hành để triển khai: tầng, mức đích, phạm vi dự án và thứ tự cụm bài; thay đổi sau đó ghi lý do.
- [x] Tạo quy ước, catalog, glossary, nguồn và khung tiến độ mới với các trường ở phần 9; sửa đầy đủ điểm dẫn khi bộ mới trở thành tuyến đang học.
- [x] Đối chiếu nguồn dùng làm căn cứ chính theo phần 3.4; nguồn không truy cập được giữ trạng thái hạn chế, không viết như đã kiểm chứng toàn bộ.
- [x] Chọn và ghi bộ phiên bản tương thích trước khi soạn ví dụ phụ thuộc framework; xác định môi trường chính và script/fixture lab trong phạm vi thực hành đã cho phép.
- [x] Tạo mẫu kỹ thuật tối thiểu theo mốc sắp soạn và chạy kiểm chứng: Java/test; API/DB; frontend/proxy; auth. Không bắt dựng toàn stack trước khi soạn bài Java đầu tiên; nhưng không công bố bài cấu hình tương ứng trước khi mẫu đó đã chạy được.
- [x] Soạn thử một nhóm bài ngắn S00/S01, kèm đoạn tham khảo, gợi ý, tiêu chí và review mẫu; kiểm tra người mới có thể đọc/làm từng bước. Điều chỉnh độ nhỏ trước khi nhân rộng.
- [x] Soạn theo từng cụm/mốc: kiến thức + bài + hợp đồng liên quan + test/tiêu chí + bài ôn/chuyển giao. Không viết xong toàn bộ lý thuyết rồi mới phát hiện ví dụ hoặc thứ tự tiên quyết không chạy được.
- [x] Hoàn thiện đủ nội dung tầng A theo catalog; giữ lời giải/gợi ý tách đề. Không công bố khung đề mục hoặc mốc chưa kiểm chứng là giáo trình hoàn chỉnh.
- [x] Soạn nhóm củng cố MySQL/Redis/IAM, rồi chuyên đề doanh nghiệp/hệ thống mở rộng.
- [x] Kiểm tra liên kết, thuật ngữ, prerequisites, độ khó, nguồn dẫn và sự nhất quán giữa bài–đáp án–review–tiến độ.
- [x] Đóng gói cách bàn giao AI khác với nội dung thực và file cần thiết.

Việc xác nhận bản kế hoạch để soạn tài liệu không tự bao gồm quyền cài phần mềm, sửa source/DB/cấu hình hiện có, commit/push, deploy hoặc ứng tuyển. Phạm vi thực hành được chốt cho từng đợt sẽ được giữ xuyên suốt đợt đó, không hỏi lại từng thao tác đã được phép.

### 10.1. Tiêu chí nghiệm thu bộ tài liệu khi triển khai

- Người chưa chắc nền có thể bắt đầu ở S00; không cần suy đoán kiến thức bị bỏ qua.
- Mỗi khái niệm có giải thích, ví dụ phù hợp và đường đến một bài luyện; ví dụ quan trọng có kết quả mong đợi và cách kiểm tra.
- Mỗi công nghệ có lý do chọn, điều kiện học và mức độ cần đạt; không gán mọi lựa chọn cho “VNPT yêu cầu”.
- Phiên bản và hướng dẫn không mâu thuẫn; ví dụ đã chạy được đánh dấu cùng môi trường, ví dụ mới chỉ review được ghi đúng.
- Mốc chuyển chặng có bằng chứng độc lập sau nghỉ, không lấy thời gian ngồi học hoặc số file đã mở để suy ra năng lực.
- Bộ cũ và bài làm cũ được giữ nguyên ở nhánh gốc, không còn trong cây file nhánh học mới. Bộ mới không dùng điểm hoặc checkpoint của bộ cũ.
- Nội dung cao hơn nền Fullstack được phân tầng rõ; học viên có thể nghỉ và tiếp tục mà không bị ép theo lịch.
- Mỗi cụm có môi trường chuẩn bị trước; test DB sớm không phụ thuộc kiến thức Docker chưa học. Sự cố công cụ không tự biến thành lỗi kiến thức của người học.
- Phạm vi dự án không phát sinh ngầm; contract có mẫu success/error/page/quyền/xung đột, và frontend/backend dùng cùng phiên bản hợp đồng.
- Luồng session/CSRF đã được chạy thử khi soạn bài tương ứng, gồm login/logout và truy cập sau logout; không xem việc liệt kê thuật ngữ là bằng chứng tích hợp.
- Có bài chuyển giao bối cảnh, quy trình quay lại sau nghỉ và mẫu bài ngắn; người học không phải đọc cả chương tham khảo trong một buổi.

## 11. Tài liệu kỹ thuật tham khảo đã đối chiếu

Ngày đối chiếu: 17/12/2026. Link `current` hoặc không ghim phiên bản có thể đổi theo thời gian; khi viết bài thực hành phải tra đúng phiên bản đã khóa. Các nguồn này hỗ trợ thiết kế và kiểm chứng cơ chế, không thay phần giải thích tiếng Việt của giáo trình.

| Mã | Tài liệu | Dùng vào đâu |
| --- | --- | --- |
| T01 | [Dev.java — Learn](https://dev.java/learn/) | Nguồn chính thức để tra nền ngôn ngữ, API và JVM; chọn phần phù hợp Java 21. |
| T02 | [MDN Curriculum](https://developer.mozilla.org/en-US/curriculum/) | Đối chiếu phạm vi nền web và chất lượng giao diện. |
| T03 | [TypeScript Handbook](https://www.typescriptlang.org/docs/handbook/intro.html) | Tra kiểu dữ liệu và cách dùng TypeScript sau JavaScript. |
| T04 | [Angular — Testing](https://angular.dev/guide/testing) | Đối chiếu công cụ test cho dự án Angular mới. |
| T05 | [Angular — NgModules](https://angular.dev/guide/ngmodules/overview) | Khuyến nghị standalone cho code mới, NgModule để hiểu dự án sẵn có. |
| T06 | [Angular — Reactive Forms](https://angular.dev/guide/forms/reactive-forms) | Nguồn cho form có mô hình và validation rõ. |
| T07 | [Angular — Version compatibility](https://angular.dev/reference/versions) | Chọn tổ hợp Angular/Node/TypeScript/RxJS tương thích. |
| T08 | [Spring Boot — Testing](https://docs.spring.io/spring-boot/reference/testing/index.html) | Hệ sinh thái test và dependency đi cùng dòng Boot được chọn. |
| T09 | [Spring Boot — Database Initialization](https://docs.spring.io/spring-boot/how-to/data-initialization.html) | Migration, schema và việc chọn một cơ chế tạo schema nhất quán. |
| T10 | [Spring Security — Session Management](https://docs.spring.io/spring-security/reference/servlet/authentication/session-management.html) | Tìm hiểu vòng đời xác thực/session; cấu hình phải theo đúng bản Spring Security. |
| T11 | [OWASP — Authorization Cheat Sheet](https://cheatsheetseries.owasp.org/cheatsheets/Authorization_Cheat_Sheet.html) | Đối chiếu quyền tài nguyên, kiểm tra phía server và test quyền. |
| T12 | [Keycloak — JavaScript adapter](https://www.keycloak.org/securing-apps/javascript-adapter) | Public client, luồng OIDC và các lưu ý tích hợp browser. |
| T13 | [Spring Boot — System Requirements](https://docs.spring.io/spring-boot/system-requirements.html) | Kiểm tra Java/build tool/servlet tương thích trước khi tạo mẫu. |
| T14 | [PostgreSQL — Tutorial](https://www.postgresql.org/docs/current/tutorial.html) | Nhập môn hệ quan hệ, SQL và transaction; phần khóa/isolation tra chương chuyên sâu khi viết bài. |
| T15 | [Angular — Security](https://angular.dev/best-practices/security) | Phạm vi hỗ trợ XSRF phía client và yêu cầu phối hợp backend; đối chiếu cùng mô hình origin của lab. |
| T16 | [Spring Security — CSRF](https://docs.spring.io/spring-security/reference/servlet/exploits/csrf.html) | Tích hợp SPA, vòng đời CSRF token và login/logout theo phiên bản được chọn. |
| T17 | [Docker Desktop — Windows](https://docs.docker.com/desktop/setup/install/windows-install/) | Kiểm tra điều kiện máy và hướng dẫn setup khi tới Docker; không phải xác nhận đã cài. |
| T18 | [Testcontainers — Runtime requirements](https://java.testcontainers.org/supported_docker_environment/) | Kiểm tra runtime trước lab container; test PostgreSQL local vẫn là tuyến sớm riêng. |
| T19 | [Spring Framework — Error Responses](https://docs.spring.io/spring-framework/reference/web/webmvc/mvc-ann-rest-exceptions.html) | Problem Details và cơ chế xử lý lỗi; phần mở rộng `code`/`fieldErrors` là quyết định hợp đồng của dự án học. |
| T20 | [Angular — Serving apps/proxy](https://angular.dev/tools/cli/serve) | Cách dev proxy chuyển `/api` tới backend; không trộn với cấu hình triển khai thật. |

Khi triển khai thêm Redis, MySQL, RabbitMQ, Docker, Playwright hoặc cloud, bổ sung tài liệu chính thức đúng chủ đề và phiên bản vào `SOURCES.md`; chưa coi việc liệt kê công nghệ ở đây là đã nghiên cứu/kiểm chứng toàn bộ cấu hình của nó.

## 12. Nhật ký sửa kế hoạch

| Phiên bản | Ngày | Thay đổi | Lý do |
| --- | --- | --- | --- |
| v0.1 | 17/12/2026 | Khởi tạo kế hoạch độc lập, chặng từ nền, bảng quyết định và nguồn; bỏ áp thời hạn; bổ sung chuẩn diễn giải và cách học có ôn/nghỉ. | Yêu cầu người học trong phiên này. |
| v0.2 | 17/12/2026 | Phân tầng/mức đích; tách cụm bài; môi trường theo giai đoạn; tiêu chí và kiểm độc lập; ôn/trở lại; phạm vi dự án; contract API và auth; bài chuyển giao; độ chắc nguồn; mẫu bài ngắn; đảo lại trình tự soạn/kiểm chứng. | Người học yêu cầu cập nhật toàn bộ kết quả tự rà soát. |
| 1.0 | 17/12/2026 | Chốt và triển khai tài liệu/bài/TXT/catalog/contract; cập nhật điểm dẫn, ví dụ và báo cáo kiểm chứng riêng. Làm rõ status xung đột phụ thuộc phạm vi đọc sau khi hai AGENT tranh nhận. | Yêu cầu rà lần cuối và thực thi; giữ tiến độ người học chưa bắt đầu. |

Những lần sửa sau ghi phần thay đổi và lý do trong bảng, đồng thời cập nhật trực tiếp nội dung kế hoạch để người đọc thấy một bản hiện hành nhất quán.

## 13. Đối chiếu 12 điểm tự rà soát với bản v0.2

Đây là bảng kiểm việc sửa kế hoạch, không phải xác nhận giáo trình/source đã được triển khai hay người học đã đạt các mức nêu trên.

| Điểm đã phát hiện | Cách xử lý trong v0.2 | Vị trí đối chiếu |
| --- | --- | --- |
| 1. Phạm vi bắt buộc chưa rõ | Tách A/B/C, mức đích G/H/T; MySQL/IAM không chặn mốc nền, nâng sâu S12/S13 có nhãn riêng. | 1.1; S12–S16 |
| 2. Chặng quá rộng | Tách cụm có kết quả trung gian, test từ cuối S01/đầu S02; không thêm nhiều cơ chế/công cụ/nghiệp vụ cùng bài nhập môn. | S01/S03; 6.2 |
| 3. Môi trường sớm chưa xác định | Windows/PostgreSQL local làm tuyến đầu; công cụ/test DB riêng theo giai đoạn, Docker/Testcontainers sau; có đường xử lý nếu máy chưa đáp ứng. | 4.2; S07/S13 |
| 4. Tiêu chí chuyển chặng chung | Công bố điều kiện đề, cách ghi trợ giúp, bằng chứng chạy, xử lý ôn/thử lại; ví dụ đầu ra từng chặng. | 5.2; 5.2.1; 6.3 |
| 5. Chưa có quy trình sau nghỉ | Nhắc điểm dừng, thao tác quen thuộc, ôn đúng chỗ; ôn tích lũy Java/SQL khi đi frontend và ngược lại. | 5.4 |
| 6. Tích hợp session chưa rõ | Chọn proxy cùng origin, luồng CSRF/login/me/logout, cookie tách vai trò, status và test tương ứng. | 7.3; 7.4; T15/T16/T20 |
| 7. Dự án dễ phình | Khóa entity, vai trò, trạng thái, màn hình, quy tắc và phần ngoài bản đầu; thay đổi qua mốc riêng. | 7.1 |
| 8. Thứ tự soạn dễ làm lại | Đối chiếu nguồn/chọn phiên bản/mẫu chạy trước ví dụ phụ thuộc; thử bài ngắn rồi soạn từng cụm có test/contract. | 10 |
| 9. Thiếu bài áp dụng sang miền khác | Bài nhỏ sách/đặt chỗ/đăng ký/ghi chú để kiểm cơ chế, không dựng thêm dự án lớn. | 6.4 |
| 10. Hợp đồng API mơ hồ | Quy ước DTO/status/validation/page/sort/phạm vi đọc/error/version/time và kiểm tra ở đúng lớp. | 7.3; thiết kế `API_CONTRACT.md` ở 9 |
| 11. Nguồn không đồng đều | Phân loại bằng chứng, giữ trạng thái hạn chế và điều kiện đối chiếu trước khi làm căn cứ chính; không tạo xếp hạng thiếu mẫu. | 3.4; 10 |
| 12. Mẫu mười mục quá cứng | Mẫu bài ngắn bốn phần tách chương tham khảo; chia theo độ mới và kết quả quan sát thay vì số trang cứng. | 8.1 |
