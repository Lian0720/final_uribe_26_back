CREATE TABLE employees (
    id BIGSERIAL PRIMARY KEY,
    first_name VARCHAR(255) NOT NULL,
    last_name VARCHAR(255) NOT NULL,
    document VARCHAR(32) NOT NULL UNIQUE,
    salary_base NUMERIC(14, 2) NOT NULL CHECK (salary_base > 0),
    hire_date DATE NOT NULL,
    role VARCHAR(32) NOT NULL
);

CREATE TABLE products (
    id BIGSERIAL PRIMARY KEY,
    name VARCHAR(255) NOT NULL,
    size VARCHAR(16) NOT NULL,
    color VARCHAR(64) NOT NULL,
    category VARCHAR(64) NOT NULL,
    unit_price NUMERIC(14, 2) NOT NULL CHECK (unit_price > 0),
    stock INTEGER NOT NULL CHECK (stock >= 0)
);

CREATE TABLE sales (
    id BIGSERIAL PRIMARY KEY,
    date DATE NOT NULL,
    seller_id BIGINT NOT NULL REFERENCES employees(id),
    total_items INTEGER NOT NULL CHECK (total_items > 0),
    total NUMERIC(14, 2) NOT NULL CHECK (total >= 0)
);

CREATE TABLE sale_details (
    id BIGSERIAL PRIMARY KEY,
    sale_id BIGINT NOT NULL REFERENCES sales(id) ON DELETE CASCADE,
    product_id BIGINT NOT NULL REFERENCES products(id),
    product_name VARCHAR(255) NOT NULL,
    product_size VARCHAR(16) NOT NULL,
    quantity INTEGER NOT NULL CHECK (quantity > 0),
    unit_price NUMERIC(14, 2) NOT NULL CHECK (unit_price > 0),
    subtotal NUMERIC(14, 2) NOT NULL CHECK (subtotal >= 0)
);

CREATE INDEX idx_sales_seller_id ON sales (seller_id);
CREATE INDEX idx_sales_date ON sales (date);
CREATE INDEX idx_sale_details_sale_id ON sale_details (sale_id);
CREATE INDEX idx_sale_details_product_id ON sale_details (product_id);
