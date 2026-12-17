# SQL: lưu dữ liệu và giữ quy tắc

<a id="tables"></a>
## Bảng không chỉ là một file Excel

Database quản lý dữ liệu, truy vấn và việc nhiều thao tác cùng diễn ra. Một table có cột với kiểu/ràng buộc và các row. Primary key nhận diện row; foreign key giữ tham chiếu hợp lệ giữa các table. Một giá trị ở frontend chưa trở thành dữ liệu bền vững cho tới khi backend ghi thành công và transaction được commit.

Ví dụ dưới đây dùng bảng `reading_items` riêng, không phải schema dự án hay bài làm của bạn:

```sql
CREATE TABLE reading_items (
  id bigint GENERATED ALWAYS AS IDENTITY PRIMARY KEY,
  title varchar(120) NOT NULL,
  pages integer NOT NULL CHECK (pages > 0),
  finished boolean NOT NULL DEFAULT false
);
INSERT INTO reading_items(title,pages) VALUES ('Java notes',12),('SQL notes',8);
SELECT title,pages FROM reading_items ORDER BY id;
```

Chạy chỉ trong database lab mới đã thống nhất. CREATE tạo cấu trúc, INSERT thêm dữ liệu, SELECT đọc. Chưa chạy DELETE/UPDATE hàng loạt trên database không rõ nguồn. [Môi trường](../_support/ENVIRONMENT.md) chỉ cách kiểm tra đang nối vào đâu.

<a id="query-null"></a>
## SELECT, WHERE và NULL

`WHERE pages > 10` giữ row thỏa điều kiện. `ORDER BY` tạo thứ tự; nếu thiếu nó, không được dựa vào vị trí row tình cờ trả về. UPDATE/DELETE cần xem trước phạm vi bằng SELECT tương đương, đặc biệt lúc mới học.

NULL biểu diễn không có giá trị, không bằng chuỗi rỗng hay số 0. So sánh `column = NULL` không làm điều bạn mong đợi; dùng `IS NULL`. SQL có giá trị logic unknown: WHERE chỉ giữ điều kiện true. Ví dụ `assignee_id <> 7` không tự lấy cả row chưa có assignee; cần xét NULL theo đúng yêu cầu.

COUNT(*) đếm row; COUNT(column) bỏ row có NULL ở cột đó. Khi thống kê “người chưa có phiếu”, khác biệt này rất quan trọng.

<a id="constraints"></a>
## Dùng ràng buộc để dữ liệu không âm thầm sai

NOT NULL giữ cột có giá trị; UNIQUE giữ không trùng theo quy tắc DB; CHECK kiểm điều kiện trên row; FK giữ quan hệ. Validation ở ứng dụng giúp báo lỗi thân thiện, nhưng hai request có thể vượt qua cùng một lần kiểm tra “chưa tồn tại”. Constraint vẫn cần làm lớp bảo vệ cuối.

Chuẩn hóa giúp một sự thật có một nguồn rõ ràng. Tách Account và Ticket tránh chép email người dùng vào mọi row rồi cập nhật không đồng đều. Không tách mọi field thành table riêng: thiết kế theo ý nghĩa và cách truy cập, có lý do cho mỗi quan hệ.

<a id="joins"></a>
## JOIN, tổng hợp và đếm trùng

INNER JOIN chỉ giữ cặp khớp; LEFT JOIN giữ mọi row bên trái, kể cả chưa có row bên phải. Điều kiện đặt ở WHERE có thể vô tình loại row NULL của LEFT JOIN. Hãy thử dữ liệu có người không có phiếu, người có một phiếu và người có nhiều phiếu.

GROUP BY gom nhóm trước khi tính tổng/count; HAVING lọc kết quả nhóm. JOIN Ticket với nhiều History làm một Ticket xuất hiện nhiều dòng; COUNT(*) lúc đó không còn là số Ticket. Cần đếm đúng key hoặc tổng hợp đúng cấp trước khi join. Không chữa mọi lỗi bằng DISTINCT mà chưa hiểu cấp dữ liệu.

