package com.java8.functional.sample;

public class MethodRef {
	
	public static void getBalance(String name) {
		System.out.println("MethodRef getBalance : "+name);
	}
	
	public void getAccount(String name) {
		System.out.println("MethodRef getAccount : "+name);
	}
	
	public static void main(String[] args) {
		
		MDInter interf = MethodRef :: getBalance;
		interf.getBalance("Mohan");
		
		MethodRef ref = new MethodRef();
		MDInter inter = ref :: getAccount;
		inter.getBalance("Mohan Vayala");
	}

}
