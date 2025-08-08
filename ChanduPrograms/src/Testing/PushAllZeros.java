package Testing;

public class PushAllZeros {
    public static void main(String[] args) {
       // int [] array ={1,9,8,4,0,0,2,7,0,6,0};

        int [] array ={1,2,-3,-4,6,5};


        int nonzero =0;
        int zero=0;

        while(nonzero<array.length) {
            if (array[nonzero]!=0) {
                int temp = array[nonzero];
                array[nonzero] = array[zero];
                array[zero]=temp;
                nonzero++;
                zero++;
            } else {
                nonzero++;
            }
        }

        for (int i=0;i<array.length;i++) {
            System.out.println(array[i]);

        }
    }
}