Subquery/CTE giúp chia truy vấn thành ý nhỏ. Window function giữ row gốc trong khi tính tổng/xếp hạng theo nhóm; học ở phần củng cố sau khi GROUP BY đã rõ.

Ví dụ độc lập trong cùng database lab, dùng table tên khác với dự án:

```sql
CREATE TABLE reading_authors(id integer PRIMARY KEY, name varchar(80) NOT NULL);
CREATE TABLE reading_books(id integer PRIMARY KEY, author_id integer REFERENCES reading_authors(id));
INSERT INTO reading_authors VALUES (1,'An'),(2,'Binh');
INSERT INTO reading_books VALUES (101,1),(102,1);
SELECT a.name, COUNT(b.id) AS book_count
FROM reading_authors a LEFT JOIN reading_books b ON b.author_id=a.id
GROUP BY a.id,a.name ORDER BY a.id;
```

Kết quả là An có 2, Binh có 0. Với row Binh, LEFT JOIN vẫn tạo một row kết quả với b.id NULL; vì vậy COUNT(*) sẽ cho 1 thay vì số sách 0. Đếm khóa của sách bỏ NULL nên giữ đúng ý nghĩa. Hãy đổi sang INNER JOIN để tự dự đoán Binh còn xuất hiện không trước khi chạy.

<a id="transactions"></a>
## Commit, rollback và hai cửa sổ SQL

Transaction gom một nhóm thay đổi. Trong lab, BEGIN bắt đầu, COMMIT xác nhận, ROLLBACK bỏ thay đổi chưa commit của nhóm đó. Ví dụ thêm phiếu và thêm lịch sử phải cùng thành công. Nếu lỗi giữa hai bước, quan sát lại từ một kết nối khác để thấy dữ liệu bền vững thực sự.

ACID gồm atomicity, consistency, isolation, durability. “Consistency” không có nghĩa database tự biết mọi quy tắc nghiệp vụ; ứng dụng và constraint phải mô tả chúng. Isolation quyết định các transaction thấy nhau như thế nào. PostgreSQL mặc định READ COMMITTED; không suy rằng MySQL/Oracle có cùng hành vi mặc định.

<a id="index"></a>
## Index và EXPLAIN

Index giống một cấu trúc tra cứu bổ sung, giúp một số kiểu tìm/lọc/sort nhưng làm tăng chi phí ghi và lưu trữ. Index trên cột có nhiều giá trị lặp hoặc bảng rất nhỏ chưa chắc được planner dùng. Composite index có thứ tự cột, không coi mọi hoán vị là tương đương.

EXPLAIN cho kế hoạch ước tính; EXPLAIN ANALYZE thực thi query và đo. Với query có tác dụng ghi, phải hiểu nó thực sự thay đổi dữ liệu trước khi dùng ANALYZE. So sánh trên cùng dữ liệu, cùng điều kiện và nhiều lần chạy, không chỉ nhìn một con số đẹp.

Tự kiểm tra: vì sao một FK và một test ứng dụng cần tồn tại cùng nhau? Nguồn: [PostgreSQL tutorial](https://www.postgresql.org/docs/19/tutorial.html), [transaction isolation](https://www.postgresql.org/docs/19/transaction-iso.html).
<!-- beginner-expansion-1.1 -->

## Đừng để fixture tự thay đổi ý nghĩa bài

Fixture là bộ dữ liệu cố định để so kết quả. Nếu bài JOIN yêu cầu có người chưa có phiếu, thiếu row đó thì query INNER JOIN sai vẫn có thể xanh. Nếu thêm history một-nhiều mà COUNT ticket tăng gấp đôi, xác định cấp row của JOIN trước khi thêm DISTINCT.

Mỗi bài dùng schema lab riêng để dữ liệu cũ không làm expected thay đổi. Bài booking công bố rõ fields, FK, code unique, seats dương, status và báo cáo CONFIRMED. Không tự suy bài đó có kiểm lịch trùng hoặc tổng sức chứa; đây là quy tắc khác cần transaction/design riêng.

[Walkthrough S04](../walkthroughs/S04.md) chỉ cách kết nối, kiểm DB/schema, seed, JOIN và hai cửa sổ commit/rollback, cùng dữ liệu10k row cho EXPLAIN.
