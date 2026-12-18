package com;

public class Main {
	public static void main(String[] args) {
		
		MetodoPago [] metodos = new MetodoPago[2];
		metodos[0] = new TarjetaCredito("Mario Lopez", 500.00, 1000.00);
		metodos[1] = new TransferenciaBancaria("Pepeito Juares", 200.00);
		
		System.out.println("\n-----Cobros en USD-----");
		for (int i = 0; i < metodos.length; i++) {
			metodos[i].procesarPago(100.00);
		}
		
		metodos[0].procesarPago(1200.00);
		metodos[1].procesarPago(500.00);
		
		System.out.println("\n-----Cobros multimoneda-----");
		metodos[1].procesarPago(50.00, "EUR");
		
		System.out.println("\n-----Reembolsos-----");
		metodos[0].mostrarPoliticaReembolso();
		for (int i = 0; i < metodos.length; i++) {
			metodos[i].reembolsar(50.00);
		}
			
	}
}
