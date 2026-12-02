# 253582_253387_RU2 — Caso práctico #9: Soporte técnico

Estructura de Datos · Unidad 2 · Agdiel Saldaña Capetillo / Héctor Lisandro Cruz

Programa en Java que atiende solicitudes de soporte técnico con una **Cola (FIFO)**.
Hay una cola por cada tipo de atención y siempre se atiende primero la crítica,
después la estándar y al final la no urgente. Dentro de cada tipo se respeta
el orden de llegada.

Cada solicitud guarda: tipo de atención, departamento que solicita, fecha y tipo de mantenimiento.

## Clases

| Clase | Qué hace |
|---|---|
| `Nodo<T>` | Guarda un dato y el enlace al siguiente nodo |
| `Cola<T>` | Cola enlazada: `encolar`, `desencolar`, `verFrente`, `estaVacia`, `mostrar` |
| `TipoAtencion` | CRITICA (1), ESTANDAR (2), NO_URGENTE (3) |
| `TipoMantenimiento` | PREVENTIVO, CORRECTIVO, PREDICTIVO |
| `Solicitud` | Datos de la solicitud y sus validaciones |
| `GestorSolicitudes` | Tres colas por prioridad y el historial de atendidas |
| `Main` | Menú de consola y validación de datos de entrada |

## Compilar y ejecutar

```
javac -encoding UTF-8 -d out src/*.java
java -cp out Main
```
