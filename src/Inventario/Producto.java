package Inventario;

import java.util.Scanner;

public class Producto {

	    public static void main(String[] args) {
	        Scanner lector = new Scanner(System.in);

	        System.out.print("Ingrese el precio total de la compra: ");
	        
	        if (lector.hasNextDouble()) { // Verifica que el usuario ingrese un número
	            double precio = lector.nextDouble();

	            if (precio > 0) {
	                double iva = precio * 0.15;
	                double totalConIVA = precio + iva;

	                System.out.println("Precio sin IVA: " + precio);
	                System.out.println("IVA (15%): " + iva);
	                System.out.println("Precio con IVA: " + totalConIVA);
	            } else {
	                System.out.println("Precio inválido. Debe ser mayor que 0.");
	            }
	        } else {
	            System.out.println("Entrada inválida. Por favor ingrese un número.");
	        }

	        lector.close();
	    }
	}



