package com.basic.prog;

public class EvenFirstUtil {
	
	public static void main(String[] args) {
		
		int[] list = {3,1,4,6,5,8,4,10};
		int length = list.length;
		int temp;
		for (int i = 0; i < length; i++) {
		  for (int j = i + 1; j < length; j++) {
			 if(list[i] % 2 != 0 && list[j] % 2 == 0) {	
				 
				 temp = list[i];
				 list[i] = list[j];
				 list[j] = temp;
			 }
				
			}
		}
		for (int i = 0; i < length; i++) {
			System.out.println(list[i]);
		}
		
	}

}
