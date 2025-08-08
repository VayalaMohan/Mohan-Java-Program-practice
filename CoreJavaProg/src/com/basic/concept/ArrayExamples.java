package com.basic.concept;

import java.util.ArrayList;
import java.util.List;

/**
 * Array : It is an object to store collection of homogeneous elements stored in fixed memory location.
 *         it allo to fetch and add element by index.
 *Drawbacks : fixed size memory.not allow to modify the size.
 *            It allow homogeneous element      
 *         
 * @author Mohan
 *
 */
public class ArrayExamples {
	
	public static void main(String[] args) {
		
		int[] a = new int[3];
		a[0] = 3;
		a[2] = 4;
		int[] b = a.clone();
		System.out.println("Mohan");
		//System.out.println(a.length);
		
		List<String> list = new ArrayList<>();
		
		//System.out.println(list.get(1));
		
	}

}
