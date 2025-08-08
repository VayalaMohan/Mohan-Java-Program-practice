package collections;

import java.util.ArrayList;
import java.util.Collections;

public class Test {
    public static void main(String[] args) {
      ArrayList<Student> al = new ArrayList<>();
      al.add(new Student(1,"sam",23));
        al.add(new Student(2,"chandu",25));
        al.add(new Student(3,"faa",28));

      //  Collections.sort(al);

        Collections.sort(al,new NameCompartor());

        for(Student s:al) {
            System.out.println(s.studentno+","+s.studentName+","+s.age);
        }


    }
}
