# PRUEBA TÉCNICA COMPENSAR

Este archivo es el contrato operativo para cualquier agente que analice, genere, modifique o revise código en este repositorio. Aplica desde la raíz y cubre únicamente los proyectos activos indicados aquí.
---

## 1. Documentos de Verdad

Todo desarrollo de código, validación y refactorización, se debe guiar de los archivos guía que aquí se exponen. 
La documentación guía vive en `.ai/spec_agents/`. Antes de cambiar código, leer este `AGENTS.md` y únicamente las guías aplicables al proyecto y al tipo de cambio.

- Arquitectura, capas y patrones: `*/architecture.md`.
- Convenciones y estilo de código: `*/code-style.md`.

**Importante:** Queda prohibido que se modifiquen los archivos anteriormente mencionados y que se encuentren en las rutas de documentación del backend y del frontend. Dado que estos documentos son de guía y al ser modificados puede llegar a comprometer la integridad del proyecto.

---

## 2. Módulos Activos

| Proyecto | Backend o Frontend | Ruta | Responsabilidad | Estado arquitectónico |
| --- | --- | --- | --- | --- |
| User Manager MS | Backend | `backend/user_manager_ms/` | Autenticación, sesiones, usuarios, roles y registros de empleados | SpringBoot, arquitectura hexagonal + DDD + modular, async |
| Compensar Frontend | Frontend | `frontend/compensa/app_frontend/` | Aplicación web con módulo de Inicio de Sesión, Registro Información Baásica y Registro de Empleados |  Angular 21 standalone + Nx 22, módulos por dominio y Atomic Design |

---

## 3. Archivos de Soporte Cambios implementados por el Agente

Cuando se realice la ejecución de una tarea o una refactorización o alguna modificación al código, se debe crear un archivo .md donde se soporte dichos ajustes, con el objetivo que se pueda tener una trazabilidad a los cambios del proyecto.

El nombre de los archivos que se crean deben ser:
- Refactorizaciones: `<<Nombre_Microservicio>>_fechaActual.md` para el backend ó `<<Nombre_Modulo>>_fechaActual.md` para el frontend.
- Ajuste de Task: `<<Nombre_Modulo>>_<<Numero_Task>>_fechaActual.md` el nombre aplica para backend y frontend.

Las rutas para almacenar estos archivos de correcciones implementadas (Refactorizaciones o task) son:
- Backend: `.ai/doc_agents/backend/solutions/`
- Frontend: `.ai/doc_agents/frontend/solutions/`

En ningún caso se puede editar este `AGENTS.md` ni los archivos de Fuentes de Verdad del numeral 1.

### Documentación de Endpoints de los Microservicios del Backend

Cuando se crean o actualizan los endpoints de cada microservicio, se debe actualizar la documentación de las url, para lo cual se tiene que ajustar el archivo `endpoints.md` que se encuentra en la ruta: `backend/<Nombre_Microservicio>/docs/endpoints.md`.

Se debe respetar la siguiente estructura del archivo:
* Títutlo y descripción del Microservicio
1. Información General
    - Ambientes del proyecto (Local, QA y PROD)
    - Base URL (Cómo se conforma la base de las url del MS)
    - Autenticación (Explicar cuáles endpoints no requieren autenticación, y los que requieran, se debe explicar cómo se recibe el header requerido de autenticación y se debe documentar cómo sería una respuesta de rechazo o de validación exitosa): 
        ```json
        {"message":"Unauthorized","request_id":"...","date":"..."}
        ```
    - Headers (Explicar qué headers se espera que el microservicio reciba, clasificandolas en opcionales y obligatorias).
    - Convención de Payload (Se debe explicar cómo el microservicio debe recibir los payload de manera genérica y en qué tipo de peticiones GET, UPDATE, DELETE, POST).
    - Convención de Response (Documentar de forma genérica cómo el microservicio genera los response de las peticiones que recibe, para lo cual se debe explicar qué va en el data y en el date del json que responde):
        ```json
        {
        "data": { /* o [] según el endpoint */ },
        "date": "2026-07-23T18:35:49.734757-05:00"
        }
        ```
    - Códigos de Error (Se deben listar todos los códigos de error que tiene mapeados el microservicio, de igual forma, se deben explicar uno a uno):
        | Código | Cuándo ocurre |
        |---|---|
2. Índice de Módulos:
    | # | Módulo | Nombre en español | Prefijo | FK | Tiene Change Status |
    |---|---|---|---|---|---|
3. A partir de este # se comienza a detallar cada Módulo de Negocio del Microservicio:
    - Descripción del Módulo de Negocio
    - Resumen de endpoints, ordenados por tipos de petición:
        | Método | Ruta | Descripción |
        |---|---|---|
    - Ejemplo de cada endpoint, se deben listar las peticiones: 
        * Request: dar un ejemplo del JSON que se debe recibir, adicionalmente se debe decir qué campos del body son obligatorios y cuáles son opcionales.
        * Response: dar un ejemplo del JSON de un response exitoso.
