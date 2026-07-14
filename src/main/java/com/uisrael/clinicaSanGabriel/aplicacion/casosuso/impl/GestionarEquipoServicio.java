package com.uisrael.clinicaSanGabriel.aplicacion.casosuso.impl;

import java.time.LocalDate;
import java.util.List;

import org.springframework.stereotype.Service;

import com.uisrael.clinicaSanGabriel.aplicacion.casosuso.entrada.GestionarEquipoCasoUso;
import com.uisrael.clinicaSanGabriel.aplicacion.excepciones.RecursoNoEncontradoException;
import com.uisrael.clinicaSanGabriel.aplicacion.excepciones.ReglaNegocioException;
import com.uisrael.clinicaSanGabriel.dominio.entidades.Equipo;
import com.uisrael.clinicaSanGabriel.dominio.repositorios.IEquipoRepositorio;

@Service
public class GestionarEquipoServicio implements GestionarEquipoCasoUso {

    private final IEquipoRepositorio repositorio;

    public GestionarEquipoServicio(IEquipoRepositorio repositorio) {
        this.repositorio = repositorio;
    }

    @Override
    public Equipo registrar(Equipo equipo) {
        // Regla de negocio: el codigo del equipo debe ser unico
        if (equipo.getCodigo() != null && repositorio.existePorCodigo(equipo.getCodigo())) {
            throw new ReglaNegocioException("Ya existe un equipo con el codigo " + equipo.getCodigo());
        }
        equipo.setId(null);
        return repositorio.guardar(equipo);
    }

    @Override
    public Equipo actualizar(Long id, Equipo equipo) {
        Equipo existente = obtener(id);
        existente.setNombre(equipo.getNombre());
        existente.setMarca(equipo.getMarca());
        existente.setModelo(equipo.getModelo());
        existente.setNumeroSerie(equipo.getNumeroSerie());
        existente.setEstado(equipo.getEstado());
        existente.setFrecuenciaMantenimientoDias(equipo.getFrecuenciaMantenimientoDias());
        existente.setFechaProximoMantenimiento(equipo.getFechaProximoMantenimiento());
        existente.setArea(equipo.getArea());
        return repositorio.guardar(existente);
    }

    @Override
    public Equipo obtener(Long id) {
        return repositorio.buscarPorId(id)
                .orElseThrow(() -> new RecursoNoEncontradoException("Equipo no encontrado con id " + id));
    }

    @Override
    public List<Equipo> listar() {
        return repositorio.listar();
    }

    @Override
    public void eliminar(Long id) {
        obtener(id);
        repositorio.eliminar(id);
    }

    @Override
    public List<Equipo> listarConMantenimientoVencido() {
        return repositorio.listarConMantenimientoVencido(LocalDate.now());
    }

    @Override
    public List<Equipo> listarPorArea(Long areaId) {
        return repositorio.listarPorArea(areaId);
    }
}
