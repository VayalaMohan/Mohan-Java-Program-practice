package Array;

import java.util.Arrays;

public class SortArraylist {
    public static void main(String[] args) {
       int array[] = {1, 9, 4, 8, 2, 19, 9, 78, 56,1};
        Arrays.sort(array);
        int temp;
        for(int i=0;i< array.length;i++) {
            for(int j=i+1;j< array.length;j++) {

                if(array[i]>array[j]) {
                    temp =array[i];
                    array[i]=array[j];
                    array[j]=temp;
                }
            }
        }

        for(int i=0;i<array.length;i++) {
            System.out.println(array[i]);
        }
    }
}