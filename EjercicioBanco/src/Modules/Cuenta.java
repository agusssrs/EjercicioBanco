package Modules;

import java.util.ArrayList;
import java.util.List;

public class Cuenta {
	private int nroCuenta;
	private String titular;
	private double saldo;
	private List<Movimiento> movimientos;
	
	public Cuenta(int nroCuenta, String titular, double saldo) {
		this.nroCuenta = nroCuenta;
		this.titular = titular;
		this.saldo = saldo;
		movimientos = new ArrayList<Movimiento>();
	}
	
	public void depositar(double importe) {
		int idNuevo = 0;
		
		saldo += importe;
		
		if(movimientos.size() > 0) {
			idNuevo = movimientos.get(movimientos.size() - 1).getIdMovimiento() + 1;
		}
		
		movimientos.add(new Movimiento(idNuevo, "Deposito", importe));
	}
	
	public boolean extraer(double importe) {
		boolean extrajo = false;
		
		if(saldo >= importe) {
			saldo -= importe;
			
			int idNuevo = 1;
			
			if(movimientos.size() > 0) {
				idNuevo = movimientos.get(movimientos.size() - 1).getIdMovimiento()+1;
			}
			
			movimientos.add(new Movimiento(idNuevo, "Extraccion", importe));
			extrajo = true;
		}
		
		return extrajo;
	}

	public int getNroCuenta() {
		return nroCuenta;
	}

	public void setNroCuenta(int nroCuenta) {
		this.nroCuenta = nroCuenta;
	}

	public String getTitular() {
		return titular;
	}

	public void setTitular(String titular) {
		this.titular = titular;
	}

	public double getSaldo() {
		return saldo;
	}

	public void setSaldo(double saldo) {
		this.saldo = saldo;
	}

	public List<Movimiento> getMovimientos() {
		return movimientos;
	}

	public void setMovimientos(List<Movimiento> movimientos) {
		this.movimientos = movimientos;
	}

	@Override
	public String toString() {
		return "Cuenta [nroCuenta=" + nroCuenta + ", titular=" + titular + ", saldo=" + saldo + ", movimientos="
				+ movimientos + "]";
	}
}
