package com.innerclass;

class A {
	
	private class B {
		
		private void getBal() {
			System.out.println("inner gteBal method{}");
		}
		
	}
	
	private void getSal() {
		System.out.println("inner gteSal method{}");
	}
	
	public static void main(String[] args) {
		
		A a = new A();
		A.B b = a.new B();		
		a.getSal();
		b.getBal();
	}

}
