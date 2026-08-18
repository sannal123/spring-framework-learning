package com.sannal.spring;

import org.springframework.stereotype.Service;

@Service
public class OrderService {
    //private  PaymentService paymentService;
    private Payment payment;
    public OrderService(Payment payment){
        //paymentService = new PaymentService();
        this.payment=payment;
    }
    public  void placeOrder(){
        System.out.println("Order Placed");
        payment.pay();
    }
}
