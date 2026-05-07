package com.kezaexpress.app.dtos;

public class PosicionPasajeroDTO {
	
	private Integer idPosicionPasajero;
	private Integer idPasajero;
	private String direccion;
	private Double latitud;
	private Double longitud;
	
	public PosicionPasajeroDTO() {}
	
	public Integer getIdPosicionPasajero() {
		return idPosicionPasajero;
	}
	public void setIdPosicionPasajero(Integer idPosicionPasajero) {
		this.idPosicionPasajero = idPosicionPasajero;
	}
	public Integer getIdPasajero() {
		return idPasajero;
	}
	public void setIdPasajero(Integer idPasajero) {
		this.idPasajero = idPasajero;
	}
	public String getDireccion() {
		return direccion;
	}
	public void setDireccion(String direccion) {
		this.direccion = direccion;
	}
	public Double getLatitud() {
		return latitud;
	}
	public void setLatitud(Double latitud) {
		this.latitud = latitud;
	}
	public Double getLongitud() {
		return longitud;
	}
	public void setLongitud(Double longitud) {
		this.longitud = longitud;
	}
	
	

}
