# Ngày 20 JPA qua CRUD đã quen

## Mục tiêu

Theo một CRUD bằng Java 21, không mang nguyên JSON/quyền MyBatis sang JPA.

## Mở đúng tài liệu hoặc source

- [CategoryController.java](../../../01-springboot-jpa/backend/src/main/java/com/learning/category/CategoryController.java)
- [CategoryService.java](../../../01-springboot-jpa/backend/src/main/java/com/learning/category/CategoryService.java)
- [CategoryRepository.java](../../../01-springboot-jpa/backend/src/main/java/com/learning/category/CategoryRepository.java)
- [Đối chiếu MyBatis và JPA](../references/MYBATIS_JPA_COMPARISON.md)

## Thực hiện

1. Đổi terminal JDK 21 và chạy test JPA.
2. Theo entity/repository/MapStruct trong Category và so với mapper/XML.
3. Viết bảng quyền/status/data.id của hai API, dùng token đúng backend.

Dùng năm giờ lõi trong [workflow](../00_SETUP_AND_DAILY_WORKFLOW.md); phần hai giờ thêm dành cho biến thể và ôn, không bắt buộc mở chủ đề mới.
Gia sư hỏi từng câu và chờ. Bài sửa file/DB chỉ thực hiện khi phạm vi đã được chốt.

## Bằng chứng để qua bài

Sơ đồ theo một luồng CRUD JPA và bảng đối chiếu có ví dụ cụ thể.

Trước khi chạy, viết kết quả mong đợi (Expected). Sau khi chạy, ghi kết quả thực tế (Actual) rồi so sánh. Ghi rõ ai đã kiểm, hỗ trợ đã dùng và phần chưa xác minh. Chỉ đánh dấu đạt khi có bằng chứng làm được.

## Điểm nhớ sau lần tự thử

**Cùng nghiệp vụ chưa chắc cùng gói JSON.**

Đóng ví dụ rồi tự trả lời: Test MyBatis lấy ID bằng $.id được chép sang POST Category JPA; hãy chỉ ra JSON path cần đối chiếu trong response JPA.

Nếu vừa được gợi ý, dùng tình huống khác sau quãng học để kiểm tự nhớ. Tra [ví dụ và cách ôn](../08_MEMORY_AND_REVIEW.md) khi cần, không đọc cả thư viện trước chẩn đoán.

## Kết thúc buổi

Thống nhất phần đã thể hiện, hỗ trợ đã dùng, chỗ còn yếu và bước tiếp. Khi yêu cầu lưu, cập nhật [STATE](../STATE.md) và nối [nhật ký](../SESSION_LOG.md). Không tự tạo điểm hoặc commit/push từ lệnh “tiếp tục”.

[Danh sách ngày](README.md) · [Kế hoạch](../01_PLAN_30_DAYS.md)
