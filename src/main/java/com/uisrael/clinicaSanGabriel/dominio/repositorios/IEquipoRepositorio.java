package com.uisrael.clinicaSanGabriel.dominio.repositorios;

import java.time.LocalDate;
import java.util.List;
import java.util.Optional;

import com.uisrael.clinicaSanGabriel.dominio.entidades.Equipo;

/** Puerto de salida para persistencia de Equipo. */
public interface IEquipoRepositorio {
    Equipo guardar(Equipo equipo);
    Optional<Equipo> buscarPorId(Long id);
    Optional<Equipo> buscarPorCodigo(String codigo);
    List<Equipo> listar();
    boolean existePorCodigo(String codigo);
    void eliminar(Long id);
    List<Equipo> listarConMantenimientoVencido(LocalDate fecha);
    List<Equipo> listarPorArea(Long areaId);
}
