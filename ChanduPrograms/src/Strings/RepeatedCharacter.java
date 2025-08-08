package Strings;

import java.util.HashMap;
import java.util.Map;

public class RepeatedCharacter {
    public static void main(String[] args) {

        HashMap<Character,Integer> hs = new HashMap<>();

        String str="JavaConceptOfTheDay";
        char chars[]= str.toCharArray();

        for(char c:chars){
            if(hs.containsKey(c)) {
                hs.put(c,hs.get(c)+1);
            } else {
                hs.put(c,1);
            }
        }
        for(Map.Entry<Character,Integer> entry: hs.entrySet()) {
            System.out.println(entry.getKey()+":"+entry.getValue());
        }

        for(char c:chars) {
            if (hs.get(c)==1) {
                System.out.println("First Non-Repeated Character In '"+str+"' is '"+c+"'");
                break;
            }
        }

        for(char c:chars) {
            if (hs.get(c)>1) {
                System.out.println("First Repeated Character In '"+str+"' is '"+c+"'");
                break;
            }
        }


    }
}
