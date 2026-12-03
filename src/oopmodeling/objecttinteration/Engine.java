package oopmodeling.objecttinteration;
/**
 * 
3 dic 2026
Guillermo
 */
public class Engine {

    public int horsepower;
	
	private boolean isRunning = false;
	
	public Engine(int horse, boolean isRunning) {
		horsepower = horse;
		this.isRunning = isRunning;
	}
	
	//behaviors or methods
	void start() {
		isRunning = true;
		System.out.println("the engine is startded");
	}
	
     public void stop() {
	    isRunning = false;
	}
     
     public boolean isRunning() {
    	 return isRunning;
     }
}