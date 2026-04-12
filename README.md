# Nails Studio

## Запуск проекту

1.  **Клонуйте репозиторій:**
    ```bash
    git clone <URL репозиторію>
    cd nails-studio
    ```

2.  **Налаштуйте базу даних:**
    - Встановіть PostgreSQL.
    - Створіть нову базу даних.
    - Оновіть `src/main/resources/application.properties` з вашими налаштуваннями бази даних:
      ```properties
      spring.datasource.url=jdbc:postgresql://localhost:5432/your_db
      spring.datasource.username=your_username
      spring.datasource.password=your_password
      spring.jpa.hibernate.ddl-auto=update
      ```

3.  **Запустіть додаток:**
    ```bash
    ./mvnw spring-boot:run
    ```
    Додаток буде доступний за адресою `http://localhost:8080`.

## Тестування

Для запуску тестів виконайте команду:
```bash
./mvnw test
```

## API

### Автентифікація

-   `POST /register` - реєстрація нового користувача.
-   `POST /login` - вхід та отримання JWT токена.

Для доступу до захищених ендпоінтів необхідно передавати токен в `Authorization` хедері:
`Authorization: Bearer <token>`

### Клієнти

-   `GET /clients`
-   `GET /clients/{id}`
-   `POST /clients`
-   `PUT /clients/{id}`
-   `DELETE /clients/{id}`

### Студії

-   `GET /studios`
-   `GET /studios/{id}`
-   `POST /studios`
-   `PUT /studios/{id}`
-   `DELETE /studios/{id}`

### Послуги

-   `GET /services`
-   `GET /services/{id}`
-   `POST /services`
-   `PUT /services/{id}`
-   `DELETE /services/{id}`

### Записи

-   `GET /appointments`
-   `GET /appointments/{id}`
-   `POST /appointments`
-   `PUT /appointments/{id}`
