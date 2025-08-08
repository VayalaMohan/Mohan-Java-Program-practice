package basicPrograms;

public class ReverseNumber {
    public static void main(String[] args) {

        int number = 545;
        int rev = 0;
        int temp = number;

        while (number > 0) {
            rev = rev * 10 + number % 10;
            number = number / 10;
        }
        System.out.println(rev);// reverse a number

        if (temp == rev) {
            System.out.println("palindromne");
        } else {
            System.out.println(" not palindromne");

        }
    }
}
