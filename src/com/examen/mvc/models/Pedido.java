package com.examen.mvc.models;

public class Pedido {

	private static int contador = 1;

	private int id;
	private Solicitante solicitante;
	private Lista<Juguete> juguetes;

	public Pedido(Solicitante solicitante, Lista<Juguete> juguetes) {
		this.id = contador++;
		this.solicitante = solicitante;
		this.juguetes = juguetes;
	}

	public static int getContador() {
		return contador;
	}

	public static void setContador(int contador) {
		Pedido.contador = contador;
	}

	public int getId() {
		return id;
	}

	public void setId(int id) {
		this.id = id;
	}

	public Solicitante getSolicitante() {
		return solicitante;
	}

	public void setSolicitante(Solicitante solicitante) {
		this.solicitante = solicitante;
	}

	public Lista<Juguete> getJuguetes() {
		return juguetes;
	}

	public void setJuguetes(Lista<Juguete> juguetes) {
		this.juguetes = juguetes;
	}

	public String getEntrega() {
		if (solicitante.getComportamiento())
			return "REGALO";
		else
			return "CARBÓN";
	}

	public String getGenero() {
		if (solicitante.getGenero() == 'm' || solicitante.getGenero() == 'M')
			return "Niño";
		else
			return "Niña";
	}

	public String getComportamiento() {
		if (solicitante.getComportamiento())
			return "Se portó bien :)";
		else
			return "Se portó mal :(";
	}

	public double getPesoFinal() {
		double peso = 0;
		if (solicitante.getComportamiento() == true)
			peso = getPesoJuguetes();
		else
			peso = 5;
		return peso;
	}

	public double getPesoJuguetes() {
		return juguetes.sum(j -> j.getPeso());
	}

	@Override
	public String toString() {
		return "Pedido #" + id + "\n" + solicitante.getNombre() + " / " + getGenero() + " / " + getComportamiento()
				+ "\nJuguetes: \n" + juguetes.toString() + "Peso Final: " + getPesoFinal() + "kg"
				+ "\nEntrega final: " + getEntrega() + "\n\n---\n";
	}

}
