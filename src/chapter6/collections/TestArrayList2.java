package chapter6.collections;

import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import java.util.Set;

public class TestArrayList2 {

	public static void main(String[] args) {
		List<String> list = new ArrayList<>();
		addValues(list);
		printValues(list);
		
		Set<String> mySet = new HashSet<String>();
		mySet.add("hello");
		mySet.add("java");
		mySet.add("hello");
		mySet.add("spring");
		for (String value : mySet) {
			System.out.println(value);
			
		}
	}
	
	public static void  addValues(List<String> values) {
		values.add("고길동");
		values.add("둘리");
		values.add("희동이");
	}
	
	public static void printValues(List<String> values) {
		for(String value : values ) {
			System.out.println(value);
		}//for
	}
	
}
