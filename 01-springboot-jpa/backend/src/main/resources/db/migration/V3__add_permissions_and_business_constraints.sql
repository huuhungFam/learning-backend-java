-- Permission là hành động nhỏ; Role là nhóm các permission.
-- OrderStatus hiện tại: PENDING, PROCESSING, SHIPPED, DELIVERED, CANCELLED.
CREATE TABLE permissions (
    id BIGSERIAL PRIMARY KEY,
    name VARCHAR(100) NOT NULL UNIQUE,
    description VARCHAR(255)
);

CREATE TABLE roles_permissions (
    role_id BIGINT NOT NULL,
    permission_id BIGINT NOT NULL,
    PRIMARY KEY (role_id, permission_id),
    CONSTRAINT fk_roles_permissions_role FOREIGN KEY (role_id) REFERENCES roles (id) ON DELETE CASCADE,
    CONSTRAINT fk_roles_permissions_permission FOREIGN KEY (permission_id) REFERENCES permissions (id) ON DELETE CASCADE
);

INSERT INTO permissions (name, description) VALUES
('CATEGORY_READ', 'Xem danh mục'),
('CATEGORY_WRITE', 'Tạo, sửa và vô hiệu hóa danh mục'),
('PRODUCT_READ', 'Xem sản phẩm'),
('PRODUCT_WRITE', 'Tạo, sửa và vô hiệu hóa sản phẩm'),
('CUSTOMER_MANAGE', 'Quản lý hồ sơ khách hàng'),
('ORDER_CREATE', 'Tạo đơn hàng'),
('ORDER_VIEW_OWN', 'Xem đơn hàng của chính mình'),
('ORDER_VIEW_ALL', 'Xem đơn hàng của mọi khách hàng'),
('ORDER_STATUS_UPDATE', 'Cập nhật trạng thái đơn hàng');

-- ADMIN có toàn bộ permission.
INSERT INTO roles_permissions (role_id, permission_id)
SELECT r.id, p.id FROM roles r CROSS JOIN permissions p WHERE r.name = 'ADMIN';

-- STAFF quản lý vận hành, nhưng không quản trị tài khoản và phân quyền.
INSERT INTO roles_permissions (role_id, permission_id)
SELECT r.id, p.id
FROM roles r CROSS JOIN permissions p
WHERE r.name = 'STAFF'
  AND p.name IN ('CATEGORY_READ', 'CATEGORY_WRITE', 'PRODUCT_READ', 'PRODUCT_WRITE',
                 'CUSTOMER_MANAGE', 'ORDER_CREATE', 'ORDER_VIEW_ALL', 'ORDER_STATUS_UPDATE');

-- USER chỉ đọc catalog và thao tác trên đơn hàng của mình.
INSERT INTO roles_permissions (role_id, permission_id)
SELECT r.id, p.id
FROM roles r CROSS JOIN permissions p
WHERE r.name = 'USER'
  AND p.name IN ('CATEGORY_READ', 'PRODUCT_READ', 'ORDER_CREATE', 'ORDER_VIEW_OWN');

-- Một tài khoản chỉ có một hồ sơ customer trong mô hình hiện tại.
ALTER TABLE customers ADD CONSTRAINT uk_customers_user UNIQUE (user_id);

-- Gắn tài khoản USER mẫu với một customer để có thể thử luồng order ownership.
UPDATE customers
SET user_id = (SELECT id FROM users WHERE email = 'user@example.com')
WHERE email = 'nguyenvana@example.com';

-- Một sản phẩm chỉ nên xuất hiện một dòng trong cùng một đơn hàng.
ALTER TABLE order_details
    ADD CONSTRAINT uk_order_details_order_product UNIQUE (order_id, product_id);
