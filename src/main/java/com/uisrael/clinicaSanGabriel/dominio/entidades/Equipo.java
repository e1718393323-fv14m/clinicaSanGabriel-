package com.uisrael.clinicaSanGabriel.dominio.entidades;

import java.time.LocalDate;
import lombok.*;

/** Equipo biomedico. Contiene reglas basicas de negocio. */
@Data @Builder @NoArgsConstructor @AllArgsConstructor
public class Equipo {
    private Long id;
    private String codigo;
    private String nombre;
    private String marca;
    private String modelo;
    private String numeroSerie;
    private EstadoEquipo estado;
    private Integer frecuenciaMantenimientoDias;
    private LocalDate fechaProximoMantenimiento;
    private Area area;

    /** Regla de negocio: el mantenimiento esta vencido si la fecha programada ya paso. */
    public boolean estaMantenimientoVencido(LocalDate referencia) {
        return fechaProximoMantenimiento != null && fechaProximoMantenimiento.isBefore(referencia);
    }
}
