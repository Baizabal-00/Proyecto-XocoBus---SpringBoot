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
@Table(name = "posicion_pasajero")
public class PosicionPasajero {
	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	@Column(name = "id_posicion_pasajero")
	private Integer idPosicionPasajero;
	@ManyToOne
	@JoinColumn(name = "id_pasajero", referencedColumnName = "id_pasajero", nullable = false )
	private Pasajero pasajero;
	@Column(name = "direccion_pasajero")
	private String direccionPasajero;
	@Column(name = "latitud_pasajero", precision = 10, scale = 8, nullable = false)
	private BigDecimal latitud;
	@Column(name = "longitud_pasajero", precision = 10, scale = 8, nullable = false)
	private BigDecimal longitud;
	
	public Integer getIdPosicionPasajero() {
		return idPosicionPasajero;
	}
	public void setIdPosicionPasajero(Integer idPosicionPasajero) {
		this.idPosicionPasajero = idPosicionPasajero;
	}
	public Pasajero getpasajero() {
		return pasajero;
	}
	public void setpasajero(Pasajero pasajero) {
		this.pasajero = pasajero;
	}
	public String getDireccionPasajero() {
		return direccionPasajero;
	}
	public void setDireccionPasajero(String direccionPasajero) {
		this.direccionPasajero = direccionPasajero;
	}
	public BigDecimal getLatitud() {
		return latitud;
	}
	public void setLatitud(BigDecimal latitud) {
		this.latitud = latitud;
	}
	public BigDecimal getLongitud() {
		return longitud;
	}
	public void setLongitu(BigDecimal longitu) {
		this.longitud = longitu;
	}
	
}
