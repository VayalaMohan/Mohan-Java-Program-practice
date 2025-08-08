package com.array;

public class MoveZerosToEnd {
	
	public static void main(String[] args) {
		
		int[] array ={0,1,2,0,4,0,5,0};
		
		int zero = 0;
		int nonZero = 0;
		while(nonZero < array.length) {
			if(array[nonZero] != 0) {
				
				int tmp = array[zero];
				array[zero] = array[nonZero];
				array[nonZero] = tmp;
				zero++;
				nonZero++;
			} else {
				nonZero++;
			}
			
		}
		
		for(int i : array) {
			System.out.println(i);
		}
				
	}

}
