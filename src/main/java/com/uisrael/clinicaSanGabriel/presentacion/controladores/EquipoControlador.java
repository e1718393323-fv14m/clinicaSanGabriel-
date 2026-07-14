package com.uisrael.clinicaSanGabriel.presentacion.controladores;

import java.util.List;
import java.util.stream.Collectors;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import com.uisrael.clinicaSanGabriel.aplicacion.casosuso.entrada.GestionarEquipoCasoUso;
import com.uisrael.clinicaSanGabriel.presentacion.dto.request.EquipoRequestDto;
import com.uisrael.clinicaSanGabriel.presentacion.dto.response.EquipoResponseDto;
import com.uisrael.clinicaSanGabriel.presentacion.mapeadores.IEquipoDtoMapper;

@RestController
@RequestMapping("/api/equipos")
public class EquipoControlador {

    private final GestionarEquipoCasoUso casoUso;
    private final IEquipoDtoMapper mapper;

    public EquipoControlador(GestionarEquipoCasoUso casoUso, IEquipoDtoMapper mapper) {
        this.casoUso = casoUso;
        this.mapper = mapper;
    }

    @PostMapping
    public ResponseEntity<EquipoResponseDto> registrar(@RequestBody EquipoRequestDto dto) {
        var creado = casoUso.registrar(mapper.toDomain(dto));
        return ResponseEntity.status(HttpStatus.CREATED).body(mapper.toResponseDto(creado));
    }

    @GetMapping
    public ResponseEntity<List<EquipoResponseDto>> listar() {
        return ResponseEntity.ok(casoUso.listar().stream().map(mapper::toResponseDto).collect(Collectors.toList()));
    }

    @GetMapping("/{id}")
    public ResponseEntity<EquipoResponseDto> obtener(@PathVariable Long id) {
        return ResponseEntity.ok(mapper.toResponseDto(casoUso.obtener(id)));
    }

    @PutMapping("/{id}")
    public ResponseEntity<EquipoResponseDto> actualizar(@PathVariable Long id, @RequestBody EquipoRequestDto dto) {
        return ResponseEntity.ok(mapper.toResponseDto(casoUso.actualizar(id, mapper.toDomain(dto))));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> eliminar(@PathVariable Long id) {
        casoUso.eliminar(id);
        return ResponseEntity.noContent().build();
    }

    // Consulta JPQL: equipos con mantenimiento vencido
    @GetMapping("/vencidos")
    public ResponseEntity<List<EquipoResponseDto>> vencidos() {
        return ResponseEntity.ok(casoUso.listarConMantenimientoVencido().stream()
                .map(mapper::toResponseDto).collect(Collectors.toList()));
    }

    // Consulta JPQL: equipos por area  (GET /api/equipos/por-area?areaId=1)
    @GetMapping("/por-area")
    public ResponseEntity<List<EquipoResponseDto>> porArea(@RequestParam Long areaId) {
        return ResponseEntity.ok(casoUso.listarPorArea(areaId).stream()
                .map(mapper::toResponseDto).collect(Collectors.toList()));
    }
}
