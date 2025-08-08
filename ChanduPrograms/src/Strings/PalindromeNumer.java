package Strings;

public class PalindromeNumer {
    public static void main(String[] args) {

        String s="abccba";

        int i=0;
        int j = s.length()-1;

        while(i<j) {
            if (s.charAt(i)!=s.charAt(j)) {
                System.out.println("string is not a palndrome");
                System.exit(0);
            }
            i++;
            j--;
        }
        System.out.println("string is  a palndrome");

    }
}

