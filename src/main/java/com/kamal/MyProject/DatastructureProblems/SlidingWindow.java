package com.kamal.MyProject.DatastructureProblems;

import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.Deque;
import java.util.List;

public class SlidingWindow {
    public static void main(String[] args) {

        List<Integer> list = List.of(2, 1, 5, 1, 3, 2);
        int k = 3;
        List<Integer> maxSubArrayRes = maxsizeArray(list,k);
        if(!maxSubArrayRes.isEmpty())
            System.out.println("Maximum sub array "+maxSubArrayRes);
    }

    private static List<Integer> maxsizeArray(List<Integer> list, int k) {
        List<Integer> maxSubArray = new ArrayList<>();
        Deque<Integer> deque = new ArrayDeque<>();

        if(list.isEmpty())
            return maxSubArray;

        if(list.size() == 1)
            maxSubArray.add(list.getFirst());

        for(int i = 0; i < list.size(); i++){

            while(!deque.isEmpty() && list.get(i) > list.get(deque.getLast())){
                deque.removeLast();
            }
            deque.addLast(i);

            if(deque.getFirst() + k == i)
                deque.removeFirst();

            if(i>= k-1)
                maxSubArray.add(list.get(deque.getFirst()));

        }
        return maxSubArray;
    }
}
