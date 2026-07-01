package com.kamal.MyProject.DatastructureProblems;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class LongestSubstring {
    public static void main(String[] args) {
        String input = "a";
        int result = extracted(input);
        System.out.println(result);
    }

    private static int extracted(String input) {

        List<Character> characters = new ArrayList<>();
        char[] chars = input.toCharArray();
        int right = 0;
        int left = 0;
        int res = 0;
        int start = 0;
        Map<Character, Integer> map = new HashMap<>();

        for(;right<chars.length;right++){
            int idx = map.getOrDefault(chars[right],-1);
            if(idx!=-1 && idx >= left) {
               res =  Math.max(res,right-1-left+1);
               left = idx+1;
            }
            map.put(chars[right], right);

            // update result if current window is longer
            if (right - left + 1 > res) {
                res = right - left + 1;
                start = left; // store start of this window
            }

        }

        System.out.println(input.substring(start, start + res));

        return Math.max(res,right-1-left+1);

    }
}
