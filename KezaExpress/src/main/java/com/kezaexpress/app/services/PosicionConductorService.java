package com.kezaexpress.app.services;

import java.math.BigDecimal;
import java.util.List;
import java.util.stream.Collectors;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.kezaexpress.app.Interfaces.ServiceInterface;
import com.kezaexpress.app.dtos.PosicionConductorDTO;
import com.kezaexpress.app.dtos.PosicionPasajeroDTO;
import com.kezaexpress.app.entities.Conductor;
import com.kezaexpress.app.entities.Pasajero;
import com.kezaexpress.app.entities.PosicionConductor;
import com.kezaexpress.app.entities.PosicionPasajero;
import com.kezaexpress.app.repositories.ConductorRepository;
import com.kezaexpress.app.repositories.PosicionConductorRepository;

import jakarta.transaction.Transactional;

@Service
public class PosicionConductorService implements ServiceInterface<PosicionConductor, Integer>{
	
	@Autowired
	private PosicionConductorRepository posiConRepo;
	@Autowired
	private ConductorRepository conRepo;

	@Override
	public PosicionConductor create(PosicionConductor entity) {
		return posiConRepo.save(entity);
	}

	@Override
	public List<PosicionConductor> read() {
		List<PosicionConductor> posicionesConductor = posiConRepo.findAll();
		return posicionesConductor;
	}

	@Override
	public PosicionConductor update(Integer id, PosicionConductor entity) {
		return null;
	}

	@Override
	public void delete(Integer id) {
		
	}

	@Override
	public PosicionConductor buscarPorId(Integer id) {
		return null;
	}
	
	
	private PosicionConductorDTO mapearDTO(PosicionConductor entity) {
		PosicionConductorDTO PPDTO = new PosicionConductorDTO();
		PPDTO.setIdPosicionConductor(entity.getIdPosicionConductor());
		PPDTO.setIdConductor(entity.getConductor().getIdConductor());
		PPDTO.setDireccion(entity.getDireccionConductor().toString());
		PPDTO.setLatitud(entity.getLatitud().doubleValue());
		PPDTO.setLongitud(entity.getLongitu().doubleValue());
		return PPDTO;
	}
	
	public List<PosicionConductorDTO> posicionesConductor(){
		List<PosicionConductor> listaPosiciones = posiConRepo.findAll();
	
		return listaPosiciones.stream().map(this::mapearDTO)
				.collect(Collectors.toList());
	}
	
	@Transactional
	public PosicionConductorDTO guardarPosicion(PosicionConductorDTO dto) {
		PosicionConductor nuevaPoscion = new PosicionConductor();
		Conductor conductor = conRepo.getReferenceById(dto.getIdConductor());
		nuevaPoscion.setConductor(conductor);
		nuevaPoscion.setDireccionConductor(dto.getDireccion());
		nuevaPoscion.setLongitu(new BigDecimal(dto.getLongitud()));
		nuevaPoscion.setLatitud(new BigDecimal(dto.getLatitud()));
		posiConRepo.save(nuevaPoscion);
		return dto;
	}

}
