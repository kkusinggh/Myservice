package com.kamal.MyProject.Controller;

import com.kamal.MyProject.ExceptionSample.OrderService;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/order")
public class OrderController {


    @GetMapping("/place")
    public void placeOrder() {
        System.out.println("Order Placed");
    }

}
