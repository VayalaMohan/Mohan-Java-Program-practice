package Array;

import java.util.Arrays;

public class MissingNumber {

    public static void main(String[] args) {
        int array[] ={1,2,3,4,5,6,7,9,10,11,12};
        Arrays.sort(array);

        int sum=0;
        for (int i=0;i<array.length;i++) {
            sum = sum +array[i];
        }

        int sum1=0;
        
        int length = array.length + 1;
        
        for (int i=1;i<=length ;i++) {
            sum1 = sum1 + i;
        }

        System.out.println("Missing number is"+(sum1 - sum));
    }
}

