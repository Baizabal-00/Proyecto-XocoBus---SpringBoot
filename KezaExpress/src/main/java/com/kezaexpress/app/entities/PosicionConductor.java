package com.kezaexpress.app.entities;

import java.math.BigDecimal;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.Table;

@Entity
@Table(name = "posicion_conductor")
public class PosicionConductor {
	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	@Column(name = "id_posicion_conductor")
	private Integer idPosicionConductor;
	@ManyToOne
	@JoinColumn(name = "id_conductor", referencedColumnName = "id_conductor")
	private Conductor conductor;
	@Column(name = "direccion_conductor")
	private String direccionConductor;
	@Column(name = "latitud_conductor", precision = 10, scale = 8, nullable = false)
	private BigDecimal latitud;
	@Column(name = "longitud_conductor", precision = 11, scale = 8, nullable = false)
	private BigDecimal longitud;
	
	public Integer getIdPosicionConductor() {
		return idPosicionConductor;
	}
	public void setIdPosicionConductor(Integer idPosicionPasajero) {
		this.idPosicionConductor = idPosicionPasajero;
	}
	public Conductor getConductor() {
		return conductor;
	}
	public void setConductor(Conductor conductor) {
		this.conductor = conductor;
	}
	public String getDireccionConductor() {
		return direccionConductor;
	}
	public void setDireccionConductor(String direccionConductor) {
		this.direccionConductor = direccionConductor;
	}
	public BigDecimal getLatitud() {
		return latitud;
	}
	public void setLatitud(BigDecimal latitud) {
		this.latitud = latitud;
	}
	public BigDecimal getLongitu() {
		return longitud;
	}
	public void setLongitu(BigDecimal longitud) {
		this.longitud = longitud;
	}
	
	
	
	
}
