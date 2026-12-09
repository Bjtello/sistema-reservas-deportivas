# Sistema de Reservas de Canchas Sintéticas y Espacios Deportivos

Plataforma web diseñada para la administración integral de complejos deportivos, gestión de canchas sintéticas, control de reservas en tiempo real y organización de campeonatos bajo el formato **Copa Rápida**. El sistema evita cruces de horarios mediante validaciones en base de datos, calcula automáticamente tarifas diferenciadas según el horario (diurno/nocturno) o día de la semana, y automatiza la operación deportiva y financiera de torneos.

## Stack Tecnológico
* **Frontend:** Angular (TypeScript, HTML5, CSS3)
* **Backend:** Java 17 con Spring Boot (Spring Web, Spring Data JPA, Lombok, Maven)
* **Base de Datos:** PostgreSQL

## Estructura del Proyecto (Modelo de Entidades)

### Módulo de Reservas (Núcleo)
* `ComplejoDeportivo`: Información general de la sede o complejo deportivo (nombre, dirección, teléfono, horario de atención).
* `Cancha`: Espacios deportivos asociados a un complejo (nombre/número, tipo de superficie, capacidad, tarifa diurna y tarifa nocturna).
* `Cliente`: Registro de usuarios que realizan reservaciones y/o actúan como capitanes al inscribir equipos en campeonatos (nombres, cédula/identificación, teléfono, correo electrónico).
* `Reserva`: Gestión de agendamientos que vincula a un `Cliente` (o a un `Partido` de campeonato) con una `Cancha` específica (fecha, hora de inicio, hora de fin, tipo de reserva, tarifa calculada y estado).

### Módulo de Campeonatos — Copa Rápida (Alcance Completo)
* `Campeonato`: Configuración del torneo vinculado a un `ComplejoDeportivo` (nombre, modalidad `FUTBOL_6` / `FUTBOL_7` / `FUTBOL_8`, cupo máximo de `12` o `16` equipos, fechas, costo de inscripción, monto de garantía reembolsable, tarifa fija de cancha + arbitraje por partido, valor de multas por tarjetas y estado: `INSCRIPCIONES_ABIERTAS`, `EN_CURSO`, `FINALIZADO`).
* `Equipo`: Inscripción de un equipo en un `Campeonato`, representado por un `Cliente` capitán (nombre del equipo, grupo asignado `A`/`B`/`C`/`D`, estado de pago de inscripción, saldo actual de garantía y estado: `PENDIENTE`, `CONFIRMADO`, `EXPULSADO`).
* `Jugador`: Integrantes de la nómina de cada `Equipo` (nombres, cédula física/digital única dentro del mismo campeonato, posición/arquero, fechas de suspensión acumuladas y estado).
* `Partido`: Encuentros programados dentro de un `Campeonato`, integrados directamente con una `Cancha` y una `Reserva` de bloque de 1 hora (fase: `GRUPOS`, `CUARTOS`, `SEMIFINAL`, `FINAL`; jornada; equipo local y visitante; marcador reglamentario y penales; estado: `PROGRAMADO`, `FINALIZADO`, `WO_LOCAL`, `WO_VISITANTE`; y control de pago de cancha + arbitraje en mesa).
* `EventoPartido`: Registro detallado de incidencias por partido y jugador (`GOL`, `AMARILLA`, `ROJA_DIRECTA`, `GOL_RECIBIDO_ARQUERO`), minuto, multa generada y estado de pago de la multa.

## Reglas de Negocio del Módulo de Campeonatos

### 1. Formato del Torneo (Copa Rápida)
* **Modalidad:** Fútbol 6, 7 u 8 en bloques exactos de **1 hora de cancha** (2 tiempos corridos de 20 o 25 minutos, máximo 3 minutos de hidratación).
* **Cupo e inscripciones:** Control estricto hasta completar el cupo asignado (`12` o `16` equipos confirmados).
* **Fase de Grupos:**
  * **16 equipos:** 4 grupos de 4 equipos (3 partidos garantizados). Clasifican los 2 mejores de cada grupo a Cuartos de Final.
  * **12 equipos:** 3 grupos de 4 equipos. Clasifican los 2 mejores de cada grupo + los 2 mejores terceros a Cuartos de Final.
* **Fase Final:** Eliminación directa (Cuartos, Semifinales y Final) a partido único; en caso de empate, definición directa por penales (3 por bando).

### 2. Reglamento, Nómina y Disciplina
* **Nómina y Libro de Pases:** Mínimo 7 y máximo 12 o 14 jugadores inscritos por equipo, validados con cédula única por torneo. El libro de pases se cierra automáticamente al finalizar la **fecha 2 de grupos**.
* **Operación en cancha:** Cambios ilimitados y volantes; barridas (*sliders*) prohibidas.
* **Tolerancia y W.O.:** Máximo 10 minutos de espera. Al decretarse W.O., el sistema registra marcador `3-0` y descuenta automáticamente la **garantía** del equipo ausente para cubrir la hora de cancha.
* **Tarjetas, Multas y Suspensiones:**
  * **Amarilla:** Genera multa simbólica (ej. $2 – $3) exigible antes del siguiente partido.
  * **Roja directa:** Expulsión del partido + **1 fecha de suspensión automática** + multa (ej. $5). Agresión física o verbal grave implica expulsión inmediata del torneo sin reembolso.

### 3. Modelo Financiero y Estadísticas en Tiempo Real
* **Control financiero integrado:** Registro de inscripción única ($100 – $150), depósito de garantía reembolsable ($20 – $30), cobros de cancha + arbitraje en mesa por fecha ($25 – $35 por equipo), recaudación de multas y cálculo automático del pozo de premiación (50% – 65% de las inscripciones) y balance neto del torneo.
* **Reportes y difusión en vivo:** Generación automática desde el backend de tabla de posiciones (PJ, PG, PE, PP, GF, GC, GD, Pts), llaves de eliminación directa, ranking de **Goleadores** y **Mejor Arquero**.

## Integrantes del Equipo y Ramas
Cada integrante cuenta con su propia rama de desarrollo independiente en este repositorio:
* `bryan-tello` — Bryan Tello
* `andres-maldonado` — Andrés Maldonado
* `marielena-vasquez` — Marielena Vasquez
