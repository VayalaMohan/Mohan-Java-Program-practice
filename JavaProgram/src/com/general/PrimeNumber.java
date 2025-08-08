package com.general;

public class PrimeNumber {
	
	public static void main(String[] args) {
		
		int prime =5;
		boolean isPrime = false;
		
		for(int i =2; i < prime; i++) {
			
			if(prime % i == 0) {
				isPrime = true;
				break;
			}
		}
		
		if(isPrime) {
			System.out.println("Is not prime number : "+ prime);
		} else {
			System.out.println("Is prime number : "+ prime);
		}
		
	}

}
