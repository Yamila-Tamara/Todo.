package Turoría1;
import java.util.Scanner;
public class Práctico2 {
	public static void main(String[] args) {
		Scanner entrada = new Scanner(System.in);
		//Padre:
		String nombre1P, nombre2P;
		String primerapellidoP;
		int anionacimientoP;
		//Madre:
		String nombre1M, nombre2M;
		String primerapellidoM;
		int anionacimientoM;
		//Hijo/a 1:
		String primerNombre1, segundoNombre1;
		String primerapellido1;
		int anionacimiento1;
		//Hijo/a 2:
		String primerNombre2, segundoNombre2;
		String primerapellido2;
		int anionacimiento2;
		
		System.out.println("Ingrese datos del padre (Primer nombre, segundo nombre, primer apellido y año de nacimiento):");
		nombre1P = entrada.nextLine();
		nombre2P = entrada.nextLine();
		primerapellidoP = entrada.nextLine();
		anionacimientoP = entrada.nextInt();
		entrada.nextLine();
		
		System.out.println("Ingrese datos de la madre (Primer nombre, segundo nombre, primer apellido y año de nacimiento):");
		nombre1M = entrada.nextLine();
		nombre2M = entrada.nextLine();
		primerapellidoM = entrada.nextLine();
		anionacimientoM = entrada.nextInt();
		entrada.nextLine();
		
		System.out.println("Ingrese datos del primer hijo/a (Primer nombre, segundo nombre, primer apellido y año de nacimiento):");
		primerNombre1 = entrada.nextLine();
		segundoNombre1 = entrada.nextLine();
		primerapellido1 = entrada.nextLine();
		anionacimiento1 = entrada.nextInt();
		entrada.nextLine();
		
		System.out.println("Ingrese datos del segundo hijo/a (Primer nombre, segundo nombre, primer apellido y año de nacimiento):");
		primerNombre2 = entrada.nextLine();
		segundoNombre2 = entrada.nextLine();
		primerapellido2 = entrada.nextLine();
		anionacimiento2 = entrada.nextInt();
		entrada.nextLine();
		System.out.println("El nombre completo del padre es: " + nombre1P + nombre2P + primerapellidoP + " y tiene " + (2026-anionacimientoP) + " años");
		System.out.println("El nombre completo de la madre es: " + nombre1M + nombre2M + primerapellidoM + " y tiene " + (2026-anionacimientoM) + " años");
		System.out.println("El nombre completo del primer hijo es:" + primerNombre1 + segundoNombre1 + primerapellido1 + " y tiene" + (2026-anionacimiento1) + "años");
		System.out.println("El nombre completo del segundo hijo es:" + primerNombre2 + segundoNombre2 + primerapellido2 + " y tiene" + (2026-anionacimiento2) + "años");
	}
}