# Employee Evaluation UI

Proyecto Spring Boot con interfaz visual para CRUD completo de:
- Estudiantes
- Docentes
- Cuestionarios
- Evaluaciones

## Tecnologías
- Java 21
- Spring Boot 3.3.2
- Spring MVC + Thymeleaf
- Spring Data JPA
- Validation
- H2 File Database
- MapStruct
- Lombok
- Log4j2
- Swagger UI

## Ejecución
1. Abrir la carpeta en IntelliJ IDEA.
2. Esperar importación de Maven.
3. Ejecutar `EmployeeEvaluationApplication`.
4. Abrir `http://localhost:9095`.

## URLs
- Interfaz visual: `http://localhost:9095`
- Dashboard: `http://localhost:9095/dashboard`
- Swagger: `http://localhost:9095/swagger-ui.html`
- H2 Console: `http://localhost:9095/h2-console`

## H2 Console
- JDBC URL: `jdbc:h2:file:./data/evaluationdb`
- User: `sa`
- Password: *(vacío)*

## Nota
La base H2 es de archivo, no en memoria, para evitar que cambie la URL en cada ejecución.
