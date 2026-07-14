package com.uisrael.clinicaSanGabriel.presentacion.controladores;

import java.util.List;
import java.util.stream.Collectors;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import com.uisrael.clinicaSanGabriel.aplicacion.casosuso.entrada.GestionarAreaCasoUso;
import com.uisrael.clinicaSanGabriel.presentacion.dto.request.AreaRequestDto;
import com.uisrael.clinicaSanGabriel.presentacion.dto.response.AreaResponseDto;
import com.uisrael.clinicaSanGabriel.presentacion.mapeadores.IAreaDtoMapper;

@RestController
@RequestMapping("/api/areas")
public class AreaControlador {

    private final GestionarAreaCasoUso casoUso;
    private final IAreaDtoMapper mapper;

    public AreaControlador(GestionarAreaCasoUso casoUso, IAreaDtoMapper mapper) {
        this.casoUso = casoUso;
        this.mapper = mapper;
    }

    @PostMapping
    public ResponseEntity<AreaResponseDto> crear(@RequestBody AreaRequestDto dto) {
        var creada = casoUso.crear(mapper.toDomain(dto));
        return ResponseEntity.status(HttpStatus.CREATED).body(mapper.toResponseDto(creada));
    }

    @GetMapping
    public ResponseEntity<List<AreaResponseDto>> listar() {
        return ResponseEntity.ok(casoUso.listar().stream().map(mapper::toResponseDto).collect(Collectors.toList()));
    }

    @GetMapping("/{id}")
    public ResponseEntity<AreaResponseDto> obtener(@PathVariable Long id) {
        return ResponseEntity.ok(mapper.toResponseDto(casoUso.obtener(id)));
    }

    @PutMapping("/{id}")
    public ResponseEntity<AreaResponseDto> actualizar(@PathVariable Long id, @RequestBody AreaRequestDto dto) {
        return ResponseEntity.ok(mapper.toResponseDto(casoUso.actualizar(id, mapper.toDomain(dto))));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> eliminar(@PathVariable Long id) {
        casoUso.eliminar(id);
        return ResponseEntity.noContent().build();
    }
}
