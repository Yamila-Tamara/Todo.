package Turoría1;
import java.util.Scanner;
public class Práctico4 {
	public static void main(String[] args) {
		Scanner entrada = new Scanner(System.in);
		double peso, altura;
		System.out.println("Ingese su altura en metros:");
		altura = entrada.nextDouble();
		
		System.out.println("Ingrese su peso en kilogramos:");
		peso = entrada.nextDouble();
		
		double imc = peso/(altura*altura);
		System.out.println("El IMC es de " + imc);		
	}	
}