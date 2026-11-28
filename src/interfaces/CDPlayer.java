package interfaces;

public class CDPlayer implements Media{

	@Override
	public void start() {
		System.out.println("Music starts now!!");
	}

	@Override
	public void stop() {
		System.out.println("Music stops now!");		
	}

}
