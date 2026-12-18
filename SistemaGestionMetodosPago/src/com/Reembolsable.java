package com;

public interface Reembolsable {
	public boolean reembolsar(double monto);

	default void mostrarPoliticaReembolso() {
		System.out.println("[POLITICA] Se admiten devoluciones dentro de una ventana de 30 dias calendario.");
	}

}
