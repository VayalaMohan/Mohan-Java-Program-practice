package com.oops;

public abstract class Organization {
	
	Organization() {
		System.out.println("Organization Constructor");
	}
	
	public void processForNewEmp() {
		System.out.println("Common for all employees");
	}
	
	abstract void healthInsurance();
	abstract void personalAddress();
	
	public static void main(String[] args) {
		//new AbstracttUtil();		
	}

}
