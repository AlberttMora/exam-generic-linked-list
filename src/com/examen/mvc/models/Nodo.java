package com.examen.mvc.models;

public class Nodo<T> {

	private Nodo<T> anterior, siguiente;
	private T dato;

	public Nodo(T dato) {
		this.anterior = null;
		this.siguiente = null;
		this.dato = dato;
	}

	public Nodo<T> getAnterior() {
		return anterior;
	}

	public void setAnterior(Nodo<T> anterior) {
		this.anterior = anterior;
	}

	public Nodo<T> getSiguiente() {
		return siguiente;
	}

	public void setSiguiente(Nodo<T> siguiente) {
		this.siguiente = siguiente;
	}

	public T getDato() {
		return dato;
	}

	public void setDato(T dato) {
		this.dato = dato;
	}

}
