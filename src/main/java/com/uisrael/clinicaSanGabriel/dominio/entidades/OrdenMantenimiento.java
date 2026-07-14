package com.uisrael.clinicaSanGabriel.dominio.entidades;

import java.time.LocalDateTime;
import lombok.*;

/** Registro de la intervencion realizada por un tecnico sobre una solicitud. */
@Data @Builder @NoArgsConstructor @AllArgsConstructor
public class OrdenMantenimiento {
    private Long id;
    private SolicitudMantenimiento solicitud;
    private Tecnico tecnico;
    private String diagnostico;
    private String actividades;
    private Integer tiempoEmpleadoMinutos;
    private EstadoEquipo estadoFinalEquipo;
    private LocalDateTime fechaInicio;
    private LocalDateTime fechaFin;
}
