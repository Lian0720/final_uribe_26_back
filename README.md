# Store Backend

Backend en Java 17 + Spring Boot con arquitectura hexagonal para una tienda de ropa.

## Lo que se adapto antes de empezar

El plan original incluia usuarios, clientes y ventas. Al revisar el proyecto analitico en `final_uribe_26_analitico`, hoy el contrato real gira alrededor de:

- empleados con `id`, `nombres`, `apellidos`, `documento`, `salario_base`, `fecha_ingreso`
- ventas con `fecha`, `vendedor`, `productos`, `total_productos_vendidos`, `total_pagar`
- salidas planas tipo CSV para pandas

Por eso esta primera base del backend prioriza `employees`, `products`, `sales` y `sale_details`, y deja la puerta abierta para agregar clientes despues sin romper el diseno.

## Arquitectura

```text
com.store
|-- domain
|   |-- exception
|   |-- model
|   `-- port
|-- application
|   `-- usecase
`-- infrastructure
    |-- adapter
    |   |-- in.rest
    |   `-- out.persistence
    `-- config
```

## Endpoints principales

- `GET /api/employees`
- `POST /api/employees`
- `GET /api/products`
- `POST /api/products`
- `GET /api/sales`
- `POST /api/sales`
- `GET /api/sales/by-seller/{sellerId}`

## Endpoints de analitica

- `GET /api/analytics/employees`
- `GET /api/analytics/sales/summary`
- `GET /api/analytics/sales/by-date?start=2026-03-01&end=2026-03-31`
- `GET /api/analytics/sales/by-seller/{sellerId}`
- `GET /api/analytics/sales/flat`

`/api/analytics/sales/flat` devuelve columnas cercanas al CSV actual:

- `id_venta`
- `fecha`
- `vendedor_id`
- `vendedor_nombres`
- `vendedor_apellidos`
- `vendedor_documento`
- `id_detalle`
- `id_producto`
- `producto`
- `talla`
- `cantidad_unitaria`
- `precio_unitario`
- `total_producto`
- `total_productos_vendidos`
- `total_pagar`

## Ejecucion local

1. Asegura Java 17.
2. Instala Maven o agrega `mvnw`.
3. Para H2, ejecuta `mvn spring-boot:run`.
4. Para PostgreSQL, levanta `docker compose up -d`, ejecuta `database/schema-postgres.sql`, luego `database/seed-postgres.sql` y arranca Spring con `--spring.config.additional-location=src/main/resources/application-postgres.properties`.

Swagger quedara disponible en `http://localhost:8080/swagger-ui.html` y H2 en `http://localhost:8080/h2-console`.
