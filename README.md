# Linux Integration Agent

Небольшой Java-сервис для диагностики Linux-окружения и проверки интеграций с внешними HTTP-сервисами. Проект показывает работу с REST API, Linux-процессами, открытыми портами, безопасным запуском whitelisted-команд и базовыми health-check сценариями.

## Функциональность

- получение информации о системе и JVM
- просмотр запущенных процессов
- просмотр открытых TCP/UDP портов через `ss` или `netstat`
- HTTP health-check внешнего endpoint'а
- ограниченный запуск системных команд через whitelist
- Docker Compose запуск

## Технологии

- Java 21
- Spring Boot 3
- Spring Web
- Spring Validation
- JUnit 5
- Mockito
- Docker Compose
- Gradle

## API

- `GET /api/system/info` - информация о системе
- `GET /api/system/processes` - список процессов
- `GET /api/system/ports` - открытые порты
- `POST /api/checks/http` - проверка HTTP endpoint'а

Пример HTTP check:

```bash
curl -X POST http://localhost:8080/api/checks/http \
  -H "Content-Type: application/json" \
  -d '{"url":"https://example.com"}'
```

## Быстрый Старт

### Локальный Запуск

```bash
./gradlew bootRun
```

### Docker Compose

```bash
docker compose up --build
```

Сервис будет доступен по адресу:

- `http://localhost:8080`

## Сборка И Тесты

```bash
./gradlew build
```

```bash
./gradlew test
```

## Структура

```text
.
├── src/main/java/ru/butenko/agent
├── src/test/java/ru/butenko/agent
├── Dockerfile
├── docker-compose.yml
└── build.gradle
```
