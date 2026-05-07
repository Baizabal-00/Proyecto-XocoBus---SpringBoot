package com.kezaexpress.app.services;

import java.math.BigDecimal;
import java.util.List;
import java.util.stream.Collectors;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.kezaexpress.app.Interfaces.ServiceInterface;
import com.kezaexpress.app.dtos.PosicionPasajeroDTO;
import com.kezaexpress.app.entities.Pasajero;
import com.kezaexpress.app.entities.PosicionPasajero;
import com.kezaexpress.app.repositories.PasajeroRepository;
import com.kezaexpress.app.repositories.PosicionPasajeroRepository;

import jakarta.persistence.EntityNotFoundException;
import jakarta.transaction.Transactional;

@Service
public class PosicionPasajeroService implements ServiceInterface<PosicionPasajero, Integer>{
	
	@Autowired
	private PosicionPasajeroRepository posicionRepo;
	
	@Autowired
	private PasajeroRepository pasaRepo;

	@Override
	public PosicionPasajero create(PosicionPasajero entity) {
		return posicionRepo.save(entity);
	}

	@Override
	public List<PosicionPasajero> read() {
		return posicionRepo.findAll();
	}

	@Override
	public PosicionPasajero update(Integer id, PosicionPasajero entity) {
		return null;
	}

	@Override
	public void delete(Integer id) {
		posicionRepo.delete(buscarPorId(id));
	}

	@Override
	public PosicionPasajero buscarPorId(Integer id) {
		return posicionRepo.findById(id)
				.orElseThrow(()-> new EntityNotFoundException("No se encontro la posicion del pasajero: id posicon:" + id));
	}
	
	private PosicionPasajeroDTO mapearDTO(PosicionPasajero entity) {
		PosicionPasajeroDTO PPDTO = new PosicionPasajeroDTO();
		
		PPDTO.setIdPosicionPasajero(entity.getIdPosicionPasajero());
		PPDTO.setIdPasajero(entity.getpasajero().getIdPasajero());
		PPDTO.setDireccion(entity.getDireccionPasajero());
		PPDTO.setLatitud(entity.getLatitud().doubleValue());
		PPDTO.setLongitud(entity.getLongitud().doubleValue());
		return PPDTO;
	}
	
	public List<PosicionPasajeroDTO> posicionesPasajero(){
		List<PosicionPasajero> listaPosiciones = posicionRepo.findAll();
	
		return listaPosiciones.stream().map(this::mapearDTO)
				.collect(Collectors.toList());
	}
	
	@Transactional
	public PosicionPasajeroDTO guardarPosicion(PosicionPasajeroDTO dto) {
		PosicionPasajero nuevaPoscion = new PosicionPasajero();
		Pasajero pasajero = pasaRepo.getReferenceById(dto.getIdPasajero());
		nuevaPoscion.setpasajero(pasajero);
		nuevaPoscion.setDireccionPasajero(dto.getDireccion());
		nuevaPoscion.setLongitu(new BigDecimal(dto.getLongitud()));
		nuevaPoscion.setLatitud(new BigDecimal(dto.getLatitud()));
		posicionRepo.save(nuevaPoscion);
		return dto;
	}
	

}
