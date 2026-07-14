package com.uisrael.clinicaSanGabriel.aplicacion.casosuso.entrada;

import java.util.List;

import com.uisrael.clinicaSanGabriel.dominio.entidades.Area;

/** Contrato de operaciones sobre Area. */
public interface GestionarAreaCasoUso {
    Area crear(Area area);
    Area actualizar(Long id, Area area);
    Area obtener(Long id);
    List<Area> listar();
    void eliminar(Long id);
}
