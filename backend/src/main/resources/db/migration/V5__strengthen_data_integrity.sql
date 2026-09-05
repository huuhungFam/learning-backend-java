-- DTO validation bảo vệ request đi qua API; database constraints là lớp cuối
-- bảo vệ dữ liệu từ SQL tay, import, batch job hoặc một phiên bản ứng dụng khác.

-- Chuẩn hóa dữ liệu cũ trước khi siết NOT NULL cho các cờ boolean.
UPDATE users SET active = TRUE WHERE active IS NULL;
UPDATE categories SET active = TRUE WHERE active IS NULL;
UPDATE products SET active = TRUE WHERE active IS NULL;
UPDATE customers SET active = TRUE WHERE active IS NULL;
UPDATE refresh_tokens SET revoked = FALSE WHERE revoked IS NULL;

ALTER TABLE users ALTER COLUMN active SET NOT NULL;
ALTER TABLE categories ALTER COLUMN active SET NOT NULL;
ALTER TABLE products ALTER COLUMN active SET NOT NULL;
ALTER TABLE customers ALTER COLUMN active SET NOT NULL;
ALTER TABLE refresh_tokens ALTER COLUMN revoked SET NOT NULL;

ALTER TABLE products
    ADD CONSTRAINT chk_products_price_non_negative CHECK (price >= 0);
ALTER TABLE products
    ADD CONSTRAINT chk_products_stock_non_negative CHECK (stock_quantity >= 0);

ALTER TABLE orders
    ADD CONSTRAINT chk_orders_total_non_negative CHECK (total_amount >= 0);
ALTER TABLE orders
    ADD CONSTRAINT chk_orders_status CHECK (
        status IN ('PENDING', 'PROCESSING', 'SHIPPED', 'DELIVERED', 'CANCELLED')
    );

ALTER TABLE order_details
    ADD CONSTRAINT chk_order_details_quantity_positive CHECK (quantity > 0);
ALTER TABLE order_details
    ADD CONSTRAINT chk_order_details_unit_price_non_negative CHECK (unit_price >= 0);
