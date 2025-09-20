package com.core.compare.sort;

import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.List;

public class Accounts implements Comparator<Accounts> {

	private String name;
	private int accno;
	private int salary;

	public Accounts(String name, int accno, int salary) {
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
	public int compare(Accounts o1, Accounts o2) {
		return o1.getName().compareTo(o2.getName());
	}
	
	public static void main(String[] args) {
	        
			List<Accounts> list =  new ArrayList<Accounts>();
			list.add(new Accounts("mohan", 1, 100));
			list.add(new Accounts("vayala", 7, 700));
			list.add(new Accounts("adi", 2, 10));
			list.add(new Accounts("zebra", 10, 1000));
			list.add(new Accounts("zzz", 3, 20));
			list.add(new Accounts("babu", 8, 10000));
			//Collections.sort(list, COM_ACCNO);
			Collections.sort(list, (s1, s2)-> s1.getName().compareTo(s2.getName()));
			
			//list.sort((s1, s2) -> s1.getName().compareTo(s2.getName()));
			//Comparable
			//Collections.sort(list);		
			//list.forEach(a -> System.out.println("name: "+a.getName() + "sal: "+ a.getSalary() + "accno :"+a.getAccno()));
			
			//Comparator
			//Collections.sort(list, (s1, s2) -> s1.getName().compareTo(s2.getName()));
			
			list.forEach(a -> System.out.println("name: "+a.getName() + "sal: "+ a.getSalary() + "accno :"+a.getAccno()));
			
			
		
	}

}
