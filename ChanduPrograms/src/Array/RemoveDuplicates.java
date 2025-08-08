package Array;

import java.util.Arrays;

public class RemoveDuplicates {

    public static void main(String[] args) {

       // using streams
//       Integer[] array = new Integer[]{1,2,3,45,6,1,4,5};
//
//       List<Integer> arraywithoutDuplicates = Arrays.asList(array).
//               stream().distinct().collect(Collectors.toList());
//
//       System.out.println(arraywithoutDuplicates);


        int array[] ={1,2,3,4,5,4,2,1,3,8,8};
        Arrays.sort(array);

        int j=0;

        for(int i=0;i<array.length-1;i++) {

            if (array[i] != array[i+1]) {
               array[j++] = array[i];
            }
        }
        array[j++] = array[array.length-1];

        for (int k=0; k<j;k++) {
            System.out.println(array[k]);
        }













//        int array[] ={1,2,1,2,4,5,4,6,7,4};
//        Arrays.sort(array);
//
//        int j=0;
//
//        for(int i=0;i< array.length-1;i++) {
//            if(array[i]!=array[i+1]) {
//                array[j++]=array[i];
//            }
//        }
//       array[j++]= array[array.length-1];
//        for (int k=0; k<j;k++) {
//            System.out.println(array[k]);
//        }













    }
}
