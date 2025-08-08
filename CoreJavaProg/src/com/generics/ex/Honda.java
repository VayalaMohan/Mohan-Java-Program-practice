package com.generics.ex;

public class Honda <T extends Car<T>> implements Car<T>{

	@Override
	public T getSpeed() {
		System.out.println("Honda getSpeed");
		return null;
	}

	@Override
	public T price() {
		System.out.println("Honda price");
		return null;
	}

	@Override
	public T availability() {
		System.out.println("Honda availability");
		return null;
	}

}
