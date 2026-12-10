package completeGenerics;

//This box is now converted into a generic type
public class Box<T> {
	
	private T value; //instead of object replace it with T.

	public T getValue() {
		return value;
	}

	public void setValue(T value) {
		this.value = value;
	}

}
