package com.file;

import com.durgaIn.io.Parent;

public class Child extends Parent {
	
	//public final static int sal;
	public int getbal = 300;
	
	/*Child() {
		this.sal = 20;
	}*/
	/*public void getBal() {
	   int accno;
		System.out.println("Child Balance: "+accno);
	}*/
	
	public void getAddress() {
		System.out.println("getAddress: child");
	}
	private void getAddress(int a) {
		System.out.println("getAddress: child "+a);
	}
	final void getAddress(int a, int b ) {
		System.out.println("getAddress: child "+a + "b"+b);
	}
	final void getAddress(int ...a ) {
		System.out.println("getAddress: more than "+a);
	}
	
	
	public static void main(String[] args) {
		
		//sal = 30;
		Parent par = new Parent();
		Child ch = new Child();
		Parent parchi = new Child();
		//par.getBal();
		/*ch.getBal();
		parchi.getName();
		ch.getName();*/
		ch.getAddress();
		ch.getAddress(10);
		ch.getAddress(20, 30);
		System.out.println(parchi.getbal);
	}

}
