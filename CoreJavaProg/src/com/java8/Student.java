package com.java8;

public class Student {
	
	private String name;
	private int rollNum;
	private Address address;
	
	public Student(String name, int rollNum, Address address) {
		super();
		this.name = name;
		this.rollNum = rollNum;
		this.address = address;
	}
	
	public String getName() {
		return name;
	}
	public void setName(String name) {
		this.name = name;
	}

	public int getRollNum() {
		return rollNum;
	}

	public void setRollNum(int rollNum) {
		this.rollNum = rollNum;
	}
	

}
