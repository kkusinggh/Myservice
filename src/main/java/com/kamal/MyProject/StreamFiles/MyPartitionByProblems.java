package com.kamal.MyProject.StreamFiles;

import java.util.Arrays;
import java.util.List;
import java.util.Map;
import java.util.function.Function;
import java.util.stream.Collectors;

public class MyPartitionByProblems {
    public static void main(String[] args) {
        List<Integer> list = Arrays.asList(1, 2, 3, 4, 5, 6, 7, 8, 9,10);
        Map<Boolean,List<Integer>> evenoddList = list.stream().collect(Collectors.partitioningBy(k->k%2==0));
        evenoddList.get(true).forEach(System.out::println);
        evenoddList.get(false).forEach(System.out::println);

        Map<Integer, Long> valuecount = list.stream().collect(Collectors.groupingBy(Function.identity(),Collectors.counting()));


        List<String> fruitList = Arrays.asList("biscuit","banana","beer","grapes","guava");
        Map<Boolean,List<String>> resultFruitList = fruitList.stream().collect(Collectors.partitioningBy(word->word.startsWith("g")));
        resultFruitList.get(false).forEach(System.out::println);

    }
}
