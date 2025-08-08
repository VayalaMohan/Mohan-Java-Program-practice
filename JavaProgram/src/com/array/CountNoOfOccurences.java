package com.array;

import java.util.Arrays;
import java.util.List;
import java.util.Map;
import java.util.function.Function;
import java.util.stream.Collectors;

public class CountNoOfOccurences {

	public static void main(String[] args) {

		//int[] students1 = {1,1,2,3,2,1,3, 4};        
		/*
		 * Map<Integer, Integer> count = new HashMap<>(); for (int i = 0; i <
		 * students.length; i++) { if (count.containsKey(students[i])) {
		 * count.put(students[i], count.get(students[i]) + 1); } else {
		 * count.put(students[i], 1); } } System.out.println(count);
		 */
		/*
		 * Arrays.sort(students); for(int i = 0; i< students.length; i++) { int count
		 * =1; for(int j = i + 1; j< students.length; j++) { if(students[i] ==
		 * students[j]) { count += 1; } } //System.out.println(students[i] +
		 * " count is : "+ count); i = i + count -1; }
		 */
		
		
		//java 8 solution
		List<Integer> noOfOccurenceList = Arrays.asList(1,1,2,3,2,1,3, 4);
		Map<Integer, Long> res = noOfOccurenceList.stream().collect(Collectors.groupingBy(Function.identity(), Collectors.counting()));
		res.forEach((key, value)-> System.out.println("Value :"+key +" count :"+value));
		
		

	}

}
