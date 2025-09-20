package com.exception;

public class Child extends Parent {

	public int getInterest(int amount, int interest) throws InterruptedException {

		System.out.println("Child");
		return amount / interest;

	}

	public static void main(String[] args) {
		
		Parent p = new Child();
		try {
			p.getInterest(100, 2);
		} catch (Exception e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
		
	}

}
