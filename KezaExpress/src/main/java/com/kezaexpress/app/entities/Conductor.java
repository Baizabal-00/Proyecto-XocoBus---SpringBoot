package com.kezaexpress.app.entities;

import java.util.List;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.OneToMany;
import jakarta.persistence.Table;

@Entity
@Table(name = "conductor")
public class Conductor {
	
	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	@Column(name = "id_conductor")
	private Integer idConductor;
	@Column(name = "nombre_conductor")
	private String nombreConductor;
	@Column(name = "apellidos_conductor")
	private String apellidosConductor;
	@Column(name = "correo_conductor")
	private String correoConductor;
	@Column(name = "contrasena_conductor")
	private String contrasenaConductor;
	@OneToMany(mappedBy = "conductor")
	private List<Asignacion> asignaciones;
	
	public Integer getIdConductor() {
		return idConductor;
	}
	public void setIdConductor(Integer idConductor) {
		this.idConductor = idConductor;
	}
	public String getNombreConductor() {
		return nombreConductor;
	}
	public void setNombreConductor(String nombreConductor) {
		this.nombreConductor = nombreConductor;
	}
	public String getApellidosConductor() {
		return apellidosConductor;
	}
	public void setApellidosCondutor(String apellidosConductor) {
		this.apellidosConductor = apellidosConductor;
	}
	public String getCorreoConductor() {
		return correoConductor;
	}
	public void setCorreoConductor(String correoConductor) {
		this.correoConductor = correoConductor;
	}
	public String getContrasenaConductor() {
		return contrasenaConductor;
	}
	public void setContrasenaConductor(String contrasenaConductor) {
		this.contrasenaConductor = contrasenaConductor;
	}
	public List<Asignacion> getAsignaciones() {
		return asignaciones;
	}
	public void setAsignaciones(List<Asignacion> asignaciones) {
		this.asignaciones = asignaciones;
	}
	
	
}
