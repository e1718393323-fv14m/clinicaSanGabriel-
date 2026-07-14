package com.uisrael.clinicaSanGabriel.infraestructura.persistencia.mapeadores;

import org.mapstruct.Mapper;

import com.uisrael.clinicaSanGabriel.dominio.entidades.Area;
import com.uisrael.clinicaSanGabriel.infraestructura.persistencia.jpa.AreaEntity;

/** Mapeador JPA <-> Dominio para Area (MapStruct, cuerpo a mano). */
@Mapper(componentModel = "spring")
public interface IAreaJpaMapper {

    default Area toDomain(AreaEntity e) {
        if (e == null) {
            return null;
        }
        return Area.builder()
                .id(e.getId())
                .nombre(e.getNombre())
                .descripcion(e.getDescripcion())
                .build();
    }

    default AreaEntity toEntity(Area a) {
        if (a == null) {
            return null;
        }
        return AreaEntity.builder()
                .id(a.getId())
                .nombre(a.getNombre())
                .descripcion(a.getDescripcion())
                .build();
    }
}
