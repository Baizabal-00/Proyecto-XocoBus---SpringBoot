package com.kezaexpress.app.controllers;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.kezaexpress.app.entities.Vehiculo;
import com.kezaexpress.app.services.VehiculoService;

@RestController
@RequestMapping("/Vehiculo")
public class VehiculoController {
	
	@Autowired
	private VehiculoService vehiculoService;
	
	@PostMapping
	public ResponseEntity<Vehiculo> createVehiculo(@RequestBody Vehiculo vehiculo){
		return new ResponseEntity<Vehiculo>(vehiculoService.saveVehiculo(vehiculo), HttpStatus.CREATED);
	}
	
	@GetMapping
	public ResponseEntity<List<Vehiculo>> readVehiculos(){
		List<Vehiculo> vehiculos = vehiculoService.getVehiculos();
		if(vehiculos.isEmpty()) {
			return new ResponseEntity<>(HttpStatus.NO_CONTENT);
		}
		return new ResponseEntity<List<Vehiculo>>(vehiculos, HttpStatus.OK);
	}
	
	@DeleteMapping("/{idVehiculo}")
	public ResponseEntity<Void> deleteVehiculoById(@PathVariable Integer idVehiculo ){
		vehiculoService.deleteVehiculoById(idVehiculo);
		return ResponseEntity.noContent().build();
	}
	

}
