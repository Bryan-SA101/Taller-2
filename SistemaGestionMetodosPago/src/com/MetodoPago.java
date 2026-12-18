package com;

public abstract class MetodoPago implements Reembolsable {
	protected String titular;
	protected double saldoDisponible;
	protected final String idAuditoria;
	protected static int totalMetodosCreados;

	static {
		totalMetodosCreados = 0;
		System.out.println("[AUDITORIA SISTEMA] Modulo de Metodos de Pago inicializado formalmente.");
	}

	{
		String caracteres = "0123456789ABCDEF";
		String codigo = "";
		for (int i = 0; i < 8; i++) {
			codigo += caracteres.charAt((int) (Math.random() * caracteres.length()));
		}
		idAuditoria = "AUD-" + codigo;
		totalMetodosCreados++;
		System.out.println("[AUDITORIA] Instrumento #" + totalMetodosCreados + " creado con ID: " + idAuditoria);
	}

	public MetodoPago(String titular, double saldo) {
		this.titular = titular;
		this.saldoDisponible = saldo;
	}

	public abstract boolean procesarPago(double monto);

	public boolean procesarPago(double monto, String moneda) {
		double tasa = 1.0;
		if (moneda.equals("EUR")) {
			tasa = 1.10;
		} else if (moneda.equals("MXN")) {
			tasa = 0.055;
		}
		double montoUSD = monto * tasa;
		System.out.println("[CONVERSION] " + monto + " " + moneda + " * " + tasa + " = " + montoUSD + " USD");
		return procesarPago(montoUSD);
	}

	@Override
	public boolean reembolsar(double monto) {
		System.out.println("[AVISO] El metodo de pago de " + titular + " (" + idAuditoria + ") no permite reembolsos.");
		return false;
	}

	public String getTitular() {
		return titular;
	}

	public double getSaldoDisponible() {
		return saldoDisponible;
	}

}
