package com.kamal.MyProject.DatastructureProblems;

import java.util.Arrays;
import java.util.HashMap;
import java.util.Map;

public class TwoPointer {
    public static void main(String[] args) {

        //Return indices of 2 number that add up to a given target
        int target = 3;
        Integer[] integerArr = {1,3,7,9,2};

        fetchIndices(integerArr,target);
    }

    private static void fetchIndices(Integer[] integerArr, int target) {
        if (integerArr == null || integerArr.length < 2) {
            System.out.println("Size of array is invalid");
            return;
        }
        Map<Integer,Integer> indiecesMap = new HashMap<>();
        int numberTobeFound = 0;
        for (int i = 0; i < integerArr.length; i++) {
            numberTobeFound = target - integerArr[i];
            if(indiecesMap.containsKey(integerArr[i])){
                int value = indiecesMap.get(integerArr[i]);
                System.out.println("Indices are "+value+" , "+i);
                break;
            }else {
                indiecesMap.put(numberTobeFound,i);
            }
            System.out.println(indiecesMap);

        }

    }
}
