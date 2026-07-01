package com.kamal.MyProject.StreamFiles;

import java.util.*;
import java.util.function.Function;
import java.util.stream.Collectors;
import java.util.stream.IntStream;
import java.util.stream.Stream;

public class PractiseTwo {
    public static void main(String[] args) {

        String input = "programming";
      Set<String> stringSet = new TreeSet<>(String.CASE_INSENSITIVE_ORDER);
        String revWithDistinctString = Stream.of(input.split("")).filter(stringSet::add).reduce("",(x,y)->y+x);
        System.out.println(revWithDistinctString);


        Set<Character> charSet = new HashSet<>();
        input.chars().mapToObj(x->(char)x)
                .filter(x->!charSet.add(x))
                .distinct()
                .forEach(System.out::println);

        //remove duplicate without set
        String resultWithoutSet = input.chars().distinct().mapToObj(x->String.valueOf((char) x))
                .collect(Collectors.joining());
        System.out.println("Remove duplicate without set "+resultWithoutSet);

        //reverse sting without space
        String input1 = "Hello";
        String reversed = IntStream.range(0,input1.length())
                .mapToObj(i -> input1.charAt(input1.length()-1-i))
                .map(String::valueOf)
                .collect(Collectors.joining());
        System.out.println(reversed);

        //Count Occurrences of Each Character
        String str = "banana";
     Map<Character,Long> res = str.chars().mapToObj(c->(char)c)
             .collect(Collectors.groupingBy(Function.identity(), Collectors.counting()));
        System.out.println(res);

       // Find First Non-Repeated Character
        String str2 = "stress";
        str2.chars().mapToObj(c->(char)c)
                .collect(Collectors.
                        groupingBy(Function.identity(), LinkedHashMap::new ,Collectors.counting()))
                .entrySet().stream()
                .filter(entry -> entry.getValue() == 1)
                .map(Map.Entry::getKey)
                .findFirst()
                .ifPresent(System.out::println);

        //Count Vowels in a String
        String str3 = "Hello World";
       long count =  str3.chars().filter(x->"aeiou".indexOf(x) != -1).count();
        System.out.println(count);

        List<String> list = List.of("apple", "banana", "cherry");
        int index = list.indexOf("apple");
        System.out.println(index);

        //find second highest length
        List<String> names =
                List.of("Java", "SpringBoot", "Microservices", "Kafka");

        String result = names.stream()
                .sorted(Comparator.comparingInt(String::length)
                        .reversed()).skip(2).findFirst().get();
        System.out.println(result);

        List<Integer> integerList  = Arrays.asList(1, 2, 3, 4, 5);
        int product = integerList.stream().reduce(1,(a,b)->a*b);
        System.out.println(product);

        List<String> fruitName = Arrays.asList("apple", "banana", "cherry");
        fruitName.stream().map(String::toUpperCase).forEach(System.out::println);
       Map<String,Integer> listToMap =  fruitName.stream().collect(Collectors.toMap(String::toUpperCase, String::length));
        System.out.println(listToMap);

    }
}
