package com.kamal.MyProject.StreamFiles;

import java.util.*;
import java.util.function.Function;
import java.util.stream.Collectors;
import java.util.stream.Stream;

public class MyPartitionByProblems {
    public static void main(String[] args) {
        List<Integer> list = Arrays.asList(1, 2, 3, 4, 5, 6, 7, 8, 9, 10);
        Map<Boolean, List<Integer>> evenoddList = list.stream().collect(Collectors.partitioningBy(k -> k % 2 == 0));
        evenoddList.get(true).forEach(System.out::println);
        evenoddList.get(false).forEach(System.out::println);

        Map<Integer, Long> valuecount = list.stream().collect(Collectors.groupingBy(Function.identity(), Collectors.counting()));


        List<String> fruitList = Arrays.asList("biscuit", "banana", "beer", "grapes", "guava");
        Map<Boolean, List<String>> resultFruitList = fruitList.stream().collect(Collectors.partitioningBy(word -> word.startsWith("g")));
        resultFruitList.get(false).forEach(System.out::println);

        String input = "hello world";
        String reverse = new StringBuilder(input.chars()
                .mapToObj(c -> String.valueOf((char) c)).collect(Collectors.joining())
        ).reverse().toString();
        System.out.println(reverse);

        List<Integer> numbers = Arrays.asList(1, 2, 3, 4, 5, 6, 7, 8, 9, 10);
        Map<Boolean, List<Integer>> resno = numbers.stream().collect(Collectors.partitioningBy(k -> k % 2 == 0));
        System.out.println(resno.get(true));
        System.out.println(resno.get(false));

        //remove duplicate and revert
        String a = "sddfldlfdn";
        Set<String> b = new HashSet<String>();
       String reduce =  Stream.of(a.split("")).filter(b::add).reduce("",(a1,b1)->b1+a1);
        System.out.println(reduce);

        String duplicatestr = "Aaaaaaaaaaaabbbbbbbbbbbbbbbbbbcccccccccccccddddddddddddddddd";
        Set<String> dupstr = new TreeSet<>(String.CASE_INSENSITIVE_ORDER);
       String revdupstr =  Stream.of(duplicatestr.split("")).filter(dupstr::add).reduce("",(x,y)->y+x);
        System.out.println(revdupstr);


    }}
