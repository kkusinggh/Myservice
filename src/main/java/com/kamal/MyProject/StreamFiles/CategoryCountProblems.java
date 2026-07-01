package com.kamal.MyProject.StreamFiles;

import java.util.*;
import java.util.stream.Collectors;

public class CategoryCountProblems {
    public static void main(String[] args) {
        List<Product> productList = Arrays.asList(new Product("laptop","Electronics",1500),
                new Product("phone","Electronics",800), new Product("shirt","clothing",50),
                new Product("jacket","clothing",120));

       Map<String,Long> categoryCount =  productList.stream().collect(Collectors.groupingBy(Product::getCategory,Collectors.counting()));
        System.out.println(categoryCount);

       Map<String,Optional<Product>> comparePrice =  productList.stream().collect(
                Collectors.groupingBy(Product::getCategory,Collectors
                        .maxBy(Comparator.comparing(Product::getPrice))));
       comparePrice.forEach((k,v)-> System.out.println(k+":"+v.get().getName()));

        Map<String, String> productMap = productList.stream()
                .collect(Collectors.toMap(
                        Product::getName,
                        Product::getCategory,
                        (name1, name2) -> name1 + ":::: " + name2 // merge function
                ));
        System.out.println(productMap);

    }
}

class Product {
    String name;
    String category;
    double price;

    public Product(String name, String category,double price) {
        this.name = name;
        this.category = category;
        this.price = price;
    }

    public String getName() {
        return name;
    }

    public String getCategory() {
        return category;
    }
    public double getPrice() {
        return price;
    }
}