package com.java8.functional.sample;

import java.util.Random;
import java.util.function.Supplier;

/**
 * public interface Supplier<T> {
    T get();
   }
 * @author Mohan
 *
 */
public class SupplierUtil {
	
	public static void main(String[] args) {		
		Supplier<Integer> result = () -> new Random().nextInt(10);
		Integer re = result.get();
		System.out.println(re);
	}

}
