package com.uisrael.clinicaSanGabriel.presentacion.mapeadores;

import java.time.LocalDate;

import org.mapstruct.Mapper;

import com.uisrael.clinicaSanGabriel.dominio.entidades.Area;
import com.uisrael.clinicaSanGabriel.dominio.entidades.Equipo;
import com.uisrael.clinicaSanGabriel.presentacion.dto.request.EquipoRequestDto;
import com.uisrael.clinicaSanGabriel.presentacion.dto.response.EquipoResponseDto;

/** Mapeador de presentacion DTO <-> Dominio para Equipo (MapStruct, cuerpo a mano). */
@Mapper(componentModel = "spring")
public interface IEquipoDtoMapper {

    default Equipo toDomain(EquipoRequestDto dto) {
        if (dto == null) {
            return null;
        }
        return Equipo.builder()
                .codigo(dto.getCodigo())
                .nombre(dto.getNombre())
                .marca(dto.getMarca())
                .modelo(dto.getModelo())
                .numeroSerie(dto.getNumeroSerie())
                .estado(dto.getEstado())
                .frecuenciaMantenimientoDias(dto.getFrecuenciaMantenimientoDias())
                .fechaProximoMantenimiento(dto.getFechaProximoMantenimiento())
                .area(dto.getAreaId() == null ? null
                        : Area.builder().id(dto.getAreaId()).build())
                .build();
    }

    default EquipoResponseDto toResponseDto(Equipo e) {
        if (e == null) {
            return null;
        }
        return EquipoResponseDto.builder()
                .id(e.getId())
                .codigo(e.getCodigo())
                .nombre(e.getNombre())
                .marca(e.getMarca())
                .modelo(e.getModelo())
                .numeroSerie(e.getNumeroSerie())
                .estado(e.getEstado())
                .frecuenciaMantenimientoDias(e.getFrecuenciaMantenimientoDias())
                .fechaProximoMantenimiento(e.getFechaProximoMantenimiento())
                .areaId(e.getArea() == null ? null : e.getArea().getId())
                .areaNombre(e.getArea() == null ? null : e.getArea().getNombre())
                .mantenimientoVencido(e.estaMantenimientoVencido(LocalDate.now()))
                .build();
    }
}
