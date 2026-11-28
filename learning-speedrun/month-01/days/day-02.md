# Ngày 02 Java OOP và dữ liệu trong RAM

## Mục tiêu

Tự viết object/constructor/method và phân biệt request DTO với model, response DTO.

## Mở đúng tài liệu hoặc source

- [Category.java](../../../02-springboot-mybatis/backend/src/main/java/com/learning/mybatis/category/Category.java)
- [CategoryRequest.java](../../../02-springboot-mybatis/backend/src/main/java/com/learning/mybatis/category/CategoryRequest.java)
- [Nơi làm bài Java](../work/README.md)

## Thực hiện

1. Tự dựng PracticeMain và DTO nhỏ trong nơi thực hành đã chốt; dùng javac/java Java 17.
2. Thử null, chuỗi blank (rỗng hoặc toàn khoảng trắng) và hai biến cùng trỏ một object; dự đoán trước khi chạy.
3. Theo constructor injection trong service: giải thích Spring cấp object phụ thuộc qua constructor thế nào.

Dùng năm giờ lõi trong [workflow](../00_SETUP_AND_DAILY_WORKFLOW.md); phần hai giờ thêm dành cho biến thể và ôn, không bắt buộc mở chủ đề mới.
Gia sư hỏi từng câu và chờ. Bài sửa file/DB chỉ thực hiện khi phạm vi đã được chốt.

## Bằng chứng để qua bài

Code Java chạy được và lời giải thích object khác dòng DB.

Trước khi chạy, viết kết quả mong đợi (Expected). Sau khi chạy, ghi kết quả thực tế (Actual) rồi so sánh. Ghi rõ ai đã kiểm, hỗ trợ đã dùng và phần chưa xác minh. Chỉ đánh dấu đạt khi có bằng chứng làm được.

## Điểm nhớ sau lần tự thử

**Tờ nháp đã sửa chưa phải sổ kho đã lưu.**

Đóng ví dụ rồi tự trả lời: Đổi category.name trong object MyBatis rồi kết thúc method mà không gọi mapper ghi; hãy dự đoán tên đọc lại từ DB bằng request mới.

Nếu vừa được gợi ý, dùng tình huống khác sau quãng học để kiểm tự nhớ. Tra [ví dụ và cách ôn](../08_MEMORY_AND_REVIEW.md) khi cần, không đọc cả thư viện trước chẩn đoán.

## Kết thúc buổi

Thống nhất phần đã thể hiện, hỗ trợ đã dùng, chỗ còn yếu và bước tiếp. Khi yêu cầu lưu, cập nhật [STATE](../STATE.md) và nối [nhật ký](../SESSION_LOG.md). Không tự tạo điểm hoặc commit/push từ lệnh “tiếp tục”.

[Danh sách ngày](README.md) · [Kế hoạch](../01_PLAN_30_DAYS.md)
