-- Insert Roles
INSERT INTO roles (name) VALUES ('ADMIN'), ('STAFF'), ('USER');

-- Insert Users
-- Mật khẩu mặc định:
-- Admin: Admin@123
-- Staff: Staff@123
-- User: User@123
INSERT INTO users (email, password, full_name, active) VALUES 
('admin@example.com', '$argon2id$v=19$m=16384,t=2,p=1$XHtxBHHRVi/Tg5jnBftWCw$AyfVT5BR/A41k9yDZrSbOMGVYzCxzpDwL6ldWR9mFI0', 'System Admin', true),
('staff@example.com', '$argon2id$v=19$m=16384,t=2,p=1$m0sBWizYgtclYI0M2BxTPw$khsysbZefmYQXpIvkOmJQDw4LaqucnriRJ0TOomk/xU', 'Staff Member', true),
('user@example.com', '$argon2id$v=19$m=16384,t=2,p=1$519G+ydx9wHjnxO0Lb/1Yw$qQ3s79HIhCOQofLMEue+tSdBDq1Rjb7t9PiCmzjQ3pQ', 'Normal User', true);

-- Gán Role cho User
INSERT INTO users_roles (user_id, role_id) VALUES 
((SELECT id FROM users WHERE email = 'admin@example.com'), (SELECT id FROM roles WHERE name = 'ADMIN')),
((SELECT id FROM users WHERE email = 'staff@example.com'), (SELECT id FROM roles WHERE name = 'STAFF')),
((SELECT id FROM users WHERE email = 'user@example.com'), (SELECT id FROM roles WHERE name = 'USER'));

-- Insert Categories
INSERT INTO categories (name, description) VALUES 
('Electronics', 'Thiết bị điện tử, điện thoại, máy tính'),
('Books', 'Sách các loại'),
('Clothing', 'Quần áo thời trang');

-- Insert Products
INSERT INTO products (category_id, name, description, price, stock_quantity, active) VALUES 
((SELECT id FROM categories WHERE name = 'Electronics'), 'iPhone 15 Pro Max', 'Điện thoại Apple cao cấp', 1200.00, 50, true),
((SELECT id FROM categories WHERE name = 'Electronics'), 'MacBook Pro M3', 'Laptop Apple chuyên nghiệp', 2500.00, 30, true),
((SELECT id FROM categories WHERE name = 'Books'), 'Clean Code', 'Sách lập trình Robert C. Martin', 45.00, 100, true),
((SELECT id FROM categories WHERE name = 'Clothing'), 'T-Shirt Basic', 'Áo thun cotton nam', 15.00, 200, true);

-- Insert Customers
INSERT INTO customers (full_name, email, phone_number, address) VALUES 
('Nguyen Van A', 'nguyenvana@example.com', '0123456789', 'Hanoi, Vietnam'),
('Tran Thi B', 'tranthib@example.com', '0987654321', 'HCM City, Vietnam');
