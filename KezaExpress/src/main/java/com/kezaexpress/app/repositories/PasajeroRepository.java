package com.kezaexpress.app.repositories;

import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.kezaexpress.app.entities.Pasajero;

@Repository
public interface PasajeroRepository extends JpaRepository<Pasajero, Integer> {
	
	Optional<Pasajero> findByCorreoPasajeroAndContrasenaPasajero(String correoPasajero, String contrasenaPasajero);

}
