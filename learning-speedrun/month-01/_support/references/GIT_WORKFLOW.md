# Git và phạm vi thay đổi trong bộ học 30 ngày

## Nhánh và source tham chiếu

- Branch gốc: `main`.
- Commit mốc: `d96eca2`.
- Branch bộ học: `codex/java-backend-socratic-speedrun`.
- Remote: [huuhungFam/learning-backend-java](https://github.com/huuhungFam/learning-backend-java).

Source và giáo trình hai project gốc được giữ làm tham chiếu. Nhánh học kế thừa lịch sử Git; không tự merge vào main. Việc sửa tài liệu hoặc lưu bài học không tự cấp quyền commit/push cho buổi sau.

## Quy trình những buổi sau

1. Người học và AI bàn ticket: mục tiêu, file/DB được tác động, cách kiểm tra.
2. Người học đồng ý phạm vi rồi mới sửa/chạy thao tác ghi tương ứng.
3. Người học tự code; AI hỏi, đọc diff và hỗ trợ theo nhu cầu.
4. Trước commit, xem file sẽ stage và nội dung commit.
5. Chỉ push trong phạm vi đã được đồng ý; không suy ra quyền từ “tiếp tục học”. Nếu người học đã đồng ý rõ việc sửa, commit và push cả đợt thì không hỏi lại từng bước trong đợt đó.
6. Đọc lại trạng thái sau thao tác và báo commit/branch thực tế.

Yêu cầu “lưu checkpoint” cho phép cập nhật STATE và nối nhật ký buổi hiện tại, không bao gồm commit/push. Nếu người học muốn tự động lưu sau mỗi buổi, thống nhất riêng phạm vi đó.

## Các lệnh dùng sau khi đã chốt phạm vi

Từ gốc repo:

```powershell
git status --short --branch
git diff --stat
git diff
```

Nếu muốn tách bài code khỏi bộ setup, tạo branch bài học từ branch bộ học sau khi kiểm working tree sạch:

```powershell
git switch -c codex/practice-day-11-product-filter
```

Tên branch là ví dụ. Không chạy lại lệnh tạo branch nếu đã tồn tại; dùng `git branch --list` để xem trước.

Khi commit, stage đúng những file đã duyệt thay vì thêm mọi file trong repo. Ví dụ với một lần chỉ lưu tiến độ:

```powershell
git add -- learning-speedrun/month-01/_support/STATE.md learning-speedrun/month-01/_support/SESSION_LOG.md
git diff --cached
git commit -m "docs: record learning checkpoint"
```

Chỉ sau khi đã đồng ý push:

```powershell
git push -u origin HEAD
```

## Xem lại nội dung gốc

```powershell
git diff main -- 01-springboot-jpa 02-springboot-mybatis
git log --oneline --decorate -5
```

Ngay sau setup, diff hai thư mục gốc phải rỗng. Sau những bài code đã đồng ý, diff sẽ chứa đúng thay đổi học tập. Branch chỉ bảo vệ lịch sử đã commit; file chưa commit cần được xử lý trước khi chuyển branch. Không reset/clean, ghi đè file hoặc xóa volume để quay lại trạng thái cũ.
