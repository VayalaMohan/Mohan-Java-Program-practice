package basicPrograms;

public class FibanocciSeries {
    public static void main(String[] args) {
        int n =10;
        int first=1;
        int second=1;
        int third;

        System.out.println(first);

        for (int i=0;i<n;i++) {
            third = first +second;
            System.out.println(third);
            first = second;
            second= third;
        }
    }
}
