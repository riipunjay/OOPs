package completeGenerics;

/*Bounded type parameters basically means that we are adding a condition next to class
Which would be bounded; it could be either Class or Interface, so that either you can use extends 
keyword or implements keyword

*/
public class BoundedTypeParameter<T extends Number> {

	private T details;

	public T getDetails() {
		return details;
	}

	public void setDetails(T details) {
		this.details = details;
	}
	
	public static void main(String[] args) {
		//BoundedTypeParameter<String> btp = new BoundedTypeParameter(); this would result in 
		//compile time error given, we are bounding the class by extending Number class, which 
		//enables to carry only int, byte, long and short data type.
		BoundedTypeParameter<Integer> btp = new BoundedTypeParameter(); //This is fine
		}
}
