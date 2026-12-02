package Turoría1;
import java.util.Scanner;
public class Práctico3 {
	public static void main(String[] args) {
		Scanner entrada = new Scanner(System.in);
		double medidaLado; 
		System.out.println("Ingrese la medida del lado: ");
		medidaLado = entrada.nextDouble();
		System.out.println("El área es de:" + (medidaLado * medidaLado));
	}
}