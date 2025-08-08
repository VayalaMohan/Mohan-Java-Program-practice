package com.exception;

public class ExceptionUtil {
	
	public static void getInterest(int amount) {
       int a = 100;		
		try {
			 int b = a /0;
		} catch (NullPointerException | ArithmeticException e) {
			throw new ArithmeticException("Amount can't be divide by zero. please correct it");
		}
		
		
	}
	
	public static void main(String[] args) {
		
		System.out.println("Begin operation");
		//getInterest(100);
		try {
			getInterest(100);
		}catch (ArithmeticException e )
		{
			System.out.println("AR Catch block");
		}/*
		catch (Exception e)
		{
			System.out.println("EX Catch block");
		} */finally {
			System.out.println("Release resource");
		}
		
		System.out.println("End operation");
	}
	

}
