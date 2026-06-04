package com.kamal.MyProject.DesignPatternExamples;

public class FacadePattern {
    public static void main(String[] args) {

        ShoppingCartFacade shoppingCartFacade =
                new ShoppingCartFacade();
        shoppingCartFacade.placeOrder();
    }
}


class OrderService {
        public void createOrder(){
            System.out.println("Order created");
        }
}

class InventoryService {
    public void createInventory(){
        System.out.println("Inventory created");
    }
}

class PaymentService {
    public void  createPayment(){
        System.out.println("Payment created");
    }
}

class NotificationService {
    public void createNotification(){
        System.out.println("Notification created");
    }
}

class ShoppingCartFacade {
    OrderService orderService;
    InventoryService inventoryService;
    PaymentService paymentService;
    NotificationService notificationService;

    ShoppingCartFacade() {
        orderService = new OrderService();
        inventoryService = new InventoryService();
        paymentService = new PaymentService();
        notificationService = new NotificationService();
    }

    public void placeOrder(){
        orderService.createOrder();
        inventoryService.createInventory();
        paymentService.createPayment();
        notificationService.createNotification();

        System.out.println("Order placed successfully");
    }

}
