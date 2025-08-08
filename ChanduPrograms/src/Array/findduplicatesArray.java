package Array;

import java.util.Arrays;

public class findduplicatesArray {

    public static void main(String[] args) {

        int array[] = {3,1,3, 4, 1, 3};

        Arrays.sort(array);

       for (int i=0;i<array.length;i++) {
           for (int j=i+1;j<array.length;j++) {
               if (array[i]==array[j]) {
                   System.out.println(array[i]);
               }
           }
       }

    }
}
