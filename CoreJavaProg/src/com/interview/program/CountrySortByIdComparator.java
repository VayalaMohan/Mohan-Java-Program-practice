package com.interview.program;

import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.TreeMap;

public class CountrySortByIdComparator implements Comparator<Student> {

	@Override
	public int compare(Student arg0, Student arg1) {
		return (arg0.getRank() < arg1.getRank() ? -1 : arg0.getRank() > arg1.getRank() ? 1 : 0);
	}

	public static void main(String[] args) {

		List<Student> studentList = new ArrayList<Student>();

		Student s1 = new Student("Mohan", 3, "7th");
		Student s2 = new Student("Babu", 1, "9th");
		Student s3 = new Student("Malli", 5, "7th");
		Student s4 = new Student("Vinay", 2, "7th");

		studentList.add(s1);
		studentList.add(s2);
		studentList.add(s3);
		studentList.add(s4);

		Collections.sort(studentList, new CountrySortByIdComparator() {

			@Override
			public int compare(Student arg0, Student arg1) {
				return (arg0.getName().compareTo(arg1.getName()));
			}
		});

		Collections.sort(studentList, new CountrySortByIdComparator());
		for (Student s : studentList) {

			System.out.println(s.getRank());
			System.out.println(s.getName());
		}

		Collections.sort(studentList, (c, d) -> c.getRank() > d.getRank() ? -1 : c.getRank() < d.getRank() ? 1 : 0);

		for (Student s : studentList) {

			System.out.println(s.getRank());
			System.out.println(s.getName());
		}
	}

}
