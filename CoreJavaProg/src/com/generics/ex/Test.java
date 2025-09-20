package com.generics.ex;

import java.util.ArrayList;
import java.util.List;

public class Test {
	
	public static void main(String[] args) {
		
		List<String> stringList = new ArrayList<>();
		stringList.add("m");
		stringList.add("a");
		stringList.add("c");
		stringList.add("t");
		//List<?> tmp = stringList;
		//tmp.add("mohan");
		//stringList.add(2000);
		
		//addInList(stringList, 200);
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
		
		List<Byte> bytesList = new ArrayList<Byte>();
		bytesList.add((byte)10);
		bytesList.add((byte)1000);
		bytesList.add((byte)1);
		bytesList.add((byte)10000);
		
		//super
		//addNumber(intList);
		//addNumber(numList);
		
	}
	
	public static List<? extends Number> addInList(List<? extends Number> list, Integer number) {
		//list.add(number);
		list.stream().forEach(System.out::println);
		return list;
	}
	
	//extends
	public static void add(List<?> list) {
		//list.add(100);
		list.stream().forEach(System.out::println);			
	}
	
	//super
	public static void addNumber(List<? super Integer> lis, Integer number) {
		lis.add(number);
		lis.stream().forEach(System.out::println);			
	}

}
