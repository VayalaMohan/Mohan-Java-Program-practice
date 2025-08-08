package com.array;

import java.util.HashSet;

public class MissingInteger {
	
	public static void main(String[] args) {
		
		int[] array = {1,3,6,4,1,2,1};
		HashSet<Integer> list = new HashSet<>();
		
		  for(int i = 0; i < array.length; i++) { list.add(i+1); }
		 
		for(int val : array) {
			list.remove(val);
		}
		list.stream().forEach(a-> System.out.println(a));
		
		
		
		
	}

}
