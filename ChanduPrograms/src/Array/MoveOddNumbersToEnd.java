package Array;

public class MoveOddNumbersToEnd {
    public static void main(String[] args) {
        int [] array ={1,2,3,4,5,6};

        int [] newArray = new int[array.length];

        int index=0;
        for (int i=0;i<array.length;i++) {
            if (array[i]%2==0) {
                newArray[index] = array[i];
                index++;
            }
        }

        for (int i=0;i<array.length;i++) {
            if (array[i]%2!=0) {
                newArray[index] = array[i];
                index++;
            }
        }
        for(int i=0;i< newArray.length;i++) {
            System.out.println(newArray[i]);
        }
    }


}
