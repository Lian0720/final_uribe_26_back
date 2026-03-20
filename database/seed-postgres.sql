INSERT INTO employees (first_name, last_name, document, salary_base, hire_date, role) VALUES
  ('Andres', 'Castillo Ramirez', '16792839', 3200000.00, '2021-02-10', 'ADMINISTRATOR'),
  ('Laura', 'Morales Torres', '46240312', 2500000.00, '2022-06-01', 'SELLER'),
  ('Edward', 'Vargas Ramirez', '17271089', 2400000.00, '2023-01-12', 'SELLER');

INSERT INTO products (name, size, color, category, unit_price, stock) VALUES
  ('Camiseta', 'M', 'Blanco', 'Camisetas', 45000.00, 40),
  ('Pantalon', '32', 'Azul', 'Pantalones', 85000.00, 25),
  ('Chaqueta', 'L', 'Negro', 'Chaquetas', 120000.00, 18),
  ('Gorra', 'Unica', 'Rojo', 'Accesorios', 30000.00, 50);

INSERT INTO sales (date, seller_id, total_items, total) VALUES
  ('2026-03-10', 2, 3, 195000.00),
  ('2026-03-12', 3, 6, 390000.00);

INSERT INTO sale_details (sale_id, product_id, product_name, product_size, quantity, unit_price, subtotal) VALUES
  (1, 1, 'Camiseta', 'M', 1, 45000.00, 45000.00),
  (1, 2, 'Pantalon', '32', 1, 85000.00, 85000.00),
  (1, 4, 'Gorra', 'Unica', 2, 30000.00, 60000.00),
  (2, 3, 'Chaqueta', 'L', 2, 120000.00, 240000.00),
  (2, 1, 'Camiseta', 'M', 2, 45000.00, 90000.00),
  (2, 4, 'Gorra', 'Unica', 2, 30000.00, 60000.00);
