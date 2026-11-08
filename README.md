# tp-DS
Trabajo Práctico para la asignatura Diseño de Sistemas de Información - UTN FRSF


## Cómo ejecutar

1. Levantar PostgreSQL: `docker compose up -d` (opcional: `docker compose --profile tools up -d` para Adminer en http://localhost:8081).
2. Ejecutar la aplicación: `mvn javafx:run` (o correr `com.prueba.pruebatp.Main` desde el IDE).
3. Al iniciar se cargan datos iniciales de forma idempotente (usuario ADMIN, usuario SISTEMA y candidatos de prueba). Se desactiva con `app.seed.enabled=false`.

Prueba rápida sin Docker (base H2 en memoria): definir la variable de entorno `SPRING_PROFILES_ACTIVE=h2` antes de ejecutar.

Variables opcionales: `DB_URL`, `DB_USER`, `DB_PASSWORD`.
