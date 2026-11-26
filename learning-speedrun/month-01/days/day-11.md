# Ngày 11 Product JOIN filter và phân trang

## Mục tiêu

Tự thêm một filter mà content và COUNT luôn cùng bộ điều kiện.

## Mở đúng tài liệu hoặc source

- [ProductController.java](../../../02-springboot-mybatis/backend/src/main/java/com/learning/mybatis/product/ProductController.java)
- [ProductMapper.java](../../../02-springboot-mybatis/backend/src/main/java/com/learning/mybatis/product/ProductMapper.java)
- [ProductMapper.xml](../../../02-springboot-mybatis/backend/src/main/resources/mapper/ProductMapper.xml)
- [04_EXERCISES.md](../../../learning-speedrun/04_EXERCISES.md)

## Thực hiện

1. Đọc JOIN Category và bộ lọc active, sort allowlist hiện có.
2. Chốt và làm bài inStock theo contract E05 của bộ tham khảo; dùng true/false/thiếu và input sai.
3. Tự tạo test Product phù hợp với fixture còn/hết hàng và category inactive; kiểm COUNT/trang cuối.

Dùng năm giờ lõi trong [workflow](../00_SETUP_AND_DAILY_WORKFLOW.md); phần hai giờ thêm dành cho biến thể và ôn, không bắt buộc mở chủ đề mới.
Gia sư hỏi từng câu và chờ. Bài sửa file/DB chỉ thực hiện khi phạm vi đã được chốt.

## Bằng chứng để qua bài

Diff filter và test bắt được lỗi content/count lệch nhau.

Ghi dự đoán trước khi chạy và Expected/Actual sau khi chạy. Phân biệt AI trực tiếp kiểm, người học cung cấp output và phần chưa xác minh. Không đánh dấu đạt chỉ vì đã đọc hoặc bị hết giờ.

## Điểm nhớ sau lần tự thử

**Trang đang xem khác cả tập đã lọc.**

Đóng ví dụ rồi tự trả lời: Có 5 kết quả size=2 thì trang 3 có tối đa mấy dòng?

Nếu vừa được gợi ý, dùng tình huống khác sau quãng học để kiểm tự nhớ. Tra [ví dụ và cách ôn](../08_MEMORY_AND_REVIEW.md) khi cần, không đọc cả thư viện trước chẩn đoán.

## Kết thúc buổi

Thống nhất phần đã thể hiện, hỗ trợ đã dùng, chỗ còn yếu và bước tiếp. Khi yêu cầu lưu, cập nhật [STATE](../STATE.md) và nối [nhật ký](../SESSION_LOG.md). Không tự tạo điểm hoặc commit/push từ lệnh “tiếp tục”.

[Danh sách ngày](README.md) · [Kế hoạch](../01_PLAN_30_DAYS.md)
