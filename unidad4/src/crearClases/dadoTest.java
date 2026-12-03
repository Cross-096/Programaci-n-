package crearClases;

import java.util.Iterator;

public class dadoTest {

	public static void main(String[] args) {
		Dado h = new Dado(6, "azul", 4);
		for (int i = 0; i < 10; i++) {
		h.lanzamiento();
		}
		
		h.show();

	}
	

}
