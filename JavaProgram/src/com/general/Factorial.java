package com.general;

public class Factorial {
	
	public static void main(String[] args) {
		
		int fact = 5;
		int factValue = 1;
		while(fact > 1) {
			factValue= factValue * fact;
			fact--;		
			
		}
		
		System.out.println(factValue);
	}

}
