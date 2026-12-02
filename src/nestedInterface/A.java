package nestedInterface;

//Nested interface can be declared as public, private and protected
//Top level interface has to be decalred as public or default
public class A {
	// nested interface
	public interface nestedInterface {
		boolean isOdd(int num);
	}

}
	class B implements A.nestedInterface {

		@Override
		public boolean isOdd(int num) {

			return (num % 2 == 1);
		}

	}

