# Arquitectura Proyecto

## Backend
La arquitectura contemplada para la construcción de los Microservicios del Backend de la plataforma de Gestión de Empleados, se contempla bajo una **arquitectura Hexagonal (Ports & Adapters)** combinada con **DDD (Domain-Driven Design)** y organización **modular**.

Los módulos que se contemplaran para la plataforma son **Gestión de Usuarios**; el cual, para poderse comunicar con distintos ms, solo lo podrá hacerse bajo el consumo de endpoints que cada Api exponga, nunca podrán compartir accesos a DB entre los distintos módulos.

### 1. Stack tecnológico

| Componente | Tecnología | Versión |
|---|---|---|
| Lenguaje | Java | >= 21 |
| Framework web | SpringBoot | 0.128.0 |
| Validación / DTOs | SpringData + JPA | 2.12.5 |
| Database | PostgreSql |  |
| Autenticación | JWT + cryptography | |
| Testing | JUnit + Mockito | |
| Build | Maven | |
| Contenedor | Docker | |

* No agregar dependencias externas sin evaluar si la funcionalidad ya existe en el stack actual.
---

### 2. Capas arquitectónicas

La arquitectura sigue el modelo hexagonal con cuatro capas bien definidas. La regla de dependencias fluye **hacia adentro**: **Presentation → Application → Domain ← Infrastructure**.

```
┌──────────────────────────────────────────────────────┐
│                    PRESENTATION                      │
│   Routes · Controllers · Entities · Mappers · DTOs   │
└─────────────────────────┬────────────────────────────┘
                          │ Depends (Spring)
┌─────────────────────────▼────────────────────────────┐
│                    APPLICATION                       │
│          Use Cases (Facade + Tasks)                  │
└─────────────────────────┬────────────────────────────┘
                          │ Gateway (interface)
┌─────────────────────────▼────────────────────────────┐
│                      DOMAIN                          │
│        Models · Enums · Gateways                     │
└─────────────────────────▲────────────────────────────┘
                          │ Implements
┌─────────────────────────┴────────────────────────────┐
│                  INFRASTRUCTURE                      │
│   Driver Adapters · Repositories DB                  │
└──────────────────────────────────────────────────────┘
```

#### 2.1 Capa transversal: `config/`

- No pertenece a ningún módulo de negocio.
- Provee infraestructura compartida: excepciones, middlewares, contextos y conexiones a bases de datos.
- Es obligatorio implementarla en el Microservicio del backend.
- Es la **base fundamental e indispensable** para la configuración de la lógica del módulo de negocio del microservicio.
---

### 3. Patrones implementados

#### 3.1 Hexagonal Architecture (Ports & Adapters)

- **Puerto (Port):** interfaces definidas como clases abstractas Java en la capa de dominio.
  - `<<ModuloNegocio>>Gateway` → puerto de salida hacia infraestructura.
- **Adaptador primario:** controllers + routes (entrada desde HTTP).
- **Adaptador secundario:** driver adapters + repositorios (salida hacia bases de datos).

#### 3.2 Repository Pattern

Separación entre repositorio de base de datos:
- `<<ModuloNegocio>>RepositoryDB` — consulta PostgreSQL vía Spring Data JPA.

#### 3.3 Driver Adapter (Anti-Corruption Layer)

`<<ModuloNegocio>>DriverAdapter` implementa el gateway de dominio, permitiendo hacer la consulta a la base de datos.

#### 3.4 Use Case Pattern (Facade + Task)

- **Facade:** `<<ModuloNegocio>>UsesCases` agrupa todos los casos de uso del módulo como métodos públicos.
- **Task:** cada operación atómica vive en su propio archivo bajo `uses_cases/task/`. Recibe el gateway por constructor y expone un único método `exec()`.

#### 3.5 Mapper Pattern

Dos niveles de mapeo por módulo:

| Mapper | Dirección | Localización |
|---|---|---|
| `<<ModuloNegocio>>Mapper` | DB model ↔ Domain model | Infrastructure / driver_adapters |
| `<<Action>><<ModuloNegocio>>Mappers` | Domain model → Response DTO | Presentation / controllers |
* Action -> Get, Update, Delete...

