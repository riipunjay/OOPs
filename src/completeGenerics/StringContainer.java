package completeGenerics;

public class StringContainer implements Container<String> {

	@Override //Automatically String is populating eventhough the method in container talks about T. 
	//Since when we implemented the interface to this class, in angular bracket we have classified it as String
	public void add(String item) {
		// TODO Auto-generated method stub
		
	}

	@Override
	public String get() {
		// TODO Auto-generated method stub
		return null;
	}

}
