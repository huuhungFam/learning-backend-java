# Ngày 03 SQL và ghép Java với MyBatis XML

## Mục tiêu

Lần từ method Java đến đúng câu SQL trong XML. Biết kết quả SQL đi vào object nào và ID sau INSERT được lấy ở đâu.

## Tài liệu và source cần mở

- [CategoryMapper](../../02-springboot-mybatis/backend/src/main/java/com/learning/mybatis/category/CategoryMapper.java)
- [Category XML](../../02-springboot-mybatis/backend/src/main/resources/mapper/CategoryMapper.xml)
- [Migration V1](../../02-springboot-mybatis/backend/src/main/resources/db/migration/V1__create_categories.sql)
- [Module MyBatis đầu tiên](../../02-springboot-mybatis/documents/02_MYBATIS_FIRST_MODULE.md)

Tra [sách MyBatis](../../02-springboot-mybatis/documents/04_JAVA17_MYBATIS_BACKEND_BOOK.md): Chương 5, 7–8. Xem migration V2 khi gặp field được bổ sung.

Chỉ mở file được nêu khi cần theo luồng; không cần đọc hết sách trước bài.

## Trình tự bốn giờ lõi

1. Ôn object/DB bằng tình huống setter không có mapper.update.
2. Ghép namespace, statement id, method và @Param. Viết bảng method -> SQL -> kết quả trả.
3. Dự đoán INSERT một category: id có giá trị lúc nào, insert trả số dòng hay chính id? Theo generated key thật.
4. Với dữ liệu thực hành đã thống nhất, viết SELECT/WHERE/ORDER BY/LIMIT/OFFSET và COUNT; dự đoán trước khi chạy.
5. Đọc UNIQUE và soft delete; giải thích vì sao ẩn một dòng chưa chắc dùng lại được tên.

Dùng phân bổ thời gian trong [workflow](../00_SETUP_AND_WORKFLOW.md). Gia sư chọn một câu đang kiểm tra và chờ trả lời, không hỏi toàn bộ các bước trong một lượt.

## Bài thực hành

E03: giải thích round trip của một Category và tự viết một query nhỏ tương đương query đang đọc.

Chốt với gia sư phạm vi sửa trước khi làm; ghi dự đoán và kết quả theo [mẫu nộp bài](../04_EXERCISES.md). Đây là yêu cầu thực hành, chưa phải kết quả đã đạt.

## Tình huống cần giải thích hoặc kiểm thử

- #{keyword} khác ${keyword} khi nhận chuỗi người dùng ra sao?
- Tên cột khác property Java thì kết quả map ở đâu?
- Mapper update trả 0 dòng thì service phải xử lý tình huống gì?

Gia sư chọn một tình huống mỗi lượt. Khi kiểm tra tự nhớ, trả lời trước khi xem lời giải.

## Điều kiện qua bài

- [ ] Tự ghép một mapper method với XML và field Java.
- [ ] Giải thích đúng generated key và affected rows.
- [ ] Có query và kết quả dự đoán/quan sát trên dữ liệu nhỏ.

Chỉ đánh dấu khi có bằng chứng. Nếu thiếu, ghi blocker hoặc phần bù; không tự nâng điểm theo số ngày.

## Điểm nhớ sau khi đã tự thử

**Namespace tìm interface, statement id tìm method.**

Xem [ví dụ của ngày 03](../08_EXAMPLES_AND_MEMORY.md#ngày-03-mybatis-có-địa-chỉ-để-tìm-câu-sql) khi cần một cách giải thích khác. Gặp từ lạ thì tra [bảng từ ngắn](../08_EXAMPLES_AND_MEMORY.md#từ-hay-gặp-trong-bài), không cần học thuộc cả bảng.

**Đóng ví dụ rồi tự trả lời:** INSERT thành công một dòng có ID 42: giá trị trả về của mapper và category.id có nhất thiết bằng nhau không?

Gia sư hỏi câu trên hoặc một biến thể, mỗi lượt một câu. Vừa đọc ví dụ xong chỉ tính là luyện có hỗ trợ; kiểm tra tự nhớ bằng tình huống khác sau quãng học tiếp.

## Hai giờ bổ sung nếu còn thời gian

Thử keyword chứa %/_ trên dữ liệu local, phân biệt LIKE wildcard với SQL injection. Không đổi quy tắc tìm kiếm khi chưa bàn.

## Ôn và checkpoint

Hỏi lại một đoạn Java không cần nhìn ghi chú. Ngày 5 ôn COUNT và offset với bộ dữ liệu khác.

Cuối buổi, thống nhất kết quả và việc tiếp theo. Khi bạn yêu cầu lưu, cập nhật [STATE](../STATE.md) và [nhật ký](../SESSION_LOG.md); commit/push theo phạm vi đã đồng ý.

[Danh sách ngày học](README.md) · [Kế hoạch 14 ngày](../01_PLAN_14_DAYS.md)
