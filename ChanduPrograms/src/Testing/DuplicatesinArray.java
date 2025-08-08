package Testing;

public class DuplicatesinArray {
    public static void main(String[] args) {
        int[] array ={1,1,2,3,4,5,6,7,8,8};

        for (int i=0;i<array.length;i++) {

            int counter =1;
            for (int j=i+1;j<array.length;j++) {
                if (array[i]==array[j]) {
                    counter++;
                } else {
                    break;
                }
            }
            if (counter>=2) {
                System.out.println("Duplicate Element found:" + array[i] + "but" + counter + "times");
            }
           i+=counter-1;
        }
    }
}
