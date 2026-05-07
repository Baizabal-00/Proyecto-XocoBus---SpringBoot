package com.kezaexpress.app.services;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.kezaexpress.app.Interfaces.ServiceInterface;
import com.kezaexpress.app.entities.Conductor;
import com.kezaexpress.app.entities.Pasajero;
import com.kezaexpress.app.repositories.ConductorRepository;

import jakarta.persistence.EntityNotFoundException;

@Service
public class ConductorService implements ServiceInterface<Conductor, Integer> {
	
	@Autowired
	private ConductorRepository conductorRepo;

	@Override
	public Conductor create(Conductor entity) {
		return conductorRepo.save(entity);
	}

	@Override
	public List<Conductor> read() {
		return conductorRepo.findAll();
	}

	@Override
	public Conductor update(Integer id, Conductor entity) {
		// TODO Auto-generated method stub
		return null;
	}

	@Override
	public void delete(Integer id) {
		buscarPorId(id);
		conductorRepo.deleteById(id);
		
	}

	@Override
	public Conductor buscarPorId(Integer id) {
		return conductorRepo.findById(id)
				.orElseThrow(() -> new EntityNotFoundException("No se encotro al conductor con el ID: " + id));
	}
	
	public Conductor logInConductor(String correo, String contrasena) {
		return conductorRepo.findByCorreoConductorAndContrasenaConductor(correo, contrasena)
				.orElseThrow(()-> new EntityNotFoundException("No se encontro al conductor"));
	}
	
	public Conductor getCondutorById(Integer idConductor) {
		return conductorRepo.getReferenceById(idConductor);
	}

}
