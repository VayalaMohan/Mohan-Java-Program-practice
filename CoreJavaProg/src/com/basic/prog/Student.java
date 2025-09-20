package com.basic.prog;
import java.util.Comparator;

public class Student implements Comparable<Student> {

	private String name;
	private int rank;
	private String standard;

	public Student(String name, int rank, String standard) {
		
		this.name = name;
		this.rank = rank;
		this.standard = standard;
	}
	
	public String getName() {
		return name;
	}

	public void setName(String name) {
		this.name = name;
	}

	public int getRank() {
		return rank;
	}

	public void setRank(int rank) {
		this.rank = rank;
	}

	public String getStandard() {
		return standard;
	}

	public void setStandard(String standard) {
		this.standard = standard;
	}

	public int compareTo(Student obj) {

		Student student = (Student) obj;

		return this.name.compareTo(student.getName());
	}
	
	public static final Comparator<Student> ByStandard = new java.util.Comparator<Student>() {
		
		public int compare(Student s1, Student s2) {
			
			return s1.getStandard().compareTo(s2.getStandard());
		}
	};
	
    public static final Comparator<Student> ByRank = new java.util.Comparator<Student>() {
		
		public int compare(Student s1, Student s2) {
			
			return Integer.compare(s1.getRank(), s2.getRank());
		}
	};
	
	public static final Comparator<Student> ByName = new java.util.Comparator<Student>() {
		
		public int compare(Student s1, Student s2) {
			
			return s1.getName().compareTo(s2.getName());
		}
	};
}
