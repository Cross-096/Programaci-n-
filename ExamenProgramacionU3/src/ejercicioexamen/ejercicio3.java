package ejercicioexamen;

public class ejercicio3 {

	public static void main(String[] args) {
		String dir = "  https://www.libros.net/novedades  ";
		String dirSinExtremos = dir.trim();
		System.out.println(dirSinExtremos.substring(dirSinExtremos.indexOf("libros"), dirSinExtremos.indexOf(".net")).toUpperCase());
	}

}
