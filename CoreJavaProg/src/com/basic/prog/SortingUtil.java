package com.basic.prog;

public class SortingUtil {
	
	
	private static int[] ascendingOrder(int[] array) {
		
		int arrayLen = array.length;
		for(int i = 0; i < arrayLen; i++) {
			for(int j =  i + 1; j < arrayLen; j++) {
				if(array[i] > array[j]) {
					 int temp = array[j];
					 array[j] = array[i];
					 array[i] = temp;
				}
				
			}
		}
		return array;
	}
	
	private static int[] decendingOrder(int[] array) {
			
			int arrayLen = array.length;
			for(int i = 0; i < arrayLen; i++) {
				for(int j =  i + 1; j < arrayLen; j++) {
					if(array[i] < array[j]) {
						 int temp = array[j];
						 array[j] = array[i];
						 array[i] = temp;
					}
					
				}
			}
			return array;
		}
	
	public static void main(String[] args) {
		
		int[] listRank = {3,4,2,1,4,6,99,2, 1};		
		//int[] ascenorder = ascendingOrder(listRank);
		int[] ascenorder = decendingOrder(listRank);				
		for (int i = 0; i < ascenorder.length; i++) {
			System.out.println(ascenorder[i]);
		}
	}

}
