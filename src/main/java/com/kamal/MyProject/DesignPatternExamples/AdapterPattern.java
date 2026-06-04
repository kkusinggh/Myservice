package com.kamal.MyProject.DesignPatternExamples;

public class AdapterPattern {
    public static void main(String[] args) {
       LegacyPaymentProcessor legacyPaymentProcessor = new LegacyPaymentProcessor();

       PaymentProcessor paymentProcessor = new PaymentAdapter(legacyPaymentProcessor);
       paymentProcessor.processPayment(1000);

    }
}

interface PaymentProcessor {
     void processPayment(double amount);
}

class LegacyPaymentProcessor  {

        public void makePayment(double amount) {
            System.out.println("Payment via Legacy PaymentProcessor "+amount);
        }
}

class PaymentAdapter implements PaymentProcessor {

    LegacyPaymentProcessor legacyPaymentProcessor;

    PaymentAdapter(LegacyPaymentProcessor legacyPaymentProcessor) {
        this.legacyPaymentProcessor = legacyPaymentProcessor;

    }

    @Override
    public void processPayment(double amount) {
        legacyPaymentProcessor.makePayment(amount);
    }
}