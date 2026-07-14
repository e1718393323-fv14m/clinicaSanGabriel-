package com.uisrael.clinicaSanGabriel.dominio.entidades;

import lombok.*;

/** Tecnico del departamento de mantenimiento. */
@Data @Builder @NoArgsConstructor @AllArgsConstructor
public class Tecnico {
    private Long id;
    private String nombre;
    private String especialidad;
    private boolean disponible;
}
