package Array;

import java.util.HashSet;

public class MissingInteger {
    public static void main(String[] args) {
        int[] array = { 1,3,6,4,1,2,1};

        HashSet<Integer> hs = new HashSet<>();

        for(int i=1;i<array.length+1;i++) {
            hs.add(i);
        }

        for (int i:array) {
            hs.remove(i);
        }
        System.out.println(hs.iterator().next());

    }


}
