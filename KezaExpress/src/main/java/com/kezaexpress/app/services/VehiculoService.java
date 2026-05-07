package com.kezaexpress.app.services;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.kezaexpress.app.entities.Vehiculo;
import com.kezaexpress.app.repositories.VehiculoRepository;

import jakarta.persistence.EntityNotFoundException;

@Service
public class VehiculoService {
	
	@Autowired
	private VehiculoRepository vehiculoRepo;
	
	public Vehiculo saveVehiculo(Vehiculo vehiculo) {
		return vehiculoRepo.save(vehiculo);
	}
	
	public List<Vehiculo> getVehiculos(){
		return vehiculoRepo.findAll();
	}
	
	public void deleteVehiculoById(Integer idVehiculo) {
		buscarVehiculo(idVehiculo);
		vehiculoRepo.deleteById(idVehiculo);		
	}
	
	private Vehiculo buscarVehiculo(Integer idVehiculo) {
		return vehiculoRepo.findById(idVehiculo)
				.orElseThrow(() -> new EntityNotFoundException("No se encontro el Vehiculo con el ID: " + idVehiculo));
	}

}
