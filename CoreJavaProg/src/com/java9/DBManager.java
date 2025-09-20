package com.java9;

public class DBManager implements AutoCloseable {

	
	public void getDBConnection() {
		System.out.println("Established DB connection");
	}
	
	public static void getStaticDBConnection() {
		System.out.println("Established DB connection with Static block");
	}
	
	@Override
	public void close() throws Exception {
		System.out.println("Closed db connection");
		
	}
	
	public static void main(String[] args) throws Exception {
		
		DBManager db = new DBManager();
		try(db) {
			System.out.println("Checking");
		}
	}

}
