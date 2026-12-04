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
    (1,'Books',TRUE),(2,'Stationery',TRUE),(3,'Empty',TRUE),(4,'Hidden',FALSE);
INSERT INTO lab_products VALUES
    (101,1,'Notebook',10.00,5,TRUE),
    (102,1,'Sketchbook',20.00,0,TRUE),
    (103,2,'Pen',2.50,10,TRUE),
    (104,2,'Old pen',1.00,8,FALSE),
    (105,4,'Hidden product',7.00,2,TRUE);
INSERT INTO lab_customers VALUES (201,'Linh'),(202,'Minh'),(203,'An');
INSERT INTO lab_orders VALUES
    (301,201,'DELIVERED','2026-01-01'),
    (302,201,'PENDING','2026-01-02'),
    (303,202,'DELIVERED','2026-01-02'),
    (304,202,'CANCELLED','2026-01-03');
INSERT INTO lab_order_items VALUES
    (301,101,2,10.00),(301,103,3,2.50),
    (302,102,1,20.00),(303,101,1,10.00),(304,103,1,2.50);
