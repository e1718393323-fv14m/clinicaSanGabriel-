package com.uisrael.clinicaSanGabriel.presentacion.dto.response;

import java.time.LocalDate;

import com.uisrael.clinicaSanGabriel.dominio.entidades.EstadoEquipo;
import lombok.*;

/** Datos que SALEN al consultar un equipo (incluye datos del area y si esta vencido). */
@Data @Builder @NoArgsConstructor @AllArgsConstructor
public class EquipoResponseDto {
    private Long id;
    private String codigo;
    private String nombre;
    private String marca;
    private String modelo;
    private String numeroSerie;
    private EstadoEquipo estado;
    private Integer frecuenciaMantenimientoDias;
    private LocalDate fechaProximoMantenimiento;
    private Long areaId;
    private String areaNombre;
    private boolean mantenimientoVencido;
}
