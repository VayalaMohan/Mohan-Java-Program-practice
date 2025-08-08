package Testing;

import java.util.Arrays;
import java.util.PriorityQueue;

public class SecondhighestInArray {

    public static void main(String[] args) {


        int [] array ={1,2,3,4,5};
        Arrays.sort(array);

        int k=1;

        PriorityQueue<Integer> pq = new PriorityQueue<>(array.length);

        for(int i:array) {
            pq.add(i);
            if (pq.size()>k) {
                pq.remove();
            }
        }
        System.out.println(pq.remove());


//        int k=1;
//        int number = secondHighest(array,k);
//        System.out.println(number);
    }

    private static int secondHighest(int[] array, int k) {

        return array[array.length-k];
    }

    private static int secondSmallest(int[] array, int k) {

        return array[k-1];
    }

}
