package com.kezaexpress.app.services;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.kezaexpress.app.entities.Pasajero;
import com.kezaexpress.app.repositories.PasajeroRepository;

import jakarta.persistence.EntityNotFoundException;

@Service
public class PasajeroService {
	
	@Autowired
	private PasajeroRepository pasaRepo;
	
	public Pasajero savePasajero(Pasajero pasajero) {
		return pasaRepo.save(pasajero);
	}
	
	public List<Pasajero> getPasajero(){
		return pasaRepo.findAll();
	}
	
	public Pasajero getPasajeroById(Integer idPasajero) {
		return pasaRepo.getReferenceById(idPasajero);
	}
	
	public Pasajero buscarPasajero(Integer idPasajero) {
		return pasaRepo.findById(idPasajero)
				.orElseThrow(()-> new EntityNotFoundException("No se encontro al pasajero con el ID:" + idPasajero));
	}
	
	public Pasajero logInPasajero(String correo, String contrasena) {
		return pasaRepo.findByCorreoPasajeroAndContrasenaPasajero(correo, contrasena)
				.orElseThrow(()-> new EntityNotFoundException("No se encontro al pasajero"));
	}

}
