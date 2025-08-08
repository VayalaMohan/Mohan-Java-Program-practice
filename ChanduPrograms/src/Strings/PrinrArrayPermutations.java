package Strings;

public class PrinrArrayPermutations {
    public static void main(String[] args) {
        int[] array={1,2,3};
        printPermutations(array,0);
    }

   static void printPermutations(int[] array, int currentIndex) {

        if(currentIndex==array.length-1) {
            printArray(array);
            return;
        }

        for(int i=0;i<array.length;i++) {
            swap(array,i,currentIndex);
            printPermutations(array,currentIndex+1);
            swap(array,i,currentIndex);
        }
    }

    private static void printArray(int[] array) {
        System.out.println("");
        for(int i=0;i<array.length;i++) {
            System.out.println(array[i] +" ");
        }

    }

    private static void swap(int[] array, int i, int j) {
        int temp=array[i];
        array[i]=array[j];
        array[j]= temp;
    }
}
