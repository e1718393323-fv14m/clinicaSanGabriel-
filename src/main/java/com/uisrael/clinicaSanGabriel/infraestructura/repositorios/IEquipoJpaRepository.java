package com.uisrael.clinicaSanGabriel.infraestructura.repositorios;

import java.time.LocalDate;
import java.util.List;
import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import com.uisrael.clinicaSanGabriel.dominio.entidades.EstadoEquipo;
import com.uisrael.clinicaSanGabriel.infraestructura.persistencia.jpa.EquipoEntity;

@Repository
public interface IEquipoJpaRepository extends JpaRepository<EquipoEntity, Long> {

    Optional<EquipoEntity> findByCodigo(String codigo);
    boolean existsByCodigo(String codigo);

    @Query("SELECT e FROM EquipoEntity e WHERE e.fechaProximoMantenimiento < :fecha")
    List<EquipoEntity> buscarConMantenimientoVencido(@Param("fecha") LocalDate fecha);

    @Query("SELECT e FROM EquipoEntity e WHERE e.area.id = :areaId")
    List<EquipoEntity> buscarPorArea(@Param("areaId") Long areaId);

    @Query("SELECT e FROM EquipoEntity e WHERE LOWER(e.nombre) LIKE LOWER(CONCAT('%', :texto, '%'))")
    List<EquipoEntity> buscarPorNombre(@Param("texto") String texto);

    @Query("SELECT COUNT(e) FROM EquipoEntity e WHERE e.estado = :estado")
    long contarPorEstado(@Param("estado") EstadoEquipo estado);
}
