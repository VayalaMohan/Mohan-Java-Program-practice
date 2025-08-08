package com.java8;

import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;
import java.util.stream.Stream;

public class StudentService {
	
	public List<Student> getStudentNameByOrder() {
		
		List<Student> studentList = new ArrayList<>();
		List<Student> studentListNameASOrder = new ArrayList<>();
		List<Student> studentListPin = new ArrayList<>();
		List<Student> studentListRoll = new ArrayList<>();
		
		studentList.add(new Student("A", 21, new Address(101, "Ram nagar", "AP", 33610)));
		studentList.add(new Student("Z", 11, new Address(101, "Ram nagar", "up", 330)));
		studentList.add(new Student("c", 01, new Address(101, "Ram nagar", "br", 33510)));
		studentList.add(new Student("b", 51, new Address(101, "Ram nagar", "TN", 33710)));
		studentList.stream().forEach(a ->{
			if(a.getName().equals("Mohan")) {
				
			}
		});
		
		//studentListRoll = Stream.of(studentList[0], studentList[2]); 	
		
		//filetr
		List<Student> studentListName = studentList.stream().filter(a -> a.getName().equalsIgnoreCase("B")).collect(Collectors.toList());
		Map<Integer, Object> studentMap = studentList.stream().filter(t -> t.getRollNum() > 11).collect(Collectors.toMap(Student::getRollNum, item -> item));
		Long count =  studentList.stream().filter(v-> v.getRollNum() > 01).count();
		
		
		return null;
	}

}
