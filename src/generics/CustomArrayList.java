package generics;

import java.util.ArrayList;
import java.util.Arrays;

public class CustomArrayList {
	
	private int[] data;
	private static int DEFAULT_SIZE = 10;
	private int size = 0; ///also working as index value
	
	public CustomArrayList() {
		this.data = new int[DEFAULT_SIZE];
	}
	
	public void add(int num) {
		if(isFull()) {
			resize();
		}
		data[size++] = num;
	}
	
	private void resize() {
		int[] temp = new int[data.length * 2];
		
		for(int i = 0; i<data.length; i++) {
			temp[i] = data [i];
		}
		
		data = temp;
	}
	
	private boolean isFull() {
		return size == data.length;
	}
	
	public int remove() {
		int removed = data[--size];
		return removed;
	}
	
	public int getIndex(int index) {
		return data[index];
	}
	
	public int size() {
		return size;
	}
	
	public void set(int index, int value) {
		data[index] = value;
	}
	
	public static <E> void main(String[] args) {
	//	ArrayList<Integer> list2  = new ArrayList<>(); only integer arguments can be passed here
		CustomArrayList list = new CustomArrayList();
//		list.add(3);
//		list.add(12);
//		list.add(91);
		for(int i = 1; i<=15; i++) {
			list.add(2*i);
		}
		System.out.println(list);
		
		
	}

	@Override
	public String toString() {
		return "CustomArrayList [data=" + Arrays.toString(data) + ", size=" + size + "]";
	}

}
