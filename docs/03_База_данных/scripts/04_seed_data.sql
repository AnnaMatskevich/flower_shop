INSERT INTO category (name, code) VALUES ('Букет', 'BOUQUET');
INSERT INTO category (name, code) VALUES ('Цветок', 'FLOWER');
INSERT INTO category (name, code) VALUES ('Упаковка', 'PACKAGING');
INSERT INTO category (name, code) VALUES ('Открытка', 'CARD');

INSERT INTO client (full_name, phone, email, address) VALUES
('Иванова Мария Ивановна', '+7 999 123-45-67', 'ivanova@mail.ru', 'ул. Цветочная, д. 1, кв. 10');
INSERT INTO client (full_name, phone, email, address) VALUES
('Петров Сергей Петрович', '+7 999 765-43-21', 'petrov@gmail.com', 'пр. Розы, д. 5');

-- 1 BOUQUET, 2 FLOWER, 3 PACKAGING, 4 CARD
INSERT INTO product (name, cat_id, price, stock_qty, descr) VALUES
('Букет «Розовый рассвет»', 1, 2500, 10, 'Композиция из роз и зелени');
INSERT INTO product (name, cat_id, price, stock_qty, descr) VALUES
('Роза красная', 2, 150, 100, 'Одна роза');
INSERT INTO product (name, cat_id, price, stock_qty, descr) VALUES
('Открытка стандартная', 4, 150, 200, 'Поздравительная открытка');

COMMIT;
