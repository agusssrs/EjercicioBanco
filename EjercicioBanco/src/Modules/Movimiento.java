package Modules;

public class Movimiento {
	private int idMovimiento;
	private String tipo;
	private double importe;
	
	public Movimiento(int idMovimiento, String tipo, double importe) {
		this.idMovimiento = idMovimiento;
		this.tipo = tipo;
		this.importe = importe;
	}

	public int getIdMovimiento() {
		return idMovimiento;
	}

	public void setIdMovimiento(int idMovimiento) {
		this.idMovimiento = idMovimiento;
	}

	public String getTipo() {
		return tipo;
	}

	public void setTipo(String tipo) {
		this.tipo = tipo;
	}

	public double getImporte() {
		return importe;
	}

	public void setImporte(double importe) {
		this.importe = importe;
	}

	@Override
	public String toString() {
		return "Movimiento [idMovimiento=" + idMovimiento + ", tipo=" + tipo + ", importe=" + importe + "]";
	}
}
