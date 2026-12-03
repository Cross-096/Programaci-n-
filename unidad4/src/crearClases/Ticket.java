package crearClases;

public class Ticket {
	private int numero;
	private static int numeros = 1000;
	private String concepto ;
	private double importe;
	public Ticket(String concepto, double importe) {
		this.numero = numeros;
		numeros++;
		this.concepto = concepto;
		this.importe = importe >= 0? importe : 0 ;
	}
	public int getNumber() {
		return numero;
	}
	public void show() {
		System.out.printf("el ticket numero %d, con concepto %s e importe %.2f%n", numero, concepto, importe);
	}
}
