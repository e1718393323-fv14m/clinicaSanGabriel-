package com.uisrael.clinicaSanGabriel.presentacion.dto.response;

import lombok.*;

/** Datos que SALEN al consultar un area. */
@Data @Builder @NoArgsConstructor @AllArgsConstructor
public class AreaResponseDto {
    private Long id;
    private String nombre;
    private String descripcion;
}
