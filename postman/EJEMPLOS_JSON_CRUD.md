# Ejemplos JSON del CRUD (Área y Equipo)

Base: `http://localhost:8080`. El orden recomendado es: crear un **Área** primero
(porque el equipo necesita `areaId`), y luego crear **Equipos**.

---

## ÁREA — `/api/areas`

### POST crear  →  201 Created
Request:
```json
{
  "nombre": "Imagenologia",
  "descripcion": "Area de rayos X, tomografia y ecografia"
}
```
Response:
```json
{
  "id": 1,
  "nombre": "Imagenologia",
  "descripcion": "Area de rayos X, tomografia y ecografia"
}
```

### GET listar  →  `GET /api/areas`
### GET por id  →  `GET /api/areas/1`

### PUT actualizar  →  `PUT /api/areas/1`
```json
{
  "nombre": "Imagenologia",
  "descripcion": "Rayos X, TAC, resonancia y ecografia"
}
```

### DELETE  →  `DELETE /api/areas/1`  (204 No Content)

---

## EQUIPO — `/api/equipos`

### POST registrar  →  201 Created
Request (usa el `areaId` del área creada):
```json
{
  "codigo": "EQ-001",
  "nombre": "Monitor de signos vitales",
  "marca": "Philips",
  "modelo": "IntelliVue MX40",
  "numeroSerie": "SN-2024-0001",
  "estado": "OPERATIVO",
  "frecuenciaMantenimientoDias": 180,
  "fechaProximoMantenimiento": "2026-01-15",
  "areaId": 1
}
```
Response:
```json
{
  "id": 1,
  "codigo": "EQ-001",
  "nombre": "Monitor de signos vitales",
  "marca": "Philips",
  "modelo": "IntelliVue MX40",
  "numeroSerie": "SN-2024-0001",
  "estado": "OPERATIVO",
  "frecuenciaMantenimientoDias": 180,
  "fechaProximoMantenimiento": "2026-01-15",
  "areaId": 1,
  "areaNombre": "Imagenologia",
  "mantenimientoVencido": true
}
```
> `mantenimientoVencido` se calcula solo: `true` si `fechaProximoMantenimiento` es
> anterior a hoy.

### GET listar  →  `GET /api/equipos`
### GET por id  →  `GET /api/equipos/1`

### PUT actualizar  →  `PUT /api/equipos/1`
```json
{
  "codigo": "EQ-001",
  "nombre": "Monitor de signos vitales",
  "marca": "Philips",
  "modelo": "IntelliVue MX450",
  "numeroSerie": "SN-2024-0001",
  "estado": "EN_MANTENIMIENTO",
  "frecuenciaMantenimientoDias": 120,
  "fechaProximoMantenimiento": "2026-03-01",
  "areaId": 1
}
```

### DELETE  →  `DELETE /api/equipos/1`  (204 No Content)

### Consultas JPQL
- Vencidos: `GET /api/equipos/vencidos`
- Por área:  `GET /api/equipos/por-area?areaId=1`

### Valores de enum válidos
- `estado` (equipo): `OPERATIVO`, `EN_MANTENIMIENTO`, `FUERA_SERVICIO`

### Ejemplo de error (código repetido)  →  400 Bad Request
Si registras un segundo equipo con `codigo` "EQ-001":
```json
{
  "estado": 400,
  "error": "Bad Request",
  "mensaje": "Ya existe un equipo con el codigo EQ-001"
}
```
