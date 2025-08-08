package com.java8;

public class Address {
	
	public int doorNumb;
	public String street;
	public String state;
	public int pinNum;	
	
	public Address(int doorNumb, String street, String state, int pinNum) {
		super();
		this.doorNumb = doorNumb;
		this.street = street;
		this.state = state;
		this.pinNum = pinNum;
	}
	
	public Number getDoorNumb() {
		return doorNumb;
	}
	public void setDoorNumb(int doorNumb) {
		this.doorNumb = doorNumb;
	}
	public String getStreet() {
		return street;
	}
	public void setStreet(String street) {
		this.street = street;
	}
	public String getState() {
		return state;
	}
	public void setState(String state) {
		this.state = state;
	}
	public int getPinNum() {
		return pinNum;
	}
	public void setPinNum(int pinNum) {
		this.pinNum = pinNum;
	}

}
