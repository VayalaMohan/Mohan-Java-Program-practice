package sowrika;

public class SampleArray {
    public static void main(String[] args) {

        int[]  Arr =new int[2];
        Arr[0]=1;
        Arr[1]=2;
        for(int element :Arr) {

            System.out.print(element);
        }
       Object[] mixed=new Object[2];
       mixed[0]="test";
       mixed[1]=Integer.valueOf(3);
        System.out.print(mixed);




    }
}
