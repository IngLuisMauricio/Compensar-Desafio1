# UserManagerMS deployment gateway 2026-08-25

## Alcance

Se ajusto el despliegue para que el gateway Nginx no sea un contenedor independiente ni pertenezca al backend. El gateway ahora se ejecuta dentro del contenedor del frontend, porque esa capa es la responsable de servir la aplicacion web y exponer el proxy HTTP hacia la API.

## Ajustes realizados

- `deployment/backend/Dockerfile` vuelve a construir una imagen Java/Spring Boot sin Nginx.
- Se elimino `deployment/backend/entrypoint.sh`, ya que el backend inicia solo con `java -jar`.
- Se elimino la carpeta `deployment/gateway`, porque no existe capa gateway independiente.
- Cada capa mantiene su propio `docker-compose.yml`; no hay compose en la raiz de `deployment`.
- El servicio `backend` expone solo el puerto interno `8080` para la red `frontend_net` y mantiene acceso a `internal_db_net`.
- La DB sigue aislada en `internal_db_net` sin exposicion externa.
- `deployment/frontend/README.md` documenta la ejecucion completa y por capas.

## Validaciones

- `docker compose -f deployment/database/docker-compose.yml config` con variables dummy temporales.
- `docker compose -f deployment/backend/docker-compose.yml config` con variables dummy temporales.
- `docker compose -f deployment/frontend/docker-compose.yml config`.
- `docker compose -f deployment/database/docker-compose.yml build`, `docker compose -f deployment/backend/docker-compose.yml build` y `docker compose -f deployment/frontend/docker-compose.yml build` con variables dummy temporales cuando aplican.
- `docker run --rm -v maven_cache:/root/.m2 -v "${PWD}:/workspace" -w /workspace/backend/user_manager_ms maven:3.9.9-eclipse-temurin-21 mvn -B verify`.

Resultado: configuracion valida, imagenes construidas y backend con `BUILD SUCCESS`; Jacoco reporto que todos los checks de cobertura se cumplen.

## Notas

- No se escribieron secretos ni valores reales de conexion en archivos.
- Las variables usadas en validacion deben ser placeholders temporales de la sesion.
