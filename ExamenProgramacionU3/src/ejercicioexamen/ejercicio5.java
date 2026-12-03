package ejercicioexamen;

import java.util.Scanner;

public class ejercicio5 {

	public static void main(String[] args) {
		Scanner teclado = new Scanner(System.in);
		
		System.out.print("Dame un número entero: ");
		Integer numero1 = teclado.nextInt();
		
		System.out.print("Dame otro número entero: ");
		Integer numero2 = teclado.nextInt();
		
		System.out.println("Con == " + (numero1 == numero2));
		System.out.println("Con equals " + numero1.equals(numero2));
		System.out.println("Con compareTo " + numero1.compareTo(numero2));
		System.out.println("Menor " + Math.min(numero1, numero2));
		teclado.close();
	}

}
