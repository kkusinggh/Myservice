package com.kamal.MyProject.ExceptionSample;

public class Exceptions {
    public static void main(String[] args) {
        try{
            int a = 10/0;
        }catch (RuntimeException e){
            System.out.println("RuntimeException");
        }finally {
            System.out.println("finally");
        }
    }
}
