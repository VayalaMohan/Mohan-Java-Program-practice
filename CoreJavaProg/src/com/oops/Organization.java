package com.oops;

public abstract class Organization {
	
	public Organization() {
		System.out.println("Organization Constructor");
	}
	
	public void processForNewEmp() {
		System.out.println("Common for all employees");
	}
	
	abstract void healthInsurance();
	abstract void personalAddress();
	
	public static void main(String[] args) {
		new Organization() {

			@Override
			void healthInsurance() {
				// TODO Auto-generated method stub
				
			}

			@Override
			void personalAddress() {
				// TODO Auto-generated method stub
				
			}};
	}

}
