package com.oops;

public abstract class Department {
	
	private static int branch;
	
	static {
		branch = 10;
	}
	
	Department() {
	}
	
	public void getBal() {
		System.out.println("getBal()");
	}
	
	public abstract void getSal();
	
	
	public static void main(String[] args) {
		
		Department de = new Department() {

			@Override
			public void getSal() {
				// TODO Auto-generated method stub
				
			}};
		de.getBal();
	}
	

}
