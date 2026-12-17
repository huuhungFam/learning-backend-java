# Quyết định thiết kế của bộ học

Các lựa chọn này áp dụng giáo trình, không là yêu cầu chính thức chung của VNPT. [PLAN](../PLAN.md) lưu phân tích nguồn và lý do đầy đủ.

| Quyết định | Lý do | Đánh đổi/điều kiện xem lại |
| --- | --- | --- |
| Một tuyến Java/Spring/JPA/PostgreSQL/Angular | Tập trung nền và khớp mục tiêu đã chọn | Không học sâu đồng thời React/Node/MyBatis; xem lại khi mục tiêu công việc đổi. |
| PostgreSQL trước, MySQL ở B | Học cơ chế một DBMS trước, có bài chuyển giao thực tế | Không tuyên bố Postgres được tuyển nhiều hơn; MySQL cần kiểm semantics riêng. |
| Java tường minh trước Lombok/MapStruct | Thấy constructor, equality và mapping | Dài hơn lúc đầu nhưng dễ giải thích; thư viện có thể bổ sung sau. |
| Session trước IAM/token | Ít bên tham gia, quan sát rõ HTTP/quyền/vòng đời | Phải giải thích cookie/CSRF/proxy; không coi JWT là nâng cấp bắt buộc. |
| Một role/account ở bản nền | Tập trung quyền tài nguyên và trạng thái | Keycloak/multiple roles ở lab B, không thêm ma trận quyền lớn vào buổi đầu. |
| Không đổi assignee/mở lại/xóa phiếu ở bản đầu | Giữ state machine đủ nhỏ để kiểm | Chỉ thêm khi có mục tiêu bài học và contract mới. |
| Book + bài ngắn + TXT + review tách riêng | Dễ tự học và chấm từng phần | Catalog và liên kết phải được kiểm, không tạo nhiều bản quy ước chấm khác nhau. |
| Mẫu kiểm chứng dùng reading/notes riêng | Thử kỹ thuật mà không làm hộ dự án Tickets | Không lấy mẫu đó làm bằng chứng người học tự làm hoặc hệ Tickets đã chạy. |

Mỗi variant mới ghi ngày, bối cảnh, lựa chọn, lý do và phần contract/test bị tác động. Không thay quyết định âm thầm giữa lúc người học đang làm bài.