#### 3.6 Dependency Injection con FastAPI Depends

Toda la cadena de dependencias se construye mediante `Depends()` de FastAPI. Cada capa tiene su propio archivo `config/dependencies.py` que actúa como fábrica (factory) de los objetos de esa capa.

```
Route
  └─ Depends(<<action>>_<<Modulo_Negocio>>_controller)       ← presentation/config/dependencies.py
        └─ Depends(<<action>>_<<Modulo_Negocio>>_uses_cases)  ← application/config/dependencies.py
              └─ Depends(<<action>>_<<Modulo_Negocio>>_gateway) ← infrastructure/driver_adapters/config/dependencies.py
                    ├─ Depends(<<action>>_<<Modulo_Negocio>>_repository_db) ← infrastructure/services/.../dependencies.py
```

#### 3.7 Excepciones de dominio tipadas

Se definen excepciones custom por tipo de fallo:

| Excepción | HTTP | Escenario |
|---|---|---|
| `ConnectionDbError` | 500 | Error de conexión a DB o error genérico |
| `RecordNotFound` | 404 | Registro no encontrado |
| `AuthSessionError` | 401 | Token inválido o expirado |

Los handlers se registran globalmente en `api_exceptions.java` y no requieren try/except en los endpoints.

#### 3.8 Response genérica envolvente

Todos los endpoints devuelven `Response[T]`, donde `T` es el tipo específico del recurso. Incluye el campo `date` con el timestamp de la respuesta.

---

### 4. Flujo de una solicitud HTTP (ejemplo: `GET /api/authorization-types/all`)

```
HTTP Request
    │
    ▼
RequestContext Middleware
    │  Genera o extrae X-Request-ID
    ▼
AuthMiddleware                        ← (actualmente bypaseado)
    │  Desencripta token, valida JWT
    ▼
Spring Router 
    │
    ▼
Controller()
    │  Llama use case
    ▼
Global_Uses_Cases
    │  Delega a tarea específica
    ▼
Task_Use_Case
    │  Llama gateway
    ▼
Driver_Adapter
    │
    ├─ Consumo de Repository_DB
    │       └─ Consumo/Llamado PostgreSQL
    │
    └─ Mapper.to_model_domain() × N
    │
    ▼
Mappers.to_entity_response() × N
    │  Domain model → Response DTO
    ▼
Response XXX DTO
    │
    ▼
HTTP 200 JSON
```

### 5. Convenciones de diseño y nomenclatura

#### 5.1 Estructura de archivos por módulo
Cada módulo de negocio sigue la misma estructura interna:

```
<<module>>/ 
├── application/
│   └── config
│   │   └── dependencies.java
│   ├── uses_cases/
│   │   ├── <<Modulo_Negocio>>_uses_cases.java  # Facade
│   │   └── task/
│   │       └── <<Tipo_Peticion>>_<<Modulo_Negocio>>_use_case.java # Peticiones Get, Post, Updtae, Delete
├── domain/
│   ├── enums/
│   │   └── <<name>>_enum.java     
│   ├── gateways/
│   │   └── <<Modulo_Negocio>>_gateway.java                     # Interface
│   └── models/
│       └── <<name_entity>>.java                                # Entidad de dominio
├── infrastructure/
│   ├── driver_adapters/
│   │   ├── config/
│   │   │   └── dependencies.java
│   │   ├── mappers/
│   │   │   └──<<Modulo_Negocio>>_mapper.java
│   │   └── <<Modulo_Negocio>>_driver_adapter.java              # Orquesta DB
│   └── services/
│       └──databases/
│           └── <<Modulo_Negocio>>_db/
│               ├── config/
│               │   └── dependencies.java
│               ├── models/
│               │   └── <<Entity_Table_DB>>.java        # ORM
│               ├── repositories/
│               │   ├── <<Modulo_Negocio>>_commands.java
│               │   ├── <<Modulo_Negocio>>_queries.java
│               │   └── <<Modulo_Negocio>>_repository_db.java
│               └── utils/
│                   ├── dtos/
│                   │   └── <<Modulo_Negocio>>_dto.java
│                   └── mappers/
│                       └── <<Modulo_Negocio>>_db_mapper.java
└── presentation/           # Capa de Presentación
    ├── config
    │      └── dependencies.java
    ├── controllers/
    │   ├── entities/
    │   │   ├── <<action>>_<<Modulo_Negocio>>/
    │   │   │   └── <<action>>_<<Modulo_Negocio>>.java
    │   │   └── <<action>>_<<Modulo_Negocio>>.java            # Action: get, new, update, delete...
    │   ├── mappers
    │   │   └── <<action>>_<<Modulo_Negocio>>_mappers.java
    │   ├── types
    │   │   ├── request.java
    │   │   └── responses.java
    │   └──  <<Modulo_Negocio>>_controller.java
    ├── routes/
    │   └── routes.java
    └──  api.java
```

