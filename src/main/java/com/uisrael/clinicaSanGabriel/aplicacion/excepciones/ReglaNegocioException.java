package com.uisrael.clinicaSanGabriel.aplicacion.excepciones;

@SuppressWarnings("serial")
public class ReglaNegocioException extends RuntimeException {
    public ReglaNegocioException(String mensaje) {
        super(mensaje);
    }
}
