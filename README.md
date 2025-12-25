# mephi-orm-lms

Учебная платформа (LMS) на базе **Spring Boot**, **Spring Data JPA (Hibernate)** и **PostgreSQL**.  
Проект демонстрирует проектирование сложной модели данных с большим числом сущностей и связей, работу с ORM, CRUD-операции, REST API и интеграционные тесты.

---

## Технологии

- Java 21
- Spring Boot
- Spring Data JPA (Hibernate)
- PostgreSQL
- Maven
- Docker / Docker Compose
- Testcontainers (для тестов)

---

## Архитектура

Проект построен по классической многослойной архитектуре:

- **entities** — JPA-сущности (модель данных)
- **repositories** — Spring Data JPA репозитории
- **services** — сервисный слой (CRUD-логика)
- **controllers** — REST API
- **config** — конфигурация приложения, демо-данные
- **tests** — интеграционные тесты (`@SpringBootTest`)

Все связи `OneToMany` / `ManyToMany` настроены с **LAZY-загрузкой**, что позволяет изучить проблемы ленивой инициализации и способы их решения.

---

## Модель данных

В проекте реализовано **16 сущностей**, включая:

- User, Profile
- Course, Category, Tag
- Module, Lesson
- Assignment, Submission
- Enrollment
- Quiz, Question, AnswerOption, QuizSubmission
- CourseReview

Используются все основные типы связей:
- One-to-One
- One-to-Many
- Many-to-Many (включая промежуточную сущность Enrollment)

---

## Запуск через Docker (рекомендуется)

### Требования
- Docker
- Docker Compose

### Запуск
```bash
docker compose up --build
````

После запуска:

* REST API доступен по адресу
  **[http://localhost:8080/api](http://localhost:8080/api)**

База данных PostgreSQL поднимается автоматически, схема создаётся Hibernate, демо-данные загружаются в профиле `dev`.

---

## Запуск локально (dev-профиль)

### Требования

* Java 21
* PostgreSQL (локально или в Docker)

### Переменные окружения

Можно использовать дефолты или задать явно:

```bash
SPRING_PROFILES_ACTIVE=dev
SPRING_DATASOURCE_URL=jdbc:postgresql://localhost:5432/orm_lms
SPRING_DATASOURCE_USERNAME=postgres
SPRING_DATASOURCE_PASSWORD=postgres
```

### Запуск

```bash
mvn spring-boot:run
```

---

## Профили Spring

* **dev**

    * Используется для локального запуска и Docker
    * Включено автосоздание схемы (`ddl-auto=update`)
    * Загружаются демо-данные

* **test**

    * Используется для тестов
    * Hibernate `create-drop`
    * PostgreSQL запускается через Testcontainers

* **prod**

    * Заготовка под production (без демо-данных)

---

## REST API (основные эндпойнты)

### Users

* `GET /api/users`
* `GET /api/users/{id}`
* `POST /api/users`
* `PUT /api/users/{id}`
* `DELETE /api/users/{id}`

### Courses

* `GET /api/courses`
* `GET /api/courses/{id}`
* `POST /api/courses`
* `PUT /api/courses/{id}`
* `DELETE /api/courses/{id}`

### Modules / Lessons / Assignments

* `GET /api/modules`
* `GET /api/lessons`
* `GET /api/assignments`
* Полный CRUD через REST

### Enrollments

* `GET /api/enrollments`
* `GET /api/enrollments?studentId=...`
* `GET /api/enrollments?courseId=...`
* `POST /api/enrollments`
* `DELETE /api/enrollments/{id}`

### Submissions

* `GET /api/submissions`
* `GET /api/submissions?studentId=...`
* `GET /api/submissions?assignmentId=...`
* `POST /api/submissions`

### Quizzes

* `GET /api/quizzes`
* `GET /api/questions`
* `GET /api/answer-options`
* `GET /api/quiz-submissions`

---

## Обработка ошибок и валидация

* Валидация входных данных через `@Valid`
* Централизованная обработка ошибок (`@RestControllerAdvice`)
* Используются корректные HTTP-коды:

    * `201 Created`
    * `204 No Content`
    * `400 Bad Request`
    * `404 Not Found`
    * `409 Conflict`

---

## Тестирование

Интеграционные тесты запускаются с поднятием PostgreSQL через **Testcontainers**.

### Запуск тестов

```bash
mvn test
```

Тесты проверяют:

* создание и получение сущностей
* работу связей
* ограничения уникальности
* корректность CRUD-операций

---

## Демо-данные

В профиле `dev` приложение стартует с предзаполненной базой:

* преподаватель и студенты
* курс с модулями и уроками
* задания и решения
* тесты и результаты
* отзывы и теги

Это позволяет проверить работу API сразу после запуска.

---

## Скрины результата тестирования, поднятия в Docker
![img.png](screenshots/img.png)
![img_1.png](screenshots/img_1.png)