package Testing;

import java.util.Arrays;

public class AllPairsOfElement {

    public static void main(String[] args) {
        findTheParis(new int[] {4,6,5,-10,8,5,20},10);
    }

    private static void findTheParis(int[] array, int k) {
        Arrays.sort(array);

        for (int i=0;i<array.length;i++) {
            for (int j=0;j<array.length;j++) {
                if (array[i]+array[j]==k) {
                    int s = array[i]+array[j];
                    System.out.println(array[i]+"+"+ array[j]+"="+s);
                }
            }
        }
    }
}
