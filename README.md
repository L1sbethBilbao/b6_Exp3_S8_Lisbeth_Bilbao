# Exp3 — Semana 8 (PBY2201)

**LearningPlatformValidation** — API REST con Spring Boot para una plataforma de aprendizaje (usuarios, cursos, inscripciones, evaluaciones), con validación y persistencia en **Oracle Cloud** (perfil por defecto) o **H2** en memoria.

- **Repositorio:** [b6_Exp3_S8_Lisbeth_Bilbao](https://github.com/L1sbethBilbao/b6_Exp3_S8_Lisbeth_Bilbao)
- **Módulo Maven:** `LearningPlatformValidation/` (`artifactId`: `LearningPlatformValidation`)
- **Paquete:** `com.duoc.LearningPlatformValidation`
- **Spring Boot** 4.0.x · **Java** 21

## Stack principal

Spring Web (Web MVC), Spring Data JPA, Spring Data JDBC, Validation, Spring Boot Actuator, driver **Oracle JDBC** (wallet), H2 (perfil opcional), Lombok.

## Base de datos Oracle

1. Como **ADMIN**, ejecutá **`admin5taBD.sql`** con **Run Script (F5)** en SQL Developer para crear o conservar el usuario `APP_LEARNING` y sus privilegios.
2. Ejecutá **`Conexion_App_Plataforma.sql`** (como ADMIN o como `APP_LEARNING`, también como script completo). Crea las tablas `LP_*` en el esquema `APP_LEARNING` y carga datos de ejemplo.

**Importante:** ese script hace `DROP` de las tablas y vuelve a insertar solo los datos del archivo. **Se pierden** los registros creados después con la API (por ejemplo pruebas en Postman).

### Variables de entorno (Oracle)

Antes de arrancar la app con perfil `oracle`:

| Variable | Descripción |
|----------|-------------|
| `ORACLE_TNS_ADMIN` | Carpeta del wallet. Usar **barras `/`** en la ruta en Windows (evita ORA-12261). |
| `ORACLE_PASSWORD` | Contraseña del usuario de aplicación (`APP_LEARNING` por defecto). |
| `ORACLE_USER` | Opcional; por defecto `APP_LEARNING`. |

La URL del servicio TNS está en `LearningPlatformValidation/src/main/resources/application-oracle.properties`.

## Arranque

Desde la carpeta `LearningPlatformValidation/`:

```powershell
.\mvnw.cmd spring-boot:run
```

- **Oracle** es el perfil por defecto (`spring.profiles.default=oracle`).

**Solo H2** (sin wallet; esquema en memoria y consola en `/h2-console`):

```powershell
.\mvnw.cmd spring-boot:run "-Dspring-boot.run.arguments=--spring.profiles.active=h2"
```

La aplicación escucha en **http://localhost:8080**. Actuator expone, entre otros, `health` e `info`.

## API (Postman / informe)

Prefijo base: `http://localhost:8080`

| Método | Ruta |
|--------|------|
| GET | `/api/usuarios` |
| GET | `/api/usuarios/{id}` |
| POST | `/api/usuarios` |
| PUT | `/api/usuarios/{id}` |
| DELETE | `/api/usuarios/{id}` |
| GET | `/api/cursos` |
| GET | `/api/inscripciones/curso/{cursoID}` |
| POST | `/api/evaluaciones` |

Para **POST/PUT** de usuario usá body JSON con `nombre`, `correo`, `contrasena`, `rol` (`estudiante` o `profesor`). El correo debe ser único.

Para **POST** `/api/evaluaciones`: `cursoId`, `nombre`, `puntajeMaximo`, `fechaAplicacion` (fecha ISO, por ejemplo `"2026-05-15"`).

### Consultas SQL de verificación

En la raíz del repo: **`verificacion_Postman_Paso3_oracle.sql`** — `SELECT` comentados alineados con los nombres de las peticiones de Postman (conectado como `APP_LEARNING`).

La carpeta del repositorio en tu PC puede llamarse **`b6_Exp3_S8_Lisbeth_Bilbao`** (alineada con la Semana 8 y con GitHub); el sufijo `-main` suele venir de un ZIP descargado y se puede renombrar.

## Subir a GitHub (repo vacío)

Desde la raíz de este proyecto (`b6_Exp3_S8_Lisbeth_Bilbao`):

```powershell
git init
git add .
git commit -m "Semana 8: LearningPlatformValidation, Oracle APP_LEARNING, scripts SQL"
git branch -M main
git remote add origin https://github.com/L1sbethBilbao/b6_Exp3_S8_Lisbeth_Bilbao.git
git push -u origin main
```
