package com.basic.prog;

import java.util.Arrays;
import java.util.Collection;
import java.util.stream.Stream;

public class StramUtil {
	
	public static void main(String[] args) {
		
		//1. create empty stream
		Stream<String> list = Stream.empty();
		//2. convert collection object to Stream
		Collection<String> collList = Arrays.asList("Mango", "Banana","Apple");
		Stream<String> srList = collList.stream();
		Stream<Integer> builder = Stream.<Integer>builder().add(2).add(3).build();
		
		
		//Stream<String> list = Stream.of("Mohan", "Vayala","Sri");
		//list.forEach(a-> System.out.println(a));
		if(list.findAny().isPresent()) {
			System.out.println("Stream empty");
		} else {
			System.out.println("Stream is not mpty");
		}		
		
	}

}
