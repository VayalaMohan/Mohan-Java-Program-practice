package com.generics.ex;

import java.util.ArrayList;
import java.util.List;

public class Test {
	
	public static void main(String[] args) {
		
		List<String> stringList = new ArrayList<String>();
		stringList.add("m");
		stringList.add("a");
		stringList.add("c");
		stringList.add("t");
		//add(stringList);
		List<Number> numList = new ArrayList<Number>();	
		numList.add(20);
		numList.add(2000);
		numList.add(2);
		numList.add(20000);		
		add(numList);
		List<Integer> intList = new ArrayList<Integer>();
		intList.add(10);
		intList.add(1000);
		intList.add(1);
		intList.add(10000);
		//add(intList);	
		
	}
	
	public static void add(List<? super Integer> list) {
		list.add(33333);	
		list.stream().forEach(System.out::println);
		
			
	}

}
