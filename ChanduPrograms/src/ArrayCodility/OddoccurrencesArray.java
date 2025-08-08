package ArrayCodility;

import java.util.HashMap;
import java.util.HashSet;

public class OddoccurrencesArray {

    public static void main(String[] args) {
        int[] array ={9,3,9,3,9,7};

        HashMap<Integer,Integer> map = new HashMap<>();

        for(int i=0;i<array.length;i++) {
            if (map.containsKey(array[i])) {
                map.put(array[i],map.get(array[i])+1);
            } else {
                map.put(array[i],1);
            }
        }
        System.out.println(map);

        for(Integer a :map.keySet()) {
           if (map.get(a)%2!=0) {
               System.out.println(a);
           }
        }

    }
}
