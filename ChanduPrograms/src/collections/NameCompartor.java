package collections;

import java.util.Comparator;

public class NameCompartor implements Comparator<Student> {

    @Override
    public int compare(Student o1, Student o2) {
        return o1.studentName.compareTo(o2.studentName);
    }
}