---


## 4. Protocolo obligatorio para agentes

### Antes de editar

1. Confirmar el proyecto y módulo afectados; no hacer cambios transversales por conveniencia.
2. Leer este archivo, los documentos de contexto aplicables y los archivos vecinos del cambio.
3. Revisar `git status --short`. Las modificaciones existentes pertenecen al usuario: no descartarlas, sobrescribirlas ni incluirlas en una refactorización accidental.
4. Buscar implementaciones análogas con `rg`; reutilizar convenciones existentes antes de crear abstracciones nuevas.
5. Identificar contratos afectados: endpoint, DTO, modelo de dominio, gateway, esquema DB/cache, variables de entorno o API frontend.
6. Armar siempre un plan de acción en modo plan del agente, para que sea verificado y validado por el usuario.

### Durante la implementación

- Hacer el cambio mínimo completo; evitar refactors no solicitados, cambios cosméticos masivos y dependencias nuevas innecesarias.
- Mantener cada responsabilidad en su capa y actualizar todos los mappers/contratos de una frontera modificada.
- Siempre se debe asegurar que se cumpla con la arquitectura y los documentos de Fuentes de verdad del numeral 1 de este archivo.
- Después de cualquier cambio de código, configuración, contrato, dependencia, comando o estructura, documentar la tarea ejecutada dentro de la ubicación asignada en el numeral 3 de este archivo; la documentación no se posterga para otra tarea.
- No alterar contratos públicos o datos persistidos sin documentar impacto y migración.
- No introducir secretos, `.env`, tokens, llaves, credenciales, datos personales ni información sensible en código, fixtures, logs o commits.
- No ocultar errores con `except Exception: pass`, valores ficticios o fallbacks silenciosos.
- Cuando falte información esencial para una decisión irreversible o contractual, detenerse y pedirla.
- Nunca se puede modificar los archivos de Fuentes de verdad del numeral 2, a excepción por petición explícita del usuario, para lo cual, se deberá documentar como una auditoría y registrar allí el cambio solicitado a la documentación de Fuentes de Verdad.

### Antes de entregar

1. Ejecutar las verificaciones del proyecto afectado, desde su directorio de trabajo.
2. Verificar que la guía aplicable de `.ai/` y este `AGENTS.md` estén actualizados de acuerdo con el cambio realizado, incluso si la actualización consiste en ajustar comandos, estructura, riesgos conocidos o decisiones arquitectónicas.
3. Revisar el diff y confirmar que solo contiene cambios intencionales.
4. Informar archivos modificados, decisiones relevantes, comandos ejecutados y cualquier validación no ejecutada.
5. No declarar éxito si fallan pruebas/build, si la funcionalidad quedó como placeholder o si la documentación quedó desactualizada.
---

## 5. Seguridad, datos y persistencia

- Aplicar mínimo privilegio. No desactivar autenticación, CORS, validación JWT, cifrado o guards para hacer pasar una prueba.
- Validar entradas en el borde y reglas de negocio en dominio/aplicación; parametrizar siempre consultas SQL/ORM.
- No editar scripts de producción o esquemas destructivamente sin migración, respaldo y aprobación explícita.
- Cambios de tablas, columnas, enums o cache keys requieren análisis de compatibilidad hacia atrás y despliegue coordinado.
- En logs, usar identificadores y metadatos mínimos. Redactar password, token, authorization headers, claves privadas y cadenas de conexión.
- No añadir telemetría externa, tracking o envío de datos sin autorización explícita.
---

## 6. Calidad y definición de terminado

Un cambio está terminado cuando:

- Cumple el requerimiento sin ampliar el alcance.
- Respeta límites de arquitectura y convenciones locales.
- Mantiene contratos tipados y compatibilidad o incluye la migración acordada.
- Incluye/actualiza pruebas relevantes y estas pasan, teniendo como límite mínimo el 85% de cobertura.
- Lint, build y chequeos aplicables pasan sin introducir warnings nuevos relevantes.
- No contiene secretos, debugging temporal, código muerto, TODO ambiguos ni placeholders.
- La guía correspondiente en `.ai/spec_agents/` y este `AGENTS.md` fue revisada cuidadosamente-
- Todo cambio solicitado o auditoría solicitada, fue documentada respectivamente y almacenado en las rutas designadas de `.ai/doc_agents/`.
- El diff fue revisado y no toca cambios ajenos del usuario.
---

## 9. Criterios para decisiones de ingeniería

En orden: corrección y seguridad, integridad del dominio, mantenibilidad, observabilidad, rendimiento medido y velocidad de implementación. Favorecer soluciones simples y explícitas. No crear una abstracción hasta que exista una frontera estable o repetición real; tampoco duplicar lógica de negocio para evitar diseñar un contrato.

Ante deuda técnica encontrada fuera del alcance, documentarla brevemente en la entrega. Corregirla solo si bloquea el cambio o compromete seguridad/corrección y puede resolverse sin ampliar materialmente el riesgo.
---
