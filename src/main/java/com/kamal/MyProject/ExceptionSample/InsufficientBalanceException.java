package com.kamal.MyProject.ExceptionSample;

public class InsufficientBalanceException extends RuntimeException {
    public InsufficientBalanceException(String message) {

        super(message);
    }
}
