package Modules;

import java.util.ArrayList;
import java.util.List;

public class Banco {
	private String nombre;
	private List<Cuenta> cuentas;
	
	public Banco(String nombre) {
		this.nombre = nombre;
		cuentas = new ArrayList<Cuenta>();
	}
	
	public boolean agregarCuenta(String titular, double saldoInicial) {
		int nroNuevo = 0;
		
		if(cuentas.size()>0) {
			nroNuevo = cuentas.get(cuentas.size() - 1).getNroCuenta() + 1;
		}
		
		Cuenta nueva = new Cuenta(nroNuevo, titular, saldoInicial);
		
		return cuentas.add(nueva);
	}
	
	public Cuenta traerCuenta(int nroCuenta) {
		Cuenta aux = null;
		int i = 0;
		
		while(i < cuentas.size() && aux == null) {
			if(cuentas.get(i).getNroCuenta() == nroCuenta) {
				aux = cuentas.get(i);
			}
			
			i++;
		}
		
		return aux;
	}
	
	public boolean depositarCuenta(int nroCuenta, double importe) {
		Cuenta c = traerCuenta(nroCuenta);
		boolean depositado = false;
		
		if(c != null) {
			c.depositar(importe);
			depositado = true;
		}
		return depositado;
	}
	
	public boolean extraerCuenta(int nroCuenta, double importe) {
		Cuenta c = traerCuenta(nroCuenta);
		boolean extraido = false;
		
		if(c != null) {
			c.extraer(importe);
			extraido = true;
		}
		
		return extraido;
	}
	
	public Cuenta cuentaMayorSaldo() {
		Cuenta mayor = null;
		
		for(int i = 0; i<cuentas.size();i++) {
			if(i == 0) {
				mayor = cuentas.get(i);
			} else {
				if(mayor.getSaldo() < cuentas.get(i).getSaldo()) {
					mayor = cuentas.get(i);
				}
			}
		}
		
		return mayor;
	}
	
	public double dineroTotalBanco() {
		double total = 0;
		
		for(int i = 0; i<cuentas.size();i++) {
			total += cuentas.get(i).getSaldo();
		}
		
		return total;
	}

	@Override
	public String toString() {
		return "Banco [nombre=" + nombre + ", cuentas=" + cuentas + "]";
	}
}
