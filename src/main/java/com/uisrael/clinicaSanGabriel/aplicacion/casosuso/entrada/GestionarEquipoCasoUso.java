package com.uisrael.clinicaSanGabriel.aplicacion.casosuso.entrada;

import java.util.List;

import com.uisrael.clinicaSanGabriel.dominio.entidades.Equipo;

/** Contrato de operaciones sobre Equipo. */
public interface GestionarEquipoCasoUso {
    Equipo registrar(Equipo equipo);
    Equipo actualizar(Long id, Equipo equipo);
    Equipo obtener(Long id);
    List<Equipo> listar();
    void eliminar(Long id);
    List<Equipo> listarConMantenimientoVencido();
    List<Equipo> listarPorArea(Long areaId);
}
