package Array;

import java.util.Arrays;

public class SampleTest {
    public static void main(String[] args) {
        int[] array ={1,2,3,4,5};

        int k=3;

        int[] result = rotateElements(array,k);

        System.out.println(Arrays.toString(result));

    }

    private static int[] rotateElements(int[] array, int k) {

        for (int i=0;i<k;i++) {

            int last = array[array.length-1];
            int j;
            for (j=array.length-1; j>0;j--) {
                array[j] = array[j-1];
            }
            array[j] = last;
        }

        return array;
    }
}
