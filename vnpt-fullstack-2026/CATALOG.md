# Catalog bài học

Course `vnpt-fullstack-2026-v1`. Đây là bài đã được soạn, không phải bằng chứng người học đã hoàn thành. Mỗi bài có TXT riêng chưa điền. Tiêu chí cụ thể nằm ngay trong bài; G/H/T là đích, không phải điểm.

Bản nội dung 1.1: mỗi bài có câu hỏi, dữ liệu, ít nhất 3 bước, kết quả đối chiếu và biến thể sau nghỉ riêng; [walkthrough](walkthroughs/README.md) giải thích cách làm ví dụ; HINTS có 3 mức mỗi bài. Mốc ở bảng là giai đoạn sản phẩm liên quan, không có nghĩa mọi bài notes/booking/reading_entries là bài triển khai Tickets. Đọc phạm vi ngay trong đề và contract được bài dẫn tới.

Tầng A đi S00–S13; sau S12-L05 đi S13-L01, S12-L06/L07 là củng cố B. S08 có thể bắt đầu sau HTTP S05-L01; phần fetch dùng API mẫu hoặc S06. S14/S15 là các cụm B sau điều kiện của chúng; S16 là C. S14-L01/L02/L03 độc lập. Chọn ít nhất một cụm để tổng kết tại S14-L04. S15 không phụ thuộc S14.

