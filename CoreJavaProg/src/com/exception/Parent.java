package com.exception;

public class Parent {
	
	public int getInterest(int amount, int interest) throws Exception {

		System.out.println("Parent");
		return amount / interest;

	}

	public static void main(String[] args) {
		System.out.println("Mohan");
	}

}
