package com.io.test;

public class ObjectUtil implements Cloneable {

	private String name;
	private int accno;
	private long accNo;
   
	ObjectUtil(int accno) {
		this.accno = accno;
	}
	public String getName() {
		return name;
	}

	public void setName(String name) {
		this.name = name;
	}

	public int getAccno() {
		return accno;
	}

	public void setAccno(int accno) {
		this.accno = accno;
	}

	public long getAccNo() {
		return accNo;
	}

	public void setAccNo(long accNo) {
		this.accNo = accNo;
	}
	
	public Object clone() throws CloneNotSupportedException {		
		return (ObjectUtil)super.clone();		
	}

	public boolean equals(Object obj) {		
		ObjectUtil obj3 = (ObjectUtil)obj;
		return this.accno == obj3.accno;
	}
	public static void main(String[] args) throws CloneNotSupportedException {
		
		ObjectUtil obj = new ObjectUtil(123);
		ObjectUtil obj1 = new ObjectUtil(123);
		
		
		if (obj.equals(obj1)) {
			System.out.println("true");
		} else {
			System.out.println("false");
		}
		
		obj.setAccno(1234);
		System.out.println("object"+ obj.getAccno());
		ObjectUtil clone = (ObjectUtil)obj.clone();
		clone.setAccno(6789);
		System.out.println(clone.equals(clone));
		
		System.out.println("clone"+ clone.getAccno()); 
		System.out.println("object"+ obj.getAccno());
	}

}
