package Array;

public class SUBArray {
    public static void main(String[] args) {
        int[] array ={1,2,3,4,5};

        for (int i=0;i<array.length;i++) {
            for (int j=i;j<array.length;j++) {
                for (int k=i;k<=j;k++) {
                  System.out.println(array[k]+" ");
                }
                System.out.println();

            }
        }
    }


}
