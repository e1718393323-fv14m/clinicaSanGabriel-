package com.uisrael.clinicaSanGabriel.dominio.entidades;

import lombok.*;

/** Area operativa de la clinica (emergencia, laboratorio, UCI, etc.). */
@Data @Builder @NoArgsConstructor @AllArgsConstructor
public class Area {
    private Long id;
    private String nombre;
    private String descripcion;
}
