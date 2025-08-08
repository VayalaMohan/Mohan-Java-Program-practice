package com.java8;

public class DoubleOperator {
	
	public void getSalaray(){
		
		System.out.println("Double operator");
	}
	
	public static void main(String[] args) {
		DoubleOperator test = new DoubleOperator();
		DoubleOperInt doi = test::getSalaray;
		doi.getSalaray();
		
	}

}