---

### 6. Responsabilidades por capa

Esta sección se basa en la estructura real de `app/config` y `app/modules` del microservicios del backend. 
- `config/` es la capa transversal común que todo microservicio debe mantener equivalente.
- `modules/` contiene las capacidades de negocio con sus propias capas hexagonales.

#### 6.1 `app/modules/` — Módulos de negocio

Los módulos de negocio pueden vivir directamente bajo `modules/<module>`, o bajo un agrupador funcional como `modules/users_manager/<module>`. En ambos casos, el módulo implementado mantiene la misma separación:

```text
modules/
  [<section>/]<module>/
    application/
    domain/
    infrastructure/
    presentation/
```
---

### 7. Reglas No Negociables:

1. Cadena de composición esperada por módulo:

```text
routes/routes.py
  -> presentation/config/dependencies.py
    -> controller
      -> application/config/dependencies.py
        -> UsesCases
          -> infrastructure/driver_adapters/config/dependencies.py
            -> DriverAdapter como Gateway de dominio
              -> repositories DB/cache
                -> app/config/databases/*
```

2. Reglas de estructuración por módulos:

- Un módulo de negocio implementado debe separar `application`, `domain`, `infrastructure` y `presentation`; no se debe ubicar lógica funcional directamente en `api.java`, `routes.java` o `main.java`.
- Los agrupadores bajo `modules` (`users_manager`) solo organizan capacidades; no son una capa arquitectónica adicional.
- Los modelos técnicos de DB no deben salir de `infrastructure`; los DTOs HTTP no deben entrar a `domain`; los casos de uso deben depender de gateways, no de repositorios concretos.
---


## Frontend

El frontend es una aplicacion web Angular organizada con Nx, componentes standalone, rutas lazy y separacion por capacidades de negocio. Su responsabilidad es entregar una experiencia autenticada, modular y mantenible para consumir microservicios API de backend mediante contratos HTTP tipados. Se basa en el uso de Atomic Design.

### 1. Stack Tecnológico

| Componente | Tecnologia | Uso |
| --- | --- | --- |
| Framework web | Angular 21 | Componentes standalone, routing, forms y DI |
| Workspace | Nx 22 | Serve, build, lint, test y estructura de aplicacion |
| Lenguaje | TypeScript 5.9 | Tipado estricto y contratos frontend |
| Reactividad | Angular signals + RxJS 7.8 | Estado local, streams HTTP y efectos controlados |
| Estilos | SCSS + CSS custom properties | Tokens globales, temas y estilos encapsulados |
| Formularios | Angular Reactive Forms | Formularios tipados, validacion y CVA |
| HTTP | Angular HttpClient | Consumo de microservicios |
| Routing | Angular Router | Rutas lazy, guards y `router-outlet` |
| Pruebas unitarias | Jest + jest-preset-angular | Specs junto al codigo |
| Package manager | npm | `packageManager: npm@10.9.4` |

Comandos oficiales desde `frontend/`:

```bash
npm ci
npx nx serve app_web
npx nx lint app_web
npx nx test app_web --runInBand
npx nx build app_web --configuration=development
npx nx build app_web --configuration=production
npx nx e2e app_web-e2e
```

