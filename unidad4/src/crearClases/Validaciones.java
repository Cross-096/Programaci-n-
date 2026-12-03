package crearClases;

public class Validaciones {
	public static boolean esPar(int n) {
		return n % 2 == 0;
	}

	public static boolean esImpar(int n) {
		return !esPar(n);
	}

	public static double duplicar(double n) {
		return (n * 2);
	}

	public static int duplicar(int n) {
		return (n * 2);
	}

	public static double triplicar(double n) {
		return (n * 3);
	}

	public static int triplicar(int n) {
		return (n * 3);
	}

	public static double cuartaParte(double n) {
		return (n / 4);
	}

	public static double mitad(double n) {
		return (n / 2);
	}

	public static double enesimaParte(int n, double num) {
		return (num / n);
	}

	public static int maximo(int n, int b) {
		return n > b ? n : b;
	}

	public static double maximo(double n, double b) {
		return n > b ? n : b;
	}

	public static int minimo(int n, int b) {
		return n < b ? n : b;
	}

	public static double minimo(double n, double b) {
		return n < b ? n : b;
	}

	public static double maxArray(double[] numero) {
		double maaaaximo = 0;
		for (double maximus : numero) {
			if (maximus > maaaaximo) {
				maaaaximo = maximus;
			}
		}
		return maaaaximo;
	}

	public static double minArray(double[] numero) {
		double maaaaximo = numero[0];
		for (double maximus : numero) {
			if (maximus < maaaaximo) {
				maaaaximo = maximus;
			}
		}
		return maaaaximo;
	}

	public static double sumaArray(double[] numero) {
		double sumaa = 0;
		for (double maximus : numero) {
			sumaa += maximus;
		}
		return sumaa;
	}

	public static int maxArray(int[] numero) {
		int maaaaximo = 0;
		for (int maximus : numero) {
			if (maximus > maaaaximo) {
				maaaaximo = maximus;
			}
		}
		return maaaaximo;
	}

	public static int minArray(int[] numero) {
		int maaaaximo = numero[0];
		for (int maximus : numero) {
			if (maximus < maaaaximo) {
				maaaaximo = maximus;
			}
		}
		return maaaaximo;
	}

	public static int sumaArray(int[] numero) {
		int sumaa = 0;
		for (int maximus : numero) {
			sumaa += maximus;
		}
		return sumaa;
	}

	public static boolean igualArray(int[] numero, int[] numero2) {
		boolean iguales = true;
		for (int a = 0; a < numero.length; a++) {
			if (numero[a] != numero2[a]) {
				iguales = false;
			}
		}
		return iguales;
	}

	public static boolean igualArray(double[] numero, double[] numero2) {
		boolean iguales = true;
		if (numero == null || numero2 == null) {
			return false;
		} else {
			if (numero.length != numero2.length) {
				return false;
			} else {
				for (int a = 0; a < numero.length; a++) {
					if (numero[a] != numero2[a]) {
						iguales = false;
					}
				}
				return iguales;
			}
		}
	}

	public static int sumamayorArray(int[] numero, int[] numero2) {
		return sumaArray(numero) > sumaArray(numero2) ? sumaArray(numero) : sumaArray(numero2);
	}

	//public static boolean esPrimo(double n) {

	//}
}
