package basicPrograms;

import java.util.Arrays;

public class Swap2numbers {
//    public static void main(String[] args) {
//        int x =10;
//        int y=20;
//
//         x = x+y;
//         y=x-y;
//         x=x-y;
//         System.out.println(x);
//        System.out.println(y);

    public static void main(String[] args) {
        int n=5;

        for (int i=0;i<n;i++) {
            for (int j=0;j<i;j++) {
                System.out.print(" ");
            }

            for (int k=i;k<n;k++) {
                System.out.print("* ");
            }
            System.out.println();

        }
    }
}
