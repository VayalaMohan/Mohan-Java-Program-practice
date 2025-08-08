package Array;

public class RotateArrayElements {
    public static void main(String[] args) {
        int array[] ={1,2,3,4,5};

        int n=2; //no of elements to roatate

        //Displays original array
        System.out.println("Original array: ");
        for (int i = 0; i < array.length; i++) {
            System.out.print(array[i] + " ");
        }
        //rotate towards right 2 times
        for (int i=0;i<n;i++) {
            int last = array[array.length-1];
            int j;
            for (j=array.length-1;j>0;j--) {
                array[j] = array[j-1];
            }
            array[j] = last;
        }
        //rotate towards left 2 times
        for (int i=0;i<n;i++) {
            int first = array[0];
            int j;
            for (j=0;j<array.length-1;j++) {
                array[j] = array[j+1];
            }
            array[j] = first;
        }
        //Displays after roatte original array
      System.out.println();

        for (int k=0;k<array.length;k++) {
            System.out.print(array[k] + " ");
        }

    }
}
