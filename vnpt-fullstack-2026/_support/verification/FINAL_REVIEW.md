# Rà cuối và chốt triển khai tài liệu 1.0

**Bản ghi lịch sử1.0:** kết luận sẵn sàng tại thời điểm này có phạm vi khung/kiểm chứng mẫu,chưa đủ chứng minh độ chi tiết cho tự học độc lập. Tự đánh giá sau đó phát hiện đề chung và khoảng thiếu hướng dẫn; bản sửa hiện hành ở [REVISION_REVIEW](REVISION_REVIEW.md). Không dùng nhãn chốt1.0 để bỏ qua các sửa đổi/giới hạn1.1.

Ngày 17/12/2026. Quyết định: kế hoạch đủ nhất quán để triển khai bộ tài liệu và bắt đầu từ S00; không cần mở thêm một vòng xin chốt. Không tự bắt đầu một buổi học hoặc giao bài chẩn đoán trong đợt soạn.

## Những điểm đã kiểm

- 20 chương kiến thức, 115 bài nhỏ và TXT chưa điền; catalog có prerequisite, tầng/đích, môi trường, mốc/contract, gợi ý và recall.
- Quy ước dạy/review/lưu/bàn giao dùng đúng course, không lấy baseline hoặc điểm của bộ cũ. STATE là chưa bắt đầu/chưa nộp/chưa đánh giá.
- Tầng A có đường chính; S12-L06/L07, S14/S15 là B; S16/chuyên đề là C. Không áp deadline hoặc yêu cầu học mọi công nghệ mới công nhận nền.
- Phạm vi dự án và API được khóa theo mốc. Rà cuối làm rõ một điểm quyền: sau khi AGENT khác nhận phiếu, bên thua có thể không còn phạm vi đọc; không bắt trả 409 nếu contract yêu cầu 404 để giữ quyền dữ liệu.
- Khung S00/S01 có ví dụ đọc/runnable nhỏ; test xuất hiện sau khi hiểu hàm, không đợi học xong mọi API. Chương tham khảo không thay bài ngắn.
- Các kiểm chứng tác giả được chạy thật và có snapshot nguồn; báo cáo phân biệt rõ phần chưa chạy. Không có nhận xét giả cho bài làm người học.
- Điểm dẫn root README/AGENTS/skill chuyển đúng bộ Fullstack trên nhánh này; nguồn, bài làm và tiến độ cũ được giữ nguyên.

## Bằng chứng kỹ thuật

[REPORT](REPORT.json) ghi build/test backend/frontend, luồng HTTP qua proxy và browser thật, SQL/rollback/cạnh tranh PostgreSQL, ví dụ trích từ chương và giới hạn phạm vi. Tool kiểm liên kết/prerequisite đọc-only ở [validate_course.py](../tools/validate_course.py). Công cụ bàn giao đã được kiểm ZIP/manifest và phạm vi bài nộp, không gửi dữ liệu ra ngoài.

560 file tracked thuộc các project tham chiếu/bộ học cũ được đối chiếu hash trước/sau đợt; không có thay đổi. Các sửa ngoài folder bộ mới chỉ là ba điểm dẫn: root README, AGENTS và skill gia sư.

## Giới hạn còn được giữ có chủ đích

Chưa có bài nộp hoặc đánh giá của người học. Chưa có full source Tickets hoặc runtime suite cho mọi JPA/lab mở rộng. Các lab thực hành cần kiểm đúng phiên bản/môi trường tại buổi tương ứng, không được suy diễn từ fixture JDBC/auth. Nguồn tuyển dụng hạn chế truy cập không trở thành xếp hạng thị trường. Không commit/push/deploy trong đợt này.

Các giới hạn này không chặn sử dụng giáo trình từ bài đầu; chúng là điều kiện bằng chứng khi thực hành về sau, không là lỗ hổng được giấu dưới một nhãn “đã chạy toàn bộ”.

## Tài nguyên tạm sau kiểm chứng

Các process và container của runner đã dừng. Lệnh xóa cache/build tạm bị chính sách tự động của công cụ chặn, không có lý do chi tiết; không thử đường xóa khác. Cache tác giả được giữ và ignore khỏi Git, không đưa vào gói bàn giao. Các báo cáo đóng băng và source snapshot vẫn được giữ để đối chiếu.
