package com.java13_14;

public class SwitchUtil {
	
	public static int getSal(int rank) {
		
		return switch(rank) {
		case 1 : {
			yield 100;
		}
		case 2 : {
			yield 50;
		}
		default :  yield 1;
		};
	}
	
	public static int getAmount(int rank) {

		return switch (rank) {
		case 1, 2 -> 100;
		case 3, 4, 5 -> 50;
		default -> 10;
		};
	}
	
	public static int getEmployeeRecord(Employee e) {

		return switch (e) {
		case Employee a -> 100;
		};
	}
	
	public static void main(String[] args) {
		
		System.out.println(SwitchUtil.getSal(1));
	}

}