Usar un solo package manager por cambio. Si existe mas de un lockfile, no regenerar ambos sin una decision explicita.

---

### 2. Capas arquitectónicas

Estructura general esperada:

```text
apps/app_web/
  public/
    assets/
      icons/
  src/
    app/
      config/
      core/
        <capacidad>/
          domain/
          application/
          infrastructure/
          presentation/
          ui/
      shared/
        services/
        ui/
          atoms/
          molecules/
          organisms/
          pages/
          templates/
      app.config.ts
      app.html
      app.routes.ts
      app.scss
      app.ts
    environments/
      environment.ts
      environment.development.ts
    styles/
      _forms.scss
      _leaflet.scss
      _tokens.scss
    styles.scss
  project.json
```

Reglas estructurales:

- `core/` contiene capacidades de negocio. Cada capacidad debe aislar sus modelos, servicios, mappers, pages y estado funcional.
- `shared/` contiene codigo verdaderamente reutilizable y agnostico del negocio.
- `shared/ui` sigue Atomic Design. No debe convertirse en deposito de reglas de negocio.
- `shared/services` contiene servicios transversales como sesion, guards, interceptors o temas.
- `config/` contiene fuentes de verdad tipadas para navegacion, temas y configuraciones transversales de la app.
- `environments/` centraliza bases HTTP y parametros por ambiente.
- `styles/` contiene tokens y estilos globales deliberados. El resto debe ser SCSS encapsulado por componente.
- `public/assets` contiene assets estaticos servidos por Angular.

La regla de dependencias fluye desde la entrada visual hacia el nucleo y desde infraestructura hacia el dominio mediante mappers:

```text
presentation/ui -> application -> domain <- infrastructure
```

#### 2.1 `domain`

Contiene modelos de negocio, tipos, value objects, validadores puros y funciones sin dependencia de Angular, HTTP, Router, DOM ni librerias visuales.

Puede contener:

- Interfaces y modelos de dominio.
- Validadores puros.
- Funciones de decision de negocio.
- Tipos de payload de negocio cuando no son DTO HTTP.

No debe contener:

- `HttpClient`.
- DTOs de transporte.
- Componentes Angular.
- `environment`.
- `Router`.
- Acceso a storage del navegador.

#### 2.2 `application`

Contiene coordinacion de casos de uso frontend cuando una feature necesita estado o comportamiento compartido entre pages. Puede encapsular cache en memoria, orquestacion de pasos, facades o servicios de aplicacion.

No reemplaza a infraestructura ni a presentacion: no construye URLs HTTP y no renderiza UI.

#### 2.3 `infrastructure`

Contiene adaptadores secundarios:

- Services HTTP.
- DTOs de request/response.
- Mappers de contrato.
- Mappers de error.
- Injection tokens de URL.
- Adaptadores a APIs externas o APIs legadas.

Debe respetar el wrapper de respuesta de backend cuando exista, mapear a dominio antes de entregar datos a presentation y no filtrar detalles tecnicos al usuario.

#### 2.4 `presentation` / `ui`

Contiene pages, forms y componentes propios de una feature. Puede usar componentes compartidos, services de infraestructura y facades de aplicacion. Maneja estados de carga, vacio, error, exito, navegacion local y eventos del usuario.

No debe construir URLs HTTP, leer tokens directamente ni pasar modelos tecnicos de transporte hacia templates.

---

### 3. Patrones implementados

#### 3.1 Atomic Design

Jerarquia global:

```text
atoms -> molecules -> organisms -> pages -> templates
```

| Capa | Responsabilidad |
| --- | --- |
| `atoms` | Primitivos visuales o de formulario. No dependen de capas superiores. |
| `molecules` | Composiciones pequenas de atomos con interaccion acotada. |
| `organisms` | Bloques reutilizables con composicion, estado de UI o integracion visual compleja. |
| `pages` | Vistas completas o secciones navegables. |
| `templates` | Layouts principales con regiones, tema y `router-outlet`. |

