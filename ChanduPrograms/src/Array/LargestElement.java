package Array;

import java.util.Arrays;

public class LargestElement {
    public static void main(String[] args) {
        int array[]={-1,6,2,1,5,170,9,46,78};

        Arrays.sort(array);

        int max = array[0];

        int min = array[0];

        for (int i=0;i<array.length;i++) {
            if (array[i]>max) {
                max = array[i];
            } else if (array[i]<min) {
                min =  array[i];
            }
        }
        System.out.println("maxium number is "+max);
        System.out.println("minumum number is "+min);

//        int secondHighest= array[0];
//
//
//        for(int i=0;i<array.length;i++) {
//            if (array[i]>max) {
//                secondHighest = max;
//                max = array[i];
//            } else if (array[i] > max && secondHighest < array[i]) {
//                secondHighest = array[i];
//            }
//        }








//
//        Arrays.sort(array);
//
//        int max =array[0];
//        for(int i=0;i<array.length;i++) {
//            if(array[i]>max) {
//                max=array[i];
//            }
//        }
//        System.out.println(max);
    }
}
