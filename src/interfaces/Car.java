package interfaces;

public class Car implements Brake, Engine{

	int a = 23;
	@Override
	public void start() {
		System.out.println("I am starting the car");
	}

	@Override
	public void stop() {
		System.out.println("I am stoping the car");		
	}

	@Override
	public void acce() {
		System.out.println("I am accelerating the car");
	}

	@Override
	public void brake() {
		System.out.println("I am applying the brake in the car");
	}

}
