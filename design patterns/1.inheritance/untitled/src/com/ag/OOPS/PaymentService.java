package com.ag.OOPS;

import java.util.HashMap;

public class PaymentService {
//    Storing+making Payments
    HashMap<String,PaymentMehod> paymentMethods;

    PaymentService(){
        paymentMethods = new HashMap<>();
    }

    public void addPaymentMethods(String name,PaymentMehod pm){
        paymentMethods.put(name,pm);
    }

    public void makePayment(String name){
        PaymentMehod pm=paymentMethods.get(name);
        pm.pay(); //Run time polymoprphism
    }



}
