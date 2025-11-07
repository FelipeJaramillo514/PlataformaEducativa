Despliegue de la aplicación

Requisitos mínimos
- Backend: JDK 17 (instalado en PATH). Para compilar se recomienda Maven 3.9+, o usar Docker.
- Base de datos: PostgreSQL 16 (local o remoto).
- Frontend: Node 20 para construir, o usar Docker/Nginx para servir estáticos.

Variables de entorno
1) Copia `.env.example` a `.env` y ajusta valores:

   - `PORT`: puerto del backend (por defecto 8080)
   - `DB_URL`: URL JDBC de PostgreSQL
   - `DB_USER` / `DB_PASSWORD`
   - `JWT_SECRET`: secreto para firmar tokens

Perfiles
- Dev por defecto usa `application.properties`.
- Producción usa `application-prod.properties` (DDL `validate`). Actívalo con `-Dspring.profiles.active=prod` o usando el script.

Backend (Windows PowerShell)
1) Compilar (requiere Maven instalado):

   `powershell -ExecutionPolicy Bypass -File scripts/build-backend.ps1`

2) Ejecutar (carga `.env`, perfil `prod`):

   `powershell -ExecutionPolicy Bypass -File scripts/run-backend.ps1 -EnvFile .\.env -Profile prod`

   La app quedará en `http://localhost:PORT` y Swagger en `/swagger-ui/index.html`.

Backend (sin Maven)
- Si no tienes Maven, usa Docker para construir/ejecutar:

  `docker compose up -d --build backend db`

Frontend
- Con Node 20:
  - `cd frontend && npm i && npm run build`
  - Sirve `frontend/dist` con Nginx u otro servidor estático.
- Con Docker:
  - `docker compose up -d --build frontend`

Orquestación completa (opcional)
- Con Docker Desktop instalado: `docker compose up -d --build`

Notas
- Usuario admin inicial: `admin/admin123`.
- CORS permite `http://localhost:*`. Cambia en `backend/src/main/java/com/proyecto/config/WebConfig.java` si necesitas dominios específicos.

