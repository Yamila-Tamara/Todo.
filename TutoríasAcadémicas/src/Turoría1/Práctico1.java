package Turoría1;
import java.util.Scanner;
public class Práctico1 {
	public static void main(String[] args) {
		Scanner entrada = new Scanner(System.in);
		char letra1 = 0, letra2 = 0, letra3 = 0, letra4 = 0, letra5 = 0, letra6 = 0;
			System.out.println("Ingrese su nombre:");
			letra1 = entrada.next().charAt(letra1);
			letra2 = entrada.next().charAt(letra2);
			letra3 = entrada.next().charAt(letra3);
			letra4 = entrada.next().charAt(letra4);
			letra5 = entrada.next().charAt(letra5);
			letra6 = entrada.next().charAt(letra6);
			
	    System.out.println("Ingrese su edad:");
		int edad = entrada.nextInt();
		System.out.println("Hola " + letra1+letra2+letra3+letra4+letra5+ letra6 + "!" +", tienes "+ edad + " años, y te quedan " + (65-edad) + " para jubilarte.");	
		
		}
	}