S13-L08 (B) và S16-L05 (C) là lab riêng. [S17–S19](ROADMAP.md#mo-rong) thuộc D, có thể chọn độc lập. Cột Extension chỉ bài mở rộng, không tạo mốc dự án mới.

[Roadmap](ROADMAP.md) · [Cách học](STUDY_GUIDE.md) · [Phạm vi dự án](project/SPEC.md) · [Contract](project/API_CONTRACT.md) · [Máy đọc: catalog.json](_support/catalog.json)

## S00 — Làm quen với chương trình

| Bài | Tầng/đích | Tiên quyết trực tiếp | Kiến thức | Mốc |
| --- | --- | --- | --- | --- |
| [S00-L01 — Chạy chương trình đầu tiên](lessons/S00-L01.md) | A / T | Bắt đầu | [Source, compiler và runtime](knowledge/01-tools-and-programming.md#program) | Preparation |
| [S00-L02 — Đường dẫn và thư mục](lessons/S00-L02.md) | A / T | [S00-L01](lessons/S00-L01.md) | [Terminal đang ở đâu?](knowledge/01-tools-and-programming.md#paths) | Preparation |
| [S00-L03 — Đọc một lỗi nhỏ](lessons/S00-L03.md) | A / T | [S00-L02](lessons/S00-L02.md) | [Ba loại lỗi](knowledge/01-tools-and-programming.md#errors) | Preparation |
| [S00-L04 — Ôn và checkpoint công cụ](lessons/S00-L04.md) | A / T | [S00-L03](lessons/S00-L03.md) | [Lưu thay đổi có kiểm soát](knowledge/01-tools-and-programming.md#git) | Preparation |

## S01 — Java cơ bản

| Bài | Tầng/đích | Tiên quyết trực tiếp | Kiến thức | Mốc |
| --- | --- | --- | --- | --- |
| [S01-L01 — Giá trị và kiểu](lessons/S01-L01.md) | A / T | [S00-L04](lessons/S00-L04.md) | [Biến và kiểu dữ liệu](knowledge/02-java-basics.md#values) | A |
| [S01-L02 — Chọn nhánh xử lý](lessons/S01-L02.md) | A / T | [S01-L01](lessons/S01-L01.md) | [Điều kiện chọn một đường đi](knowledge/02-java-basics.md#conditions) | A |
| [S01-L03 — Theo dõi vòng lặp](lessons/S01-L03.md) | A / T | [S01-L02](lessons/S01-L02.md) | [Lặp và theo dõi trạng thái](knowledge/02-java-basics.md#loops) | A |
| [S01-L04 — Array và chỉ số](lessons/S01-L04.md) | A / T | [S01-L03](lessons/S01-L03.md) | [Array và String](knowledge/02-java-basics.md#arrays-strings) | A |
| [S01-L05 — String và quy tắc nhập](lessons/S01-L05.md) | A / T | [S01-L04](lessons/S01-L04.md) | [Array và String](knowledge/02-java-basics.md#arrays-strings) | A |
| [S01-L06 — Hàm và kết quả trả về](lessons/S01-L06.md) | A / T | [S01-L05](lessons/S01-L05.md) | [Hàm có hợp đồng nhỏ](knowledge/02-java-basics.md#methods) | A |
| [S01-L07 — Test tự động đầu tiên](lessons/S01-L07.md) | A / T | [S01-L06](lessons/S01-L06.md) | [Test đầu tiên](knowledge/02-java-basics.md#mini-test), [Project JUnit](_support/examples/java-basics/README.md) | A |
| [S01-L08 — Ôn Java cơ bản](lessons/S01-L08.md) | A / T | [S01-L07](lessons/S01-L07.md) | [Hàm có hợp đồng nhỏ](knowledge/02-java-basics.md#methods) | A |

## S02 — OOP và quy tắc object

| Bài | Tầng/đích | Tiên quyết trực tiếp | Kiến thức | Mốc |
| --- | --- | --- | --- | --- |
| [S02-L01 — Class và constructor](lessons/S02-L01.md) | A / T | [S01-L08](lessons/S01-L08.md) | [Class mô tả, object giữ trạng thái](knowledge/03-oop-and-java-apis.md#objects) | A |
| [S02-L02 — Reference và truyền tham số](lessons/S02-L02.md) | A / T | [S02-L01](lessons/S02-L01.md) | [Class mô tả, object giữ trạng thái](knowledge/03-oop-and-java-apis.md#objects) | A |
| [S02-L03 — Đóng gói quy tắc](lessons/S02-L03.md) | A / T | [S02-L02](lessons/S02-L02.md) | [Class mô tả, object giữ trạng thái](knowledge/03-oop-and-java-apis.md#objects) | A |
| [S02-L04 — Trạng thái hữu hạn](lessons/S02-L04.md) | A / T | [S02-L03](lessons/S02-L03.md) | [Trạng thái và hành động](knowledge/03-oop-and-java-apis.md#transitions) | A |
| [S02-L05 — Interface và composition](lessons/S02-L05.md) | A / T | [S02-L04](lessons/S02-L04.md) | [Interface và composition](knowledge/03-oop-and-java-apis.md#interfaces) | A |
| [S02-L06 — Kế thừa và thay thế](lessons/S02-L06.md) | A / T | [S02-L05](lessons/S02-L05.md) | [Interface và composition](knowledge/03-oop-and-java-apis.md#interfaces) | A |
| [S02-L07 — Equality và record](lessons/S02-L07.md) | A / T | [S02-L06](lessons/S02-L06.md) | [Nội dung bằng nhau và object giống nhau](knowledge/03-oop-and-java-apis.md#equality) | A |
| [S02-L08 — Exception và đóng nguồn lực](lessons/S02-L08.md) | A / T | [S02-L07](lessons/S02-L07.md) | [Exception và nguồn lực](knowledge/03-oop-and-java-apis.md#exceptions) | A |
| [S02-L09 — Ôn OOP](lessons/S02-L09.md) | A / T | [S02-L08](lessons/S02-L08.md) | [Class mô tả, object giữ trạng thái](knowledge/03-oop-and-java-apis.md#objects) | A |

## S03 — Collection, API và DSA

| Bài | Tầng/đích | Tiên quyết trực tiếp | Kiến thức | Mốc |
| --- | --- | --- | --- | --- |
| [S03-L01 — Generic và List](lessons/S03-L01.md) | A / T | [S02-L09](lessons/S02-L09.md) | [List, Set, Map và generic](knowledge/03-oop-and-java-apis.md#collections) | A |
| [S03-L02 — Set và dữ liệu trùng](lessons/S03-L02.md) | A / T | [S03-L01](lessons/S03-L01.md) | [List, Set, Map và generic](knowledge/03-oop-and-java-apis.md#collections) | A |
| [S03-L03 — Map và tra cứu](lessons/S03-L03.md) | A / T | [S03-L02](lessons/S03-L02.md) | [List, Set, Map và generic](knowledge/03-oop-and-java-apis.md#collections) | A |
| [S03-L04 — Tìm kiếm và Big O](lessons/S03-L04.md) | A / T | [S03-L03](lessons/S03-L03.md) | [Tìm kiếm và cấu trúc dữ liệu](knowledge/04-dsa-and-debugging.md#search) | A |
| [S03-L05 — Sort và thứ tự ổn định](lessons/S03-L05.md) | A / T | [S03-L04](lessons/S03-L04.md) | [Sort và thứ tự ổn định](knowledge/04-dsa-and-debugging.md#ordering) | A |
| [S03-L06 — Lambda và Stream](lessons/S03-L06.md) | A / T | [S03-L05](lessons/S03-L05.md) | [Tiền, thời gian, file và Stream](knowledge/03-oop-and-java-apis.md#standard-apis) | A |
| [S03-L07 — BigDecimal cho số tiền](lessons/S03-L07.md) | A / T | [S03-L06](lessons/S03-L06.md) | [Tiền, thời gian, file và Stream](knowledge/03-oop-and-java-apis.md#standard-apis) | A |
| [S03-L08 — Ngày giờ và múi giờ](lessons/S03-L08.md) | A / H | [S03-L07](lessons/S03-L07.md) | [Tiền, thời gian, file và Stream](knowledge/03-oop-and-java-apis.md#standard-apis) | A |
| [S03-L09 — File và UTF-8](lessons/S03-L09.md) | A / H | [S03-L08](lessons/S03-L08.md) | [Exception và nguồn lực](knowledge/03-oop-and-java-apis.md#exceptions) | A |
| [S03-L10 — Ôn collection và chuyển giao](lessons/S03-L10.md) | A / T | [S03-L09](lessons/S03-L09.md) | [List, Set, Map và generic](knowledge/03-oop-and-java-apis.md#collections) | A |

## S04 — SQL và PostgreSQL

| Bài | Tầng/đích | Tiên quyết trực tiếp | Kiến thức | Mốc |
| --- | --- | --- | --- | --- |
| [S04-L01 — Table và row](lessons/S04-L01.md) | A / T | [S03-L10](lessons/S03-L10.md) | [Bảng không chỉ là một file Excel](knowledge/05-sql-and-postgresql.md#tables) | B |
| [S04-L02 — SELECT và phạm vi thay đổi](lessons/S04-L02.md) | A / T | [S04-L01](lessons/S04-L01.md) | [SELECT, WHERE và NULL](knowledge/05-sql-and-postgresql.md#query-null) | B |
| [S04-L03 — NULL và logic SQL](lessons/S04-L03.md) | A / T | [S04-L02](lessons/S04-L02.md) | [SELECT, WHERE và NULL](knowledge/05-sql-and-postgresql.md#query-null) | B |
| [S04-L04 — Constraint và quan hệ](lessons/S04-L04.md) | A / T | [S04-L03](lessons/S04-L03.md) | [Dùng ràng buộc để dữ liệu không âm thầm sai](knowledge/05-sql-and-postgresql.md#constraints) | B |
| [S04-L05 — JOIN không mất người chưa có phiếu](lessons/S04-L05.md) | A / T | [S04-L04](lessons/S04-L04.md) | [JOIN, tổng hợp và đếm trùng](knowledge/05-sql-and-postgresql.md#joins) | B |
| [S04-L06 — GROUP BY và HAVING](lessons/S04-L06.md) | A / T | [S04-L05](lessons/S04-L05.md) | [JOIN, tổng hợp và đếm trùng](knowledge/05-sql-and-postgresql.md#joins) | B |
| [S04-L07 — Transaction SQL](lessons/S04-L07.md) | A / T | [S04-L06](lessons/S04-L06.md) | [Commit, rollback và hai cửa sổ SQL](knowledge/05-sql-and-postgresql.md#transactions) | B |
| [S04-L08 — Index và kế hoạch](lessons/S04-L08.md) | A / T | [S04-L07](lessons/S04-L07.md) | [Index và EXPLAIN](knowledge/05-sql-and-postgresql.md#index) | B |
| [S04-L09 — Ôn SQL](lessons/S04-L09.md) | A / T | [S04-L08](lessons/S04-L08.md) | [JOIN, tổng hợp và đếm trùng](knowledge/05-sql-and-postgresql.md#joins) | B |

## S05 — HTTP và JDBC

| Bài | Tầng/đích | Tiên quyết trực tiếp | Kiến thức | Mốc |
| --- | --- | --- | --- | --- |
| [S05-L01 — Request và response](lessons/S05-L01.md) | A / T | [S04-L09](lessons/S04-L09.md) | [Request và response](knowledge/06-http-and-jdbc.md#http) | B |
| [S05-L02 — URL, port và đường đi mạng](lessons/S05-L02.md) | A / T | [S05-L01](lessons/S05-L01.md) | [Lần theo một địa chỉ](knowledge/06-http-and-jdbc.md#network) | B |
| [S05-L03 — Origin, cookie và session](lessons/S05-L03.md) | A / T | [S05-L02](lessons/S05-L02.md) | [Cookie, session và dữ liệu browser](knowledge/06-http-and-jdbc.md#cookies) | B |
| [S05-L04 — SQL tham số hóa bằng JDBC](lessons/S05-L04.md) | A / T | [S05-L03](lessons/S05-L03.md) | [Kết nối và PreparedStatement](knowledge/06-http-and-jdbc.md#jdbc) | B |
| [S05-L05 — Transaction JDBC](lessons/S05-L05.md) | A / T | [S05-L04](lessons/S05-L04.md) | [Transaction khác đóng kết nối](knowledge/06-http-and-jdbc.md#jdbc-transaction) | B |
| [S05-L06 — Ôn hai ranh giới](lessons/S05-L06.md) | A / T | [S05-L05](lessons/S05-L05.md) | [Request và response](knowledge/06-http-and-jdbc.md#http) | B |

## S06 — Spring và REST

| Bài | Tầng/đích | Tiên quyết trực tiếp | Kiến thức | Mốc |
| --- | --- | --- | --- | --- |
| [S06-L01 — DI bằng Java thuần](lessons/S06-L01.md) | A / T | [S05-L06](lessons/S05-L06.md) | [Dependency Injection trước annotation](knowledge/07-spring-and-rest.md#di) | C |
| [S06-L02 — Boot và dependency](lessons/S06-L02.md) | A / T | [S06-L01](lessons/S06-L01.md) | [Boot, starter và cấu hình](knowledge/07-spring-and-rest.md#boot) | C |
| [S06-L03 — Endpoint GET đầu tiên](lessons/S06-L03.md) | A / T | [S06-L02](lessons/S06-L02.md) | [Controller, service và repository](knowledge/07-spring-and-rest.md#mvc) | C |
| [S06-L04 — DTO và validation](lessons/S06-L04.md) | A / T | [S06-L03](lessons/S06-L03.md) | [DTO và validation](knowledge/07-spring-and-rest.md#validation) | C |
| [S06-L05 — Lỗi API có hợp đồng](lessons/S06-L05.md) | A / T | [S06-L04](lessons/S06-L04.md) | [DTO và validation](knowledge/07-spring-and-rest.md#validation) | C |
| [S06-L06 — Danh sách và phân trang](lessons/S06-L06.md) | A / T | [S06-L05](lessons/S06-L05.md) | [Danh sách, lỗi và tài liệu API](knowledge/07-spring-and-rest.md#api) | C |
| [S06-L07 — Config, log và OpenAPI](lessons/S06-L07.md) | A / T | [S06-L06](lessons/S06-L06.md) | [Boot, starter và cấu hình](knowledge/07-spring-and-rest.md#boot) | C |
| [S06-L08 — Ôn REST](lessons/S06-L08.md) | A / T | [S06-L07](lessons/S06-L07.md) | [Danh sách, lỗi và tài liệu API](knowledge/07-spring-and-rest.md#api) | C |

## S07 — JPA và transaction

| Bài | Tầng/đích | Tiên quyết trực tiếp | Kiến thức | Mốc |
| --- | --- | --- | --- | --- |
| [S07-L01 — Entity và persistence context](lessons/S07-L01.md) | A / T | [S06-L08](lessons/S06-L08.md) | [ORM giải quyết điều gì?](knowledge/08-jpa-and-transactions.md#entity) | C |
| [S07-L02 — Mapping quan hệ](lessons/S07-L02.md) | A / T | [S07-L01](lessons/S07-L01.md) | [Quan hệ và phía giữ khóa ngoại](knowledge/08-jpa-and-transactions.md#mapping) | C |
| [S07-L03 — Migration có lịch sử](lessons/S07-L03.md) | A / T | [S07-L02](lessons/S07-L02.md) | [Migration là lịch sử schema](knowledge/08-jpa-and-transactions.md#migration) | C |
| [S07-L04 — Transaction service và rollback](lessons/S07-L04.md) | A / T | [S07-L03](lessons/S07-L03.md) | [Ranh giới của một use case](knowledge/08-jpa-and-transactions.md#transaction) | C |
| [S07-L05 — Fetch và N+1](lessons/S07-L05.md) | A / T | [S07-L04](lessons/S07-L04.md) | [Lazy, N+1 và chọn dữ liệu cần trả](knowledge/08-jpa-and-transactions.md#fetch) | C |
| [S07-L06 — Version và cập nhật cũ](lessons/S07-L06.md) | A / T | [S07-L05](lessons/S07-L05.md) | [Hai người cùng sửa một object](knowledge/08-jpa-and-transactions.md#locking) | C |
| [S07-L07 — Ôn persistence](lessons/S07-L07.md) | A / T | [S07-L06](lessons/S07-L06.md) | [Ranh giới của một use case](knowledge/08-jpa-and-transactions.md#transaction) | C |

## S08 — Web nền tảng

| Bài | Tầng/đích | Tiên quyết trực tiếp | Kiến thức | Mốc |
| --- | --- | --- | --- | --- |
| [S08-L01 — HTML và form có nghĩa](lessons/S08-L01.md) | A / T | [S05-L01](lessons/S05-L01.md) | [HTML mô tả ý nghĩa](knowledge/09-html-css-javascript.md#html) | D |
| [S08-L02 — Box model và cascade](lessons/S08-L02.md) | A / T | [S08-L01](lessons/S08-L01.md) | [CSS quyết định trình bày](knowledge/09-html-css-javascript.md#css) | D |
| [S08-L03 — Layout và responsive](lessons/S08-L03.md) | A / T | [S08-L02](lessons/S08-L02.md) | [CSS quyết định trình bày](knowledge/09-html-css-javascript.md#css) | D |
| [S08-L04 — JavaScript dữ liệu và hàm](lessons/S08-L04.md) | A / T | [S08-L03](lessons/S08-L03.md) | [JavaScript khác Java](knowledge/09-html-css-javascript.md#js-data) | D |
| [S08-L05 — DOM và event](lessons/S08-L05.md) | A / T | [S08-L04](lessons/S08-L04.md) | [DOM và event](knowledge/09-html-css-javascript.md#dom) | D |
| [S08-L06 — Promise và async](lessons/S08-L06.md) | A / T | [S08-L05](lessons/S08-L05.md) | [Promise, async/await và fetch](knowledge/09-html-css-javascript.md#async) | D |
| [S08-L07 — Fetch và bốn trạng thái UI](lessons/S08-L07.md) | A / T | [S08-L06](lessons/S08-L06.md) | [Promise, async/await và fetch](knowledge/09-html-css-javascript.md#async) | D |
| [S08-L08 — Ôn giao diện không framework](lessons/S08-L08.md) | A / T | [S08-L07](lessons/S08-L07.md) | [Lưu trạng thái đúng mục đích](knowledge/09-html-css-javascript.md#browser-state) | D |

## S09 — TypeScript và Angular nền

| Bài | Tầng/đích | Tiên quyết trực tiếp | Kiến thức | Mốc |
| --- | --- | --- | --- | --- |
| [S09-L01 — Kiểu và hợp đồng dữ liệu](lessons/S09-L01.md) | A / T | [S08-L08](lessons/S08-L08.md) | [Kiểu giúp phát hiện lỗi trước khi chạy](knowledge/10-typescript.md#types) | D |
| [S09-L02 — Null và narrowing](lessons/S09-L02.md) | A / T | [S09-L01](lessons/S09-L01.md) | [Union, null và narrowing](knowledge/10-typescript.md#narrowing) | D |
| [S09-L03 — Generic và module](lessons/S09-L03.md) | A / T | [S09-L02](lessons/S09-L02.md) | [Generic giữ thông tin kiểu](knowledge/10-typescript.md#generics) | D |
| [S09-L04 — Component Angular đầu tiên](lessons/S09-L04.md) | A / T | [S09-L03](lessons/S09-L03.md) | [Component là một phần giao diện có trách nhiệm](knowledge/11-angular-and-rxjs.md#components) | D |
| [S09-L05 — Service và chia trách nhiệm](lessons/S09-L05.md) | A / T | [S09-L04](lessons/S09-L04.md) | [Service, DI và router](knowledge/11-angular-and-rxjs.md#services-routing) | D |
| [S09-L06 — Router và điều hướng](lessons/S09-L06.md) | A / T | [S09-L05](lessons/S09-L05.md) | [Service, DI và router](knowledge/11-angular-and-rxjs.md#services-routing) | D |
| [S09-L07 — State cục bộ và UI kit](lessons/S09-L07.md) | A / T | [S09-L06](lessons/S09-L06.md) | [Signals, HTTP và interceptor](knowledge/11-angular-and-rxjs.md#signals-http) | D |
| [S09-L08 — Ôn Angular nền](lessons/S09-L08.md) | A / T | [S09-L07](lessons/S09-L07.md) | [Component là một phần giao diện có trách nhiệm](knowledge/11-angular-and-rxjs.md#components) | D |

## S10 — Angular tích hợp

| Bài | Tầng/đích | Tiên quyết trực tiếp | Kiến thức | Mốc |
| --- | --- | --- | --- | --- |
| [S10-L01 — Reactive Forms](lessons/S10-L01.md) | A / T | [S09-L08](lessons/S09-L08.md), [S06-L08](lessons/S06-L08.md), [S07-L07](lessons/S07-L07.md) | [Typed Reactive Forms](knowledge/11-angular-and-rxjs.md#forms) | D |
| [S10-L02 — Observable và subscription](lessons/S10-L02.md) | A / T | [S10-L01](lessons/S10-L01.md) | [Observable và luồng bất đồng bộ](knowledge/11-angular-and-rxjs.md#observables) | D |
| [S10-L03 — HttpClient và proxy](lessons/S10-L03.md) | A / T | [S10-L02](lessons/S10-L02.md) | [Signals, HTTP và interceptor](knowledge/11-angular-and-rxjs.md#signals-http) | D |
| [S10-L04 — Tìm kiếm không bị kết quả cũ đè](lessons/S10-L04.md) | A / T | [S10-L03](lessons/S10-L03.md) | [Observable và luồng bất đồng bộ](knowledge/11-angular-and-rxjs.md#observables) | D |
| [S10-L05 — Interceptor và HTTP test](lessons/S10-L05.md) | A / T | [S10-L04](lessons/S10-L04.md) | [Material và kiểm thử giao diện](knowledge/11-angular-and-rxjs.md#ui-tests) | D |
| [S10-L06 — Ôn luồng fullstack](lessons/S10-L06.md) | A / T | [S10-L05](lessons/S10-L05.md) | [Signals, HTTP và interceptor](knowledge/11-angular-and-rxjs.md#signals-http) | D |

## S11 — Security nền tảng

| Bài | Tầng/đích | Tiên quyết trực tiếp | Kiến thức | Mốc |
| --- | --- | --- | --- | --- |
| [S11-L01 — Danh tính và quyền](lessons/S11-L01.md) | A / T | [S10-L06](lessons/S10-L06.md) | [Tài sản và ranh giới tin cậy](knowledge/12-security-and-iam.md#fundamentals) | E |
| [S11-L02 — Mật khẩu và bí mật](lessons/S11-L02.md) | A / T | [S11-L01](lessons/S11-L01.md) | [Mật khẩu và dữ liệu nhạy cảm](knowledge/12-security-and-iam.md#passwords) | E |
| [S11-L03 — Session và login](lessons/S11-L03.md) | A / T | [S11-L02](lessons/S11-L02.md) | [Session/cookie và đăng nhập](knowledge/12-security-and-iam.md#session), [Đăng nhập và phiên](project/API_CONTRACT.md#auth) | E |
| [S11-L04 — CSRF, XSS và origin](lessons/S11-L04.md) | A / T | [S11-L03](lessons/S11-L03.md) | [XSS, CSRF, CORS và SQL injection](knowledge/12-security-and-iam.md#web-threats) | E |
| [S11-L05 — Quyền tài nguyên](lessons/S11-L05.md) | A / T | [S11-L04](lessons/S11-L04.md) | [Quyền theo tài nguyên và test âm](knowledge/12-security-and-iam.md#authorization) | E |
| [S11-L06 — Ôn bảo mật tích hợp](lessons/S11-L06.md) | A / T | [S11-L05](lessons/S11-L05.md) | [Session/cookie và đăng nhập](knowledge/12-security-and-iam.md#session) | E |

## S12 — Thiết kế và đồng thời

| Bài | Tầng/đích | Tiên quyết trực tiếp | Kiến thức | Mốc |
| --- | --- | --- | --- | --- |
| [S12-L01 — Module và refactor có mục tiêu](lessons/S12-L01.md) | A / T | [S11-L06](lessons/S11-L06.md), [S07-L07](lessons/S07-L07.md) | [Thiết kế từ trách nhiệm](knowledge/13-testing-and-software-design.md#design) | F |
| [S12-L02 — JVM, thread và shared state](lessons/S12-L02.md) | A / G/H | [S12-L01](lessons/S12-L01.md) | [Stack, heap và vòng đời](knowledge/14-jvm-and-concurrency.md#memory) | F |
| [S12-L03 — Race condition](lessons/S12-L03.md) | A / G/H | [S12-L02](lessons/S12-L02.md) | [Race condition](knowledge/14-jvm-and-concurrency.md#race) | F |
| [S12-L04 — Xung đột DB có bằng chứng](lessons/S12-L04.md) | A / T | [S12-L03](lessons/S12-L03.md) | [Bảo vệ quy tắc ở database](knowledge/14-jvm-and-concurrency.md#db-conflict) | F |
| [S12-L05 — Ôn chất lượng hệ thống](lessons/S12-L05.md) | A / T | [S12-L04](lessons/S12-L04.md) | [Test từng ranh giới](knowledge/13-testing-and-software-design.md#integration) | F |
| [S12-L06 — Isolation và khóa nâng sâu](lessons/S12-L06.md) | B / G/H | [S12-L05](lessons/S12-L05.md) | [Khóa, isolation và deadlock](knowledge/14-jvm-and-concurrency.md#isolation) | F |
| [S12-L07 — Task bất đồng bộ và timeout](lessons/S12-L07.md) | B / G/H | [S12-L06](lessons/S12-L06.md) | [Executor, timeout và giới hạn](knowledge/14-jvm-and-concurrency.md#tasks) | F |

## S13 — Đóng gói và vận hành

| Bài | Tầng/đích | Tiên quyết trực tiếp | Kiến thức | Mốc |
| --- | --- | --- | --- | --- |
| [S13-L01 — Process, port và log](lessons/S13-L01.md) | A / T | [S12-L05](lessons/S12-L05.md) | [Linux theo nhu cầu vận hành](knowledge/15-linux-docker-and-ci.md#linux) | G |
| [S13-L02 — Image, container, volume](lessons/S13-L02.md) | A / T | [S13-L01](lessons/S13-L01.md) | [Image, container và volume](knowledge/15-linux-docker-and-ci.md#containers) | G |
| [S13-L03 — Compose và proxy](lessons/S13-L03.md) | A / T | [S13-L02](lessons/S13-L02.md) | [Compose và reverse proxy](knowledge/15-linux-docker-and-ci.md#compose-proxy) | G |
| [S13-L04 — CI và tái lập](lessons/S13-L04.md) | A / T | [S13-L03](lessons/S13-L03.md) | [CI tái lập một số kiểm tra](knowledge/15-linux-docker-and-ci.md#ci) | G |
| [S13-L05 — Testcontainers](lessons/S13-L05.md) | A / T | [S13-L04](lessons/S13-L04.md) | [Test từng ranh giới](knowledge/13-testing-and-software-design.md#integration) | G |
| [S13-L06 — Backup, restore và runbook](lessons/S13-L06.md) | A / T | [S13-L05](lessons/S13-L05.md) | [Log, backup và khôi phục](knowledge/15-linux-docker-and-ci.md#operations) | G |
| [S13-L07 — Ôn vận hành nhỏ](lessons/S13-L07.md) | A / T | [S13-L06](lessons/S13-L06.md) | [Log, backup và khôi phục](knowledge/15-linux-docker-and-ci.md#operations) | G |
| [S13-L08 — Đưa bản mới lên máy và quay lui](lessons/S13-L08.md) | B / H | [S13-L07](lessons/S13-L07.md) | [Đọc](knowledge/15-linux-docker-and-ci.md#s13-l08) | Extension S13 |

## S14 — Củng cố DB và cache

| Bài | Tầng/đích | Tiên quyết trực tiếp | Kiến thức | Mốc |
| --- | --- | --- | --- | --- |
| [S14-L01 — Chuyển module sang MySQL](lessons/S14-L01.md) | B / H/T | [S04-L09](lessons/S04-L09.md), [S07-L07](lessons/S07-L07.md), [S13-L03](lessons/S13-L03.md) | [Chuyển một module nhỏ sang MySQL](knowledge/16-mysql-and-database-performance.md#mysql) | H |
| [S14-L02 — Đo hiệu năng DB](lessons/S14-L02.md) | B / H/T | [S04-L08](lessons/S04-L08.md) | [Đo một mục tiêu](knowledge/16-mysql-and-database-performance.md#measurement) | H |
| [S14-L03 — Redis và invalidation](lessons/S14-L03.md) | B / H/T | [S11-L06](lessons/S11-L06.md), [S13-L02](lessons/S13-L02.md) | [Cache-aside và dữ liệu cũ](knowledge/16-mysql-and-database-performance.md#redis) | H |
| [S14-L04 — Ôn từng cụm tầng B](lessons/S14-L04.md) | B / H/T | Một hoặc nhiều bài trong [S14-L01](lessons/S14-L01.md), [S14-L02](lessons/S14-L02.md), [S14-L03](lessons/S14-L03.md) | [Tổng kết cụm đã chọn](knowledge/16-mysql-and-database-performance.md#review) | H |

## S15 — Token và IAM

| Bài | Tầng/đích | Tiên quyết trực tiếp | Kiến thức | Mốc |
| --- | --- | --- | --- | --- |
| [S15-L01 — JWT và kiểm token](lessons/S15-L01.md) | B / H/T | [S11-L06](lessons/S11-L06.md), [S10-L06](lessons/S10-L06.md), [S13-L03](lessons/S13-L03.md) | [JWT, OAuth2 và OIDC](knowledge/12-security-and-iam.md#tokens) | H |
| [S15-L02 — OAuth2 và OIDC](lessons/S15-L02.md) | B / H/T | [S15-L01](lessons/S15-L01.md) | [JWT, OAuth2 và OIDC](knowledge/12-security-and-iam.md#tokens) | H |
| [S15-L03 — Lab Keycloak](lessons/S15-L03.md) | B / H/T | [S15-L02](lessons/S15-L02.md) | [Keycloak là một bên phát hành danh tính](knowledge/12-security-and-iam.md#keycloak) | H |
| [S15-L04 — Ôn IAM](lessons/S15-L04.md) | B / H/T | [S15-L03](lessons/S15-L03.md) | [Keycloak là một bên phát hành danh tính](knowledge/12-security-and-iam.md#keycloak) | H |

## S16 — Chuyên đề theo hướng

| Bài | Tầng/đích | Tiên quyết trực tiếp | Kiến thức | Mốc |
| --- | --- | --- | --- | --- |
| [S16-L01 — Hàng đợi và xử lý trùng](lessons/S16-L01.md) | C / G/H | [S13-L07](lessons/S13-L07.md) | [Hàng đợi công việc](knowledge/17-cache-messaging-and-cloud.md#messaging) | Specialization |
| [S16-L02 — Event và ranh giới dịch vụ](lessons/S16-L02.md) | C / G/H | [S16-L01](lessons/S16-L01.md) | [Event stream và ranh giới transaction](knowledge/17-cache-messaging-and-cloud.md#events) | Specialization |
| [S16-L03 — Cloud, hệ thống cũ hoặc Kubernetes](lessons/S16-L03.md) | C / G/H | [S16-L02](lessons/S16-L02.md) | [Cloud căn bản và Kubernetes](knowledge/17-cache-messaging-and-cloud.md#cloud), [Oracle và PL/SQL](knowledge/18-enterprise-and-legacy-bridge.md#oracle), [Servlet, JSP và hệ thống web truyền thống](knowledge/18-enterprise-and-legacy-bridge.md#servlet) | Specialization |
| [S16-L04 — Tổng kết hướng mở rộng](lessons/S16-L04.md) | C / G/H | [S16-L03](lessons/S16-L03.md) | [Tách dịch vụ có chi phí](knowledge/17-cache-messaging-and-cloud.md#distributed) | Specialization |
| [S16-L05 — Phát sự kiện và xử lý giao lại bằng RabbitMQ](lessons/S16-L05.md) | C / H | [S16-L02](lessons/S16-L02.md) | [Đọc](knowledge/17-cache-messaging-and-cloud.md#s16-l05) | Extension S16 |

## S17 — Giám sát và truy vết

| Bài | Tầng/đích | Tiên quyết trực tiếp | Kiến thức | Mốc |
| --- | --- | --- | --- | --- |
| [S17-L01 — Lần theo một yêu cầu trong log](lessons/S17-L01.md) | D / H | [S13-L07](lessons/S13-L07.md) | [Đọc](knowledge/20-observability.md#s17-l01) | Extension S17 |
| [S17-L02 — Actuator và bộ đếm theo kết quả](lessons/S17-L02.md) | D / H | [S17-L01](lessons/S17-L01.md) | [Đọc](knowledge/20-observability.md#s17-l02) | Extension S17 |
| [S17-L03 — Prometheus thu thập số liệu](lessons/S17-L03.md) | D / H | [S17-L02](lessons/S17-L02.md) | [Đọc](knowledge/20-observability.md#s17-l03) | Extension S17 |
| [S17-L04 — Grafana và cách đọc biểu đồ](lessons/S17-L04.md) | D / H | [S17-L03](lessons/S17-L03.md) | [Đọc](knowledge/20-observability.md#s17-l04) | Extension S17 |
| [S17-L05 — Ghép trace và chẩn đoán sự cố](lessons/S17-L05.md) | D / H | [S17-L04](lessons/S17-L04.md) | [Đọc](knowledge/20-observability.md#s17-l05) | Extension S17 |

## S18 — JVM và hiệu năng

| Bài | Tầng/đích | Tiên quyết trực tiếp | Kiến thức | Mốc |
| --- | --- | --- | --- | --- |
| [S18-L01 — Từ mã nguồn tới JVM](lessons/S18-L01.md) | D / H | [S12-L03](lessons/S12-L03.md) | [Đọc](knowledge/21-jvm-performance.md#s18-l01) | Extension S18 |
| [S18-L02 — Stack, heap và tham chiếu](lessons/S18-L02.md) | D / H | [S18-L01](lessons/S18-L01.md) | [Đọc](knowledge/21-jvm-performance.md#s18-l02) | Extension S18 |
| [S18-L03 — Đọc log thu gom rác](lessons/S18-L03.md) | D / H | [S18-L02](lessons/S18-L02.md) | [Đọc](knowledge/21-jvm-performance.md#s18-l03) | Extension S18 |
| [S18-L04 — Phân biệt giữ dữ liệu với rò rỉ](lessons/S18-L04.md) | D / H | [S18-L03](lessons/S18-L03.md) | [Đọc](knowledge/21-jvm-performance.md#s18-l04) | Extension S18 |
| [S18-L05 — Tìm nơi cấp phát bằng JFR](lessons/S18-L05.md) | D / H | [S18-L04](lessons/S18-L04.md) | [Đọc](knowledge/21-jvm-performance.md#s18-l05) | Extension S18 |
| [S18-L06 — Đánh giá một thay đổi cấu hình JVM](lessons/S18-L06.md) | D / H | [S18-L05](lessons/S18-L05.md) | [Đọc](knowledge/21-jvm-performance.md#s18-l06) | Extension S18 |

## S19 — Mở rộng và thiết kế hệ thống

| Bài | Tầng/đích | Tiên quyết trực tiếp | Kiến thức | Mốc |
| --- | --- | --- | --- | --- |
| [S19-L01 — Ước lượng tải trước khi mở rộng](lessons/S19-L01.md) | D / G | [S13-L07](lessons/S13-L07.md) | [Đọc](knowledge/22-system-design.md#s19-l01) | Extension S19 |
| [S19-L02 — Cân bằng tải qua một địa chỉ](lessons/S19-L02.md) | D / H | [S19-L01](lessons/S19-L01.md) | [Đọc](knowledge/22-system-design.md#s19-l02) | Extension S19 |
| [S19-L03 — Khả dụng và điểm lỗi duy nhất](lessons/S19-L03.md) | D / H | [S19-L02](lessons/S19-L02.md) | [Đọc](knowledge/22-system-design.md#s19-l03) | Extension S19 |
| [S19-L04 — Phiên đăng nhập khi có nhiều bản API](lessons/S19-L04.md) | D / G | [S19-L03](lessons/S19-L03.md), [S11-L06](lessons/S11-L06.md) | [Đọc](knowledge/22-system-design.md#s19-l04) | Extension S19 |
| [S19-L05 — Bản sao đọc và độ trễ sao chép](lessons/S19-L05.md) | D / G | [S19-L01](lessons/S19-L01.md), [S12-L04](lessons/S12-L04.md) | [Đọc](knowledge/22-system-design.md#s19-l05) | Extension S19 |
| [S19-L06 — Cache phân tán và dữ liệu cũ](lessons/S19-L06.md) | D / H | [S19-L05](lessons/S19-L05.md), [S14-L03](lessons/S14-L03.md) | [Đọc](knowledge/22-system-design.md#s19-l06) | Extension S19 |
| [S19-L07 — Thiết kế Support Desk dưới tải](lessons/S19-L07.md) | D / G | [S19-L04](lessons/S19-L04.md), [S19-L05](lessons/S19-L05.md) | [Đọc](knowledge/22-system-design.md#s19-l07) | Extension S19 |
