package com.kamal.MyProject.DatastructureProblems;

import java.util.stream.Stream;

public class LongestPalindrome {
    public static void main(String[] args) {
        String input = "ab";
        String res = fetchLongestPalindrome(input);
        if(res != null)
        System.out.println(res);
        else
            System.out.println("No palindrome found");

    }

    private static String fetchLongestPalindrome(String input) {
        String result = "";

        if(input.length() == 1)
            return input;
        if(input.length() == 0)
            return null;

        int j = input.length() - 1;
        for (int i = 0; i < input.length(); i++) {
            if(input.charAt(i) == input.charAt(j)) {
                result = result + input.charAt(i);
            }

        }
        return result;
    }
}
