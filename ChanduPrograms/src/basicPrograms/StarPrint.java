package basicPrograms;

public class StarPrint {
    public static void main(String[] args) {
        int n = 5;

       for (int i=0; i<n;i++) {

           //printinhg spaces
           for (int j=n;j>i;j--) {
               System.out.print(" ");
           }
           //printinhg star

           for (int k=0;k<=i;k++) {
               System.out.print("* ");
           }
           System.out.println(); //new line after star printing

       }
    }
}


