package com.basic.concept;

public class EncapChildB extends EncapChildA {
	
	public int salary = 100;
	
    public EncapChildB() {
		this(10);
	}

	public EncapChildB(int a) {
		this(100, 200);
	}
	
	public EncapChildB(int a, int b){
		super(100, 200);
		System.out.println(super.salary);
	}

	public int getSalary() {
		return salary;
	}

	public void setSalary(int salary) {
		this.salary = salary;
	}

}
