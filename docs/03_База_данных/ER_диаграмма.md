#### Схема базы данных «Цветочный магазин»

Модель можно воспроизвести в **Oracle SQL Developer Data Modeler** или аналоге.

---

##### ER-диаграмма (Mermaid)

```mermaid
erDiagram
    CATEGORY ||--o{ PRODUCT : "has"
    CLIENT ||--o{ ORDER : places
    ORDER ||--|{ ORDER_ITEM : contains
    PRODUCT ||--o{ ORDER_ITEM : "in"

    CATEGORY {
        number id PK
        varchar2 name
        varchar2 code
    }

    CLIENT {
        number id PK
        varchar2 full_name
        varchar2 phone
        varchar2 email
        varchar2 address
        date created_at
    }

    PRODUCT {
        number id PK
        varchar2 name
        number cat_id FK
        number price
        number stock_qty
        clob descr
    }

    ORDER {
        number id PK
        number client_id FK
        date order_date
        varchar2 delivery_addr
        timestamp delivery_date
        varchar2 status
        number total_amount
        date created_at
    }

    ORDER_ITEM {
        number order_id FK_PK
        number product_id FK_PK
        number quantity
        number unit_price
        number subtotal
    }
```

---

##### Описание таблиц

- **CATEGORY** — категории товаров: название, код (BOUQUET, FLOWER, PACKAGING, CARD)
- **CLIENT** — клиенты: ФИО, телефон, email, адрес
- **PRODUCT** — товары: название, категория (FK → category), цена, остаток на складе (stock_qty), описание
- **ORDER** — заказы: ссылка на клиента, дата заказа, адрес и дата/время доставки, статус, итоговая сумма
- **ORDER_ITEM** — позиции заказа: составной PK (order_id, product_id), количество, цена на момент заказа, сумма по строке (subtotal)

---

##### Справочник статусов заказа

- `NEW` — Новый  
- `CONFIRMED` — Подтверждён  
- `ASSEMBLING` — В сборке  
- `SHIPPED` — Передан в доставку  
- `DELIVERED` — Доставлен  
- `CANCELLED` — Отменён  

---

##### Категории товаров (таблица category)

- `BOUQUET` — Букет  
- `FLOWER` — Цветок  
- `PACKAGING` — Упаковка  
- `CARD` — Открытка  

Скрипты создания объектов БД находятся в папке `scripts/`.
