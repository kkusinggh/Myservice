package com.kamal.MyProject.StreamFiles;

import java.util.Map;
import java.util.function.Function;
import java.util.stream.Collector;
import java.util.stream.Collectors;

public class Anagrams {
    public static void main(String[] args) {
        System.out.println(isAnagram("listen", "silent")); // true
        System.out.println(isAnagram("triangle", "integral")); // true
    }

    private static boolean isAnagram(String s1, String s2) {
        Function<String, Map<Character, Long>> frequencyMap = str ->
                str.replaceAll("\\s", "").toLowerCase()
                        .chars()
                        .mapToObj(c -> (char) c)
                        .collect(Collectors.groupingBy(Function.identity(), Collectors.counting()));

        return frequencyMap.apply(s1).equals(frequencyMap.apply(s2));


    }
}
