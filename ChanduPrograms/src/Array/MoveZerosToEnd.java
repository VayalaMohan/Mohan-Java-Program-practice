package Array;

public class MoveZerosToEnd {
    public static void main(String[] args) {
        int[] array ={0,1,2,0,4,0,5,0};

        int nonZero=0;
        int zero=0;
          while(nonZero < array.length) {
              if (array[nonZero]!=0) {
                  int temp =array[nonZero];
                  array[nonZero]= array[zero];
                  array[zero]=temp;
                  nonZero++;
                  zero++;
              } else {
                  nonZero++;
              }
          }

          for(int i:array) {
        	  System.out.println(i);
          }
    }

}
