package com.java8;

import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.List;

public class Subject {

	public String sub;
	public Integer marks;

	public Subject(String subj, int marks) {
		this.sub = subj;
		this.marks = marks;
	}

	public String getSub() {
		return this.sub;
	}

	public void setSub(String sub) {
		this.sub = sub;
	}

	public Integer getMarks() {
		return marks;
	}

	public void setMarks(Integer marks) {
		this.marks = marks;
	}

	public static void main(String[] args) {

		List<Subject> subList = new ArrayList<>();
		subList.add(new Subject("Telugu", 89));
		subList.add(new Subject("English", 85));
		subList.add(new Subject("Maths",95));
		subList.add(new Subject("Secience", 97));
		subList.add(new Subject("Social",89));
		subList.sort((s1, s2) -> s1.getSub().compareTo(s2.getSub()));
		//getSorting(subList);

		for (Subject sub : subList) {
			System.out.println("Subject format : " + sub.getSub());
		}
		
		subList.sort((s1, s2) -> s2.getMarks().compareTo(s1.getMarks()));
		//getSorting(subList);

		for (Subject sub : subList) {
			System.out.println("Marks format : " + sub.getMarks());
		}

	}

	/*public static void getSorting(List<Subject> list) {

		Collections.sort(list, new Comparator<Subject>() {

			@Override
			public int compare(Subject o1, Subject o2) {
				return o2.getSub().compareTo(o1.getSub());
			}
		});
	}*/

}