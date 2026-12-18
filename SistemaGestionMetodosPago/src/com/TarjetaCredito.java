package com;

public class TarjetaCredito extends MetodoPago {
	
	private double limiteCredito;
	
	public TarjetaCredito(String titular, double saldo, double limite) {
		super(titular, saldo);
		this.limiteCredito = limite;
	}


	@Override
	public boolean procesarPago(double monto) {
		if (monto <= 0) {
			System.out.println("[RECHAZADO] Tarjeta de " + titular + ": monto invalido (" + monto + ").");
			return false;
		}
		
		if (monto > saldoDisponible + limiteCredito) {
			System.out.println("[RECHAZADO] Tarjeta de " + titular + ": limite superado. Capacidad: "
					+ (saldoDisponible + limiteCredito) + " USD, solicitado: " + monto + " USD.");
			return false;
		}
		
		saldoDisponible -= monto;
		System.out.println("[APROBADO] Tarjeta de " + titular + ": cargo de " + monto
				+ " USD. Saldo restante: " + saldoDisponible + " USD.");
		return true;	
	}


	@Override
	public boolean reembolsar(double monto) {
		if (monto <= 0) {
			System.out.println("[REEMBOLSO RECHAZADO] Tarjeta de " + titular + ": el monto debe ser positivo.");
			return false;
		}
		
		saldoDisponible += monto;
		System.out.println("[COMPROBANTE] Reembolso de " + monto + " USD a " + titular
				+ ". Saldo actualizado: " + saldoDisponible + " USD.");
		return true;
	}

	public double getLimiteCredito() {
		return limiteCredito;
	}
	
	

}
