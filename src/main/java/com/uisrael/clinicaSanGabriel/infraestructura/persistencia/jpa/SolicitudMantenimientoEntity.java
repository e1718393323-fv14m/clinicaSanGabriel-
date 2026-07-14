package com.uisrael.clinicaSanGabriel.infraestructura.persistencia.jpa;

import java.time.LocalDateTime;

import com.uisrael.clinicaSanGabriel.dominio.entidades.EstadoSolicitud;
import com.uisrael.clinicaSanGabriel.dominio.entidades.PrioridadMantenimiento;
import com.uisrael.clinicaSanGabriel.dominio.entidades.TipoMantenimiento;
import jakarta.persistence.*;
import lombok.*;

@Data @Builder @NoArgsConstructor @AllArgsConstructor
@Entity
@Table(name = "solicitud_mantenimiento")
public class SolicitudMantenimientoEntity {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false, unique = true, length = 50)
    private String codigo;

    // Relacion N - 1: muchas solicitudes para un equipo
    @ManyToOne(fetch = FetchType.LAZY, optional = false)
    @JoinColumn(name = "equipo_id", nullable = false)
    private EquipoEntity equipo;

    // Relacion N - 1: el area que solicita
    @ManyToOne(fetch = FetchType.LAZY, optional = false)
    @JoinColumn(name = "area_solicitante_id", nullable = false)
    private AreaEntity areaSolicitante;

    @Enumerated(EnumType.STRING)
    @Column(nullable = false, length = 20)
    private TipoMantenimiento tipo;

    @Enumerated(EnumType.STRING)
    @Column(nullable = false, length = 20)
    private PrioridadMantenimiento prioridad;

    @Column(length = 500)
    private String observaciones;

    @Enumerated(EnumType.STRING)
    @Column(nullable = false, length = 20)
    private EstadoSolicitud estado;

    @Column(name = "fecha_solicitud", nullable = false)
    private LocalDateTime fechaSolicitud;

    // Relacion N - 1: el usuario que registro la solicitud (opcional)
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "usuario_registrador_id")
    private UsuarioEntity usuarioRegistrador;
}
