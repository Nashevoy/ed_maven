package org.cuatrovientos.examen.dam.lanzador;
import org.cuatrovientos.examen.dam.clases.ComponentePC;
import java.util.Scanner;

public class Principal {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Scanner textoIntroducido = new Scanner(System.in);
		ComponentePC comp1 = new ComponentePC("HW-4070", "ASUS Dual RTX 4070", "GPU", 25, 10, false);
		
		
		System.out.print("Introduce codigo referencia: ");
		String codigo = textoIntroducido.nextLine();
		System.out.print("Introduce modelo: ");
		String modelo = textoIntroducido.nextLine();
		System.out.print("Introduce la categoria: ");
		String categoria = textoIntroducido.nextLine();
		categoria = categoria.toUpperCase();
		System.out.print("Introduce el precio: ");
		String precioStr = textoIntroducido.nextLine();
		double precio = Float.parseFloat(precioStr);
		System.out.print("Introduce el stock disponible: ");
		String stockStr = textoIntroducido.nextLine();
		int stock = Integer.parseInt(stockStr);
		System.out.print("¿Es reacondicionado(true=si/false=no)?: ");
		String reacondicionadoStr = textoIntroducido.nextLine();
		boolean reacondicionado = Boolean.parseBoolean(reacondicionadoStr);
		ComponentePC comp2 = new ComponentePC(codigo, modelo, categoria, precio, stock, reacondicionado);
		//Obtener toda la info del Comp2 Por pantalla
		
		
		
		System.out.println("\n"+comp1.toString());
		System.out.println("\n"+comp2.toString());
		//Mostrar info de los dos componentes
		
		System.out.println("\nSon duplicados?"+comp1.equals(comp2));
		
		
		//Procesar compra del componente 2 y mostrar false en caso de que no se ha realizado la transaccion por x motivos, true en caso contrario mostrando si se ha quedado con poco stock
		System.out.print("Introduce unidades a comprar del componente 2: ");
		String unidadesStr = textoIntroducido.nextLine();
		int unidades = Integer.parseInt(unidadesStr);
		System.out.println(comp2.procesarVenta(unidades));
		textoIntroducido.close();
	}

}
