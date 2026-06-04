package com.kamal.MyProject.ExceptionSample;

public class OrderService {
    public void findOrder(int orderId) throws OrderNotFoundException {
        if (orderId == 0) {
            throw new OrderNotFoundException("Order id " + orderId + " no found ");
        }
    }

    public double balancewithdraw(double amount) throws InsufficientBalanceException {
        if (amount < 0) {
            throw new InsufficientBalanceException("Insufficient Balance " + amount);
        } else if (amount > 0) {
            return amount;
        }
    return 0.0;
    }

}
