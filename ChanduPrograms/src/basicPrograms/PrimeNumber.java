package basicPrograms;

public class PrimeNumber {

    public static void main(String[] args) {
        int n=8;

        boolean isPrime=true;

        for(int i=2;i<n;i++) {
            if(n%i==0) {
                isPrime=false;
                break;
            }
        }
        System.out.println("is prime"+isPrime);












//        int n=8;
//        boolean prime = true;
//        for(int i=2;i<n;i++) {
//            if(n%i == 0) {
//                prime = false;
//                break;
//            }
//        }
//        System.out.println("is prime"+prime);
    }

}
