package com.java8;

public class Student {
	
	public String name;
	public int rollNum;
	public Address address;
	
	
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
	public Address getAddress() {
		return address;
	}
	public void setAddress(Address address) {
		this.address = address;
	}
	
	
}
