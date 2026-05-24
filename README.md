# Bank Ledger Service

Финансовый REST API сервис для аналитики банковских транзакций.

## Технологии
- Java 21
- Spring Boot 4.0
- PostgreSQL
- JdbcTemplate
- Swagger UI

## Запуск проекта

### 1. Создать базу данных
```sql
CREATE DATABASE bank_ledger_db;
```

### 2. Выполнить SQL скрипты
Запустить в pgAdmin в следующем порядке:
- `src/main/resources/db/01_create_tables.sql`
- `src/main/resources/db/02_insert_data.sql`
- `src/main/resources/db/03_analytics_queries.sql`

### 3. Настроить подключение
В `application.properties` указать свои данные:
```properties
spring.datasource.url=jdbc:postgresql://localhost:5432/bank_ledger_db
spring.datasource.username=postgres
spring.datasource.password=пароль
```

### 4. Запустить приложение
Открыть Swagger UI: http://localhost:8080/swagger-ui/index.html

## Эндпоинты
| Метод | URL | Описание |
|---|---|---|
| GET | `/api/transactions/expenses?accountId=1` | Выписка расходов с именами получателей |
| GET | `/api/transactions/analytics?accountId=1` | Аналитика трат по категориям |
| GET | `/api/transactions/incoming?accountId=1` | Нарастающий итог входящих |
| POST | `/api/transactions/transfer` | Создать перевод |