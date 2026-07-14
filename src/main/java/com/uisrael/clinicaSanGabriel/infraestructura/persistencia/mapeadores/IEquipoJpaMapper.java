package com.uisrael.clinicaSanGabriel.infraestructura.persistencia.mapeadores;

import org.mapstruct.Mapper;

import com.uisrael.clinicaSanGabriel.dominio.entidades.Area;
import com.uisrael.clinicaSanGabriel.dominio.entidades.Equipo;
import com.uisrael.clinicaSanGabriel.infraestructura.persistencia.jpa.AreaEntity;
import com.uisrael.clinicaSanGabriel.infraestructura.persistencia.jpa.EquipoEntity;

/** Mapeador JPA <-> Dominio para Equipo (MapStruct, cuerpo a mano). */
@Mapper(componentModel = "spring")
public interface IEquipoJpaMapper {

    default Equipo toDomain(EquipoEntity e) {
        if (e == null) {
            return null;
        }
        return Equipo.builder()
                .id(e.getId())
                .codigo(e.getCodigo())
                .nombre(e.getNombre())
                .marca(e.getMarca())
                .modelo(e.getModelo())
                .numeroSerie(e.getNumeroSerie())
                .estado(e.getEstado())
                .frecuenciaMantenimientoDias(e.getFrecuenciaMantenimientoDias())
                .fechaProximoMantenimiento(e.getFechaProximoMantenimiento())
                .area(e.getArea() == null ? null
                        : Area.builder()
                            .id(e.getArea().getId())
                            .nombre(e.getArea().getNombre())
                            .build())
                .build();
    }

    default EquipoEntity toEntity(Equipo m) {
        if (m == null) {
            return null;
        }
        return EquipoEntity.builder()
                .id(m.getId())
                .codigo(m.getCodigo())
                .nombre(m.getNombre())
                .marca(m.getMarca())
                .modelo(m.getModelo())
                .numeroSerie(m.getNumeroSerie())
                .estado(m.getEstado())
                .frecuenciaMantenimientoDias(m.getFrecuenciaMantenimientoDias())
                .fechaProximoMantenimiento(m.getFechaProximoMantenimiento())
                .area(m.getArea() == null ? null
                        : AreaEntity.builder().id(m.getArea().getId()).build())
                .build();
    }
}
