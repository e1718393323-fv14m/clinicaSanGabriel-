package com.uisrael.clinicaSanGabriel.dominio.entidades;

import lombok.*;

/** Usuario del sistema (coordinador, tecnico, responsable de area). */
@Data @Builder @NoArgsConstructor @AllArgsConstructor
public class Usuario {
    private Long id;
    private String nombre;
    private String correo;
    private Rol rol;
    private boolean activo;
}
