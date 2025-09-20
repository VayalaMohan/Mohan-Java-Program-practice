package com.core.compare.sort;

import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.List;

public class Account implements Comparable<Account>{

	private String name;
	private int accno;
	private int salary;	
	
	public Account(String name, int accno, int salary) {
		super();
		this.name = name;
		this.accno = accno;
		this.salary = salary;
	}

	public String getName() {
		return name;
	}



	public void setName(String name) {
		this.name = name;
	}



	public int getAccno() {
		return accno;
	}



	public void setAccno(int accno) {
		this.accno = accno;
	}



	public int getSalary() {
		return salary;
	}



	public void setSalary(int salary) {
		this.salary = salary;
	}



	@Override
	public int compareTo(Account o) {
		return this.name.compareTo(o.getName());
	}
	
	public static Comparator<Account> COM_NAME = (s1, s2) -> s1.getName().compareTo(s2.getName());
	public static Comparator<Account> COM_ACCNO = (s1, s2) -> Integer.compare(s1.getAccno(), s2.getAccno());
	
	
	public static void main(String[] args) {
        
		List<Account> list =  new ArrayList<Account>();
		list.add(new Account("mohan", 1, 100));
		list.add(new Account("vayala", 7, 700));
		list.add(new Account("adi", 2, 10));
		list.add(new Account("zebra", 10, 1000));
		list.add(new Account("zzz", 3, 20));
		list.add(new Account("babu", 8, 10000));
		//Collections.sort(list, COM_ACCNO);
		Collections.sort(list);
		
		//list.sort((s1, s2) -> s1.getName().compareTo(s2.getName()));
		//Comparable
		//Collections.sort(list);		
		//list.forEach(a -> System.out.println("name: "+a.getName() + "sal: "+ a.getSalary() + "accno :"+a.getAccno()));
		
		//Comparator
		//Collections.sort(list, (s1, s2) -> s1.getName().compareTo(s2.getName()));
		
		list.forEach(a -> System.out.println("name: "+a.getName() + "sal: "+ a.getSalary() + "accno :"+a.getAccno()));
		
		
	}
	

}
