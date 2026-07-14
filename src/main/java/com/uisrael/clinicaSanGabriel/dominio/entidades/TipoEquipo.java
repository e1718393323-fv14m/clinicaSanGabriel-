package com.uisrael.clinicaSanGabriel.dominio.entidades;

import lombok.*;

/** Tipo/categoria de equipo biomedico (monitor, ventilador, bomba de infusion, etc.). */
@Data @Builder @NoArgsConstructor @AllArgsConstructor
public class TipoEquipo {
    private Long id;
    private String nombre;
    private String descripcion;
}
