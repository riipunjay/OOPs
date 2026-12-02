package extendInterfaceDefaul;

public interface A {
	
	default void fun() {
		System.out.println(" I am using default method in interface");
	}
	
	//Also static method should always have body here in Interface
	//It can't be overriden and be used in Inheritance tho, thats why it shuld always have body
	
	static void greeting() {
		System.out.println("Hello Again!!");
	}

}
