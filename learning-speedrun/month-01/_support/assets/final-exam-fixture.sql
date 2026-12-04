-- Fixture mac dinh de cuoi workbook-1. Dung phien SQL moi, khong nap cung fixture luyen.
-- Du lieu hoc gia lap. Chay trong mot phien DB hoc moi, sau khi da chot pham vi.
-- Chi tao bang tam lab_*, khong DROP/TRUNCATE/UPDATE bang ung dung.
-- Dung cung phien de viet query sau khi nap; khong mo phien moi roi doi bang tam con ton tai.
CREATE TEMPORARY TABLE lab_categories (
    id BIGINT PRIMARY KEY,
    name VARCHAR(100) NOT NULL UNIQUE,
    active BOOLEAN NOT NULL
);
CREATE TEMPORARY TABLE lab_products (
    id BIGINT PRIMARY KEY,
    category_id BIGINT NOT NULL REFERENCES lab_categories(id),
    name VARCHAR(100) NOT NULL,
    price NUMERIC(12,2) NOT NULL CHECK (price > 0),
    stock_quantity INTEGER NOT NULL CHECK (stock_quantity >= 0),
    active BOOLEAN NOT NULL
);
CREATE TEMPORARY TABLE lab_customers (
    id BIGINT PRIMARY KEY,
    name VARCHAR(100) NOT NULL
);
CREATE TEMPORARY TABLE lab_orders (
    id BIGINT PRIMARY KEY,
    customer_id BIGINT NOT NULL REFERENCES lab_customers(id),
    status VARCHAR(20) NOT NULL CHECK (status IN ('PENDING','DELIVERED','CANCELLED')),
    created_on DATE NOT NULL
);
CREATE TEMPORARY TABLE lab_order_items (
    order_id BIGINT NOT NULL REFERENCES lab_orders(id),
    product_id BIGINT NOT NULL REFERENCES lab_products(id),
    quantity INTEGER NOT NULL CHECK (quantity > 0),
    unit_price NUMERIC(12,2) NOT NULL CHECK (unit_price > 0),
    PRIMARY KEY (order_id, product_id)
);
INSERT INTO lab_categories VALUES
    (11,'Readers',TRUE),(12,'Office',TRUE),(13,'Empty shelf',TRUE),(14,'Archived',FALSE);
INSERT INTO lab_products VALUES
    (1101,11,'Blue notebook',8.00,4,TRUE),(1102,11,'Drawing book',12.00,0,TRUE),
    (1201,12,'Pencil',3.00,8,TRUE),(1202,12,'Inactive pen',2.00,1,FALSE),
    (1401,14,'Archived product',9.00,2,TRUE);
INSERT INTO lab_customers VALUES (501,'An'),(502,'Binh'),(503,'Chi'),(504,'Dung');
INSERT INTO lab_orders VALUES
    (601,501,'DELIVERED','2026-03-01'),(602,501,'DELIVERED','2026-03-03'),
    (603,502,'PENDING','2026-03-02'),(604,502,'CANCELLED','2026-03-03'),
    (605,503,'DELIVERED','2026-03-02'),(606,501,'PENDING','2026-03-04');
INSERT INTO lab_order_items VALUES
    (601,1101,2,7.50),(601,1201,3,2.00),(602,1102,1,11.00),
    (603,1201,2,3.00),(604,1101,1,8.00),(605,1201,4,2.50),(606,1101,1,8.00);
