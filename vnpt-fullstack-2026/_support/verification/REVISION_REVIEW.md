# Rà soát nội dung 1.1 sau tự đánh giá

Ngày17/12/2026 · Course vnpt-fullstack-2026-v1 · Chỉ sửa tài liệu/ví dụ tác giả. Không đánh giá năng lực hoặc cập nhật tiến độ người học.

Đây là kết quả vòng bổ sung1.1 trước rà cuối để xuất bản. Sau đó mẫu JPA được thêm projection và tăng từ6 lên7 test; số liệu/checksum hiện hành nằm ở [PUBLISH_CHECKS](PUBLISH_CHECKS.json), quyết định bắt đầu học ở [BEGINNER_READINESS](BEGINNER_READINESS.md). REVISION_CHECKS giữ dấu mốc kiểm trước thay đổi này.

## Những điểm đã sửa

| Vấn đề đã phát hiện | Thay đổi để đối chiếu |
| --- | --- |
| Kiến thức tóm tắt, bước nhảy sang bài thực hành lớn | Mở rộng cả20 chương; thêm [17 walkthrough](../../walkthroughs/README.md) với file, lệnh, input/output, cơ chế và lỗi thường gặp. |
| Q1/LAB1 dùng một đoạn chung cho115 bài | Viết câu hỏi, fixture, steps, expected và recall riêng cho từng bài; metadata và Markdown được đối chiếu bằng validator. |
| Booking/REST gate thiếu yêu cầu | [Booking](../../lessons/S04-L09.md) có room/booking/rule/dataset/report rõ; [REST](../../lessons/S06-L08.md) có archive endpoint và ma trận status. |
| 409 trái scope404 | Đồng bộ [JPA](../../knowledge/08-jpa-and-transactions.md),[lịch race](../../walkthroughs/S12.md),[contract](../../project/API_CONTRACT.md#concurrency); tách lab read scope cố định và AGENT Tickets. |
| Setup/tiên quyết ngầm định | [Môi trường](../ENVIRONMENT.md) có setup đúng thời điểm; S07 dùng migration mẫu được giải thích; S02 giới thiệu throw trước dùng; TS không đòi biết HttpClient ở bài đầu. |
| PATCH/null/description/Page/history chưa rõ | [API contract](../../project/API_CONTRACT.md) công bố missing/null/empty, no-op, DTO ví dụ, version/history và thứ tự kiểm lỗi. Chuẩn hóa whitespace Java/JS được nêu rõ. |
| Hint chưa mở dần, recall chỉ lặp chạy | [HINTS](../HINTS.md) có345 panel/3 mức mỗi bài; recall có biến thể mới. Testcontainers recall kiểm UNIQUE/reset độc lập, không chỉ chạy lại cùng mẫu. |
| Nhầm thành công mẫu là giáo trình/tiến độ đã đạt | README/PLAN/guide phân biệt walkthrough có hỗ trợ, bài T, kiểm cấu trúc, runtime đã kiểm và usability chưa quan sát. |

## Kiểm chứng mới

- Mẫu [JPA/Flyway](../examples/jpa-basics/README.md): Maven test trên Java21, PostgreSQL19.0 thật bằng Testcontainers2.0.5; **6 test pass, 0 failure/error/skipped**. Gồm managed dirty change, rollback sau flush, mapping FK trong transaction, stale version và JDBC fixture/lifecycle. Không @Transactional ở test để tránh test framework che commit/rollback của service.
- Kiểm read-only toàn bộ tài liệu: liên kết/anchor, fence, prerequisite, ID, metadata so với đề, 115 brief riêng và345 mức gợi ý. Kết quả định lượng/runtime bổ sung được lưu ở [REVISION_CHECKS](REVISION_CHECKS.json).
- Trích trực tiếp ví dụ Markdown: Java console/collection/time/file và TypeScript NodeNext đã compile/run đúng output; qua kiểm này đã bổ sung rootDir cho TypeScript6. Angular counter/form/HttpClient mẫu build thành công và2 test pass. Boot GET/POST chạy thật, 4 check success/blank/unknown field pass. Resource Server OIDC compile/package thành công, không coi đó là login end-to-end.
- SQL trích từ walkthrough đã chạy trên PostgreSQL19 riêng: JOIN giữ nhóm0; lịch hai connection có chờ khóa thật, affected0 ở bên thua và đúng1 history/version increment. Container và process kiểm mới đã dừng.
- Bài làm TXT, STATE, SESSION_LOG được so SHA256 với trước sửa; project tham chiếu/bộ cũ đối chiếu baseline hash của đợt. Không commit/push/deploy.

Đã đồng bộ đích H cho S03-L08/L09 (ngày giờ/file) giữa kế hoạch, catalog và đề; không ép thuộc mọi API để tự làm ngay. Cả115 bài dẫn tới phần walkthrough cụ thể bằng anchor, không yêu cầu đọc hết một chặng.

## Giới hạn và cách sử dụng

Không tuyên bố mọi lab đã chạy. JPA mẫu chưa là toàn bộ Tickets hoặc suite mapping/fetch đầy đủ; version test tuần tự chưa thay lịch race hai transaction. Hướng dẫn Keycloak/MySQL/Redis/Compose và Material có cấu hình/thao tác cụ thể nhưng chưa có runtime evidence end-to-end trong báo cáo này. Tới đúng lab cần kiểm tool/image/port/claim thực rồi ghi kết quả, không suy từ tên version.

Chưa có một người mới học xuyên suốt để quan sát chỗ họ thật sự kẹt. Bản 1.1 khắc phục các khoảng thiếu đã xác định và cung cấp đường thực hành cụ thể hơn; nếu người học gặp hướng dẫn còn thiếu, thu nhỏ bước và bổ sung trước chấm, không coi việc chưa biết thao tác là lỗi tư duy. Không cần thêm công nghệ hoặc ép thời hạn để bù độ chi tiết.
