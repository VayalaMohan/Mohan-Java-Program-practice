package com.array;

import java.util.Arrays;

public class RemoveDuplicates {
	
	public static void main(String[] args) {
		
		int array[] ={1,2,3,4,5,4,2,1,3,8};
		Arrays.sort(array);
		
		int j = 0;
		for(int i = 0; i < array.length -1; i++) {
			if(array[i] != array[i+1]) {
				array[j] =array[i];
				j++;
			}
		}
		array[j++] = array[array.length -1];
		for(int k = 0; k < j; k++) {
			System.out.println(array[k]);
		}
		
	}

}
