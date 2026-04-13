package com.ag.OOPS;

public class Client {

    public static void main( String args[]){
        PaymentService ps = new PaymentService();
        ps.addPaymentMethods("SatyamDebtidCard", new DebitCard("100929","Satyam Agarwal"));
        ps.addPaymentMethods("SatyamCreditCard", new CreditCard("466729","Satyam Agarwal"));
        ps.addPaymentMethods("SatyamUPI", new UPI("100929@okaxis"));

        ps.makePayment("SatyamUPI");
    }
}
