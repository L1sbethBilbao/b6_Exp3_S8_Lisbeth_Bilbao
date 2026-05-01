-- Semana 8 — Plataforma de aprendizaje (LearningPlatformValidation)
-- Ejecutar como ADMIN.
--
-- IMPORTANTE en SQL Developer: ejecuta TODO el script con el botón "Run Script" (F5),
-- no línea por línea con Run Statement (Ctrl+Enter), para que corra el bloque PL/SQL completo.
--
-- Si APP_LEARNING ya existe: no se intenta CREATE USER (evita ORA-01920).
-- Solo contraseña nueva:
--   ALTER USER APP_LEARNING IDENTIFIED BY "TuClaveSegura123";

DECLARE
  v_cnt NUMBER;
BEGIN
  SELECT COUNT(*) INTO v_cnt FROM all_users WHERE username = 'APP_LEARNING';
  IF v_cnt = 0 THEN
    EXECUTE IMMEDIATE q'[CREATE USER APP_LEARNING IDENTIFIED BY "TuClaveSegura123"]';
  END IF;
END;
/

GRANT CREATE SESSION TO APP_LEARNING;
GRANT CREATE TABLE TO APP_LEARNING;
ALTER USER APP_LEARNING QUOTA UNLIMITED ON DATA;
