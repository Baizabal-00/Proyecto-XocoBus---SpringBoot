package com.kezaexpress.app.entities;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;

@Entity
@Table(name = "pasajero")
public class Pasajero {
	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	@Column(name = "id_pasajero")
	private Integer idPasajero;
	@Column(name = "nombre_pasajero")
	private String nombrePasajero;
	@Column(name = "apellidos_pasajero")
	private String apellidosPasajero;
	@Column(name = "correo_pasajero")
	private String correoPasajero;
	@Column(name = "contrasena_pasajero")
	private String contrasenaPasajero;
	
	public Integer getIdPasajero() {
		return idPasajero;
	}
	public void setIdPasajero(Integer idPasajero) {
		this.idPasajero = idPasajero;
	}
	public String getNombrePasajero() {
		return nombrePasajero;
	}
	public void setNombrePasajero(String nombrePasajero) {
		this.nombrePasajero = nombrePasajero;
	}
	public String getApellidosPasajero() {
		return apellidosPasajero;
	}
	public void setApellidosPasajero(String apellidosPasajero) {
		this.apellidosPasajero = apellidosPasajero;
	}
	public String getCorreoPasajero() {
		return correoPasajero;
	}
	public void setCorreoPasajero(String correoPasajero) {
		this.correoPasajero = correoPasajero;
	}
	public String getContrasenaPasajero() {
		return contrasenaPasajero;
	}
	public void setContrasemaPasajero(String contrasenaPasajero) {
		this.contrasenaPasajero = contrasenaPasajero;
	}
	
	
}
