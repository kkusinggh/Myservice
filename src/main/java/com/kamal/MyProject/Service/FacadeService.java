package com.kamal.MyProject.Service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class FacadeService {

   /* @Autowired
    private OrderService orderService;

    @Autowired
    private PaymentService paymentService;*/

    public void placeOrder(){
        OrderService orderService = new OrderService();
        PaymentService paymentService = new PaymentService();
        orderService.createOrder();
        paymentService.processPayment();
    }

}
