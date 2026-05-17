package com.examen.mvc.models;

public class Juguete {

	private String nombre;
	private double peso;

	public Juguete(String nombre, double peso) {
		this.nombre = nombre;
		this.peso = peso;
	}

	public String getNombre() {
		return nombre;
	}

	public void setNombre(String nombre) {
		this.nombre = nombre;
	}

	public double getPeso() {
		return peso;
	}

	public void setPeso(double peso) {
		this.peso = peso;
	}

	@Override
	public String toString() {
		return "\t- " + nombre + " | " + peso + " kg";
	}

}
