# Messaging study — RabbitMQ + Spring Boot

## RabbitMQ

```bash
docker compose up -d
docker compose ps          # wait for STATUS "healthy"
```

Dashboard: http://localhost:15672 (guest/guest)

Stop: `docker compose down`

## Applications (Java 21)

In separate terminals:

```bash
cd orders && ./mvnw spring-boot:run          # port 8080
cd notifications && ./mvnw spring-boot:run   # port 8081
```

> If your default Java is not 21: `export JAVA_HOME=/usr/lib/jvm/java-21-openjdk`

## Testing

```bash
curl -i -X POST http://localhost:8080/orders \
  -H 'Content-Type: application/json' \
  -d '{"customer": "Maria", "amount": 150.90}'
```

Expected response: `201 Created` with `{"id": "...", "customer": "Maria", "amount": 150.90}`.
