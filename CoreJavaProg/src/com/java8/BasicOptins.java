package com.java8;

import java.util.Optional;

public class BasicOptins {
	
	public static void main(String[] args) {
		String name = "Mohan";
		String name_null = null;
		//ofNullable() -> return reference of Optional object with spacified value or type
		//pass null -> return empty object.
		Optional< String > fullName = Optional.ofNullable(name);
		Optional< String > fullName_null = Optional.ofNullable(name_null);
		System.out.println( "Full Name is set? " + fullName.isPresent() );
		System.out.println( "Full Name: " + fullName.orElseGet( () -> "[none]" ) );
		System.out.println( fullName.map( s -> "Hey " + s + "!" ).orElse( "Hey Stranger!" ) );
		System.out.println( "NULL Full Name is set? " + fullName_null.isPresent() );
		System.out.println( "Full Name: " + fullName_null.orElseGet( () -> "[none]" ) );
		System.out.println( fullName_null.map( s -> "Hey " + s + "!" ).orElse( "Hey Stranger!" ));
		
		name = null;
		Optional< String > firstName = Optional.of(name);
		System.out.println( "First Name is set? " + firstName.isPresent() );
		System.out.println( "First Name: " + firstName.orElseGet( () -> "[none]" ) );
		System.out.println( firstName.map( s -> "Hey " + s + "!" ).orElse( "Hey Stranger!" ) );
		System.out.println();
		
	}

}
