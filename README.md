# U2-T2 — API REST de gestión de Proyectos de titulación

API REST desarrollada con **Java 21** y **Spring Boot 4.1.3** para gestionar el recurso **Proyecto de titulación** de un sistema académico. Toma como referencia la práctica de gestión de estudiantes desarrollada en clase.

- **Estudiante:** Wong Cerezo Leyton Leonel
- **Recurso asignado:** Proyecto de titulación
- **Endpoint principal:** `/api/proyectos-titulacion`

## Tecnologías

| Tecnología | Uso |
|---|---|
| Java 21 | Lenguaje |
| Spring Boot 4.1.3 | Framework |
| Maven (wrapper `mvnw`) | Construcción y dependencias |
| Spring Web MVC | Controladores REST |
| Spring Data JPA / Hibernate | Persistencia |
| H2 Database + H2 Console | Base de datos en memoria |
| Bean Validation (Hibernate Validator) | Validaciones |
| Postman | Pruebas de los endpoints |

## Requisitos

- JDK 21 (con `JAVA_HOME` configurado).
- No hace falta instalar Maven: el proyecto incluye el wrapper `mvnw` / `mvnw.cmd`.
- Postman, para importar la colección de pruebas.

## Arquitectura por capas

```
Cliente HTTP (Postman)
        │
        ▼
controller ──► service ──► repository ──► H2 (JPA)
   │              │
   │              ├── component (GeneradorCodigo, CargaDatosIniciales)
   │              └── error (excepciones de negocio)
   └── dto (Request, PatchRequest, DTO de respuesta)
error/ManejadorExcepciones (@RestControllerAdvice) centraliza las respuestas de error.
```

```
src/main/java/ec/edu/uteq/proyectostitulacion/
├── ProyectosTitulacionApplication.java
├── model/        ProyectoTitulacion.java, Modalidad.java
├── repository/   ProyectoTitulacionRepository.java
├── service/      ProyectoTitulacionService.java
├── controller/   ProyectoTitulacionController.java
├── component/    GeneradorCodigo.java, CargaDatosIniciales.java
├── dto/          ProyectoTitulacionRequest.java, ProyectoTitulacionPatchRequest.java, ProyectoTitulacionDTO.java
└── error/        ProyectoNoEncontradoException.java, TituloDuplicadoException.java,
                  ReglaNegocioException.java, ManejadorExcepciones.java
```

La inyección de dependencias se hace por **constructor** en el controlador, el servicio y los componentes.

## Entidad `ProyectoTitulacion`

| Atributo | Tipo | Restricciones |
|---|---|---|
| `id` | `Long` | Clave primaria autogenerada (IDENTITY) |
| `titulo` | `String` | Obligatorio, 10–200 caracteres, **único** |
| `autor` | `String` | Obligatorio, máx. 100 caracteres |
| `tutor` | `String` | Obligatorio, máx. 100 caracteres |
| `modalidad` | `Modalidad` (enum) | `PROYECTO_INTEGRADOR`, `ARTICULO_ACADEMICO`, `EXAMEN_COMPLEXIVO` |
| `fechaInicio` | `LocalDate` | Obligatoria (`yyyy-MM-dd`) |
| `fechaEntrega` | `LocalDate` | Obligatoria (`yyyy-MM-dd`) |
| `porcentajeAvance` | `Integer` | Obligatorio, 0–100 |
| `calificacion` | `Double` | Opcional, 0–10 |
| `estado` | `boolean` | Campo de estado (activo/inactivo), `true` por defecto |

Además, la respuesta incluye un **código generado automáticamente** por el componente `GeneradorCodigo` a partir del ID (`PTI-0001`, `PTI-0002`, …).

### Reglas de negocio

1. **Título único:** no pueden existir dos proyectos con el mismo título, sin distinguir mayúsculas. Si se repite, la API responde `409 Conflict`.
2. **Coherencia de fechas:** la fecha de entrega debe ser posterior a la fecha de inicio. Si no, responde `400 Bad Request`.
3. **Calificación solo al 100 %:** solo se puede registrar una calificación cuando el porcentaje de avance es 100. Si no, responde `400 Bad Request`.

## Configuración (`application.properties`)

