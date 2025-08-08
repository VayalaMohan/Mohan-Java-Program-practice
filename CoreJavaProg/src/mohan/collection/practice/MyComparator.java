package mohan.collection.practice;

import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.List;

public class MyComparator implements Comparator<Student> {
	
	String name = "Mohan";
	String name2 = "vayala";
	

	/*
	 * public int compare(Object obj1, Object obj2) { Integer I1 = (Integer)
	 * obj1; Integer I2 = (Integer) obj2; if (I1 < I2) return -1; else if (I1 >
	 * I2) return 1; else return 0; }
	 */

	/*public int compare(Object obj1, Object obj2) {
		String s1 = (String) obj1;
		String s2 = (String) obj2;
		return s1.compareTo(s2);
	}*/
	
	public static void main(String[] args) {
		
		List<Student> student =  new ArrayList<Student>();
		student.add(new Student("Mohan", 1));
		student.add(new Student("Vayala",2));
		student.add(new Student("Adi", 3));
		student.add(new Student("Zebra", 4));
		student.add(new Student("babu", 5));
		student.add(new Student("jock", 6));		
		
		Collections.sort(student, new MyComparator() {
			@Override
			public int compare(Student arg0, Student arg1) {
				return arg0.getName().compareTo(arg1.getName());
			}
		});
		student.forEach( a-> System.out.println(" Name:"+a.getName() + " Rank :"+ a.getRank()));
		
	}


	@Override
	public int compare(Student o1, Student o2) {
		// TODO Auto-generated method stub
		return 0;
	}

	
	
}
