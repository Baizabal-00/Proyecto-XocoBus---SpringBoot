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

import com.kezaexpress.app.entities.Ruta;
import com.kezaexpress.app.services.RutaService;

@RestController
@RequestMapping("/Ruta")
public class RutaController {
	
	@Autowired
	private RutaService rutaService;
	
	@PostMapping
	public ResponseEntity<Ruta> createRuta(@RequestBody Ruta ruta){
		return new ResponseEntity<Ruta>(rutaService.saveRuta(ruta), HttpStatus.CREATED);
	}
	
	@GetMapping
	public ResponseEntity<List<Ruta>> readRutas(){
		List<Ruta> rutas = rutaService.getRutas();
		
		if(rutas.isEmpty()) {
			return new ResponseEntity<>(HttpStatus.NO_CONTENT);
		}
		
		return new ResponseEntity<List<Ruta>>(rutas, HttpStatus.OK);
	}
	
	@DeleteMapping
	public ResponseEntity<Void> deleteRutabyID(@RequestParam(name = "idRuta", required = true)Integer idRuta){
		rutaService.deleteRutaById(idRuta);
		return new ResponseEntity<>(HttpStatus.NO_CONTENT);
	}
}
