package Array;

import java.util.Arrays;
import java.util.Collections;
import java.util.PriorityQueue;

public class KthLargestInArray {

    public static void main(String[] args) {
//        int[] array = {1, 2, 3, 4, 6};
//
//        Arrays.sort(array);
//        int target = array.length -2;
//
//       // System.out.println(array[target]); //kth highest
//        System.out.println(array[2-1]); //kth smallest

        int[] array ={3,2,6,1,8,9};

        int k=2;
//min  heap & Collections.reverseOrder() into pq get the kth smallest element
        PriorityQueue<Integer> pq = new PriorityQueue<>(Collections.reverseOrder());
        for (int i:array) {
            pq.add(i);
        }
        
        
        
        System.out.println(pq);

        while(k<pq.size()) {
            pq.remove();
        }
        System.out.println(pq.remove());

    }
}
