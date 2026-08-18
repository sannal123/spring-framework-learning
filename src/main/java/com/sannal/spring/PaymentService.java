package com.sannal.spring;

import org.springframework.stereotype.Component;

@Component
public class PaymentService implements  Payment{
    public PaymentService(){
        System.out.println("PaymentService object is created");
    }
    @Override
    public void pay(){
        System.out.println("Payment Successful");
    }
}
