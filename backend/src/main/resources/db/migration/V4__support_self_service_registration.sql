-- Tài khoản mới được tạo kèm một hồ sơ Customer tối thiểu để có thể tự đặt hàng.
-- Số điện thoại được bổ sung sau; API quản trị Customer vẫn yêu cầu phone.
ALTER TABLE customers ALTER COLUMN phone DROP NOT NULL;
