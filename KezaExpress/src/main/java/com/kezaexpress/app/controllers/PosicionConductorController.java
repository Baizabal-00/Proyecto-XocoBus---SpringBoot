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

import com.kezaexpress.app.dtos.PosicionConductorDTO;
import com.kezaexpress.app.entities.PosicionConductor;
import com.kezaexpress.app.services.PosicionConductorService;

@RestController
@RequestMapping("/PosicionConductor")
public class PosicionConductorController {
	
	@Autowired
	private PosicionConductorService posiConSer;
	
	@PostMapping
	public ResponseEntity<PosicionConductorDTO> createPosicionConductor(@RequestBody PosicionConductorDTO posicionConductor){
		return new ResponseEntity<PosicionConductorDTO>(posiConSer.guardarPosicion(posicionConductor), HttpStatus.ACCEPTED.CREATED);
	}
	
	@GetMapping
	public ResponseEntity<List<PosicionConductorDTO>> readPoscionConductor(){
		return new ResponseEntity<List<PosicionConductorDTO>>(posiConSer.posicionesConductor(), HttpStatus.OK);
	}

}
