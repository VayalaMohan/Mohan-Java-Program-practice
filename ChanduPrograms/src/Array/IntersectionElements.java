package Array;

import java.util.HashSet;

public class IntersectionElements {

    public static void main(String[] args) {

        int array[]={1,2,3,4,5};
        int array1[]={2,3,4,6,5};

        for (int i=0;i<array.length;i++) {
            for(int j=0;j<array1.length;j++) {
                if(array[i]==array1[j]) {
                   System.out.println(array[i]);
                }
            }
        }
    }
}
