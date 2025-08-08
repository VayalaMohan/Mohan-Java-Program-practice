package Array;

import java.util.Arrays;
import java.util.HashMap;
import java.util.Map;

public class test {
    public static void main(String[] args) {
       int array[] ={1,2,3,4,5,6,11};
       Arrays.sort(array);
       int max=array[0];
       int secondHighest= array[0];


       for(int i=0;i<array.length;i++) {
           if (array[i]>max) {
               secondHighest = max;
               max = array[i];
           } else if (array[i] > max && secondHighest < array[i]) {
               secondHighest = array[i];
           }
       }
       System.out.println(secondHighest);


    }
}
