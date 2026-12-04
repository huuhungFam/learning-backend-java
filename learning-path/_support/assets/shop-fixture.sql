-- Training data only. Read before use. Do not run against an existing/live app DB.
-- Requires an explicitly agreed disposable PostgreSQL database.
-- Existing schema causes an error; never drop existing data merely to rerun this.
BEGIN;
CREATE SCHEMA learning_path_lab;
SET LOCAL search_path TO learning_path_lab;

CREATE TABLE customers (
    id BIGINT PRIMARY KEY,
    name VARCHAR(80) NOT NULL CHECK (length(btrim(name)) > 0),
    email VARCHAR(120) UNIQUE
);
CREATE TABLE products (
    id BIGINT PRIMARY KEY,
    code VARCHAR(30) NOT NULL UNIQUE CHECK (length(btrim(code)) > 0),
    name VARCHAR(80) NOT NULL CHECK (length(btrim(name)) > 0),
    price NUMERIC(12,2) NOT NULL CHECK (price > 0),
    stock INTEGER NOT NULL CHECK (stock >= 0),
    active BOOLEAN NOT NULL DEFAULT TRUE
);
CREATE TABLE orders (
    id BIGINT PRIMARY KEY,
    customer_id BIGINT NOT NULL REFERENCES customers(id),
    status VARCHAR(12) NOT NULL CHECK (status IN ('NEW', 'PAID', 'CANCELLED')),
    created_at TIMESTAMPTZ NOT NULL
);
CREATE TABLE order_items (
    id BIGINT PRIMARY KEY,
    order_id BIGINT NOT NULL REFERENCES orders(id),
    product_id BIGINT NOT NULL REFERENCES products(id),
    quantity INTEGER NOT NULL CHECK (quantity > 0),
    unit_price NUMERIC(12,2) NOT NULL CHECK (unit_price > 0),
    UNIQUE (order_id, product_id)
);
INSERT INTO customers VALUES
    (1, 'An', 'an@example.test'), (2, 'Binh', NULL), (3, 'Chi', 'chi@example.test');
INSERT INTO products VALUES
    (100, 'A', 'Pen', 20.00, 5, TRUE),
    (101, 'B', 'Pen', 40.00, 2, TRUE),
    (102, 'C', 'Book', 15.00, 0, FALSE),
    (103, 'D', 'Bag', 30.00, 4, TRUE);
INSERT INTO orders VALUES
    (10, 1, 'PAID', '2026-01-01T09:00:00Z'),
    (11, 1, 'NEW', '2026-01-02T09:00:00Z'),
    (12, 2, 'PAID', '2026-01-03T09:00:00Z');
INSERT INTO order_items VALUES
    (1000, 10, 100, 2, 20.00), (1001, 10, 101, 1, 40.00),
    (1002, 11, 102, 1, 15.00), (1003, 12, 103, 1, 30.00);
COMMIT;
