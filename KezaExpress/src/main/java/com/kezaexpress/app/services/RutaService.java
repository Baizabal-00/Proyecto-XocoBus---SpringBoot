package com.kezaexpress.app.services;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.kezaexpress.app.entities.Ruta;
import com.kezaexpress.app.repositories.RutaRepository;

import jakarta.persistence.EntityNotFoundException;

@Service
public class RutaService {
	@Autowired
	private RutaRepository rutaRepo;
	
	public Ruta saveRuta(Ruta ruta) {
		return rutaRepo.save(ruta);
	}
	
	public List<Ruta> getRutas(){
		return rutaRepo.findAll();
	}
	
	public Ruta getRutaById(Integer idRuta) {
		return buscarRuta(idRuta);
	}
	
	public void deleteRuta(Ruta ruta) {
		rutaRepo.delete(ruta);
	}
	
	public void deleteRutaById(Integer idRuta) {
		buscarRuta(idRuta);
		rutaRepo.deleteById(idRuta);
	}
	
	private Ruta buscarRuta(Integer idRuta) {
		return rutaRepo.findById(idRuta)
				.orElseThrow(() -> new EntityNotFoundException("No se encontro la ruta con el ID: " + idRuta));
	}
	

}
