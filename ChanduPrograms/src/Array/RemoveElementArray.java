package Array;

public class RemoveElementArray {
    public static void main(String[] args) {
       int[] array = {1,2,3,4,5};
       int[] arraynew = new int[array.length-1];

       int index=2;
       int k=0;

       for (int i=0;i<array.length;i++) {
           if (i!=index) {
               arraynew[k] = array[i];
               k++;
           }
       }
       System.out.println(arraynew);
    }
}
