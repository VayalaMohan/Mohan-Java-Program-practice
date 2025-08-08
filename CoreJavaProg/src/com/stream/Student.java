package com.stream;

import java.util.Arrays;
import java.util.List;
import java.util.stream.Collectors;
import java.util.stream.Stream;

public class Student {
	
	public static void main(String[] args) {
		
		List<String> fruits = Arrays.asList("mango", "banana","grapes","appale","orange"); 
		//Stream<String> fruits = Stream.of("mango", "banana","grapes","appale","orange");
		Long gcount = fruits.stream().filter(a-> a.contains("g")).count();
		System.out.println("g: letter count" + gcount);
		List<String> glist = fruits.stream().filter(a-> a.contains("g")).collect(Collectors.toList());
		System.out.println("g: list"+ glist);
		List<String> glistUpper = fruits.stream().filter(a-> a.contains("g")).map(a-> a.toUpperCase()).collect(Collectors.toList()); 
		System.out.println("g: uppser"+ glistUpper);
		
		fruits.forEach(a-> {
			System.out.println("foreach:"+a);
		});
		
		fruits.stream().filter(a-> a.contains("g")).forEach(a-> {System.out.println(a);});
		
	}

}
