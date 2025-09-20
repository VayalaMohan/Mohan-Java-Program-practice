package com.java13_14;

public record Employee(String name, int id) {
	
	static int sal = 100;
	 public Employee() {
		this("Mohan", 100);
	 }
	 
	 public Employee(int sal) {
		 this("SRI", 300);
	}
	 
	 public int getId() {
		 return this.id;
	 }
	 
	 
	 public static void main(String[] args) {
		
		 System.out.println(sal);
		 Employee employee = new Employee();
		 Employee employee2 = new Employee("SRI", 300);
		 Employee employee3 = new Employee(600);
		 
		 if(employee2 == employee3) {
			 System.out.println("==");
		 } else if(employee2.equals(employee3)) {
			 System.out.println(" Euals");
		 } else {
			 System.out.println("NOT  Euals");
		 }
		 
	}
	

}
