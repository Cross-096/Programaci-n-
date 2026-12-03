package crearClases;

public class productoTest {

	public static void main(String[] args) {
		producto p1 = new producto("teclado", 24.9, 15, "periferico", 10);
		p1.show();
		p1.setPrecio(50);
		p1.setCategoria("periférico");
		p1.show();
	}

}
