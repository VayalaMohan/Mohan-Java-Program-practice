package Array;


import java.util.HashSet;

public class practiceTest {

    public static void main(String[] args) {
        int [] array ={1,0,0,1,0,1,0,0};

        int nonZero=0;
        int zero=0;

        while(nonZero < array.length) {

            if (array[nonZero]!=0) {
                 int temp = array[nonZero];
                 array[nonZero] = array[zero];
                 array[zero] = temp;
                 nonZero++;
                zero++;
            } else {
                nonZero++;
            }
        }
        for (int i=0;i< array.length;i++) {
            System.out.println(array[i]);
        }
    }
}
