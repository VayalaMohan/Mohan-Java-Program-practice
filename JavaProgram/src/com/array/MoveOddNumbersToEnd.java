package com.array;

public class MoveOddNumbersToEnd {

	public static void main(String[] args) {
		
		int[] array ={1,0,3,0,5,6,0,8};
		for(int i = 0; i < array.length; i++) {
			for(int j = i +1; j < array.length; j++) {
				if(array[i] == 0 && array[j]  != 0) {
					int tmp = array[j];
					array[j] = array[i];
					array[i] = tmp;
					break;
				}
			}
		}
		
		for(int i :array) {
			System.out.println(i);
		}
		
		
	}
}
