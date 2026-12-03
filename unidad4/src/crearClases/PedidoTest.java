package crearClases;

public class PedidoTest {

	public static void main(String[] args) {
		Pedido hola = new Pedido("Jose", 19.99);
		Pedido adios = new Pedido("Maria", 39.49);
		hola.show();
		adios.show();
		System.out.println(Pedido.getTotalFacturado());
	}

}
