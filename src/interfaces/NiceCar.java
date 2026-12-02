package interfaces;

public class NiceCar {

	private Engine engine = new PowerEngine();
	private Media mediaPlayer = new CDPlayer();
	private Engine ElectricEngine = new ElectricEngine();
	
	public NiceCar() {
		engine = new PowerEngine();
	}
	
	public NiceCar(Engine engine) {
		this.engine = engine;
	}
	
	public void startPowerEngine() {
		engine.start();
	}
	
	public void stopPowerEngine() {
		engine.stop();
	}
	
	public void acceleratePowerEngine() {
		engine.acce();
	}
	
	public void startMusic() {
		mediaPlayer.start();
	}
	
	public void stopMusic() {
		mediaPlayer.stop();
	}
	
	public void startElectricEngine() {
		ElectricEngine.start();
	}
	
	public void stopElectricEngine() {
		ElectricEngine.stop();
	}
	public void accelerateElectricEngine() {
		ElectricEngine.acce();
	}
}
