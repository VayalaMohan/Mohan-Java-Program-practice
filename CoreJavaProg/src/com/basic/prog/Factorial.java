package com.basic.prog;

public class Factorial {

	public static void main(String[] args) {

		int input = 6;
		int factorial = 1;
		while (input > 0) {
			factorial = factorial * input;
			input--;

		}
		System.out.println("factorial : " + factorial);
	}

}
