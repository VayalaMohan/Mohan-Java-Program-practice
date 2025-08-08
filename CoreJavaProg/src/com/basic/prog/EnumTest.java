package com.basic.prog;

public class EnumTest {

	public static void main(String[] args) {
		if (OperationStatus.OPEN.getCode() == 1) {
			System.out.println("OPEN");
		} else {
			System.out.println("CLOSED");
		}
	}

}
