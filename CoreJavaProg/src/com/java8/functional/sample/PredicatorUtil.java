package com.java8.functional.sample;

import java.util.Arrays;
import java.util.List;
import java.util.function.Predicate;
import java.util.stream.Collector;
import java.util.stream.Collectors;

/**
 * @FunctionalInterface
   public interface Predicate<T> {
  boolean test(T t);
  }
 * @author Mohan
 *
 */
public class PredicatorUtil {
	
	public static void main(String[] args) {
		
		Predicate<Integer> isGraterThan5 = x -> x >5;
		
		List<Integer> marks = Arrays.asList(1,4,5,6,7,8,9,2,3,4);
		
		List<Integer> result = marks.stream().filter(isGraterThan5).collect(Collectors.toList());
		System.out.println(result.size());
		//test method
		if(isGraterThan5.test(8)) {
			System.out.println("Grater than 5");
		}
		
	}

}
