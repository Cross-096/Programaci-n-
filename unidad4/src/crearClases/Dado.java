package crearClases;

import java.util.Arrays;
import java.util.Random;

public class Dado {
	private int lados;
	private String color;
	private int caraVisible;
	private int[] diezUltimosLanzamientos = new int[10];
	

	public Dado(int lados, String color, int caraVisible) {
		this.lados = lados < 6 ? 6 : lados > 12 ? 12 : lados;
		this.color = color;
		this.caraVisible = caraVisible;

	}
	public void show() {
		System.out.printf("Dado de %d lados, de color %s y con cara visible en %d.%n", lados, color, caraVisible);
		System.out.println("Historial: " + Arrays.toString(diezUltimosLanzamientos));
	}

	public int lanzamiento() {
		Random random = new Random();
		caraVisible = random.nextInt(1, lados + 1);
		
		for (int i = diezUltimosLanzamientos.length - 2; i >= 0; i--) {
			diezUltimosLanzamientos[i + 1] = diezUltimosLanzamientos[i];
		}
		
		diezUltimosLanzamientos[0] = caraVisible;
		
		return caraVisible;
	}
	public String cambiarColor(String newcolor) {
		color = newcolor;
		return color;
	}

}
