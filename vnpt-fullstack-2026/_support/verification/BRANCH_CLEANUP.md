# Một nhánh học mới, một lộ trình

Ngày17/12/2026 · Dọn nhánh theo yêu cầu người học, sau commit xuất bản `7d79890`.

## Cây thư mục hiện hành

- `vnpt-fullstack-2026/`: toàn bộ kiến thức, walkthrough, bài, TXT, review, tiến độ và ví dụ tác giả của course mới.
- `01-springboot-jpa/`, `02-springboot-mybatis/`: hai project tham chiếu, giữ nguyên nội dung.
- `.agents/`, `.github/`, `.gitignore`, `AGENTS.md`, `README.md`: công cụ/hướng dẫn AI, CI và điều hướng cần cho repository.

`learning-path/`, `learning-speedrun/`, `practice/` đã bỏ khỏi nhánh này. Không chuyển bài làm, điểm hoặc checkpoint cũ vào bộ mới. Nội dung bài học mới không phụ thuộc file ở nhánh lưu trữ. Git vẫn giữ lịch sử commit; lần dọn này thay đổi cây file hiện hành, không viết lại lịch sử Git.

## Các bộ cũ được giữ ở đâu?

Nhánh gốc đã tách course mới là `codex/java-backend-security-iam-cloud-roadmap`. Đã fetch/kiểm tra GitHub trước dọn: toàn bộ341 file của ba thư mục cũ giống nguyên trạng tại snapshot `607e68abaf95a905c0823989bdcafa085be98909`.

- [Backend/Security](https://github.com/huuhungFam/learning-backend-java/tree/607e68abaf95a905c0823989bdcafa085be98909/learning-path)
- [Bộ 30 ngày](https://github.com/huuhungFam/learning-backend-java/tree/607e68abaf95a905c0823989bdcafa085be98909/learning-speedrun/month-01)
- [Practice trước đây](https://github.com/huuhungFam/learning-backend-java/tree/607e68abaf95a905c0823989bdcafa085be98909/practice)

Giữ nguyên cả nhánh gốc và main; chỉ push nhánh `vnpt-fullstack-2026`. Muốn tra lại bộ cũ, mở liên kết snapshot thực tế. Các hướng dẫn học/chấm mặc định chỉ đọc course mới.

## Cập nhật điều hướng và kiểm chứng

README gốc có một điểm bắt đầu học. README course, PLAN, AGENTS, SKILL và metadata `agents/openai.yaml` được đồng bộ; không còn đường dẫn local tới bộ học đã bỏ. Các báo cáo kiểm chứng560 file ở vòng trước là lịch sử trước khi dọn, không mô tả cây thư mục hiện tại.

[CLEANUP_CHECKS.json](CLEANUP_CHECKS.json) ghi kiểm tree/blob,hash bài làm,liên kết và handoff. Không sửa nội dung hai project, đề/walkthrough/ví dụ và bài làm của course mới. Không chạy lại Java/DB cho thay đổi quản lý tài liệu; dùng kiểm liên kết,metadata và so nội dung Git.

Cache tác giả và build cục bộ còn sót đã chuyển ra ngoài workspace vào thư mục archive của Codex. Dữ liệu này không tham gia bài học hoặc commit. `.codex-tmp/` được ignore ở gốc để gói bàn giao tạm tương lai không lọt vào Git.
