package com.file;

import java.io.Serializable;

public class Account implements Serializable {
	
	private String name;
	private static String address;
	private transient int salary;
	
	public Account(String name, String address, int salary) {
		super();
		this.name = name;
		this.address = address;
		this.salary = salary;
	}

	public String getName() {
		return name;
	}

	public void setName(String name) {
		this.name = name;
	}

	public String getAddress() {
		return address;
	}

	public void setAddress(String address) {
		this.address = address;
	}

	public int getSalary() {
		return salary;
	}

	public void setSalary(int salary) {
		this.salary = salary;
	}
	
	@Override
    public String toString() {
        return "MyClass{" +
                "name='" + this.name + '\'' +
                ", address=" + this.address +
                ", salary=" + this.salary +
                '}';
    }

}
