package Dominio;

import java.time.LocalDate;

public class Platillos {
	
	private String nombre; //llave del hasMap
	private float precio;
	private LocalDate fechaRegistro;
	private boolean disponible;
	
	
	public Platillos(String nombre, float precio, LocalDate fechaRegistro, boolean disponible) {
		this.nombre = nombre;
		this.precio = precio;
		this.fechaRegistro = fechaRegistro;
		this.disponible = disponible;
	}


	@Override
	public String toString() {
		return "Platillos [nombre=" + nombre + ", precio=" + precio + ", fechaRegistro=" + fechaRegistro
				+ ", disponible=" + disponible + "]\n";
	}


	public String getNombre() {
		return nombre;
	}


	public void setNombre(String nombre) {
		this.nombre = nombre;
	}


	public float getPrecio() {
		return precio;
	}


	public void setPrecio(float precio) {
		this.precio = precio;
	}


	public LocalDate getFechaRegistro() {
		return fechaRegistro;
	}


	public void setFechaRegistro(LocalDate fechaRegistro) {
		this.fechaRegistro = fechaRegistro;
	}


	public boolean isDisponible() {
		return disponible;
	}


	public void setDisponible(boolean disponible) {
		this.disponible = disponible;
	}
	
	
	
}
