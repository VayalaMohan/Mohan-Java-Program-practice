package java8;

import java.util.Arrays;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.function.Function;
import java.util.stream.Collectors;

public class CountOccurence {
    public static void main(String[] args) {
        //count each occurence of a string
        List<String> strings = Arrays.asList("chandu","sam","sam","chandu");
        System.out.println(strings.stream().collect(Collectors.groupingBy(Function.identity(),Collectors.counting())));

        String str ="java concept";

        Map<Character,Long> map = str.chars()
                                  .mapToObj(c-> (char) c)
                                    .collect(Collectors.groupingBy(Function.identity(),Collectors.counting()));
       // System.out.println(map);


        String input = "Java articles are Awesome";

        Character result = input.chars() // Stream of String
                .mapToObj(s -> Character.toLowerCase(Character.valueOf((char) s))) // First convert to Character object and then to lowercase
                .collect(Collectors.groupingBy(Function.identity(), LinkedHashMap::new, Collectors.counting())) //Store the chars in map with count
                .entrySet()
                .stream()
                .filter(entry -> entry.getValue() == 1L)
                .map(entry -> entry.getKey())
                .findFirst()
                .get();
        System.out.println(result);
        //https://blog.devgenius.io/java-8-coding-and-programming-interview-questions-and-answers-62512c44f062
    }
}
