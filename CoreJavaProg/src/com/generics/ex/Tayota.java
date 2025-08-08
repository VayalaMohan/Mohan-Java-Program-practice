package com.generics.ex;

public class Tayota<T extends Car<T>> implements Car<T>{

	@Override
	public T getSpeed() {
		System.out.println("Toyota Speed");
		return null;
	}

	@Override
	public T price() {
		System.out.println("Toyota Price");
		return null;
	}

	@Override
	public T availability() {
		System.out.println("Toyota availability");
		return null;
	}
	
	

}
