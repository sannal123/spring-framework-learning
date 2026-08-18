package com.sannal.spring;

import org.springframework.context.ApplicationContext;
import org.springframework.context.annotation.AnnotationConfigApplicationContext;
import org.springframework.context.annotation.Condition;

import javax.naming.Context;

public class Main {
    public static  void main(String [] args){
//       OrderService orderService= new OrderService();
//       Payment payment = new PaymentService();
//       Payment payment = new UPIPaymentService();
//       OrderService orderService = new OrderService(payment);
//       orderService.placeOrder();

//        System.out.println("1.Starting Spring");
//        ApplicationContext context = new AnnotationConfigApplicationContext("com.sannal.spring");
//        System.out.println("2.Spring started");
//        PaymentService paymentService = context.getBean(PaymentService.class);
//        PaymentService paymentService1 = context.getBean(PaymentService.class);
//        System.out.println(paymentService==paymentService1);
//        System.out.println("3.got Bean");
//        paymentService.pay();

        ApplicationContext context = new AnnotationConfigApplicationContext("com.sannal.spring");
        OrderService orderService = context.getBean(OrderService.class);
        orderService.placeOrder();
    }
}
