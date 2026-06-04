package com.kamal.MyProject.StreamFiles;

import com.kamal.MyProject.Records.Account;
import com.kamal.MyProject.Records.Product;

import java.util.*;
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

        List<Product> productList = Arrays.asList(
                new Product("Laptop", "Electronics", 1500),
                new Product("Phone", "Electronics", 800),
                new Product("Shirt", "Clothing", 50),
                new Product("Jacket", "Clothing", 120)
        );
       productList.stream().collect(Collectors.groupingBy(Product::category, Collectors.counting()))
               .forEach((k,v)->{
                   System.out.println(k+" : "+v);
               });

        List<List<Integer>> listOfLists = Arrays.asList(
                Arrays.asList(3, 5, 2),
                Arrays.asList(1, 4, 6)
        );

        listOfLists.stream().flatMap(List::stream).sorted().collect(Collectors.toList()).forEach(System.out::println);

        //Group Products by Category and Find the Most Expensive Product in Each:

        Map<String, Optional<Product>> res = productList.stream().collect(Collectors.groupingBy(Product::category,
                Collectors.maxBy(Comparator.comparing(Product::price))
        ));
        res.forEach((category, product) ->
                System.out.println(category + " : " + product.get()));

        //Remove null values
        List<String> listWithNulls = Arrays.asList("apple", null, "banana", null, "cherry");
       Set<String> setwithoutNull = listWithNulls.stream().filter(Objects::nonNull).collect(Collectors.toSet());
        System.out.println(setwithoutNull);

        //Given a list of Account objects with status and balance fields, calculate the total balance of only active accounts.
        //
        List<Account> accountList = Arrays.asList(
                new Account("active", 2000),
                new Account("inactive", 500),
                new Account("active", 1500),
                new Account("inactive", 800)
        );

        accountList.stream()
                .filter(account->"active".equalsIgnoreCase(account.status()))
                .mapToDouble(Account::balance)
                .sum();






                ;
    }
}
