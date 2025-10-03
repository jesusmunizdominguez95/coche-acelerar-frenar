package Vehiculos;

public class Motor {

	//Declarar Atributos
	private int rpm;
	
	//Constructor
	public Motor() {
		rpm = 0;
	}
	
	//Metodos get y set
	public int getrpm() {
		return rpm;
		
	//Funciones
	}
	 public void subirRevoluciones(int rpm) {
		 this.rpm += rpm;
	 }
	 
	 public void bajarRevoluciones(int rpm) {
		 this.rpm -= rpm;
	 }
}