```properties
spring.datasource.url=jdbc:h2:mem:titulaciondb;DB_CLOSE_DELAY=-1
spring.datasource.username=sa
spring.datasource.password=
spring.jpa.hibernate.ddl-auto=update
spring.jpa.show-sql=true
spring.h2.console.enabled=true
spring.h2.console.path=/h2-console
```

Al iniciar, el componente `CargaDatosIniciales` registra **10 proyectos ficticios** si la tabla está vacía.

## Ejecución

```bash
# Windows
.\mvnw.cmd clean verify
.\mvnw.cmd spring-boot:run

# Linux / macOS
./mvnw clean verify
./mvnw spring-boot:run
```

La API queda disponible en `http://localhost:8080/api/proyectos-titulacion`.

### Consola H2

- URL: `http://localhost:8080/h2-console`
- JDBC URL: `jdbc:h2:mem:titulaciondb`
- Usuario: `sa` — Contraseña: *(vacía)*

```sql
SELECT * FROM PROYECTOS_TITULACION ORDER BY ID;
```

## Endpoints

| Método | Endpoint | Descripción | Códigos |
|---|---|---|---|
| GET | `/api/proyectos-titulacion` | Listar todos los proyectos | 200 |
| GET | `/api/proyectos-titulacion/{id}` | Consultar por ID | 200, 404 |
| POST | `/api/proyectos-titulacion` | Crear un proyecto | 201, 400, 409 |
| PUT | `/api/proyectos-titulacion/{id}` | Actualizar completamente | 200, 400, 404, 409 |
| PATCH | `/api/proyectos-titulacion/{id}` | Actualizar parcialmente | 200, 400, 404, 409 |
| DELETE | `/api/proyectos-titulacion/{id}` | Eliminar un proyecto | 204, 404 |
| GET | `/api/proyectos-titulacion/activos` | Proyectos con estado activo | 200 |
| GET | `/api/proyectos-titulacion/total` | Contar proyectos | 200 |
| GET | `/api/proyectos-titulacion/buscar?valor=...` | Buscar por título (coincidencia parcial) | 200, 400 |
| GET | `/api/proyectos-titulacion/filtrar?criterio=...` | Filtrar por modalidad | 200, 400 |

### Ejemplo POST / PUT

```json
{
  "titulo": "Sistema de gestión de tutorías académicas con notificaciones",
  "autor": "Estudiante Ficticio Uno",
  "tutor": "Ing. Tutor Ficticio",
  "modalidad": "PROYECTO_INTEGRADOR",
  "fechaInicio": "2026-10-05",
  "fechaEntrega": "2027-03-26",
  "porcentajeAvance": 10
}
```

### Diferencia entre PUT y PATCH

- **PUT** reemplaza el recurso completo: exige todos los campos obligatorios. Si falta alguno, responde `400`.
- **PATCH** modifica **solo los atributos enviados** y conserva los demás. Las validaciones se aplican únicamente a los campos presentes, y después se vuelven a verificar las reglas de negocio sobre el resultado final.

```json
// PATCH de un atributo
{ "porcentajeAvance": 80 }

// PATCH de varios atributos
{ "porcentajeAvance": 100, "calificacion": 9.0, "tutor": "Ing. Nuevo Tutor Ficticio" }
```

### Formato de error

```json
{
  "timestamp": "2026-12-13T21:31:54",
  "status": 400,
  "error": "Bad Request",
  "mensaje": "Datos de entrada inválidos",
  "ruta": "/api/proyectos-titulacion/11",
  "detalles": { "calificacion": "La calificación máxima es 10" }
}
```

## Pruebas con Postman

La colección está en [`postman/ProyectosTitulacion.postman_collection.json`](postman/ProyectosTitulacion.postman_collection.json). Contiene 23 peticiones con *tests* automáticos que cubren los códigos 200, 201, 204, 400, 404 y 409, y la diferencia entre PUT y PATCH.

Para usarla, impórtala en Postman y ejecútala **en orden** con la aplicación recién iniciada (10 registros iniciales).

## Consideraciones

- Todos los datos son ficticios.
- La base de datos es en memoria: los datos se reinician cada vez que se arranca la aplicación.
- No incluye frontend ni relaciones entre entidades, según el alcance de la tarea.
