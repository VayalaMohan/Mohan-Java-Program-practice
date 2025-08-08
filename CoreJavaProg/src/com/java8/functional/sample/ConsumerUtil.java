package com.java8.functional.sample;

import java.util.Arrays;
import java.util.List;
import java.util.function.Consumer;

/**
 * Represents an operation that accepts a single input argument and 
 * returns no result. Unlike most other functional interfaces, 
 * Consumer is expected to operate via side-effects
 * Java 8's — Consumer, Predicate, Supplier, and Function
 * @author Mohan *
 */
public class ConsumerUtil {
	
	public static void getResult(Consumer<List> res) {
		List<String> students = Arrays.asList("Mohan", "sri", "vayala");
		res.accept(students);		
	}
	
	public static void main(String[] args) {
		
		Consumer<String> res = (input) -> System.out.println(input);
		//res.accept("Mohan");
		List<String> students = Arrays.asList("Mohan", "sri", "vayala");
		Consumer<List> resList = (input) -> input.stream().forEach(a -> System.out.println("Result:"+a));
		//resList.accept(students);
		getResult(resList);
	}

}
