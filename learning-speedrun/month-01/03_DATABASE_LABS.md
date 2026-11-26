# Database cần cho fresher backend

Database là phần lõi: API đúng JSON nhưng ghi sai dữ liệu vẫn là lỗi. Học trên bảng nhỏ, tính tay kết quả, rồi viết query và đối chiếu.

## Phạm vi theo ngày

| Ngày | Nội dung | Việc cần tự làm |
| --- | --- | --- |
| 4 | SELECT/INSERT/UPDATE, JOIN, NULL, GROUP BY/HAVING | Query có dữ liệu rỗng và dòng không có quan hệ |
| 5 | PK/FK/UNIQUE/CHECK, một-nhiều/nhiều-nhiều, chuẩn hóa cơ bản | Vẽ ERD và giải thích vì sao tách bảng |
| 11–12 | Filter/page/COUNT, index và EXPLAIN | Chọn index theo query, đọc plan thật |
| 17–19 | Tiền, snapshot, ACID, isolation/lock | Dự đoán rollback và cạnh tranh |
| 24 | Flyway, nâng schema, DB thật | Tạo migration mới trong bài đã chốt, không sửa V1/V2 |
| 30 | SQL và thiết kế | Thi bằng biến thể mới |

Chuẩn hóa ở mức tránh lặp dữ liệu gây khó cập nhật; snapshot lịch sử là lựa chọn nghiệp vụ có chủ đích, không xóa nó chỉ để bảng “đẹp”.

## Fixture học riêng

[sql-lab-fixture.sql](assets/sql-lab-fixture.sql) chỉ tạo các bảng tạm tên lab_* trong phiên DB học. Nó không chứa DROP/TRUNCATE bảng cũ, không tạo dữ liệu trong categories/products của ứng dụng. Đọc file và chốt dùng phiên DB học trước khi chạy. Dùng một phiên mới cho mỗi lượt; chạy hai lần trong cùng phiên có thể báo bảng đã tồn tại.

Với PostgreSQL local của MyBatis, sau khi DB đã sẵn sàng, từ gốc repo dùng terminal tương tác:

```powershell
docker compose -f '02-springboot-mybatis/backend/docker-compose.yml' exec postgres psql -U learner -d mybatis_learning_db
```

Trong psql nhập `\i /đường/dẫn/trong/container` chỉ khi đã copy file vào container; đường dẫn Windows không tự tồn tại trong đó. Cách đơn giản là mở file và dán nội dung vào cùng phiên psql, rồi viết query trong phiên đó. Không chạy lệnh docker exec một lần để nạp TEMP rồi mở phiên khác để query: bảng tạm đã thuộc phiên cũ.

## Bài DB01 Query có ý nghĩa

Fixture có 4 category, 5 product, 3 customer, 4 order và 5 item. Dữ liệu là giả lập và trạng thái học, không phải schema sao chép hoàn toàn từ backend.

1. Liệt kê sản phẩm active có category active; lấy cả tên category.
2. Lấy sản phẩm còn hàng, sắp xếp ổn định theo giá rồi ID; tự tính trang size=2.
3. Giữ mọi category khi LEFT JOIN, kể cả category không có sản phẩm; so COUNT(*) với COUNT(product.id).
4. Tổng số đơn của từng customer, kể cả người chưa có đơn; chỉ tính DELIVERED mà vẫn giữ người có 0 đơn.
5. Tổng tiền DELIVERED theo ngày tạo đơn, dùng giá snapshot item; kiểm trường hợp SUM của tập rỗng.
6. Dùng HAVING chọn nhóm vượt ngưỡng do gia sư đưa lúc làm bài.

Expected viết trước query. Gia sư hỏi từng bài, không đưa đồng loạt lời giải. Đừng đặt điều kiện của bảng bên phải LEFT JOIN trong WHERE rồi vô tình mất dòng cần giữ.

## Bài DB02 Thiết kế và bảo vệ dữ liệu

Tự thiết kế Supplier: PK, tên bắt buộc, mã duy nhất, trạng thái active và quan hệ phù hợp nếu có. Nêu chính sách khi ẩn Supplier. Nếu cần quan hệ với Product, chốt cardinality trước, không tự thêm FK vào backend chỉ vì có bài thiết kế.

Thử ràng buộc trên bảng lab sau khi chốt thao tác ghi: giá âm, FK không tồn tại, quantity=0, mã trùng. Giải thích validation API và constraint DB kiểm ở hai nơi khác nhau. Trong PostgreSQL, lỗi statement trong transaction tường minh có thể khiến cả transaction ở trạng thái lỗi; rollback trước khi tiếp tục thí nghiệm.

## Bài DB03 Index và EXPLAIN

Chọn một query thường dùng trong source, chẳng hạn lọc order theo customer và created_at. Xem index đã có trong V2 trước khi đề xuất index mới. Viết lý do dựa trên WHERE/ORDER BY và chi phí ghi/lưu trữ.

Dùng EXPLAIN trên query SELECT. Nếu dùng EXPLAIN ANALYZE, nhớ query sẽ thực sự chạy; ở bài này chỉ dùng SELECT trong DB học. Đọc scan type, rows ước lượng/thực và thời gian, không học thuộc một plan cố định. Bảng ít dòng có thể dùng Seq Scan dù đã có index; điều đó chưa chứng minh index sai.

Không kết luận index B-tree thông thường luôn tăng tốc LIKE '%keyword%'. Phải đo query, dữ liệu và plan. Không tạo hàng loạt index hoặc tắt planner để ép kết quả mong muốn.

## Bài DB04 Transaction và lock

Mô tả ACID qua đơn nhiều mặt hàng. Hai phiên A/B cùng mua hàng cuối: ghi thứ tự đọc/ghi, khóa giữ tới đâu và dữ liệu sau commit/rollback. Với PostgreSQL Read Committed, hai SELECT trong cùng transaction có thể thấy dữ liệu khác nhau sau commit của phiên khác; một transaction không tự biến mọi thao tác thành tuần tự.

Chạy bài PostgreSQL/Testcontainers của repo khi Docker sẵn sàng, ghi kết quả thực. H2 kiểm vòng logic nhanh, không thay bằng chứng optimizer/isolation/lock của PostgreSQL.

## Điểm nhớ

**Ràng buộc giữ dữ liệu hợp lệ; transaction giữ lượt ghi nhất quán; lock phối hợp người ghi.** Ba vai trò liên quan nhưng không thay thế nhau.

Nguồn tra đúng phần: [constraints PostgreSQL 15](https://www.postgresql.org/docs/15/ddl-constraints.html), [EXPLAIN](https://www.postgresql.org/docs/15/using-explain.html), [isolation](https://www.postgresql.org/docs/15/transaction-iso.html). Repo dùng PostgreSQL 15 trong Compose/Testcontainers; không nâng version chỉ vì trang current đã thay đổi.
