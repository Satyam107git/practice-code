package com.ag.OOPS;

public class UPI implements PaymentMehod{

    String upiId;

    public UPI(String upiId) {
        this.upiId = upiId;
    }

    @Override
    public void pay() {
        System.out.println("Payment via UPI");
    }
}
