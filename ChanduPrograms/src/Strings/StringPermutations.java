package Strings;

public class StringPermutations {
    public static void main(String[] args) {
        String str="abc";

        printPerm(str,"");
    }

    private static void printPerm(String str, String s1) {

        if(str.length()==0) {
            System.out.println(s1+"");
        }


        for(int i=0;i<str.length();i++) {
            char ch= str.charAt(i);

            String restofString = str.substring(0,i)+str.substring(i+1);
            printPerm(restofString,s1+ch);
        }
    }

}
