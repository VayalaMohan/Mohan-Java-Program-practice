package com.java8;

@FunctionalInterface
public interface Account {//Runnable, Callable
	
	boolean createAccount();
	
    default int getAccountNumber() {
    	System.out.println("Parent getAccountNumber");
    	return 1;
    }
    default int salary() { 
    	System.out.println("Parent salary method(){}:");
    	return 100;
    }
    public static int getBal() {
    	System.out.println("Parent getBal(){}");
    	return 200;
    }
    static int getAccNum() {
    	System.out.println("Parent getAccNum(){}");
    	return 2;
    }
    
}
