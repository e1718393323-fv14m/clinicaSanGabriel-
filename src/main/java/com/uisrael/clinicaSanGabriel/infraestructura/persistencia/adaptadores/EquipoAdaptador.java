package com.uisrael.clinicaSanGabriel.infraestructura.persistencia.adaptadores;

import java.time.LocalDate;
import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;

import org.springframework.stereotype.Component;

import com.uisrael.clinicaSanGabriel.dominio.entidades.Equipo;
import com.uisrael.clinicaSanGabriel.dominio.repositorios.IEquipoRepositorio;
import com.uisrael.clinicaSanGabriel.infraestructura.persistencia.mapeadores.IEquipoJpaMapper;
import com.uisrael.clinicaSanGabriel.infraestructura.repositorios.IEquipoJpaRepository;

@Component
public class EquipoAdaptador implements IEquipoRepositorio {

    private final IEquipoJpaRepository repositorio;
    private final IEquipoJpaMapper mapper;

    public EquipoAdaptador(IEquipoJpaRepository repositorio, IEquipoJpaMapper mapper) {
        this.repositorio = repositorio;
        this.mapper = mapper;
    }

    @Override
    public Equipo guardar(Equipo equipo) {
        return mapper.toDomain(repositorio.save(mapper.toEntity(equipo)));
    }

    @Override
    public Optional<Equipo> buscarPorId(Long id) {
        return repositorio.findById(id).map(mapper::toDomain);
    }

    @Override
    public Optional<Equipo> buscarPorCodigo(String codigo) {
        return repositorio.findByCodigo(codigo).map(mapper::toDomain);
    }

    @Override
    public List<Equipo> listar() {
        return repositorio.findAll().stream().map(mapper::toDomain).collect(Collectors.toList());
    }

    @Override
    public boolean existePorCodigo(String codigo) {
        return repositorio.existsByCodigo(codigo);
    }

    @Override
    public void eliminar(Long id) {
        repositorio.deleteById(id);
    }

    @Override
    public List<Equipo> listarConMantenimientoVencido(LocalDate fecha) {
        return repositorio.buscarConMantenimientoVencido(fecha).stream()
                .map(mapper::toDomain).collect(Collectors.toList());
    }

    @Override
    public List<Equipo> listarPorArea(Long areaId) {
        return repositorio.buscarPorArea(areaId).stream()
                .map(mapper::toDomain).collect(Collectors.toList());
    }
}
