# Ngày 09 MyBatis mapper và XML

## Mục tiêu

Ghép method đúng SQL, bind tham số và đọc kết quả vào object.

## Mở đúng tài liệu hoặc source

- [CategoryMapper.java](../../../02-springboot-mybatis/backend/src/main/java/com/learning/mybatis/category/CategoryMapper.java)
- [CategoryMapper.xml](../../../02-springboot-mybatis/backend/src/main/resources/mapper/CategoryMapper.xml)
- [02_MYBATIS_FIRST_MODULE.md](../../../02-springboot-mybatis/documents/02_MYBATIS_FIRST_MODULE.md)

## Thực hiện

1. Ghép namespace, statement id, @Param và resultMap.
2. Theo insert: phân biệt affected rows với generated key, không coi có ID là đã commit.
3. Viết một query nhỏ tương đương trên fixture, giải thích #{} khác thay text.

Dùng năm giờ lõi trong [workflow](../00_SETUP_AND_DAILY_WORKFLOW.md); phần hai giờ thêm dành cho biến thể và ôn, không bắt buộc mở chủ đề mới.
Gia sư hỏi từng câu và chờ. Bài sửa file/DB chỉ thực hiện khi phạm vi đã được chốt.

## Bằng chứng để qua bài

Bảng method -> SQL -> object và một kết quả kiểm chứng.

Trước khi chạy, viết kết quả mong đợi (Expected). Sau khi chạy, ghi kết quả thực tế (Actual) rồi so sánh. Ghi rõ ai đã kiểm, hỗ trợ đã dùng và phần chưa xác minh. Chỉ đánh dấu đạt khi có bằng chứng làm được.

## Điểm nhớ sau lần tự thử

**Namespace tìm interface, statement id tìm method.**

Đóng ví dụ rồi tự trả lời: insert trả về 1 trong khi category.id là 42; hãy giải thích số 1 đang biểu thị điều gì.

Nếu vừa được gợi ý, dùng tình huống khác sau quãng học để kiểm tự nhớ. Tra [ví dụ và cách ôn](../08_MEMORY_AND_REVIEW.md) khi cần, không đọc cả thư viện trước chẩn đoán.

## Kết thúc buổi

Thống nhất phần đã thể hiện, hỗ trợ đã dùng, chỗ còn yếu và bước tiếp. Khi yêu cầu lưu, cập nhật [STATE](../STATE.md) và nối [nhật ký](../SESSION_LOG.md). Không tự tạo điểm hoặc commit/push từ lệnh “tiếp tục”.

[Danh sách ngày](README.md) · [Kế hoạch](../01_PLAN_30_DAYS.md)
