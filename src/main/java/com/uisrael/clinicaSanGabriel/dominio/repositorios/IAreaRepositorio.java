package com.uisrael.clinicaSanGabriel.dominio.repositorios;

import java.util.List;
import java.util.Optional;

import com.uisrael.clinicaSanGabriel.dominio.entidades.Area;

/** Puerto de salida para persistencia de Area. */
public interface IAreaRepositorio {
    Area guardar(Area area);
    Optional<Area> buscarPorId(Long id);
    List<Area> listar();
    void eliminar(Long id);
}
