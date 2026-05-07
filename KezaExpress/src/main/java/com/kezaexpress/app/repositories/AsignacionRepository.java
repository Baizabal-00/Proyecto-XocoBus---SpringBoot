package com.kezaexpress.app.repositories;

import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.kezaexpress.app.entities.Asignacion;

@Repository
public interface AsignacionRepository extends JpaRepository<Asignacion, Integer> {
	
	Optional<Asignacion> findByConductorIdConductorAndActivoTrue(Integer idConductor);

}
