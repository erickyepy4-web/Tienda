package Inventario;

import java.util.Scanner;

public class Iva {
	public static void main(String[] args) {
		Scanner lector = new Scanner(System.in);
		
		System.out.println("Cantidad; ");
		double precio = lector.nextDouble();
		
		double iva = precio +0.15;
		
		System.out.println("precio con iva: "   + iva);
		System.out.println("precio sin iva: "   + precio);
		
		lector.close();
		
		
	}
	

}
