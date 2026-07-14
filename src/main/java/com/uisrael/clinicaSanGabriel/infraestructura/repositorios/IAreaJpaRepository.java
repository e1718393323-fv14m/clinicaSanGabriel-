package com.uisrael.clinicaSanGabriel.infraestructura.repositorios;

import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.uisrael.clinicaSanGabriel.infraestructura.persistencia.jpa.AreaEntity;

@Repository
public interface IAreaJpaRepository extends JpaRepository<AreaEntity, Long> {
    Optional<AreaEntity> findByNombre(String nombre);
    boolean existsByNombre(String nombre);
}
