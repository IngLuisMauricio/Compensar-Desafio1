# Guía de estilo de código

## Backend

### 1. Convenciones de diseño y nomenclatura

#### 1.1 Clases

| Elemento | Convención | Ejemplo |
|---|---|---|
| Clases de dominio | PascalCase | `TypeEmployee` |
| Enums de dominio | PascalCase + `Enum` o `E` + PascalCase según el módulo | `TypeEmployeesEnum` ó `ETypeEmployees` |
| Gateways (interfaces) | PascalCase + `Gateway` | `EmployeesGateway` |
| Driver Adapters | PascalCase + `DriverAdapter` | `TypeEmployeesDriverAdapter` |
| Repositorios DB | PascalCase + `RepositoryDB` | `TypeEmployeesRepositoryDB` |
| Mappers de infraestructura | PascalCase + `Mapper` | `TypeEmployeesMapper` |
| Mappers de presentación | PascalCase + `Mappers` | `GetTypeEmployeesMappers` |
| Use Case Facade | PascalCase + `UsesCases` | `TypeEmployeesUsesCases` |
| Use Case Task | PascalCase + `UseCase` | `GetTypeEmployeesUseCase` |
| Controllers | PascalCase + `Controller` | `TypeEmployeesController` |

#### Funciones y métodos

| Tipo | Convención | Ejemplo real |
|---|---|---|
| Métodos de instancia | snake_case | `get_type_employees()`, `save_list()` |
| Métodos estáticos (mappers) | snake_case | `to_model_domain()`, `to_entity_response()` |
| Factories de dependencias | `get_` + snake_case | `get_type_employees_controller()` |
| Entrypoint de use case | `exec()` | — (convención fija para todas las tareas) |
| Funciones de registro en app | `<recurso>_api()` | `type_employees_api()` |
| Funciones de registro de rutas | `<recurso>_routes()` | `type_employees_routes()` |
| Funciones de configuración | `config_<componente>()` | `config_auth_middleware()` |

#### Variables y atributos

```java
# Atributos de instancia: siempre privados con _ simple
self._gateway = gateway

# Constantes de módulo: UPPER_SNAKE_CASE
APP_NAME = os.getenv("APP_Name", '')
ZONE_LOCAL = timezone(timedelta(hours=-5))
```
---

### 2. Principios SOLID aplicados

#### S — Responsabilidad única

Cada clase tiene exactamente un motivo de cambio:
- `TypeEmployeesRepositoryDB`: solo consulta SQL.
- `TypeEmployeesDriverAdapter`: solo orquesta la estrategia cache-aside.
- `GetEmployeesTypesUseCase`: solo ejecuta un caso de uso.

#### O — Abierto/Cerrado

Los gateways permiten agregar nuevas implementaciones sin modificar los consumidores.

#### L — Sustitución de Liskov

Los driver adapters implementan completamente la interfaz del gateway. `TypeEmployeesDriverAdapter` puede sustituir a `TypeEmployeesGateway` sin que el use case lo note.

#### I — Segregación de interfaces

Los gateways son específicos por recurso. No existe un gateway genérico de "base de datos". Cada recurso tiene su propia interfaz con los métodos exactos que necesita.

#### D — Inversión de dependencias

Los use cases dependen de `TypeEmployeesGateway` (abstracción). La implementación concreta (`TypeEmployeesDriverAdapter`) se inyecta desde `config/dependencies.py`. El use case nunca importa el driver adapter.

---

## Frontend

### 1. Convenciones de nombres

#### Componentes Atomic Design

| Tipo | Ubicacion | Convencion |
| --- | --- | --- |
| Atomo | `shared/ui/atoms/<nombre>/` | Primitivo visual o control reusable |
| Molecula | `shared/ui/molecules/<nombre>/` | Composicion pequena de atomos |
| Organismo | `shared/ui/organisms/<nombre>/` | Bloque reusable complejo |
| Page | `shared/ui/pages/<nombre>/` o `core/.../presentation/` | Vista completa |
| Template | `shared/ui/templates/<nombre>/` | Layout navegable |

