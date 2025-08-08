package com.java8;

public class MethodReference {

	public static void getSalary() {
		System.out.println("Get salary");
	}

	public static void main(String[] args) {

		MethodRefInterface ref = MethodReference::getSalary;
		ref.getBalance();
	}

}
