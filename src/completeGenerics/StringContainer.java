package completeGenerics;

public class StringContainer implements Container<String> {

	private String item;
	@Override //Automatically String is populating eventhough the method in container talks about T. 
	//Since when we implemented the interface to this class, in angular bracket we have classified it as String
	public void add(String item) {
		this.item = item;
	}

	@Override
	public String get() {
		// TODO Auto-generated method stub
		return item;
	}

}
