package com.uisrael.clinicaSanGabriel.dominio.entidades;

import java.time.LocalDateTime;
import lombok.*;

/** Solicitud de intervencion registrada por un area. */
@Data @Builder @NoArgsConstructor @AllArgsConstructor
public class SolicitudMantenimiento {
    private Long id;
    private String codigo;
    private Equipo equipo;
    private Area areaSolicitante;
    private TipoMantenimiento tipo;
    private PrioridadMantenimiento prioridad;
    private String observaciones;
    private EstadoSolicitud estado;
    private LocalDateTime fechaSolicitud;

    /** Regla: una solicitud esta activa mientras no se cierre o cancele. */
    public boolean estaActiva() {
        return estado != EstadoSolicitud.CERRADA && estado != EstadoSolicitud.CANCELADA;
    }
}
