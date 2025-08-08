package com.general;

public class InvertedStarPattern {
	
	public static void main(String[] args) {
		
		int val = 5;
		
		for(int i = 1; i <= val; i++) {
			
			for(int j = i; j <= val; j++) {
				System.out.print(" ");
			}
			for(int k = 1; k <= i; k++) {
				System.out.print("* ");
			}
			
			System.out.println();
			
		}
		
       for(int i = 1; i <= val; i++) {
			
			for(int j = 1; j <= i; j++) {
				System.out.print(" ");
			}
			for(int k = i; k <= val; k++) {
				System.out.print("* ");
			}
			
			System.out.println();
			
		}
		
		
	}
}
