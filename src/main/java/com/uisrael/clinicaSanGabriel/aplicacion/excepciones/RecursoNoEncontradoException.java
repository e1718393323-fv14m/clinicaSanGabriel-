package com.uisrael.clinicaSanGabriel.aplicacion.excepciones;


@SuppressWarnings("serial")
public class RecursoNoEncontradoException extends RuntimeException {
    public RecursoNoEncontradoException(String mensaje) {
        super(mensaje);
    }
}
