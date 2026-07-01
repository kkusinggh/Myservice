package com.kamal.MyProject.ExceptionSample;

public class CustomExceptionImpl {
    public static void main(String[] args){
        OrderService orderService = new OrderService();
        try {
            orderService.findOrder(0);
        }catch (OrderNotFoundException ex){
            ex.printStackTrace();
        }


            double amount = -1;
            orderService.balancewithdraw(amount);

    }
}
