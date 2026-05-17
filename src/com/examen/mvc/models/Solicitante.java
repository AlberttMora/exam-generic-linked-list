package com.examen.mvc.models;

public class Solicitante {

	private String nombre;
	private char genero;
	private boolean comportamiento;

	public Solicitante(String nombre, char genero, boolean comportamiento) {
		this.nombre = nombre;
		this.genero = genero;
		this.comportamiento = comportamiento;
	}

	public String getNombre() {
		return nombre;
	}

	public void setNombre(String nombre) {
		this.nombre = nombre;
	}

	public char getGenero() {
		return genero;
	}

	public void setGenero(char genero) {
		this.genero = genero;
	}

	public boolean getComportamiento() {
		return comportamiento;
	}

	public void setComportamiento(boolean comportamiento) {
		this.comportamiento = comportamiento;
	}

	@Override
	public String toString() {
		return "Solicitante [nombre=" + nombre + ", genero=" + genero + ", comportamiento=" + comportamiento + "]";
	}

}
