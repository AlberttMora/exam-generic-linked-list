package com.examen.mvc.models;

import java.util.function.Predicate;
import java.util.function.ToDoubleFunction;
import java.util.function.ToIntFunction;

public class Lista<T> {

	private Nodo<T> primero, ultimo;

	public Lista() {
		primero = ultimo = null;
	}

	public boolean isEmpty() {
		return primero == null;
	}

	public void add(T dato) {
		Nodo<T> aux = ultimo;
		Nodo<T> nuevo = new Nodo<>(dato);

		if (isEmpty()) {
			primero = ultimo = nuevo;
		} else {
			ultimo.setSiguiente(nuevo);
			nuevo.setAnterior(ultimo);
			ultimo = aux.getSiguiente();
		}

	}

	public T find(Predicate<T> predicado) {
		Nodo<T> aux = primero;
		T item = null;

		while (aux != null) {
			if (predicado.test(aux.getDato())) {
				item = aux.getDato();
				break;
			}
			aux = aux.getSiguiente();
		}
		return item;
	}

	public Lista<T> filter(Predicate<T> predicado) {
		Nodo<T> aux = primero;
		Lista<T> filtrados = new Lista();

		while (aux != null) {
			if (predicado.test(aux.getDato())) {
				filtrados.add(aux.getDato());
			}
			aux = aux.getSiguiente();
		}
		return filtrados;
	}

	public int size() {
		Nodo<T> aux = primero;
		int size = 0;
		while (aux != null) {
			size++;
			aux = aux.getSiguiente();
		}
		return size;
	}

	public double sum(ToDoubleFunction<T> extractor) {
		Nodo<T> aux = primero;
		double total = 0;

		while (aux != null) {
			total += extractor.applyAsDouble(aux.getDato());
			aux = aux.getSiguiente();
		}
		return total;
	}

	public int sumInt(ToIntFunction<T> extractor) {
		Nodo<T> aux = primero;
		int total = 0;

		while (aux != null) {
			total += extractor.applyAsInt(aux.getDato());
			aux = aux.getSiguiente();
		}
		return total;
	}

	@Override
	public String toString() {
		String data = "";
		Nodo<T> aux = primero;

		while (aux != null) {
			data += aux.getDato() + "\n";
			aux = aux.getSiguiente();
		}
		return data;
	}

}
