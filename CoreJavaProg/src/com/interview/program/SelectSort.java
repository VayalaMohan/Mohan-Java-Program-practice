package com.interview.program;

public class SelectSort {
	
	public static void main(String[] args) {
		
		int a[] = {6,4,9,1,3,1};
		for (int i = 0; i < a.length -1 ; i++) {
			
			int min = i;
			int temp;
			for (int j = i +1; j<a.length; j++) {
				if (a[j] < a[min]) {
					min = j;
				}				
			}
			
			temp = a[i];
			a[i] = a[min];
			a[min] = temp;
			
		}
		
		for (int i = 0; i <a.length; i ++) {
			System.out.println(a[i]);
		}
	}

}
