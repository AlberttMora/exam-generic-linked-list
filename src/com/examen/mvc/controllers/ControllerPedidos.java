package com.examen.mvc.controllers;

import com.examen.mvc.models.Lista;
import com.examen.mvc.models.*;

public class ControllerPedidos {

	private Lista<Pedido> pedidos;

	public ControllerPedidos() {
		this.pedidos = new Lista();
		;
	}

	public void init() {
		Lista<Juguete> juguetesUno = new Lista();
		juguetesUno.add(new Juguete("Camión", 0.3));
		juguetesUno.add(new Juguete("Bola", 1));

		Solicitante solicitanteUno = new Solicitante("Juanito Pérez", 'm', true);
		Pedido pedidoUno = new Pedido(solicitanteUno, juguetesUno);

		Lista<Juguete> juguetesDos = new Lista();
		juguetesDos.add(new Juguete("Tablet", 0.5));
		juguetesDos.add(new Juguete("Cocinita", 2));

		Solicitante solicitanteDos = new Solicitante("Marianita Zamora", 'f', false);
		Pedido pedidoDos = new Pedido(solicitanteDos, juguetesDos);

		Lista<Juguete> juguetesTres = new Lista();
		juguetesTres.add(new Juguete("Muñeca", 0.7));
		juguetesTres.add(new Juguete("Libro didáctico", 0.8));

		Solicitante solicitanteTres = new Solicitante("Sofía Rodríguez", 'f', true);
		Pedido pedidoTres = new Pedido(solicitanteTres, juguetesTres);

		Lista<Juguete> juguetesCuatro = new Lista();
		juguetesCuatro.add(new Juguete("Carro remoto", 1.2));
		juguetesCuatro.add(new Juguete("Robot", 1.5));

		Solicitante solicitanteCuatro = new Solicitante("Carlos Méndez", 'm', false);
		Pedido pedidoCuatro = new Pedido(solicitanteCuatro, juguetesCuatro);

		pedidos.add(pedidoUno);
		pedidos.add(pedidoDos);
		pedidos.add(pedidoTres);
		pedidos.add(pedidoCuatro);

		System.out.print(pedidos.toString());
		System.out.println("*** JUGUETES APROBADOS: " + getAprobados() + "\n*** PESO TOTAL JUGUETES: " + getPesoTotalJuguetes()
				+ " kg\n*** PESO TOTAL CARBÓN: " + getPesoTotalCarbon() + "kg");

	}

	private int getAprobados() {
		return pedidos.filter(p -> p.getEntrega().equalsIgnoreCase("REGALO")).sumInt(s -> s.getJuguetes().size());
	}

	private double getPesoTotalJuguetes() {
		return pedidos.filter(p -> p.getEntrega().equalsIgnoreCase("REGALO")).sum(p -> p.getPesoJuguetes());
	}

	private double getPesoTotalCarbon() {
		return pedidos.filter(p -> p.getEntrega().equalsIgnoreCase("CARBÓN")).sum(s -> s.getPesoFinal());
	}

}
