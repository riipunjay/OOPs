package completeGenerics;

import java.util.ArrayList;

public class Check01 {
	
	public static void main(String[] args) {
	//	ArrayList list = new ArrayList();
		ArrayList<String> list = new ArrayList<String>();//We can keep the diamond operator, no need to add string after using new keyword
		
		list.add("Hello");
		list.add("World");
		String str = list.get(0);
		String str2 = list.get(1);
		
//		list.add(62012);
//		list.add(3.14); These 2 are throwing runtime error, given list should only contain String value
		
		
		
//		String str = (String) list.get(0); //at index 0 , it is string which is stored (Hello) hence no error after typecasting
//		String str2 = (String) list.get(1); //Even though at index 1, there is int, error is not 
//		//populating, since compile time error will not appear, However, after run, it will throw 
		//Class Cast Exception.
		//So three problems, 1. Manual casting needed to be done everytime
		//2. Type Safety issue is also there, resulting in the class cast exception being raised
		//3. No Compile time checking
		System.out.println(list + " " + str + " " + str2);
		
		Box<Integer> box = new Box(); //One of the best thing about is that, it starts throwing error at compile time rather than waiting for the runtime.
		//Which basically means , the refrence variable box is now TYPE SAFE.
		box.setValue(1);
	//	String i = (String)box.getValue(); //Say, If i change the Integer to String and set value to 1, then it will create runtime error
		//and it will create Class Cast Exception, given we are adding int value to a String variable i
		//but if we classify in Angular bracket<> at the begining of the class Box as T.
		int i = box.getValue();
		System.out.println(i);
		
		
		Pair<Integer, String> pair = new Pair(1999, "Ripunjay");
		System.out.println(pair.getKey());
		System.out.println(pair.getValue());
		
		//We used Pair and Box to make Generic class
		
	}

}
