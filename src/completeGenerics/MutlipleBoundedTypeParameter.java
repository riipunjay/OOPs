package completeGenerics;

interface Printable {
	void print();
}

public class MutlipleBoundedTypeParameter extends Number implements Printable{
	
	public static void main(String[] args) {
		MutlipleBoundedTypeParameter mbt = new MutlipleBoundedTypeParameter(12);
		check<MutlipleBoundedTypeParameter> value1 = new check<>(mbt);	
		value1.display();
	}

	private final int value;
	public MutlipleBoundedTypeParameter(int value) {
		this.value = value;
	}
	@Override
	public void print() {
		System.out.println("Value: " + value);
	}

	@Override
	public int intValue() {
		return value;
	}

	@Override
	public long longValue() {
		return value;
	}

	@Override
	public float floatValue() {
		return value;
	}

	@Override
	public double doubleValue() {
		return value;
	}
}
/*Now we are going to make this class generic anf try to extend class and interface
always remember to use extend and not Implements to bound multiple class or interface. and
first thing should be extended is class only and second should be interface, given multiple inheritance is
not allowed in java; if we do extends Printable & Number, error would occur
and only extends work not implements to make it bounded type parameter
*/
class check <T extends Number & Printable> {
	private T item;
	
	public check(T item) {
		this.item = item;
	} 
	
	public void display() {
		item.print();
	}

	public T getItem() {
		return item;
	}
	 
}
