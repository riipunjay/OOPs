package abstractClassAndMethod;

public abstract class Parent {
	
	abstract void career(String name);
	

	abstract void partner (String name, String character);
	
	//Static methods can be created
	
	static void greetings() {
		System.out.println("Hello all!!!");
	}
	
	//But Abstarct Static methods can not be created
	//Since, static methods cannot be overridden, but Abstract methods works on premise of Overriden. 
	//Hence no.
	
	//ABstarct class also can create normal methods
	void normal() {
		System.out.println("Normal method is being used in abstract class");
	}
	
	final void addition() {
		int a = 182;
		int b = 19;
		System.out.println(a+b);
	}
}
