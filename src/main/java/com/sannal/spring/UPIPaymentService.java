package com.sannal.spring;

public class UPIPaymentService implements Payment{
    @Override
    public void pay(){
        System.out.println("UPI Payment Successful");
    }

}
