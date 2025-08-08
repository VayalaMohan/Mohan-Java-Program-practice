package com.array;

public class RemoveElementArray {
	
	public static void main(String[] args) {
		
		int[] orgArray = {1,2,3,4,5};
		int[] finalArray = new int[orgArray.length -1];
		int removeIndex = 2;
		int k = 0;
		
		for(int i = 0; i < orgArray.length; i++) {
			if(removeIndex != i) {
				finalArray[k] = orgArray[i];
				k++;
			}
		}
		
		for(int i=0; i < finalArray.length; i++) {
			System.out.println(finalArray[i]);
		}
		
	}
	

}
