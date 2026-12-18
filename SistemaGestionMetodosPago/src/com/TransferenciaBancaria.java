package com;

public class TransferenciaBancaria extends MetodoPago {

	private static final double COMISION_FIJA = 1.50;

	public TransferenciaBancaria(String titular, double saldo) {
		super(titular, saldo);
	}

	@Override
	public boolean procesarPago(double monto) {
		if (monto <= 0) {
			System.out.println("[RECHAZADO] Transferencia de " + titular + ": monto invalido (" + monto + ").");
			return false;
		}
		
		double costoTotal = monto + COMISION_FIJA;
		if (saldoDisponible < costoTotal) {
			System.out.println("[RECHAZADO] Transferencia de " + titular + ": fondos insuficientes. Costo total: "
					+ costoTotal + " USD, saldo: " + saldoDisponible + " USD.");
			return false;
		}
		
		saldoDisponible -= costoTotal;
		System.out.println("[APROBADO] Transferencia de " + titular + ": " + monto + " USD + comision "
				+ COMISION_FIJA + " USD = " + costoTotal + " USD. Nuevo saldo: " + saldoDisponible + " USD.");
		return true;
	}
	
}