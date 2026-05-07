package com.kezaexpress.app.dtos;

public class PosicionConductorDTO {
	
	private Integer idPosicionConductor;
	private Integer idConductor;
	private String direccion;
	private Double latitud;
	private Double longitud;
	
	public PosicionConductorDTO() {}
	
	public Integer getIdPosicionConductor() {
		return idPosicionConductor;
	}
	public void setIdPosicionConductor(Integer idPosicionConductor) {
		this.idPosicionConductor = idPosicionConductor;
	}
	public Integer getIdConductor() {
		return idConductor;
	}
	public void setIdConductor(Integer idConductor) {
		this.idConductor = idConductor;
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
