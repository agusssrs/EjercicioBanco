package Test;

import Modules.Banco;
public class TestBanco {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Banco b = new Banco("Nacion");

		b.agregarCuenta("Agustin", 50000);
		b.agregarCuenta("Lucas", 70000);
		b.agregarCuenta("Maria", 40000);

		b.depositarCuenta(1, 10000);
		b.extraerCuenta(2, 15000);
		b.depositarCuenta(3, 20000);

		System.out.println(b);

		System.out.println("Cuenta mayor saldo:");
		System.out.println(b.cuentaMayorSaldo());

		System.out.println();

		System.out.println("Dinero total banco: $" + b.dineroTotalBanco());
	}

}
