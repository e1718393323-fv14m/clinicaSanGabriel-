package com.uisrael.clinicaSanGabriel.presentacion.dto.request;

import java.time.LocalDate;

import com.uisrael.clinicaSanGabriel.dominio.entidades.EstadoEquipo;
import lombok.*;

/** Datos que ENTRAN para crear/actualizar un equipo. */
@Data @Builder @NoArgsConstructor @AllArgsConstructor
public class EquipoRequestDto {
    private String codigo;
    private String nombre;
    private String marca;
    private String modelo;
    private String numeroSerie;
    private EstadoEquipo estado;
    private Integer frecuenciaMantenimientoDias;
    private LocalDate fechaProximoMantenimiento;
    private Long areaId;
}
