package com.uisrael.clinicaSanGabriel.aplicacion.casosuso.impl;

import java.util.List;

import org.springframework.stereotype.Service;

import com.uisrael.clinicaSanGabriel.aplicacion.casosuso.entrada.GestionarAreaCasoUso;
import com.uisrael.clinicaSanGabriel.aplicacion.excepciones.RecursoNoEncontradoException;
import com.uisrael.clinicaSanGabriel.dominio.entidades.Area;
import com.uisrael.clinicaSanGabriel.dominio.repositorios.IAreaRepositorio;

@Service
public class GestionarAreaServicio implements GestionarAreaCasoUso {

    private final IAreaRepositorio repositorio;

    public GestionarAreaServicio(IAreaRepositorio repositorio) {
        this.repositorio = repositorio;
    }

    @Override
    public Area crear(Area area) {
        area.setId(null);
        return repositorio.guardar(area);
    }

    @Override
    public Area actualizar(Long id, Area area) {
        Area existente = obtener(id);
        existente.setNombre(area.getNombre());
        existente.setDescripcion(area.getDescripcion());
        return repositorio.guardar(existente);
    }

    @Override
    public Area obtener(Long id) {
        return repositorio.buscarPorId(id)
                .orElseThrow(() -> new RecursoNoEncontradoException("Area no encontrada con id " + id));
    }

    @Override
    public List<Area> listar() {
        return repositorio.listar();
    }

    @Override
    public void eliminar(Long id) {
        obtener(id);
        repositorio.eliminar(id);
    }
}
