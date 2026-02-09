# Проект магазин цветов

## Лабораторные

1. [Техническое задание](docs/01_TZ_Техническое_задание.md)
2. Прототип UI — [ссылка на Figma](https://www.figma.com/make/UAy0UY3ugzRZRjgPAItSme/Flower-shop)
3. [Схема БД и скрипты](docs/03_База_данных/) — ER, таблицы, представления, процедуры
4. [Диаграммы BPMN и Sequence](docs/04_Диаграммы/)
5. Реализация — [исходный код](src/main/java/flowershop/)
6. Документация по архитектуре и API — [docs/07_Документация/](docs/07_Документация/)
7. [Тест-сьют Postman](postman/) и [api-tests.http](api-tests.http)

9. Сделала:
<img width="821" height="510" alt="image" src="https://github.com/user-attachments/assets/0c287079-61c1-49dc-b489-635c3ecaf878" />
<img width="1485" height="899" alt="image" src="https://github.com/user-attachments/assets/83ee863c-8ffe-493a-9fc1-4bef78aaadcb" />



---

## Запуск

Запускала в IntelliJ: `FlowerShopApplication.java` → Run.

**Проверка в браузере:**  
http://localhost:8080/api/categories  
http://localhost:8080/api/products  
http://localhost:8080/api/clients  
http://localhost:8080/api/orders  

**Заказ из консоли**:
```bash
curl -X POST http://localhost:8080/api/orders -H "Content-Type: application/json" -d '{"clientId":1,"deliveryAddr":"ул. Тестовая, 1","deliveryDate":"2025-06-01T14:00:00","items":[{"productId":1,"quantity":2},{"productId":2,"quantity":3}]}'
```

---


