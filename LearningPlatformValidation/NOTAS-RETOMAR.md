# Notas para retomar el proyecto (Semana 8)

**LearningPlatformValidation** — plataforma de aprendizaje en línea (usuarios, cursos, inscripciones, evaluaciones). Spring Boot 4.0.6, Java 21, JPA, H2 u Oracle.

## Proyecto

- **Carpeta Maven:** `LearningPlatformValidation` (contiene el `pom.xml`; mismo nombre que el `artifactId`).
- **Paquete base:** `com.duoc.LearningPlatformValidation` (`plataforma` → entity, dto, repository, service, controller; `exception`).

## Endpoints principales (guía Semana 8)

- `GET/POST/PUT/DELETE` `/api/usuarios` y `GET /api/usuarios/{id}`
- CRUD `/api/cursos`, `GET /api/cursos/{id}`
- `GET /api/inscripciones/curso/{cursoID}`, `POST /api/inscripciones`, `DELETE /api/inscripciones/{id}`
- `GET /api/evaluaciones`, `GET /api/evaluaciones/curso/{cursoId}`, `POST /api/evaluaciones`, `PUT /api/evaluaciones/{id}`

## Datos (H2)

Con perfil `h2`, si no hay usuarios, **`PlataformaDataLoader`** crea un profesor, un estudiante, un curso, una inscripción y una evaluación de ejemplo.

## Oracle

- `spring.jpa.hibernate.ddl-auto=none`: como usuario **`APP_LEARNING`**, ejecutar **`Conexion_App_Plataforma.sql`** en la raíz del repo (tablas + datos de prueba + consultas).
- Wallet y variables como en `application-oracle.properties`.

## Arranque

**Oracle (perfil por defecto):** antes de `spring-boot:run`, define wallet y contraseña.

```powershell
cd "...\LearningPlatformValidation"
$env:ORACLE_TNS_ADMIN = 'C:/Users/lisbe/OneDrive/Escritorio/semana_8_backend_actividad/b6_Exp3_S8_Lisbeth_Bilbao/Wallet_miQuintaBD'
$env:ORACLE_PASSWORD = 'tu_clave_APP_LEARNING'
.\mvnw.cmd spring-boot:run
```

**H2 (solo desarrollo rápido):** `.\mvnw.cmd spring-boot:run "-Dspring-boot.run.arguments=--spring.profiles.active=h2"`

Prueba: `http://127.0.0.1:8080/api/usuarios`
