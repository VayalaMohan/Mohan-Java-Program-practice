package Strings;

public class Stringperm {
    public static void main(String[] args) {

        String str="abc";

        permutations(str.toCharArray(),0);

    }

    public static void permutations(char[] ch, int fi) {

        if (fi==ch.length-1) {
            System.out.println(ch);
        }

        for (int i=fi; i<ch.length;i++) {
            swap(ch,i,fi);
            permutations(ch,fi+1);
            swap(ch,i,fi);
        }

    }

    public static void swap(char[] ar, int i, int fi) {
        char temp =ar[i];
        ar[i]=ar[fi];
        ar[fi] = temp;

    }

}
