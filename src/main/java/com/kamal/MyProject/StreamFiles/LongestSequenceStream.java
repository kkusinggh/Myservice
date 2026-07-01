package com.kamal.MyProject.StreamFiles;

import java.util.Arrays;
import java.util.Comparator;
import java.util.List;

public class LongestSequenceStream {
    public static void main(String[] args) {
        List<String> sentenceList = Arrays.asList(
                "This is a short sentence.",
                "Here is another sentence with more words.",
                "This is the longest sentence among them all, with the most words."
        );
       String longestseq =  sentenceList.stream().max(Comparator.comparingInt(x->x.split(" ").length)).orElse("");
        System.out.println(longestseq);



       String tempres =  sentenceList.stream().min(Comparator.comparingInt(x->x.split(" ").length)).orElse("");
        System.out.println(tempres);



    }
}
