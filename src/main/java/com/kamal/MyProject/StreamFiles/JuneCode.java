package com.kamal.MyProject.StreamFiles;

import java.util.LinkedHashMap;
import java.util.Map;
import java.util.function.Function;
import java.util.stream.Collectors;

public class JuneCode {
    public static void main(String[] args) {

        //First non repeat char
        String input = "sressrt";
        input.chars().mapToObj(c->(char)c)
                .collect(Collectors.groupingBy(Function.identity(), LinkedHashMap::new, Collectors.counting()))
                .entrySet().stream()
                .filter(entry -> entry.getValue() == 1)
                .findFirst()
                .map(Map.Entry::getKey)
                .ifPresent(System.out::println);

    }
}
