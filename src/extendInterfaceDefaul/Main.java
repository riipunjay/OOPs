package extendInterfaceDefaul;

public class Main implements A, B {

	@Override
	public void check() {
		// TODO Auto-generated method stub

	}
//Even though the method (default method) fun is not being overriden here, the compiler is not giving any error

	public static void main(String[] args) {
		Main main = new Main();
		main.fun();
		
		A.greeting();//static method being called using interface name
	}
	

}
