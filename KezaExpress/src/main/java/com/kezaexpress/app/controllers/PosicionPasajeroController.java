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

import com.kezaexpress.app.dtos.PosicionPasajeroDTO;
import com.kezaexpress.app.entities.PosicionPasajero;
import com.kezaexpress.app.services.PosicionPasajeroService;

@RestController
@RequestMapping("/PosicionPasajero")
public class PosicionPasajeroController {
	
	@Autowired
	private PosicionPasajeroService posiService;
	
	@PostMapping
	public ResponseEntity<PosicionPasajeroDTO> createPosicionPasajero(@RequestBody PosicionPasajeroDTO posicionPasajeroDTO){
		return new ResponseEntity<PosicionPasajeroDTO>(posiService.guardarPosicion(posicionPasajeroDTO), HttpStatus.CREATED);
	}
	
	@GetMapping
    public ResponseEntity<List<PosicionPasajeroDTO>> obtenerPosiciones() {
        List<PosicionPasajeroDTO> posiciones = posiService.posicionesPasajero();
        return ResponseEntity.ok(posiciones); 
    }
	

}
