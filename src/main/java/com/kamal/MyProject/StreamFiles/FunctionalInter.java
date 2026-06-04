package com.kamal.MyProject.StreamFiles;

import java.util.function.Consumer;
import java.util.function.Function;
import java.util.function.Predicate;
import java.util.function.Supplier;

public class FunctionalInter {
    public static void main(String[] args) {
        Predicate<Integer> isEven = num->num%2==0;
        boolean res=  isEven.test(10);
        System.out.println(res);

        Consumer<String> cons = System.out::println;
        cons.accept("hello world");

        Supplier<String> supp = ()-> "Hello kamal, from supplier";
        System.out.println(supp.get());


        Test obj = msg-> System.out.println("----------"+msg);
        obj.sayMessage("hello world");

        Function<String, Integer> strLength = str->str.length();
        System.out.println(strLength.apply("hello world"));

        //compose and andThen
        Function<String,String> upr = String::toUpperCase;
        Function<String,String> addExcl = s->s+" !";
        System.out.println(upr.andThen(addExcl).apply("hello world"));

    }
}

@FunctionalInterface
interface Test{
    void sayMessage(String message);
}