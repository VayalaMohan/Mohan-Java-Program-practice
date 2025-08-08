package com.interview.program;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public class ComparableUtil {
	
	public static void main(String[] args) {
		
		List<Student> studentList = new ArrayList<Student>();
		
		Student s1 = new Student("Mohan", 3, "5th");
		Student s2 = new Student("Babu", 1, "9th");
		Student s3 = new Student("Malli", 5, "6th");
		Student s4 = new Student("Vinay", 2, "7th");
		
		studentList.add(s1);
		studentList.add(s2);
		studentList.add(s3);
		studentList.add(s4);
		
		
		Collections.sort(studentList);
		
		System.out.println(".....comparable ......");
		for (Student s : studentList) {			
			System.out.println(s.getName());
		}
		
        Collections.sort(studentList, Student.ByName);
		
		System.out.println(".....comparaor by Name ......");
		for (Student s : studentList) {			
			System.out.println(s.getName());
		}
		
        Collections.sort(studentList, Student.ByStandard);
		
		System.out.println(".....comparaor by Standard ......");
		for (Student s : studentList) {			
			System.out.println(s.getStandard());
		}
		
        Collections.sort(studentList, Student.ByRank);
		
		System.out.println(".....comparaor by ByRank ......");
		for (Student s : studentList) {			
			System.out.println(s.getRank());
		}
	}

}
