package com.oops;

public class Employee extends Organization {

	Employee() {
		
		this(10);
		this.healthInsurance();
		System.out.println("Employee Constructor");
		
	}
	
	Employee(int idNo) {
		System.out.println("Employee Constructor with parameter" + idNo);
	}
	
	@Override
	void healthInsurance() {
		
		System.out.println("Update insurance details ");
		// TODO Auto-generated method stub
		
	}

	@Override
	void personalAddress() {
		// TODO Auto-generated method stub
		
	}
	
	public void processForNewEmp() {
		System.out.println("Common for all employees");
	}
	
	public static void main(String[] args) {
		
		Organization obj = new Employee();
		
	}

}
