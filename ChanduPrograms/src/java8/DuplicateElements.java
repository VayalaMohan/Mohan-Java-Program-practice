package java8;

import java.util.*;
import java.util.stream.Collectors;

public class DuplicateElements {
    public static void main(String[] args) {

        //remove duplicates
        List<String> strings = Arrays.asList("chandu","sam","sam","chandu");
        List<String> uniqueStrings = strings.stream().distinct().collect(Collectors.toList());
        System.out.println(uniqueStrings);
        List<Integer> integers = Arrays.asList(1,9,3,4,5,5,4,3,2,1);
        List<Integer> uniqueIntegers = integers.stream().distinct().collect(Collectors.toList());
        System.out.println(uniqueIntegers);
        //find duplicates in array
        Set<Integer> uniqueElements = new HashSet<>();
        System.out.println(integers.stream().filter(i->! uniqueElements.add(i)).collect(Collectors.toList()));
        //sorting asc
        List<Integer> sorting  =  integers.stream().sorted().collect(Collectors.toList());
        System.out.println(sorting);
        //sorting dec
        List<Integer> reverseSorting  =  integers.stream().sorted(Comparator.reverseOrder()).collect(Collectors.toList());
        System.out.println(reverseSorting);
        //max number
        System.out.println(integers.stream().max(Comparator.naturalOrder()).get());
        //min number
        System.out.println(integers.stream().min(Comparator.naturalOrder()).get());
        //second largest number
        System.out.println(integers.stream().sorted(Comparator.reverseOrder()).skip(1).findFirst().get());

    }

}
