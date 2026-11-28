# Ngày 14 Kiểm mốc một task MyBatis nhỏ

## Mục tiêu

Tự thực hiện một yêu cầu nhỏ (ticket), từ đặc tả input/output/lỗi/quyền tới test.

## Mở đúng tài liệu hoặc source

- [02_SKILL_MAP_AND_GATES.md](../../../learning-speedrun/month-01/02_SKILL_MAP_AND_GATES.md)
- [03_PROJECT_BUILD_ORDER.md](../../../02-springboot-mybatis/documents/03_PROJECT_BUILD_ORDER.md)

## Thực hiện

1. Chốt ticket catalog hẹp khác bài vừa được hướng dẫn và khác đề cuối.
2. Người học tự code/query/test trong phần thực hành, tra API nhưng ghi mức hỗ trợ.
3. Review diff, quyền, validation, COUNT và lỗi; chọn phần bù trước tuần tiếp.

Dùng năm giờ lõi trong [workflow](../00_SETUP_AND_DAILY_WORKFLOW.md); phần hai giờ thêm dành cho biến thể và ôn, không bắt buộc mở chủ đề mới.
Gia sư hỏi từng câu và chờ. Bài sửa file/DB chỉ thực hiện khi phạm vi đã được chốt.

## Bằng chứng để qua bài

Bằng chứng mốc 14 và danh sách phần tự làm/cần gợi ý.

Trước khi chạy, viết kết quả mong đợi (Expected). Sau khi chạy, ghi kết quả thực tế (Actual) rồi so sánh. Ghi rõ ai đã kiểm, hỗ trợ đã dùng và phần chưa xác minh. Chỉ đánh dấu đạt khi có bằng chứng làm được.

## Điểm nhớ sau lần tự thử

**Làm trọn một luồng nhỏ rồi mới mở rộng.**

Đóng ví dụ rồi tự trả lời: Content đã lọc còn hàng nhưng totalElements vẫn tính cả hàng hết; hãy mô tả một test bắt được sự lệch đó.

Nếu vừa được gợi ý, dùng tình huống khác sau quãng học để kiểm tự nhớ. Tra [ví dụ và cách ôn](../08_MEMORY_AND_REVIEW.md) khi cần, không đọc cả thư viện trước chẩn đoán.

## Kết thúc buổi

Thống nhất phần đã thể hiện, hỗ trợ đã dùng, chỗ còn yếu và bước tiếp. Khi yêu cầu lưu, cập nhật [STATE](../STATE.md) và nối [nhật ký](../SESSION_LOG.md). Không tự tạo điểm hoặc commit/push từ lệnh “tiếp tục”.

[Danh sách ngày](README.md) · [Kế hoạch](../01_PLAN_30_DAYS.md)
