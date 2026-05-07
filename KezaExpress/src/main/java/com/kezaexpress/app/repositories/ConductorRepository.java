package com.kezaexpress.app.repositories;

import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.kezaexpress.app.entities.Conductor;

@Repository
public interface ConductorRepository extends JpaRepository<Conductor, Integer> {
	
	Optional<Conductor> findByCorreoConductorAndContrasenaConductor(String correoConductor, String contrasenaConductor);
	

}
