CREATE OR REPLACE VIEW v_product_catalog AS
SELECT p.id, p.name, c.code AS category_code, c.name AS category_name, p.price, p.stock_qty, p.descr
FROM product p
JOIN category c ON c.id = p.cat_id;

CREATE OR REPLACE VIEW v_orders_with_client AS
SELECT o.id, o.client_id, c.full_name AS client_name, c.phone AS client_phone,
       o.order_date, o.delivery_addr, o.delivery_date, o.status,
       CASE o.status
           WHEN 'NEW'        THEN 'Новый'
           WHEN 'CONFIRMED'  THEN 'Подтверждён'
           WHEN 'ASSEMBLING' THEN 'В сборке'
           WHEN 'SHIPPED'    THEN 'Передан в доставку'
           WHEN 'DELIVERED'  THEN 'Доставлен'
           WHEN 'CANCELLED'  THEN 'Отменён'
           ELSE o.status
       END AS status_name,
       o.total_amount, o.created_at
FROM "ORDER" o
JOIN client c ON c.id = o.client_id;

CREATE OR REPLACE VIEW v_order_details AS
SELECT o.id AS order_id, o.client_id, c.full_name AS client_name, c.phone AS client_phone,
       o.order_date, o.delivery_addr, o.delivery_date, o.status, o.total_amount,
       oi.order_id, oi.product_id, p.name AS product_name, oi.quantity, oi.unit_price, oi.subtotal
FROM "ORDER" o
JOIN client c ON c.id = o.client_id
JOIN order_item oi ON oi.order_id = o.id
JOIN product p ON p.id = oi.product_id;

CREATE OR REPLACE VIEW v_product_stock AS
SELECT p.id, p.name, c.code AS category_code, c.name AS category_name, p.price, p.stock_qty AS remainder, p.descr
FROM product p
JOIN category c ON c.id = p.cat_id
ORDER BY c.code, p.name;

CREATE OR REPLACE VIEW v_sales_by_period AS
SELECT TRUNC(o.order_date) AS sale_date, COUNT(DISTINCT o.id) AS orders_count, NVL(SUM(o.total_amount), 0) AS total_sales
FROM "ORDER" o
WHERE o.status = 'DELIVERED'
GROUP BY TRUNC(o.order_date);
