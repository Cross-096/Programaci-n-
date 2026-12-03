package crearClases;

public class Pedido {
	private String numero;
	private String cliente;
	private double importe;
	private boolean cancelado;
	private static int incremento = 0;
	private static double totalFacturado = 0;
	public Pedido(String cliente, double importe) {
		incremento++;
		this.numero = String.format("PED-%04d", incremento);
		this.cliente = cliente;
		this.importe = importe > 0 ? importe : 0;
		this.cancelado = false;
		totalFacturado += this.importe;
	}

	public void show() {
		System.out.printf("Pedido numero %s, de %s, con importe de %.2f y %s%n", numero, cliente, importe,
				cancelado ? "ha sido cancelado" : "no ha sido cancelado");
	}

	public boolean cancelar() {
		if (cancelado) {
			return false;
		}
		cancelado = true;
		totalFacturado -= importe;
		return true;
	}
	public static int getTotalPedidos() {
		return incremento;
	}
	public static double getTotalFacturado() {
		return totalFacturado;
	}
}
