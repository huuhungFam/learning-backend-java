# Project và phần người học tự triển khai

Backend gốc là nguồn tham khảo đã có sẵn. Portfolio cần có một phần bạn thực sự tự làm, giải thích được diff, test và quyết định; không lấy việc chạy source có sẵn làm bằng chứng tự xây.

## Ticket ngày 25 đến 27

Mặc định: module Supplier trong MyBatis. Trước khi code, chốt contract: mã duy nhất, tên bắt buộc, contact tùy chọn, active/soft delete, search và page. Bài lõi chưa gắn Supplier vào Product để tránh mở rộng nhiều module; nếu có thời gian mới bàn quan hệ và migration bổ sung.

1. Viết yêu cầu, ERD nhỏ, lỗi/quyền và danh sách file.

2. Tạo migration mới sau lịch sử hiện có; không sửa V1/V2.

3. Viết model, mapper/XML, DTO, service, controller.

4. Kiểm quyền cho API ghi theo quy tắc đã chốt, không tạo public write.

5. Viết test tạo/đọc/sửa/ẩn, input sai, mã trùng và phân trang.

6. README hướng dẫn chạy, request/response, test, phần còn thiếu.

Chia việc để tránh dồn mọi thứ vào ngày 26:

- Ngày 25: chốt contract/schema/test plan, rồi làm lát cắt tạo Supplier -> đọc lại bằng ID, nếu phần thiết kế đã rõ.

- Ngày 26: hoàn thiện list/search/page, update/ẩn và test lỗi/quyền; ưu tiên một luồng chạy xuyên suốt trước khi thêm các nhánh.

- Ngày 27: sửa lỗi còn lại, chạy hồi quy và viết README/demo. Chưa xong thì ghi thiếu, không báo bàn giao hoàn chỉnh chỉ vì có nhiều file.

Tên/endpoint cuối cùng được chốt trong buổi, không coi gợi ý này là tính năng đã tồn tại. Trước khi chọn đề cuối, kiểm feature thi khác ticket đã được AI hướng dẫn.

## Bài luyện JPA riêng

Ngày 20–22 tự viết test round trip Category: tạo, PUT description, GET mới kiểm data.description; thêm case name trắng khi đủ quyền. Tái dùng xác thực/fixture test hiện tại, không phụ thuộc DB local. Xem [bảng khác biệt hai backend](references/MYBATIS_JPA_COMPARISON.md) để đối chiếu quyền, JSON và cơ chế ghi dữ liệu.

## README bàn giao tối thiểu

- Mục tiêu và chức năng đã làm, phần tham khảo từ repo.

- JDK, thư mục chạy, cấu hình DB và biến môi trường.

- Schema/migration và luồng một API.

- Cách chạy test, kết quả thực tế, giới hạn H2/PostgreSQL.

- Ví dụ request/response đã bỏ token và mật khẩu.

- Lỗi đã gặp, cách tìm nguyên nhân, giới hạn hiện tại.

- Commit/diff chỉ phần đã được chốt.

## Demo

Trong 10–15 phút: nêu yêu cầu, đi một request, chỉ dữ liệu DB và một test lỗi. Sau đó trả lời một thay đổi nhỏ do người review đưa ra. Được tra API/cú pháp; phải tự giải thích logic.

Không deploy public hoặc tạo dịch vụ trả phí mặc định. Docker/CI học để người khác chạy lại; việc deploy thật cần bàn riêng.

Khi chốt Supplier ngày 25, điền contract cụ thể vào D25-LAB01: endpoint/method, field/giới hạn độ dài, chuẩn hóa và so trùng code, keyword, page/size, quyền, status/body, chính sách đọc/sửa/ẩn bản ghi inactive và HTTP lỗi. Đây là bước người học tự thiết kế để review; không có đáp án duy nhất cần AI điền hộ. Khi chấm ngày 26/27 phải gửi kèm chính contract đã chốt, không tự lấy tiêu chí của agent khác thay thế.
