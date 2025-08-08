package com.array;

public class LargestElementInArray {
	
	public static void main(String[] args) {
		int array[]={-1,6,2,1,5,170,9,46,78};
		
		int min = array[0];
		int max = array[0];
		for(int val : array) {
			if(val > max) {
				max = val;
			} else if(val < min) {
				min = val;
			}
		}
		System.out.println("max : "+ max + " min : "+min);
		
	}

}
