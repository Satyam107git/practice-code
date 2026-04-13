package com.ag.OOPS;

public abstract class Card implements PaymentMehod{

    private String cardNo;
    private String userName;

//    Since you provided a parameterized constructor, the compiler stops providing the default,
//    parameterless Card() constructor.
//
//    When you create CreditCard, if you didn't define a constructor:
//

//    public class CreditCard extends Card {
//        // Compiler secretly tries to insert this:
//        // public CreditCard() { super(); }
//        // This fails because Card() does not exist!
//    }

    public Card(String cardNo, String name){
        this.cardNo = cardNo;
        this.userName = name;
    }

    public String getCardNo() {
        return cardNo;
    }

    public void setCardNo(String cardNo) {
        this.cardNo = cardNo;
    }

    public String getUserName() {
        return userName;
    }

    public void setUserName(String userName) {
        this.userName = userName;
    }

//    //we dont know how to implement this, so make it abstract
//    abstract void pay();
    //we may or may not write above line since the class is abstract no need to implement this method

}
