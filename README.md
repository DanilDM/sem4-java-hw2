# Homework 2

### Опис
Навчальний Java-проєкт для роботи з базою даних H2 через JDBC.  
Проєкт демонструє створення таблиць, наповнення даними та виконання SQL-запитів.

---

### Технології
- Java 17+
- Gradle
- H2 Database
- JDBC

---

### Структура проєкту
- `Database` - Singleton для підключення до БД
- `DatabaseInitService` - створення таблиць
- `DatabasePopulateService` - наповнення таблиць даними
- `DatabaseQueryService` - SQL-запити
- `sql/` - SQL скрипти

---

### Запуск

#### 1. Створити таблиці
```bash
./gradlew initDb
```

#### 2. Заповнити базу даних
```bash
./gradlew populateDb
```

#### 3. Виконати запити
```bash
./gradlew queryDb
```

