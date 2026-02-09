CREATE TABLE category (
    id   NUMBER GENERATED ALWAYS AS IDENTITY PRIMARY KEY,
    name VARCHAR2(100) NOT NULL,
    code VARCHAR2(30)  NOT NULL UNIQUE
);

CREATE TABLE client (
    id         NUMBER GENERATED ALWAYS AS IDENTITY PRIMARY KEY,
    full_name  VARCHAR2(200) NOT NULL,
    phone      VARCHAR2(50)  NOT NULL,
    email      VARCHAR2(100),
    address    VARCHAR2(500),
    created_at DATE DEFAULT SYSDATE
);

CREATE TABLE product (
    id        NUMBER GENERATED ALWAYS AS IDENTITY PRIMARY KEY,
    name      VARCHAR2(300) NOT NULL,
    cat_id    NUMBER NOT NULL,
    price     NUMBER(12,2)  NOT NULL CHECK (price >= 0),
    stock_qty NUMBER(10)    NOT NULL DEFAULT 0 CHECK (stock_qty >= 0),
    descr     CLOB,
    CONSTRAINT fk_product_category FOREIGN KEY (cat_id) REFERENCES category(id)
);

CREATE TABLE "ORDER" (
    id              NUMBER GENERATED ALWAYS AS IDENTITY PRIMARY KEY,
    client_id       NUMBER NOT NULL,
    order_date      DATE DEFAULT SYSDATE,
    delivery_addr   VARCHAR2(500) NOT NULL,
    delivery_date   TIMESTAMP,
    status          VARCHAR2(20) NOT NULL DEFAULT 'NEW',
    total_amount    NUMBER(12,2) DEFAULT 0,
    created_at      DATE DEFAULT SYSDATE,
    CONSTRAINT fk_order_client FOREIGN KEY (client_id) REFERENCES client(id),
    CONSTRAINT chk_order_status CHECK (status IN ('NEW','CONFIRMED','ASSEMBLING','SHIPPED','DELIVERED','CANCELLED'))
);

CREATE TABLE order_item (
    order_id   NUMBER NOT NULL,
    product_id NUMBER NOT NULL,
    quantity   NUMBER(10) NOT NULL CHECK (quantity > 0),
    unit_price NUMBER(12,2) NOT NULL,
    subtotal   NUMBER(12,2) NOT NULL,
    CONSTRAINT pk_order_item PRIMARY KEY (order_id, product_id),
    CONSTRAINT fk_item_order   FOREIGN KEY (order_id)   REFERENCES "ORDER"(id) ON DELETE CASCADE,
    CONSTRAINT fk_item_product FOREIGN KEY (product_id) REFERENCES product(id)
);

CREATE INDEX idx_order_client_id   ON "ORDER"(client_id);
CREATE INDEX idx_order_status      ON "ORDER"(status);
CREATE INDEX idx_order_order_date  ON "ORDER"(order_date);
CREATE INDEX idx_order_item_order  ON order_item(order_id);
CREATE INDEX idx_product_cat_id    ON product(cat_id);
