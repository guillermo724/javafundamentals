package oopmodeling.objecttinteration;
/**
 * 
1 dic 2026
Guillermo
 */
public class Car {
	
	
	//The car class has an Engine property
	private Engine engine;

	private String brand;
	
	public Car(Engine engine, String brand) {
		super();
		this.engine = engine;
		this.brand = brand;
	}
	
	//methods
	void startCar() {
	     engine.start();
	}
	
	//Implement the method of stopping a car
	void stopCar() {
		engine.stop();
	}
}
