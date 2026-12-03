package crearClases;

public class TicketTest {

	public static void main(String[] args) {
		Ticket p1 = new Ticket("Pelicula", 10.00);
		Ticket p2 = new Ticket("Pelicula", 10.00);
		Ticket p3 = new Ticket("Pelicula", -10.00);
		p1.show();
		p2.show();
		p3.show();
	}

}
