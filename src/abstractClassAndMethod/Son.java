package abstractClassAndMethod;

public class Son extends Parent{

	@Override
	void career(String name) {
		System.out.println("I am going to be a SDET and also a fitness influencer");
		
	}

	@Override
	void partner(String name, String character) {
		System.out.println("I love " + name + "She just " + character);
		
	}

	@Override
	void normal() {
		super.normal();
		System.out.println("I am in son class");
	} //we can also override the normal method
}
