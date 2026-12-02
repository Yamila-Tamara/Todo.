package Turoría1;
import java.util.Scanner;
public class Práctico5 {
	public static void main(String[] args) {
	Scanner entrada = new Scanner(System.in);	
	double art1, art2, art3, art4, art5, art6, art7;
		System.out.println("Ingrese atrículos (máximo siete):");
	art1 = entrada.nextDouble();
	art2 = entrada.nextDouble();
	art3 = entrada.nextDouble();
	art4 = entrada.nextDouble();
	art5 = entrada.nextDouble();
	art6 = entrada.nextDouble();
	art7 = entrada.nextDouble();
	double precio = (art1 + art2 + art3 + art4 + art5 +art6 +art7);
	System.out.println("El precio es de: " + precio);
	System.out.println("Precio con IVA incluido: " + (precio* 1.22));
	
	}
}