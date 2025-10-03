package Vehiculos;

import java.util.Scanner;

public class Aplicacion {
	
	public Aplicacion() {
		Scanner aumentarVelocidad = new Scanner(System.in);
		int aumentoVelocidad;
		System.out.println(" ¿Cuanta velocidad ha aumentado el coche?(kmh) ");
		aumentoVelocidad = aumentarVelocidad.nextInt();
		
		Coche unCoche = new Coche();
		unCoche.acelerar(aumentoVelocidad);
		
		Scanner disminuirVelocidad = new Scanner(System.in);
		int disminucionVelocidad;
		System.out.println(" ¿Cuanto ha frenado el coche?(kmh) ");
		disminucionVelocidad = disminuirVelocidad.nextInt();
		
		unCoche.decelerar(disminucionVelocidad);
	}
	
	public static void main(String[] args) {
		Aplicacion unaAplicacion=new Aplicacion();
	}
}
