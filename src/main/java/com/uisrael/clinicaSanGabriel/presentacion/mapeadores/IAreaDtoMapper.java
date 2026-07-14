package com.uisrael.clinicaSanGabriel.presentacion.mapeadores;

import org.mapstruct.Mapper;

import com.uisrael.clinicaSanGabriel.dominio.entidades.Area;
import com.uisrael.clinicaSanGabriel.presentacion.dto.request.AreaRequestDto;
import com.uisrael.clinicaSanGabriel.presentacion.dto.response.AreaResponseDto;

@Mapper(componentModel = "spring")
public interface IAreaDtoMapper {

    default Area toDomain(AreaRequestDto dto) {
        if (dto == null) {
            return null;
        }
        return Area.builder()
                .nombre(dto.getNombre())
                .descripcion(dto.getDescripcion())
                .build();
    }

    default AreaResponseDto toResponseDto(Area a) {
        if (a == null) {
            return null;
        }
        return AreaResponseDto.builder()
                .id(a.getId())
                .nombre(a.getNombre())
                .descripcion(a.getDescripcion())
                .build();
    }
}
