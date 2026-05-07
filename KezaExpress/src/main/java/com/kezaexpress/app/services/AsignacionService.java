package com.kezaexpress.app.services;

import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import com.kezaexpress.app.entities.Asignacion;
import com.kezaexpress.app.repositories.AsignacionRepository;

import jakarta.persistence.EntityNotFoundException;
import jakarta.transaction.Transactional;

@Service
public class AsignacionService {
	
	@Autowired
	private AsignacionRepository asRepo;
    
	@Transactional
	public Asignacion saveAsignacion(Asignacion asignacion) {
		Integer idConductor = asignacion.getConductor().getIdConductor();
		Optional<Asignacion> asignacionPrevia = asRepo.findByConductorIdConductorAndActivoTrue(idConductor);
		if(asignacionPrevia.isPresent()) {
			Asignacion anterior = asignacionPrevia.get();
			anterior.setActivo(false);
			asRepo.save(anterior);
		}
		asignacion.setActivo(true);
		return asRepo.save(asignacion);
	}
	
	public List<Asignacion> getAsignaciones(){
		return asRepo.findAll();
	}
	
	public void deleteAsignacionById(Integer idAsignacion) {
		buscarAsignacion(idAsignacion);
		asRepo.deleteById(idAsignacion);
	}
	
	private Asignacion buscarAsignacion(Integer idAsignacion) {
		return asRepo.findById(idAsignacion)
				.orElseThrow(() -> new EntityNotFoundException("No se encontro la asignacion con el ID: " + idAsignacion));
	}

}
