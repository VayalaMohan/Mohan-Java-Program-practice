package Array;

public class MaxSubArray {
    public static void main(String[] args) {
        int[] array={-3,-5,5,3,50,8, -10};

        int maxsum=array[0];
        int sum =array[0];

        for (int i=1;i<array.length;i++) {

            if (sum>=0) {
                sum= sum+array[i];
            } else {
                sum =array[i];
            }

            if (sum>maxsum) {
                maxsum= sum;
            }
        }

        System.out.println(maxsum);



    }

}
