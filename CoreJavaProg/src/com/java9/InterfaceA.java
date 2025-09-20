package com.java9;

public interface InterfaceA {
	
	//private method
	//improved try block
	
	private  static void getLocation() {
		System.out.println("Location of Company : ");
	}
	
	public default void setAddress() {
		
		getLocation();
		System.out.println("Default method");
	}

}
