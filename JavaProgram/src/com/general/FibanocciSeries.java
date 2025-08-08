package com.general;

public class FibanocciSeries {
	
	public static void main(String[] args) {
		
		int fib = 100;
		int previousVal = 0;
		int nextValue = 1;
		int factorial = 0;
		System.out.println(factorial);
		System.out.println(nextValue);
		for(int i = 0; nextValue < 100; i++) {
			factorial = previousVal + nextValue;
			previousVal = nextValue;
			nextValue = factorial;
			System.out.println(factorial);
			
		}
		
		
	}

}
