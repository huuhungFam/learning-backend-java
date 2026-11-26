# Ngày 02 Java OOP và dữ liệu trong RAM

## Mục tiêu

Tự viết object/constructor/method và phân biệt request DTO với model, response DTO.

## Mở đúng tài liệu hoặc source

- [Category.java](../../../02-springboot-mybatis/backend/src/main/java/com/learning/mybatis/category/Category.java)
- [CategoryRequest.java](../../../02-springboot-mybatis/backend/src/main/java/com/learning/mybatis/category/CategoryRequest.java)
- [README.md](../../../learning-speedrun/work/README.md)

## Thực hiện

1. Tự dựng PracticeMain và DTO nhỏ trong nơi thực hành đã chốt; dùng javac/java Java 17.
2. Thử null, blank và hai biến cùng trỏ một object; dự đoán trước khi chạy.
3. Theo constructor injection trong service rồi giải thích dependency được cấp từ đâu.

Dùng năm giờ lõi trong [workflow](../00_SETUP_AND_DAILY_WORKFLOW.md); phần hai giờ thêm dành cho biến thể và ôn, không bắt buộc mở chủ đề mới.
Gia sư hỏi từng câu và chờ. Bài sửa file/DB chỉ thực hiện khi phạm vi đã được chốt.

## Bằng chứng để qua bài

Code Java chạy được và lời giải thích object khác dòng DB.

Ghi dự đoán trước khi chạy và Expected/Actual sau khi chạy. Phân biệt AI trực tiếp kiểm, người học cung cấp output và phần chưa xác minh. Không đánh dấu đạt chỉ vì đã đọc hoặc bị hết giờ.

## Điểm nhớ sau lần tự thử

**Tờ nháp đã sửa chưa phải sổ kho đã lưu.**

Đóng ví dụ rồi tự trả lời: Setter trong model MyBatis có tự chạy UPDATE không?

Nếu vừa được gợi ý, dùng tình huống khác sau quãng học để kiểm tự nhớ. Tra [ví dụ và cách ôn](../08_MEMORY_AND_REVIEW.md) khi cần, không đọc cả thư viện trước chẩn đoán.

## Kết thúc buổi

Thống nhất phần đã thể hiện, hỗ trợ đã dùng, chỗ còn yếu và bước tiếp. Khi yêu cầu lưu, cập nhật [STATE](../STATE.md) và nối [nhật ký](../SESSION_LOG.md). Không tự tạo điểm hoặc commit/push từ lệnh “tiếp tục”.

[Danh sách ngày](README.md) · [Kế hoạch](../01_PLAN_30_DAYS.md)
