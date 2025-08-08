package com.java8;

public class MainMethodExa {
	
	public static void main(String[] args) {
		
		FunInterfaceEx a1 = () ->System.out.println("GetBalance");
		a1.getbalance();
		
		Vayala sum = (a, b) -> a + b; 
		System.out.println(sum.getFamilySalary(10, 20)); 	
	}	

}
