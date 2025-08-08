package Strings;

import java.util.HashMap;

public class StringAnagram {

    public static void main(String[] args) {
        String str = "chandu";
        String str2 = "udncha";

        if (anagramCheck(str, str2)) {
            System.out.println("strings are anagaram");
        } else {
            System.out.println("strings are not anagaram");
        }
    }

    private static Boolean anagramCheck(String str, String str2) {
        if(str.length()!=str2.length()) {
            return false;
        }


        HashMap<Character,Integer> hashMap = new HashMap<>();

        for (int i=0;i<str.length();i++) {
            if (hashMap.containsKey(str.charAt(i))) {
                hashMap.put(str.charAt(i),hashMap.get(str.charAt(i))+1);
            } else {
                hashMap.put(str.charAt(i),1);
            }
        }

        for (int i=0;i<str2.length();i++) {
            if (hashMap.containsKey(str2.charAt(i))) {
                hashMap.put(str2.charAt(i),hashMap.get(str2.charAt(i))-1);
            }
        }

        for(Character c:hashMap.keySet()) {
            if (hashMap.get(c)!=0) {
                return  false;
            }
        }
        return true;
    }
}
