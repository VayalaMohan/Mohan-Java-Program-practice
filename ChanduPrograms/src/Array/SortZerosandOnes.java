package Array;

public class SortZerosandOnes {
    public static void main(String[] args) {
        int[] array ={1,0,1,0,2,1,2};

         int i=0;
         int j=0;
         int k=array.length-1;

         while(i<=k) {
             if(array[i]==0) {
                 swap(array,i,j);
                 i++;
                 j++;
             } else if (array[i]==1) {
                 i++;
             } else if (array[i]==2) {
                 swap(array,i,k);
                 k--;
             }
         }
         
         for(int n = 0; n < array.length; n++) {
        	 System.out.println(array[n]);
         }
        
    }

    private static void swap(int[] array, int i, int j) {
        int temp = array[i];
        array[i]=array[j];
        array[j]=temp;
    }
}
