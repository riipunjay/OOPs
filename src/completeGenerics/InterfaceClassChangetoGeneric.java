package completeGenerics;

public class InterfaceClassChangetoGeneric<T>  implements Container<T>{
	
//We can convert this class into Generic by adding angular bracket and also Key and pair as well -> 
//If we want to
	private T item;

	@Override
	public void add(T item) {
		this.item = item;
	}

	@Override
	public T get() {
		
		return item;
	}

}
