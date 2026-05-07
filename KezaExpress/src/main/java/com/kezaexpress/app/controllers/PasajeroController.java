package com.kezaexpress.app.controllers;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.kezaexpress.app.entities.Pasajero;
import com.kezaexpress.app.services.PasajeroService;

@RestController
@RequestMapping("/Pasajero")
public class PasajeroController {
	
	@Autowired
	private PasajeroService pasaService;
	
	@PostMapping()
	public ResponseEntity<Pasajero> createPasajero(@RequestBody Pasajero pasajero){
		return new ResponseEntity<Pasajero>(pasaService.savePasajero(pasajero), HttpStatus.CREATED);
	}
	
	@PostMapping("/LogIn")
	public ResponseEntity<Pasajero> logPasajero(@RequestBody Pasajero pasajero){
		Pasajero pasajeroAutenticado = pasaService.logInPasajero(
	        pasajero.getCorreoPasajero(), 
	        pasajero.getContrasenaPasajero()
	    );
	    
	    if (pasajeroAutenticado != null) {
	        return new ResponseEntity<>(pasajeroAutenticado, HttpStatus.OK);
	    } else {
	        return new ResponseEntity<>(HttpStatus.UNAUTHORIZED);
	    }
	}
	
	@GetMapping
	public ResponseEntity<List<Pasajero>> readPasajeros(){
		return new ResponseEntity<List<Pasajero>>(pasaService.getPasajero(), HttpStatus.OK);
	}

}
