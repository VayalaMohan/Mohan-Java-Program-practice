/**
 * 
 */
package com.java8;

import java.util.Arrays;
import java.util.List;

/**
 * @author Mohan
 *
 */
public class LamdaEx {

	
	/**
	 * @param args
	 */
	public static void main(String[] args) {
		
		List<String> student = Arrays.asList("m", "a", "t");
		student.forEach(n -> {
			System.out.println("name : " + n);
		});
		
		student.forEach(a -> System.out.print(a));
		//desending order
		student.sort((e1, e2) -> e2.compareTo(e1));
		student.stream().forEach(a-> System.out.println(a));
		student.sort((e1, e2) -> e1.compareTo(e2));
		student.forEach(s-> System.out.println(s));
		
		student.forEach(n-> System.out.println("name2 : " + n));
		

	}

}
