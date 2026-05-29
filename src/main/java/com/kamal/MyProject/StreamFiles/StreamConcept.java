package com.kamal.MyProject.StreamFiles;

import java.util.Map;
import java.util.function.Function;
import java.util.stream.Collectors;

public class StreamConcept {
    public static void main(String[] args) {
        String input = "arora";
       Map<Character,Long> charFreq =  input.chars().mapToObj(c->(char)c)
                .collect(Collectors.groupingBy(Function.identity(), Collectors.counting()));
       charFreq.forEach((k,v)->{
           System.out.println(k+" : "+v);
       });

    }
}
