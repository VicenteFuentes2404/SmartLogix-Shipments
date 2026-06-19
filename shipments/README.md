# Shipments MS

Microservicio de envios, estados de despacho y notificacion de entrega hacia Orders.

## Ejecutar

```powershell
mvn spring-boot:run
```

Puerto: `8083`

## Pruebas y cobertura

```powershell
mvn test
mvn jacoco:report
mvn clean verify
```

Reporte JaCoCo:

```text
target/site/jacoco/index.html
```

Cobertura verificada: `79,31%`.

## Swagger

```text
http://localhost:8083/swagger-ui.html
http://localhost:8083/v3/api-docs
```

## DTOs principales

- `ShipmentRequestDTO`
- `ShipmentResponseDTO`
- `ShipmentResponseDTO.AddressDTO`

Las pruebas mockean Orders REST y el producer RabbitMQ para no depender de servicios externos.
