package Array;

import java.util.Arrays;

public class countNoOfOccurences {

    public static void main(String[] args) {
     int array[] ={1,1,2,3,2,1,3};
     Arrays.sort(array);

     for (int i=0;i<array.length;i++) {
         int counter=1;
         for (int j=i+1;j<array.length;j++) {
             if (array[i]==array[j]) {
                 counter++;
             } else {
                 break;
             }
         }
         System.out.println(array[i]+"count is---->"+counter);
         i+=counter-1;
     }
    }
//        int array[] = {1,1,3,5,4,4,6};
//
//        Arrays.sort(array);
//
//        for(int i=0;i< array.length-1;i++) {
//            int counter=1;
//
//            for(int j=i+1;j<array.length;j++) {
//                if(array[i]==array[j]) {
//                    counter++;
//                } else {
//                    break;
//                }
//            }
//            System.out.println(array[i]+"--->"+counter);
//            i+=(counter-1);
//        }
//    }
}
