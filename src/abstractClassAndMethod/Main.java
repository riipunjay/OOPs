package abstractClassAndMethod;

public class Main {

	public static void main(String[] args) {
		Son son = new Son();
		son.career("to be an SDET and an fitness influencer with huge following on insta and Youtube");
		son.partner("a girl, ", "gets me :)");
		
		Parent.greetings();
		son.normal();
		
		son.addition();
		
	}
}
