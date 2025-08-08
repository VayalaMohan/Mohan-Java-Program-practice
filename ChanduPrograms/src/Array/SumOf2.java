package Array;

public class SumOf2 {

    public static void main(String[] args) {

       int array[] ={1,2,3,4,5,6};

       int target=7;

       for(int i=0;i< array.length;i++) {
           for(int j=i+1;j< array.length;j++) {

               if(array[i]+array[j]==target) {
                   System.out.println(array[i]+" matches target"+array[j]);
                   System.out.println(i+"index positions is "+j);
               }

           }
       }

    }

}
