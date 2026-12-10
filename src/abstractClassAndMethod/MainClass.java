package abstractClassAndMethod;

public class MainClass { 
	
	public static void main(String[] args) {
		//Animal a = new Animal("Buddy"); //Animal cannot be instantiated, child needs to be instantiaited
	Animal a = new Dog("Motu");
	a.sleep();
	a.sound();
	}

}
