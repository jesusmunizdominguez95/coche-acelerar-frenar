package Vehiculos;

public class Coche {

	//Declarar Atributos
	private int velocidad;
	private Motor unMotor;
	
	//Constructor
	public Coche() {
		velocidad = 0;
		unMotor = new Motor();
	}
	
	//Funciones
	public void acelerar(int kmh) {
		velocidad +=kmh;
		System.out.println("El coche acelera y su velocidad es de " + velocidad + " kmh");
		unMotor.subirRevoluciones(kmh*20);
		System.out.println("Las revoluciones han subido a " + unMotor.getrpm() + " rpm");
	}
	
	public void decelerar(int kmh) {
		velocidad -=kmh;
		System.out.println("El coche frena y su velocidad es de " + velocidad + " kmh");
		unMotor.bajarRevoluciones(kmh*20);
		System.out.println("Las revoluciones han subido a " + unMotor.getrpm() + " rpm");
	}
}


