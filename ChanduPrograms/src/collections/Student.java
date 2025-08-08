package collections;


public class Student implements  Comparable<Student> {

        int studentno;

        public Student(int studentno, String studentName, int age) {
            this.studentno = studentno;
            this.studentName = studentName;
            this.age = age;
        }

        public int getStudentno() {
            return studentno;
        }

        public void setStudentno(int studentno) {
            this.studentno = studentno;
        }

        public String getStudentName() {
            return studentName;
        }

        public void setStudentName(String studentName) {
            this.studentName = studentName;
        }

        public int getAge() {
            return age;
        }

        public void setAge(int age) {
            this.age = age;
        }

        String studentName;
        int age;

        @Override
        public int compareTo(Student o) {
            if (age==o.age) {
                return 0;

            } else if (age>o.age) {
                return 1;
            } else {
                return -1;
            }
        }
    }




