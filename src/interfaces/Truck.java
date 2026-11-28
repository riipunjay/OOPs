package interfaces;

public class Truck implements Engine, Brake, Media{
//Basically two classes can implements same interfaces.
	
	@Override
	public void brake() {
		System.out.println("I am applying brake in truck");
	}

	@Override
	public void start() {
		System.out.println("I am starting the truck");
	}

	@Override
	public void stop() {
		System.out.println("I am stoping the truck");
	}

	@Override
	public void acce() {
		System.out.println("I am accelerating the truck");
	}

}
