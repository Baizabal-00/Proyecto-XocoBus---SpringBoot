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

import com.kezaexpress.app.entities.Asignacion;
import com.kezaexpress.app.services.AsignacionService;

@RestController
@RequestMapping("/Asignacion")
public class AsignacionController {
	
	@Autowired
	private AsignacionService asService;
	
	@PostMapping
	public ResponseEntity<Asignacion> createAsignacion(@RequestBody Asignacion asignacion){
		return new ResponseEntity<Asignacion>(asService.saveAsignacion(asignacion), HttpStatus.CREATED);
	}
	
	@GetMapping
	public ResponseEntity<List<Asignacion>> readAsignaciones(){
		List<Asignacion> asignaciones = asService.getAsignaciones();
		if(asignaciones.isEmpty()) {
			return new ResponseEntity<>(HttpStatus.NO_CONTENT);
		}
		return new ResponseEntity<List<Asignacion>>(asignaciones, HttpStatus.OK);
	}
	
	@DeleteMapping("/{idAsignacion}")
	public ResponseEntity<Void> deleteAsignacionById(@PathVariable Integer idAsignacion){
		asService.deleteAsignacionById(idAsignacion);
		return ResponseEntity.noContent().build();
	}
}
