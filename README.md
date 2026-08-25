# Compensar-Desafio1

## Pagina 1 del assessment anexo

El documento `Assessment Especialista Apis e Integraciones - Compensar.pdf` solicita desarrollar el Desafio 1 y disenar la propuesta de solucion del Desafio 2.

### Desafio 1

Disenar y desarrollar una API que implemente endpoints CRUD para empleados y un endpoint para consultar sus jornadas laborales.

La solucion debe evidenciar buenas practicas de desarrollo de software y principios de arquitectura. Se espera aplicar Clean Code y Clean Architecture. Cuando sea pertinente, se pueden aplicar conceptos de Domain-Driven Design para separar responsabilidades y reducir acoplamiento.

El stack tecnologico permitido es .NET o Java. Si la solucion requiere persistencia, se puede seleccionar libremente la tecnologia o mecanismo de persistencia. No se espera un proyecto de gran tamano o complejidad; la solucion debe ser clara y acotada para facilitar su analisis y sustentacion.

### Uso de IA

Si se usan herramientas de IA, el entregable debe responder:

- Que herramientas de IA se usaron para desarrollar software.
- Como se verifico que el codigo generado por IA fuera correcto.
- Que riesgos existen al utilizar codigo generado por IA.
- Que informacion nunca deberia enviarse a una IA.
- En que etapas del ciclo de desarrollo se utiliza IA.
- Que parte de la solucion generada o asistida por IA se modifico o rechazo y por que.

### Entregables

- Diseno de la solucion mediante un diagrama que explique lo realizado.
- Codigo fuente de la solucion desarrollada.
- Opcional: contenedor de la aplicacion, preferiblemente Docker, que permita ejecutar y visualizar la funcionalidad.

El codigo fuente sera sustentado de manera presencial, por lo que el candidato debe poder explicar las decisiones tecnicas, arquitectonicas y de diseno adoptadas.

## Contraste con Desafio 1

Estado actual del proyecto frente al Desafio 1:

- API CRUD de empleados: implementada en `user_manager_ms`.
- Endpoint para consultar jornadas laborales: implementado en `/api/basic-tables/workdays`.
- Relacion empleado-jornada laboral: implementada mediante `employee.id_workday`.
- Clean Architecture / DDD: implementada mediante arquitectura hexagonal modular con capas `presentation`, `application`, `domain` e `infrastructure`.
- Persistencia: PostgreSQL con scripts en `deployment/database/user_manager_db`.
- Contenedores: Dockerfiles independientes para DB, backend y frontend; el gateway Nginx se despliega dentro del contenedor del frontend.

Ruta de accion para mantener cumplimiento:

1. Mantener los contratos HTTP separados de dominio mediante DTOs y mappers.
2. No versionar secretos ni valores reales de conexion; usar las plantillas por capa en `deployment/database/.env.example` y `deployment/backend/.env.example`.
3. Mantener la DB privada detras de `internal_db_net`, exponiendo la API por el gateway Nginx embebido en el contenedor frontend.
4. Ejecutar `mvn verify`, `npm run lint`, `npm test` y `npm run build` antes de entregar cambios.
5. Actualizar `backend/user_manager_ms/docs/endpoints.md` y `.ai/doc_agents/**/solutions` por cada cambio contractual.
