package Strings;

public class StringTest {
    public static void main(String[] args) {

        Employee emp = new Employee(1,"chandu");
        Employee emp1 = new Employee(1,"chandu");

        System.out.println(emp.equals(emp1));
        System.out.println(emp.hashCode() +","+ emp1.hashCode());

        System.out.println(emp==emp1);


       String s1= new String("chandu");
       String s2= new String("chandu");

       System.out.println(s1==s2);
       System.out.println(s1.equals(s2));


    }
}
