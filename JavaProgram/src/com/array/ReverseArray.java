package com.array;

public class ReverseArray {
	
	public static void main(String[] args) {
		
		int[] originalArray = {1,2,3,4,5,6};
		int first = 0;
		int last = originalArray.length -1;
		while(first < last) {
			int temp = originalArray[last];
			originalArray[last] = originalArray[first];
			originalArray[first] = temp;
			first++;
			last--;
		}
		
		for(int i = 0; i < originalArray.length; i++) {
			System.out.println(originalArray[i]);
		}
		
	}

}