Los componentes de sistema existentes pueden usar prefijo selector `ck-`. Los componentes nuevos deben respetar las reglas ESLint vigentes del workspace, con selector de componente `app-*`, salvo que se trate de una extension intencional del design system `ck-*`.

#### Clases

| Elemento | Convencion | Ejemplo generico |
| --- | --- | --- |
| Componentes | PascalCase | `FeaturePage`, `CkModal` |
| Services | PascalCase + `Service` | `FeatureService` |
| Guards | camelCase + `Guard` | `authGuard` |
| Interceptors | camelCase + `Interceptor` | `authTokenInterceptor` |
| Mappers | PascalCase + `Mapper` o funciones `map*` | `FeatureApiMapper` |
| Modelos de dominio | PascalCase | `FeatureEntity` |
| DTOs HTTP | PascalCase + `Api`/`Request`/`Response` | `FeatureApiResponse` |
| Injection tokens | UPPER_SNAKE_CASE | `FEATURE_API_URL` |
| Tipos union | PascalCase | `ButtonVariant` |

#### Funciones y metodos

- Usar camelCase.
- Nombrar metodos por accion observable: `loadItems`, `saveItem`, `mapResponse`, `openModal`.
- Evitar nombres genericos como `handleData` si el comportamiento puede nombrarse.
- Las funciones puras de dominio deben ser verbos o predicados claros: `isValidUserName`, `resolveRoute`.

#### Variables y atributos

- `readonly` por defecto para dependencias inyectadas, signals y configuraciones.
- `protected readonly` para estado usado solo por templates.
- `private readonly` para helpers internos.
- Constantes de modulo en UPPER_SNAKE_CASE cuando son verdaderas constantes.
- Signals con nombres de estado: `loading`, `saving`, `error`, `selectedItem`.
- Outputs en pasado o evento claro: `submitted`, `closed`, `pageChange`, `rowAction`.

---

### 2. Reglas para funciones

- Una funcion debe operar en un solo nivel de abstraccion.
- Extraer mappers cuando un service o component repite transformaciones.
- Las funciones de template deben ser baratas o derivarse mediante `computed`.
- Evitar logica compleja dentro de templates.
- No usar `setTimeout` para corregir flujos de estado salvo necesidad documentada.
- Toda funcion publica debe tener retorno inferible claro; declarar explicitamente cuando mejore lectura o contrato.
- En services HTTP, cada metodo debe expresar una operacion del contrato.

---

### 3. Reglas para clases

- Inyectar dependencias con `inject()` o constructor de forma consistente con el archivo vecino.
- No hacer trabajo costoso en constructores. Inicializaciones con efectos deben estar justificadas.
- Usar `DestroyRef` o patrones equivalentes para limpiar suscripciones.
- Componentes UI compartidos no deben inyectar services de negocio.
- Pages pueden coordinar servicios, Router, ActivatedRoute y estado visual.
- Services de infraestructura pueden inyectar `HttpClient`.
- Services transversales pueden inyectar storage, router o document/window mediante abstraccion prudente si aplica.

---

### 4. Manejo de imports

Orden recomendado:

1. Angular.
2. RxJS.
3. Librerias de terceros.
4. Imports internos de la app.
5. Imports relativos de la misma feature.

Reglas:

- No usar imports no utilizados.
- No usar imports profundos de librerias salvo que la libreria lo requiera.
- Evitar imports circulares entre `shared` y `core`.
- `shared` no debe importar desde `core`.
- Domain no debe importar desde infrastructure o presentation.

---

### 5. Documentacion y comentarios

