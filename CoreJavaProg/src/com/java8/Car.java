package com.java8;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;
import java.util.function.Supplier;

public class Car {

	public Car create(final Supplier<Car> supplier) {
		
		Car car = supplier.get();
		return car;
	}

	public static void collide(Car car) {
		System.out.println("Collided " + car.toString());
	}

	public void follow(final Car another) {
		System.out.println("Following the " + another.toString());
	}

	public void repair() {
		System.out.println("Repaired " + this.toString());
	}
	
	
	
	public static void main(String[] args) {
		
		Car car = new Car().create(Car :: new);
		List<Car> list = new ArrayList<>();
		list.add(car);
		list.forEach(Car:: collide);
		
		System.out.println(car);	
		Optional< String > fullName = Optional.ofNullable( null );
		if (fullName.isPresent()) {
			
		}
		
	}
}