#### 3.2 Rutas lazy y navegacion declarativa

Las pages navegables deben tener URL propia. Usar `routerLink`, `routerLinkActive`, guards y rutas hijas lazy. Reservar composicion dinamica sin URL para casos donde no exista identidad navegable.

Las opciones de menu deben provenir de una configuracion tipada de la capacidad. Esa configuracion contiene metadatos, rutas, datos de ruta y `loadComponent`; no contiene reglas de negocio ni consumo HTTP.

#### 3.3 Environments y proxy

Las bases HTTP se declaran en `environment.ts` y `environment.development.ts`. Produccion no debe contener direcciones locales. Desarrollo puede apuntar a gateway local o servicios locales mediante environment replacement.

Cuando la app use `/api` como base relativa, el proxy de desarrollo y el Nginx de despliegue deben separar prefijos hacia los microservicios correspondientes sin hardcodear URLs en componentes.

#### 3.4 Interceptors y sesion

Los tokens y headers transversales pertenecen a interceptors o servicios compartidos. Las features no deben leer `localStorage`/`sessionStorage` para agregar autenticacion a sus requests.

#### 3.5 Temas y tokens

Los colores, fuentes, radios, sombras y dimensiones compartidas se consumen mediante tokens CSS y configuracion de tema. Los componentes deben preferir variables como `--ck-color-*` y `--ck-module-*` antes que valores literales.

#### 3.6 Librerias con DOM externo

Tabulator y Leaflet generan DOM fuera del encapsulado de Angular. Sus estilos globales deben vivir en archivos SCSS globales controlados y cargarse desde `styles.scss` o `project.json`. No usar reglas globales indiscriminadas para componentes normales.

---

## 4. Flujo de dependencias

Flujo esperado para una page funcional:

```text
Route lazy
  -> Template
    -> Page/Form de feature
      -> Application facade/cache (si existe)
      -> Infrastructure service
        -> HttpClient
        -> DTO HTTP
        -> Mapper DTO -> Domain
      -> Shared UI
```

Flujo esperado para navegacion:

```text
Configuracion de navegacion
  -> Navigation/NavSection/OptionNav
    -> ButtonNav con routerLink
      -> Angular Router
        -> loadComponent
          -> router-outlet del template
```

Flujo esperado para tema:

```text
theme.config.ts
  -> ThemeService
    -> variables CSS en :root
      -> SCSS global y componentes encapsulados
```
---

## 5. Responsabilidades por capa

| Area | Responsabilidad | Prohibiciones |
| --- | --- | --- |
| `app.config.ts` | Providers globales, router, HTTP e inicializadores | Reglas de negocio o URLs por feature |
| `app.routes.ts` | Rutas raiz, guards y lazy loading | Logica de page o consumo HTTP |
| `config/` | Configuracion tipada de navegacion, tema y constantes globales | Estado mutable de negocio |
| `core/<capacidad>/domain` | Modelos y reglas puras | Angular, HTTP, Router, storage |
| `core/<capacidad>/application` | Orquestacion de feature y cache de aplicacion | DTO HTTP o templates |
| `core/<capacidad>/infrastructure` | Services HTTP, DTOs y mappers | Render UI o leer tokens manualmente |
| `core/<capacidad>/presentation` | Pages, forms, estados visuales y eventos | Construir URLs o filtrar errores tecnicos sin mapper |
| `shared/services` | Guards, interceptors, sesion, tema y servicios transversales | Reglas propias de una feature |
| `shared/ui/atoms` | Primitivos UI | Dependencia de molecules/organisms/pages |
| `shared/ui/molecules` | Composiciones pequenas | Consumo HTTP o reglas de negocio |
| `shared/ui/organisms` | Bloques reutilizables complejos | Acoplamiento a una feature concreta |
| `shared/ui/pages` | Pages compartidas o catalogos visuales | Ser dependencia de negocio obligatoria |
| `shared/ui/templates` | Layouts navegables | Reglas de negocio o servicios HTTP |
| `styles/` | Tokens y estilos globales deliberados | Estilos globales para corregir un componente aislado |

---