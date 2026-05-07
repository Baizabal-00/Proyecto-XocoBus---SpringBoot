package com.kezaexpress.app.controllers;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.kezaexpress.app.entities.Conductor;
import com.kezaexpress.app.entities.Pasajero;

import com.kezaexpress.app.services.ConductorService;

@RestController
@RequestMapping("/Conductor")
public class CoductorController {
	
	@Autowired
	private ConductorService conductorService;
	
	@PostMapping
	public ResponseEntity<Conductor> createConductor(@RequestBody Conductor conductor){
		return new ResponseEntity<Conductor>(conductorService.create(conductor), HttpStatus.CREATED);		
	}
	
	@PostMapping("/LogIn")
	public ResponseEntity<Conductor> logConductor(@RequestBody Conductor conductor){
		Conductor conductorAutenticado = conductorService.logInConductor(
	        conductor.getCorreoConductor(),
	        conductor.getContrasenaConductor()
	    );
		
		if (conductorAutenticado != null) {
			return new ResponseEntity<>(conductorAutenticado, HttpStatus.OK);
	    } else {
	        return new ResponseEntity<>(HttpStatus.UNAUTHORIZED);
	    }
	}
	
	@GetMapping
	public ResponseEntity<List<Conductor>> readConductores(){
		List<Conductor> conductores = conductorService.read();
		if(conductores.isEmpty()) {
			return new ResponseEntity<>(HttpStatus.NO_CONTENT);
		}
		return new ResponseEntity<List<Conductor>>(conductorService.read(), HttpStatus.OK);
		
	}
	
	@DeleteMapping
	public ResponseEntity<Void> deleteConductorById(@RequestParam(name = "idConductor", required = true) Integer idConductor){
		conductorService.delete(idConductor);
		return new ResponseEntity<>(HttpStatus.NO_CONTENT);
	}
}
