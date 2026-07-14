package com.uisrael.clinicaSanGabriel.infraestructura.persistencia.adaptadores;

import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;

import org.springframework.stereotype.Component;

import com.uisrael.clinicaSanGabriel.dominio.entidades.Area;
import com.uisrael.clinicaSanGabriel.dominio.repositorios.IAreaRepositorio;
import com.uisrael.clinicaSanGabriel.infraestructura.persistencia.mapeadores.IAreaJpaMapper;
import com.uisrael.clinicaSanGabriel.infraestructura.repositorios.IAreaJpaRepository;

@Component
public class AreaAdaptador implements IAreaRepositorio {

    private final IAreaJpaRepository repositorio;
    private final IAreaJpaMapper mapper;

    public AreaAdaptador(IAreaJpaRepository repositorio, IAreaJpaMapper mapper) {
        this.repositorio = repositorio;
        this.mapper = mapper;
    }

    @Override
    public Area guardar(Area area) {
        return mapper.toDomain(repositorio.save(mapper.toEntity(area)));
    }

    @Override
    public Optional<Area> buscarPorId(Long id) {
        return repositorio.findById(id).map(mapper::toDomain);
    }

    @Override
    public List<Area> listar() {
        return repositorio.findAll().stream().map(mapper::toDomain).collect(Collectors.toList());
    }

    @Override
    public void eliminar(Long id) {
        repositorio.deleteById(id);
    }
}
