# Requerimientos — Gestión de Mantenimiento de Equipos Biomédicos
### Clínica San Gabriel · Desarrollo de Software I · Evaluación Parcial 2026A

## 1. Descripción

Aplicación web para automatizar la gestión del mantenimiento de equipos biomédicos:
registrar equipos y sus características, controlar la frecuencia de mantenimiento,
gestionar solicitudes de intervención por área y administrar el ciclo completo de
atención con trazabilidad.

## 2. Entidades del núcleo (Code-First, 5 tablas)

1. **Área** — áreas operativas de la clínica (emergencia, laboratorio, UCI, etc.).
2. **Equipo** — equipo biomédico y sus características técnicas.
3. **Técnico** — personal del departamento de mantenimiento.
4. **SolicitudMantenimiento** — solicitud de intervención registrada por un área.
5. **OrdenMantenimiento** — registro de la intervención ejecutada por un técnico.

## 3. Relaciones (JPA)

- **Área 1 — N Equipo**: un área tiene muchos equipos (`@OneToMany` / `@ManyToOne`).
- **Equipo 1 — N SolicitudMantenimiento**: un equipo puede tener varias solicitudes.
- **Área 1 — N SolicitudMantenimiento**: el área que solicita la intervención.
- **SolicitudMantenimiento 1 — 1 OrdenMantenimiento**: cada solicitud genera una orden.
- **Técnico 1 — N OrdenMantenimiento**: un técnico ejecuta muchas órdenes.

## 4. Historias de usuario y criterios de aceptación

### HU-01 — Registrar equipo
**Como** coordinador de mantenimiento **quiero** registrar un equipo con sus datos
técnicos **para** llevar su control.
- CA1: el código del equipo es único; si se repite, el sistema responde error 400.
- CA2: el equipo queda asociado a un área existente.
- CA3: al crear se guarda estado, frecuencia y fecha del próximo mantenimiento.

### HU-02 — Consultar / actualizar / eliminar equipo (CRUD)
**Como** coordinador **quiero** listar, ver, editar y eliminar equipos **para**
mantener la información al día.
- CA1: listar devuelve todos los equipos con el nombre de su área.
- CA2: consultar por id inexistente responde error 404.
- CA3: la respuesta indica si el equipo tiene el mantenimiento vencido.

### HU-03 — Gestionar áreas (CRUD)
**Como** administrador **quiero** crear, listar, editar y eliminar áreas **para**
organizar los equipos por servicio.
- CA1: el nombre del área es único.
- CA2: eliminar un área inexistente responde error 404.

### HU-04 — Identificar equipos con mantenimiento vencido
**Como** coordinador **quiero** consultar los equipos cuya fecha programada ya expiró
**para** priorizar el mantenimiento preventivo.
- CA1: `GET /api/equipos/vencidos` devuelve solo los equipos con
  `fechaProximoMantenimiento` anterior a hoy (consulta JPQL).

### HU-05 — Consultar equipos por área
**Como** responsable de área **quiero** ver los equipos de mi área **para** conocer su
estado.
- CA1: `GET /api/equipos/por-area?areaId=1` devuelve los equipos de esa área (JPQL).

## 5. Alcance de esta entrega

Según la consigna, **las 2 tablas relacionadas Área y Equipo** pasan por **toda la
arquitectura** (dominio → aplicación → infraestructura → presentación) con CRUD
completo. Las otras tres tablas (Técnico, SolicitudMantenimiento, OrdenMantenimiento)
se crean como parte del modelo Code-First para el núcleo del sistema.
