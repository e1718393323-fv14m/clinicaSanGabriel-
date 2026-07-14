package com.uisrael.clinicaSanGabriel.infraestructura.persistencia.jpa;

import java.time.LocalDateTime;

import com.uisrael.clinicaSanGabriel.dominio.entidades.EstadoEquipo;
import jakarta.persistence.*;
import lombok.*;

@Data @Builder @NoArgsConstructor @AllArgsConstructor
@Entity
@Table(name = "orden_mantenimiento")
public class OrdenMantenimientoEntity {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    // Relacion 1 - 1: cada orden corresponde a una solicitud
    @OneToOne(fetch = FetchType.LAZY, optional = false)
    @JoinColumn(name = "solicitud_id", nullable = false, unique = true)
    private SolicitudMantenimientoEntity solicitud;

    // Relacion N - 1: la orden la ejecuta un tecnico
    @ManyToOne(fetch = FetchType.LAZY, optional = false)
    @JoinColumn(name = "tecnico_id", nullable = false)
    private TecnicoEntity tecnico;

    @Column(length = 500)
    private String diagnostico;

    @Column(length = 1000)
    private String actividades;

    @Column(name = "tiempo_empleado_minutos")
    private Integer tiempoEmpleadoMinutos;

    @Enumerated(EnumType.STRING)
    @Column(name = "estado_final_equipo", length = 30)
    private EstadoEquipo estadoFinalEquipo;

    @Column(name = "fecha_inicio")
    private LocalDateTime fechaInicio;

    @Column(name = "fecha_fin")
    private LocalDateTime fechaFin;
}
