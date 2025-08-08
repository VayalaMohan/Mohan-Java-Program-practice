package com.basic.concept;

public class EncapChildA {
	
	public int salary = 10;
	
	public EncapChildA() {
		super();
	}

	public EncapChildA(int a) {
		this();
	}
	
	public EncapChildA(int a, int b){
		this(a);
	}

	public int getSalary() {
		return salary;
	}

	public void setSalary(int salary) {
		this.salary = salary;
	}

}
