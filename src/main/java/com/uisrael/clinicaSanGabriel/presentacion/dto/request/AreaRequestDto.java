package com.uisrael.clinicaSanGabriel.presentacion.dto.request;

import lombok.*;


@Data @Builder @NoArgsConstructor @AllArgsConstructor
public class AreaRequestDto {
    private String nombre;
    private String descripcion;
}
