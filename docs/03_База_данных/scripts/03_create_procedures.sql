CREATE OR REPLACE PROCEDURE create_order(
    p_client_id     IN "ORDER".client_id%TYPE,
    p_delivery_addr  IN "ORDER".delivery_addr%TYPE,
    p_delivery_date  IN "ORDER".delivery_date%TYPE,
    p_order_id       OUT NUMBER
) IS
BEGIN
    INSERT INTO "ORDER" (client_id, delivery_addr, delivery_date, status, total_amount)
    VALUES (p_client_id, p_delivery_addr, p_delivery_date, 'NEW', 0)
    RETURNING id INTO p_order_id;
END create_order;
/

CREATE OR REPLACE PROCEDURE add_order_item(
    p_order_id   IN order_item.order_id%TYPE,
    p_product_id IN order_item.product_id%TYPE,
    p_quantity   IN order_item.quantity%TYPE
) IS
    v_price    product.price%TYPE;
    v_subtotal NUMBER(12,2);
BEGIN
    SELECT price INTO v_price FROM product WHERE id = p_product_id;
    v_subtotal := p_quantity * v_price;
    INSERT INTO order_item (order_id, product_id, quantity, unit_price, subtotal)
    VALUES (p_order_id, p_product_id, p_quantity, v_price, v_subtotal);
    UPDATE "ORDER" SET total_amount = total_amount + v_subtotal WHERE id = p_order_id;
END add_order_item;
/

CREATE OR REPLACE PROCEDURE set_order_status(p_order_id IN "ORDER".id%TYPE, p_status IN "ORDER".status%TYPE) IS
BEGIN
    UPDATE "ORDER" SET status = p_status WHERE id = p_order_id;
    IF SQL%ROWCOUNT = 0 THEN RAISE_APPLICATION_ERROR(-20001, 'Заказ не найден'); END IF;
END set_order_status;
/

CREATE OR REPLACE PROCEDURE get_sales_report(
    p_date_from    IN  DATE,
    p_date_to      IN  DATE,
    p_orders_count OUT NUMBER,
    p_total_sales  OUT NUMBER
) IS
BEGIN
    SELECT COUNT(*), NVL(SUM(total_amount), 0)
    INTO p_orders_count, p_total_sales
    FROM "ORDER"
    WHERE status = 'DELIVERED' AND TRUNC(order_date) BETWEEN TRUNC(p_date_from) AND TRUNC(p_date_to);
EXCEPTION
    WHEN NO_DATA_FOUND THEN p_orders_count := 0; p_total_sales := 0;
END get_sales_report;
/
