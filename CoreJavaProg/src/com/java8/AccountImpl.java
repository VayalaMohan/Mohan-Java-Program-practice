package com.java8;

public class AccountImpl implements Account {

	@Override
	public boolean createAccount() {
		return false;
	}
	public int getAccountNumber() {
    	System.out.println("Child getAccountNumber");
    	return 1;
    }
    public int salary() { 
    	System.out.println("Parent salary method(){}:");
    	return 100;
    }
    static int getBal() {
    	return 200;
    }
    static int getAccNum() {
    	return 2;
    }
    
    int salaryDetails() { 
    	System.out.println("Parent salary method(){}:");
    	return 100;
    }
	
	public static void main(String[] args) {
		Account.getBal();
		//Account.getAccountNumber()
		Account pa = new AccountImpl();
		pa.getAccountNumber();		
	}

}
