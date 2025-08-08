package Strings;

public class MaximumNumberString {
    public static void main(String[] args) {
        String str= "473";
        int k=5;
        String result;

        if (str.startsWith("-")) {
           result = negativeMaximumNumber(str,k);
       } else {
           result = positivemaximum(str,k);
       }
        System.out.println(result);

    }

    private static String negativeMaximumNumber(String str, int k) {
        for (int i=1;i<str.length()-1;i++) {
            int current_Index = Character.getNumericValue(str.charAt(i));
            if (current_Index > k) {
                if (i==1) {
                    return str.substring(0,i) + k +str.substring(1,str.length());
                }
                return str.substring(0,i) + k +str.substring(i,str.length());
            }
        }
        return str.substring(0,str.length()) + k;

    }

    private static String positivemaximum(String str, int k) {

        for (int i=0;i<str.length()-1;i++) {
            int current_Index = Character.getNumericValue(str.charAt(i));
            if (current_Index < k) {
                if (i==0) {
                    return k+str;
                }
                return str.substring(0,i) + k +str.substring(i,str.length());
            }
        }
        return str.substring(0,str.length()) + k;
    }
}
