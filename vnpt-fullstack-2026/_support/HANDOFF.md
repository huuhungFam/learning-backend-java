# Bàn giao nội dung thật cho AI khác

AI khác không tự đọc được đường dẫn máy này. Gửi gói ZIP hoặc dán nội dung cần thiết; nếu công cụ bên nhận không mở ZIP được thì giải nén local và gửi các file thực trong manifest.

Từ thư mục gốc repository, ví dụ xuất snapshot mới:

```powershell
python vnpt-fullstack-2026/_support/tools/export_handoff.py S00-L01 --output .codex-tmp/vnpt-S00-L01-handoff.zip
```

Chỉ chạy khi muốn xuất; đường output phải mới, công cụ không ghi đè gói đã có. Không tự gửi gói ra dịch vụ ngoài hoặc người khác. Gói chứa tài liệu tĩnh cả bộ để điều hướng, cùng TXT/review của bài được chọn và prerequisite bắc cầu; không gom các bài làm không liên quan.

Riêng bài tổng kết S14-L04, thêm `--include` cho từng cụm muốn chấm. Ví dụ dưới chỉ lấy phần đo hiệu năng cùng các bài cần cho phần đó, bỏ qua bài làm MySQL và Redis.

```powershell
python vnpt-fullstack-2026/_support/tools/export_handoff.py S14-L04 --include S14-L02 --output .codex-tmp/vnpt-S14-perf.zip
```

Nếu tổng kết thêm Redis, thêm `--include S14-L03` và dùng tên ZIP mới. Không cần chọn cụm khi xuất một bài thông thường.

Đọc `HANDOFF_START.md` trước, dùng `MANIFEST.json` biết những file thực có trong snapshot và checksum. Source thực hành ngoài thư mục bộ học không tự được đưa vào gói; phải bổ sung nội dung thực cần thiết trong phạm vi đã thống nhất. Path thiếu không được giả vờ đã đọc hoặc coi là bài sai/đã hoàn thành.

Sửa bài/tài liệu thì xuất snapshot mới. Trước chia sẻ, xem lại dữ liệu cá nhân và bí mật trong bài/log; công cụ không thay việc kiểm tra nội dung. Mẫu tác giả có credential giả được ghi rõ local-only; chúng không là tài khoản thực.

Xuất gói không thay STATE/log. Khi bên nhận chưa được giao nhiệm vụ học/chấm, chỉ nêu điểm tiếp tục theo bằng chứng và chờ mục đích; không tự chạy code/dịch vụ.