- No agregar docstrings o comentarios obvios.
- Documentar solo decisiones no evidentes, contratos complejos o integraciones con librerias externas.
- Componentes compartidos complejos pueden tener un `.md` local con API, uso y reglas.
- No dejar codigo comentado, TODO ambiguos ni notas temporales sin responsable.
- La documentacion global vive en `.ai/spec_agents/frontend/`; la documentacion de cambios vive en `.ai/doc_agents/frontend/solutions/`.

---

### 6. Validaciones

#### Formularios

- Usar Reactive Forms.
- Validaciones de negocio puras en `domain/` cuando sean reutilizables.
- Validaciones de UI en la page/form.
- Mensajes de error visibles, claros y no tecnicos.
- Botones de submit deshabilitados cuando el form no cumpla condiciones minimas.
- Controles custom reutilizables deben implementar `ControlValueAccessor`.

#### Datos externos

- Validar datos HTTP en mappers cuando el backend pueda entregar strings numericos, campos nulos o estructuras incompletas.
- No asumir que un response externo es valido solo porque esta tipado.
- Los campos opcionales contractuales deben probarse con valor y con `null`.

---

### 7. Manejo de errores

- Traducir errores HTTP en infrastructure o mapper de errores.
- Presentation muestra un unico mensaje de negocio por evento.
- No exponer stacks, request IDs, headers ni payloads sensibles en UI.
- Distinguir errores recuperables, validaciones y fallos tecnicos.
- Mantener estados `loading`, `saving`, `empty`, `success` y `error` cuando apliquen.
- En logout o limpieza de sesion, priorizar dejar el navegador sin token usable aunque el backend falle.

---

### 8. Reglas de reutilizacion

- Reutilizar componentes compartidos antes de crear variantes casi identicas.
- No meter reglas de una feature dentro de `shared`.
- Si un componente shared necesita configuracion, exponer inputs tipados.
- Si un organismo debe emitir eventos, emitir datos minimos y tipados.
- No pasar modelos de dominio completos si el componente solo necesita datos de presentacion.
- Las pages adaptan dominio a view models cuando el componente compartido requiera otro contrato.

---

### 9. Principios SOLID aplicados

- Responsabilidad unica: service HTTP consume API; mapper transforma; page coordina UI.
- Abierto/cerrado: componentes compartidos se extienden por inputs/outputs, no por forks.
- Sustitucion: services y helpers deben poder mockearse por su contrato publico.
- Segregacion: no crear services gigantes por capacidad; separar API, cache, mapper y sesion cuando corresponda.
- Inversion de dependencias: presentation depende de servicios/facades, no de detalles de transporte.

---

### 10. Implementacion Atomic Design

#### Atomos

- No dependen de capas superiores.
- Pueden implementar CVA si son controles de formulario.
- Deben ser accesibles por teclado cuando interactivos.
- Deben usar tokens visuales.

#### Moleculas

- Componen atomos.
- Reciben datos por inputs.
- Propagan eventos sin conocer reglas de negocio.

#### Organismos

- Componen atomos y moleculas.
- Pueden integrar librerias visuales.
- Deben exponer contratos configurables.
- Si generan DOM externo, documentar y aislar estilos globales.

#### Pages

- Manejan estado visual y coordinan services/facades.
- Deben cubrir carga, vacio, error y exito cuando aplique.
- Usan Router para navegacion.

#### Templates

- Componen layout principal.
- Aplican tema y contienen `router-outlet`.
- No consumen APIs de negocio.

---

### 11. Estilos SCSS y tokens

- Usar `var(--ck-color-*)` para tokens globales.
- Usar `var(--ck-module-*)` para tema activo.
- No duplicar hexadecimales de tema en componentes.
- No definir fallback local para variables de modulo si ya existe fallback global.
- Usar `:focus-visible`, estados disabled y semantica accesible.
- Evitar selectores globales salvo tokens, forms o librerias externas.
- No usar `::ng-deep` como solucion normal.
- Mantener layouts responsivos sin desbordes horizontales.

---