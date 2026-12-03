package oopmodeling.objecttinteration;
/**
 * 
3 dic 2026
Guillermo
 */
public class Main {

	public static void main(String[] args) {
		Engine engine = new Engine(150, false);
		Car car = new Car(null, null);
		System.out.println(engine.isRunning());
		car.startCar();
		System.out.println(engine.isRunning());
		car.startCar();
		System.out.println(engine.isRunning());
	}
}
