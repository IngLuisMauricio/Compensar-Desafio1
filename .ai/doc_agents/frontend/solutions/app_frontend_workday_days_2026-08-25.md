# app_frontend workday days 2026-08-25

## Alcance

Se ajusto la UI y los contratos frontend para administrar los dias laborales de cada jornada.

## Ajustes realizados

- El dominio, DTOs y mapper de basic-data incluyen `work_days`.
- La pagina de Datos Basicos muestra y edita los dias laborales mediante selectores de dias.
- La seccion de Usuarios muestra la jornada laboral con horas y dias asociados.
- Las pruebas de mappers y service incluyen el nuevo campo.

## Contrato

El frontend envia `work_days` como una cadena de codigos separados por coma compatible con el backend: `MON,TUE,WED,THU,FRI`.

## Seguridad

La configuracion mantiene la API en environments y no agrega credenciales ni valores sensibles.

## Validaciones

- `npm run lint`.
- `npm test`.
- `npm run build`.

Resultado: lint limpio, 20 pruebas exitosas y cobertura global de 98.27%.
