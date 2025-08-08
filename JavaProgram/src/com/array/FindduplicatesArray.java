package com.array;

import java.util.Arrays;

public class FindduplicatesArray {
	
	public static void main(String[] args) {		
		int array[] = {3,1,3,5,1,3,3,1};		
		Arrays.sort(array);		
		for(int i = 0; i< array.length; i++) {
			int count = 1;
			for(int j = i + 1; j< array.length; j++) {
				if(array[i] == array[j]) {
					count +=1;
				} else {
					break;
				}				
				
			}
			i += count -1;
			if(count > 1) {
				System.out.println("duplicates : " +array[i]);
			}
			
			
		}
		
		
		
	}

}
