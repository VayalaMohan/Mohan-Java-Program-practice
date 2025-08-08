package com.array;

public class SortString {
	
	private static int compareTo(String s1, String s2) {
		
		int l1 = s1.length();
		int l2 = s2.length();
		int min = l1 < l2 ? l1 : l2;
		
		for(int i = 0; i < min; i++) {
			
			char s1c = s1.charAt(i);
			char s2c = s2.charAt(i);
			if(s1c != s2c) {
				 return  s1c - s2c;
			}
		}
		
		return l1 -l2;
		
	}
	
	public static void main(String[] args) {
		
		 String[] arr = { "Zebra","Banana", "Apple", "Mango", "Cherry" };
		 
		 for(int i = 0; i < arr.length -1; i++) {
			 for(int j = 0; j < arr.length -i -1; j++) {
				 if(compareTo(arr[j], arr[j+1]) > 0) {
					
					 String temp = arr[j];
					 arr[j] = arr[ j + 1];
					 arr[ j + 1] = temp;					 
				 } 
			 }
			 
		 }
		  for(String val : arr) {
			 System.out.println(val); 
		  }
		 
	}

}
