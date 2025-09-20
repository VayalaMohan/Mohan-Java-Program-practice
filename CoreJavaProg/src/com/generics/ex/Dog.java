package com.generics.ex;

public class Dog<T extends Animal > {

	T eat;
	T bargs;
	T price;
	
	Dog(T eat) {
		this.eat = eat;
	}
	
	public T eat() {
		// TODO Auto-generated method stub
		return this.eat;
	}

	public T bargs() {
		// TODO Auto-generated method stub
		return this.bargs;
	}

	public T price() {
		// TODO Auto-generated method stub
		return this.price;
	}
	
	public static void main(String[] args) {
		Dog<Cat> dog = new Dog<Cat>(new Cat ("Veg", 10000, "Black"));
		Cat cat = dog.eat;
		System.out.println(cat.getName());
	}

}
