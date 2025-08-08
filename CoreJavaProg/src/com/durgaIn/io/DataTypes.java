package com.durgaIn.io;

public class DataTypes {

	static int count;

	public static void main(String[] mohan) {

		// decemial,octa literal,hexadecemial
		// instance, static and local variable.
		//
		char x = 65123;
		int y = 97;
		char z = '\n';
		int size = 23;
		size++;
		System.out.println(x + " ," + y + ", " + z);
		System.out.println("size: " + size);
		// getBal();
		getBal(10);
		getBal(10, 20);
		getBal(11, 22, 44);
	}

	public static void getBal(int b, Object... a) {

		
		for (Object balance : a) {
			
			if (balance instanceof Integer) {
				
			}
			--count;
		}
		System.out.println("Total count: " + count);
	}
}