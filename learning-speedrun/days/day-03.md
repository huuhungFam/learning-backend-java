# Ngày 03 SQL và ghép Java với MyBatis XML

## Mục tiêu

Tự lần được method tới SQL, hiểu bind parameter, resultMap, generated key và ràng buộc dữ liệu.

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

Trước thay đổi, chốt yêu cầu, file/DB được tác động và cách kiểm. Ghi dự đoán trước khi chạy; dùng [mẫu nộp bài](../04_EXERCISES.md). Các hành động mô tả ở đây là bài cần làm trong buổi học, không phải kết quả đã thực hiện khi tạo tài liệu.

## Tình huống cần giải thích hoặc kiểm thử

- #{keyword} khác ${keyword} khi nhận chuỗi người dùng ra sao?
- Tên cột khác property Java thì kết quả map ở đâu?
- Mapper update trả 0 dòng thì service phải xử lý tình huống gì?

Đây là danh sách kiểm cho buổi; AI chọn biến thể và hỏi từng câu. Đọc đáp án có sẵn trong tài liệu không tính là tự nhớ lại.

## Điều kiện qua bài

- [ ] Tự ghép một mapper method với XML và field Java.
- [ ] Giải thích đúng generated key và affected rows.
- [ ] Có query và kết quả dự đoán/quan sát trên dữ liệu nhỏ.

Chỉ đánh dấu khi có bằng chứng. Nếu thiếu, ghi blocker hoặc phần bù; không tự nâng điểm theo số ngày.

## Hai giờ bổ sung nếu còn thời gian

Thử keyword chứa %/_ trên dữ liệu local, phân biệt LIKE wildcard với SQL injection. Không đổi quy tắc tìm kiếm khi chưa bàn.

## Ôn và checkpoint

Hỏi lại một đoạn Java không cần nhìn ghi chú. Ngày 5 ôn COUNT và offset với bộ dữ liệu khác.

Cuối buổi, bàn điểm đã thể hiện, hỗ trợ đã dùng và việc tiếp theo; người học yêu cầu lưu hoặc đồng ý nội dung rồi cập nhật [STATE](../STATE.md) và nối [SESSION_LOG](../SESSION_LOG.md). Lưu tiến độ không tự bao gồm commit/push.

[Danh sách ngày học](README.md) · [Kế hoạch 14 ngày](../01_PLAN_14_DAYS.md)
