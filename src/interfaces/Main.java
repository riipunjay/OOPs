package interfaces;

public class Main {

	public static void main(String[] args) {
		
		Car car = new Car();
		car.brake();
		System.out.println(car.a);
		
		//but if u do Engine car = new Car(); then ENgine.a will error
		
		Truck truck = new Truck();
		truck.acce();
		
		System.out.println(Engine.PRICE); //Since it is static, use interface name to print
		
		
		System.out.println("Here we have created class for every interface so that method can be accessed of each interface");
		
		NiceCar Car = new NiceCar();
		Car.startPowerEngine();
		Car.stopPowerEngine();
		Car.acceleratePowerEngine();
		Car.startElectricEngine();
		Car.stopElectricEngine();
		Car.accelerateElectricEngine();
		Car.startMusic();
		Car.stopMusic();
	}
}
