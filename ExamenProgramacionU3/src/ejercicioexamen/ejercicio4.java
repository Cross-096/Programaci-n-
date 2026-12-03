package ejercicioexamen;

public class ejercicio4 {

	public static void main(String[] args) {
		StringBuilder ajo = new StringBuilder("ajo");
		ajo.append(", cebolla");
		ajo.insert(0, "Sofrito: ");
		ajo.append("!");
		System.out.println(ajo + " su tamaño es de " + ajo.length());
	}

}
