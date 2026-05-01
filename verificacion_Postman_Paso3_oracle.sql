-- Verificaciones en Oracle = misma idea que la colección Postman "LearningPlatformValidation" (Paso 3)
-- Conectate como APP_LEARNING. Cambia id, cursoID y correos según tus pruebas en Postman.

-- ---------------------------------------------------------------------------
-- 1) Postman: GET - Consultar todos los usuarios
--     GET http://127.0.0.1:8080/api/usuarios
-- ---------------------------------------------------------------------------
SELECT ID, NOMBRE, CORREO, ROL
FROM APP_LEARNING.LP_USUARIOS
ORDER BY ID;

-- ---------------------------------------------------------------------------
-- 2) Postman: GET - Buscar usuarios por id
--     GET http://127.0.0.1:8080/api/usuarios/{id}
--     (cambia el 1 por el id de tu prueba)
-- ---------------------------------------------------------------------------
SELECT ID, NOMBRE, CORREO, CONTRASENA, ROL
FROM APP_LEARNING.LP_USUARIOS
WHERE ID = 1;

-- ---------------------------------------------------------------------------
-- 3) Postman: GET - Consultar todos los cursos
--     GET http://127.0.0.1:8080/api/cursos
-- ---------------------------------------------------------------------------
SELECT ID, NOMBRE, DESCRIPCION, PROFESOR_ID
FROM APP_LEARNING.LP_CURSOS
ORDER BY ID;

-- ---------------------------------------------------------------------------
-- 4) Postman: GET - Consultar inscripciones por curso
--     GET http://127.0.0.1:8080/api/inscripciones/curso/{cursoID}
--     (cambia el 1 por el cursoID de la URL)
-- ---------------------------------------------------------------------------
SELECT ID, CURSO_ID, ESTUDIANTE_ID, FECHA_INSCRIPCION
FROM APP_LEARNING.LP_INSCRIPCIONES
WHERE CURSO_ID = 1
ORDER BY ID;

-- ---------------------------------------------------------------------------
-- 5) Postman: POST - Registrar evaluación
--     POST http://127.0.0.1:8080/api/evaluaciones
--     (ajusta NOMBRE al del JSON, o mira las últimas filas)
-- ---------------------------------------------------------------------------
SELECT ID, CURSO_ID, NOMBRE, PUNTAJE_MAXIMO, FECHA_APLICACION
FROM APP_LEARNING.LP_EVALUACIONES
WHERE NOMBRE = 'Evaluación evidencia Paso 3'
ORDER BY ID DESC;

SELECT ID, CURSO_ID, NOMBRE, PUNTAJE_MAXIMO, FECHA_APLICACION
FROM APP_LEARNING.LP_EVALUACIONES
ORDER BY ID DESC
FETCH FIRST 5 ROWS ONLY;

-- ---------------------------------------------------------------------------
-- 6) Postman: POST - Registrar un usuario
--     POST http://127.0.0.1:8080/api/usuarios
--     (ajusta el correo al que mandaste en el JSON)
-- ---------------------------------------------------------------------------
SELECT ID, NOMBRE, CORREO, ROL
FROM APP_LEARNING.LP_USUARIOS
WHERE CORREO = 'prueba.postman.2026@duoc.cl';

SELECT ID, NOMBRE, CORREO, ROL
FROM APP_LEARNING.LP_USUARIOS
ORDER BY ID DESC
FETCH FIRST 5 ROWS ONLY;

-- ---------------------------------------------------------------------------
-- 7) Postman: PUT - Actualizar usuario
--     PUT http://127.0.0.1:8080/api/usuarios/{id}
--     (cambia el 10 por el id de la URL)
-- ---------------------------------------------------------------------------
SELECT ID, NOMBRE, CORREO, ROL
FROM APP_LEARNING.LP_USUARIOS
WHERE ID = 9;

-- ---------------------------------------------------------------------------
-- 8) Postman: DEL - Eliminar usuario
--     DELETE http://127.0.0.1:8080/api/usuarios/{id}
--     Tras borrar, la cuenta debe ser 0 (cambia el id)
-- ---------------------------------------------------------------------------
SELECT COUNT(*) AS USUARIO_AUN_EXISTE
FROM APP_LEARNING.LP_USUARIOS
WHERE ID = 9;
